package appeng.resourcecells.compat;

import java.util.function.Predicate;

import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import velrondevs.botania.common.block.block_entity.RunicAltarBlockEntity;
import velrondevs.botania.common.block.block_entity.TerrestrialAgglomerationPlateBlockEntity;
import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;
import velrondevs.botania.registry.BotaniaBlocks;
import velrondevs.botania.registry.BotaniaItems;
import velrondevs.botania.xplat.XplatAbstractions;

import appeng.api.AECapabilities;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.AEAttachmentTypes;
import appeng.hooks.ticking.TickHandler;
import appeng.resourcecells.ResourceType;

/**
 * Lets a pattern provider craft with the Terrestrial Agglomeration Plate, Runic Altar or Mana Pool next to it: it puts
 * the items in as a player would, and gets back what they are made into.
 * <p>
 * These blocks only take mana for the items they already hold, while a pattern provider checks that everything fits
 * before it sends anything. So mana that does not fit yet waits in the block and goes in once it does. It is lost if
 * the block is broken before that.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593).
 */
public abstract sealed class ManaCraftingTarget implements MEStorage {
    /** Marks the items that a pattern provider put into a pool. */
    private static final String FROM_PROVIDER = "ae2.from_provider";
    /** How long a block is offered the mana that waits, after something was inserted. */
    private static final int RETRY_TICKS = 100;

    protected final BlockEntity blockEntity;

    private ManaCraftingTarget(BlockEntity blockEntity) {
        this.blockEntity = blockEntity;
    }

    @Nullable
    public static MEStorage find(Level level, BlockPos pos) {
        if (!level.isLoaded(pos)) {
            return null;
        }
        return switch (level.getBlockEntity(pos)) {
            case TerrestrialAgglomerationPlateBlockEntity plate -> new Plate(plate);
            case RunicAltarBlockEntity altar -> new Altar(altar);
            case ManaPoolBlockEntity pool -> new Pool(pool);
            case null, default -> null;
        };
    }

    /**
     * @return Whether the items of a second craft would get mixed up with the first.
     */
    protected boolean oneCraftAtATime() {
        return true;
    }

    protected abstract long acceptsItems(AEItemKey item, long amount);

    protected abstract long insertItems(AEItemKey item, long amount);

    /**
     * The items that wait to be made into something.
     */
    protected abstract void listItems(KeyCounter out);

    /**
     * @return How much mana fits right now.
     */
    protected abstract int manaRoom();

    protected abstract void giveMana(int mana);

    protected void afterInsert() {
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (amount <= 0 || blockEntity.isRemoved() || blockEntity.getLevel() == null) {
            return 0;
        }
        if (what instanceof AEItemKey item) {
            if (mode == Actionable.SIMULATE) {
                return oneCraftAtATime() && holdsItems() ? 0 : acceptsItems(item, amount);
            }
            var inserted = insertItems(item, amount);
            if (inserted > 0) {
                deliverMana(RETRY_TICKS);
                afterInsert();
            }
            return inserted;
        }
        if (what.equals(ResourceType.MANA.key())) {
            var waiting = blockEntity.getData(AEAttachmentTypes.WAITING_MANA);
            var inserted = (int) Math.min(amount, Integer.MAX_VALUE - waiting);
            if (inserted > 0 && mode == Actionable.MODULATE) {
                setWaitingMana(waiting + inserted);
                deliverMana(RETRY_TICKS);
                afterInsert();
            }
            return inserted;
        }
        return 0;
    }

    private boolean holdsItems() {
        var items = new KeyCounter();
        listItems(items);
        return !items.isEmpty();
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        listItems(out);
    }

    @Override
    public Component getDescription() {
        return blockEntity.getBlockState().getBlock().getName();
    }

    private void setWaitingMana(int mana) {
        if (mana > 0) {
            blockEntity.setData(AEAttachmentTypes.WAITING_MANA, mana);
        } else {
            blockEntity.removeData(AEAttachmentTypes.WAITING_MANA);
        }
        blockEntity.setChanged();
    }

    private void deliverMana(int ticksLeft) {
        int waiting = blockEntity.getData(AEAttachmentTypes.WAITING_MANA);
        var level = blockEntity.getLevel();
        if (waiting <= 0 || blockEntity.isRemoved() || level == null) {
            return;
        }
        var given = Math.min(waiting, manaRoom());
        if (given > 0) {
            giveMana(given);
            setWaitingMana(waiting - given);
        }
        if (given < waiting && ticksLeft > 0) {
            TickHandler.instance().addCallable(level, () -> deliverMana(ticksLeft - 1));
        }
    }

    /**
     * Called when a pool made one item into another.
     *
     * @param pool Has to be an object, since the mixin does not know what it is
     * @return True if everything went back into the pattern provider that sent it. Otherwise, the result holds the
     *         rest.
     */
    public static boolean returnInfusion(Object pool, ItemEntity input, ItemEntity result) {
        if (!(pool instanceof ManaPoolBlockEntity be) || be.getLevel() == null || be.getLevel().isClientSide()
                || !input.getTags().contains(FROM_PROVIDER)) {
            return false;
        }
        var left = insertIntoNeighbors(be.getLevel(), be.getBlockPos(), result.getItem());
        result.setItem(left);
        return left.isEmpty();
    }

    /**
     * What does not fit stays at the given position.
     */
    private static void returnToNeighbors(Level level, BlockPos pos, ItemEntity result, Vec3 rest) {
        var left = insertIntoNeighbors(level, pos, result.getItem());
        if (left.isEmpty()) {
            result.discard();
        } else {
            result.setItem(left);
            result.setPos(rest);
            result.setDeltaMovement(Vec3.ZERO);
        }
    }

    /**
     * Goes into the return slots of pattern providers, as machines do it.
     */
    private static ItemStack insertIntoNeighbors(Level level, BlockPos pos, ItemStack stack) {
        var key = AEItemKey.of(stack);
        if (key == null) {
            return stack;
        }
        long left = stack.getCount();
        for (var side : Direction.values()) {
            var inventory = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos.relative(side),
                    side.getOpposite());
            for (int slot = 0; inventory != null && slot < inventory.size() && left > 0; slot++) {
                left -= inventory.insert(slot, key, left, Actionable.MODULATE);
            }
        }
        return stack.copyWithCount((int) left);
    }

    private static void drop(Level level, Vec3 at, ItemStack stack, @Nullable String tag) {
        var entity = new ItemEntity(level, at.x, at.y, at.z, stack);
        entity.setPickUpDelay(40);
        entity.setDeltaMovement(Vec3.ZERO);
        if (tag != null) {
            // It may take long until there is enough mana. This also keeps it from merging with other items.
            entity.setUnlimitedLifetime();
            entity.addTag(tag);
        }
        level.addFreshEntity(entity);
    }

    private static void list(Level level, AABB area, Predicate<ItemEntity> filter, KeyCounter out) {
        for (var entity : level.getEntitiesOfClass(ItemEntity.class, area, filter)) {
            var key = AEItemKey.of(entity.getItem());
            if (key != null) {
                out.add(key, entity.getItem().getCount());
            }
        }
    }

    /**
     * The items lie on it.
     */
    private static final class Plate extends ManaCraftingTarget {
        /** Its mana usually comes along, but sparks can also bring it. */
        private static final int WATCH_TICKS = 600;

        private final TerrestrialAgglomerationPlateBlockEntity plate;

        Plate(TerrestrialAgglomerationPlateBlockEntity plate) {
            super(plate);
            this.plate = plate;
        }

        @Override
        protected long acceptsItems(AEItemKey item, long amount) {
            return amount;
        }

        @Override
        protected long insertItems(AEItemKey item, long amount) {
            for (long left = amount; left > 0; left--) {
                drop(plate.getLevel(), Vec3.atCenterOf(plate.getBlockPos()), item.toStack(), null);
            }
            return amount;
        }

        @Override
        protected void listItems(KeyCounter out) {
            list(plate.getLevel(), new AABB(plate.getBlockPos()), ItemEntity::isAlive, out);
        }

        @Override
        protected int manaRoom() {
            return plate.getAvailableSpaceForMana();
        }

        @Override
        protected void giveMana(int mana) {
            plate.receiveMana(mana);
        }

        @Override
        protected void afterInsert() {
            // Right away, since with enough mana it may be done before the next tick
            watch(null, WATCH_TICKS);
        }

        /**
         * The plate puts the result down in its own tick, so it is brand new the next time this runs.
         */
        private void watch(@Nullable AEItemKey expected, int ticksLeft) {
            var level = plate.getLevel();
            if (plate.isRemoved() || level == null) {
                return;
            }
            var pos = plate.getBlockPos();
            var output = AEItemKey.of(plate.getCurrentRecipeOutput());
            if (output == null && expected != null) {
                var results = level.getEntitiesOfClass(ItemEntity.class, new AABB(pos),
                        entity -> entity.isAlive() && entity.tickCount == 0 && expected.matches(entity.getItem()));
                for (var result : results) {
                    returnToNeighbors(level, pos, result, Vec3.atCenterOf(pos));
                }
                return;
            }
            if (ticksLeft > 0) {
                TickHandler.instance().addCallable(level, () -> watch(output, ticksLeft - 1));
            }
        }
    }

    /**
     * Once everything is there, it is used like a dispenser with a wand would do it.
     */
    private static final class Altar extends ManaCraftingTarget {
        private final RunicAltarBlockEntity altar;

        Altar(RunicAltarBlockEntity altar) {
            super(altar);
            this.altar = altar;
        }

        @Override
        protected long acceptsItems(AEItemKey item, long amount) {
            if (item.is(BotaniaBlocks.livingrock)) {
                return amount;
            }
            long free = 0;
            for (int slot = 0; slot < altar.inventorySize(); slot++) {
                if (altar.getItemHandler().getItem(slot).isEmpty()) {
                    free++;
                }
            }
            return Math.min(amount, free);
        }

        @Override
        protected long insertItems(AEItemKey item, long amount) {
            if (item.is(BotaniaBlocks.livingrock)) {
                // It takes a whole stack of these at once
                var stack = item.toStack((int) Math.min(amount, item.getMaxStackSize()));
                var count = stack.getCount();
                return altar.addItem(null, stack, null) ? count : 0;
            }
            long inserted = 0;
            while (inserted < amount && altar.addItem(null, item.toStack(), null)) {
                inserted++;
            }
            return inserted;
        }

        @Override
        protected void listItems(KeyCounter out) {
            for (int slot = 0; slot < altar.inventorySize(); slot++) {
                var stack = altar.getItemHandler().getItem(slot);
                var key = AEItemKey.of(stack);
                if (key != null) {
                    out.add(key, stack.getCount());
                }
            }
        }

        @Override
        protected int manaRoom() {
            return Math.max(0, altar.getTargetMana() - altar.getCurrentMana());
        }

        @Override
        protected void giveMana(int mana) {
            altar.receiveMana(mana);
        }

        @Override
        protected void afterInsert() {
            craftWhenReady(RETRY_TICKS);
        }

        private void craftWhenReady(int ticksLeft) {
            var level = altar.getLevel();
            if (altar.isRemoved() || level == null) {
                return;
            }
            var target = altar.getTargetMana();
            if (target > 0 && altar.getCurrentMana() >= target
                    && altar.onUsedByWand(null, new ItemStack(BotaniaItems.twigWand), Direction.UP)) {
                // It throws the result and the runes into the air
                var pos = altar.getBlockPos();
                var results = level.getEntitiesOfClass(ItemEntity.class, new AABB(pos.above()).inflate(0.5),
                        entity -> entity.isAlive() && entity.tickCount == 0
                                && XplatAbstractions.INSTANCE.itemFlagsComponent(entity).runicAltarSpawned);
                for (var result : results) {
                    returnToNeighbors(level, pos, result, Vec3.upFromBottomCenterOf(pos, 1));
                }
                return;
            }
            if (ticksLeft > 0) {
                TickHandler.instance().addCallable(level, () -> craftWhenReady(ticksLeft - 1));
            }
        }
    }

    /**
     * It makes one item after the other, so many can be put in at once. The mixin for it returns them.
     */
    private static final class Pool extends ManaCraftingTarget {
        private final ManaPoolBlockEntity pool;

        Pool(ManaPoolBlockEntity pool) {
            super(pool);
            this.pool = pool;
        }

        @Override
        protected boolean oneCraftAtATime() {
            return false;
        }

        /**
         * Anything else would never leave the pool.
         */
        @Override
        protected long acceptsItems(AEItemKey item, long amount) {
            var catalyst = pool.getLevel().getBlockState(pool.getBlockPos().below());
            return pool.getMatchingRecipe(item.toStack(), catalyst) != null ? amount : 0;
        }

        @Override
        protected long insertItems(AEItemKey item, long amount) {
            for (long left = amount; left > 0; left -= item.getMaxStackSize()) {
                drop(pool.getLevel(), Vec3.upFromBottomCenterOf(pool.getBlockPos(), 0.25),
                        item.toStack((int) Math.min(left, item.getMaxStackSize())), FROM_PROVIDER);
            }
            return amount;
        }

        @Override
        protected void listItems(KeyCounter out) {
            list(pool.getLevel(), new AABB(pool.getBlockPos()),
                    entity -> entity.isAlive() && entity.getTags().contains(FROM_PROVIDER), out);
        }

        @Override
        protected int manaRoom() {
            // These take any amount without getting fuller
            return ManaAccess.isCreativePool(pool) ? Integer.MAX_VALUE
                    : Ints.saturatedCast(pool.getMaxMana() - (long) pool.getCurrentMana());
        }

        @Override
        protected void giveMana(int mana) {
            if (!ManaAccess.isCreativePool(pool)) {
                pool.receiveMana(mana);
            }
        }
    }
}
