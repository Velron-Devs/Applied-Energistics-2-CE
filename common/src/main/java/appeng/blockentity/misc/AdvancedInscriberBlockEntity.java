package appeng.blockentity.misc;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.InscriberInputCapacity;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Setting;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.implementations.blockentities.ICrankable;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNode;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.AECableType;
import appeng.api.util.IConfigManager;
import appeng.block.misc.AdvancedInscriberBlock;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.core.settings.TickRates;
import appeng.recipes.handlers.InscriberProcessType;
import appeng.recipes.handlers.InscriberRecipe;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * An inscriber that is faster than the regular one. From AE2 Things.
 */
public class AdvancedInscriberBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, InscriberHost {
    private static final int SPEED_CARDS = 5;
    private static final int MAX_PROCESSING_STEPS = 50;

    private final IUpgradeInventory upgrades;
    private final IConfigManager configManager;

    private final AppEngInternalInventory topItemHandler;
    private final AppEngInternalInventory bottomItemHandler;
    // Slot 0 is the input, slot 1 the output.
    private final AppEngInternalInventory sideItemHandler;
    private final InternalInventory inv;
    // To tell another recipe from another amount
    private final Map<InternalInventory, ItemStack> lastStacks;

    private final InternalInventory topItemHandlerExtern;
    private final InternalInventory bottomItemHandlerExtern;
    private final InternalInventory sideItemHandlerExtern;
    private final InternalInventory combinedItemHandlerExtern;

    private boolean topLocked = true;
    private boolean bottomLocked = true;
    private int processingTime;
    @Nullable
    private InscriberRecipe cachedTask;
    // What the other three jobs of a MEGA Advanced Inscriber held before it became this. The next player to open the
    // screen gets it.
    private final List<ItemStack> leftovers = new ArrayList<>();

    // Synced for the renderer: the ticks an operation takes, and a count of them that wraps around, so that the press
    // comes down for each.
    private int animationCycle;
    private int crafts;
    // Client-side: whether it was synced before, so that loading the block doesn't bring the press down
    private boolean synced;
    private long smashStart;

    public AdvancedInscriberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setIdlePowerUsage(0).addService(IGridTickable.class, this);
        setInternalMaxPower(1600);

        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), SPEED_CARDS, this::saveChanges);
        configManager = IConfigManager.builder(this::onConfigChanged)
                .registerSetting(Settings.INSCRIBER_SEPARATE_SIDES, YesNo.NO)
                .registerSetting(Settings.AUTO_EXPORT, YesNo.NO)
                .registerSetting(Settings.INSCRIBER_INPUT_CAPACITY, InscriberInputCapacity.SIXTY_FOUR)
                .build();

        var baseFilter = new BaseFilter();
        topItemHandler = new AppEngInternalInventory(this, 1, 64, baseFilter);
        bottomItemHandler = new AppEngInternalInventory(this, 1, 64, baseFilter);
        sideItemHandler = new AppEngInternalInventory(this, 2, 64, baseFilter);
        inv = new CombinedInternalInventory(topItemHandler, bottomItemHandler, sideItemHandler);
        lastStacks = new IdentityHashMap<>(Map.of(topItemHandler, ItemStack.EMPTY, bottomItemHandler,
                ItemStack.EMPTY, sideItemHandler, ItemStack.EMPTY));

        var automationFilter = new AutomationFilter();
        topItemHandlerExtern = new FilteredInternalInventory(topItemHandler, automationFilter);
        bottomItemHandlerExtern = new FilteredInternalInventory(bottomItemHandler, automationFilter);
        sideItemHandlerExtern = new FilteredInternalInventory(sideItemHandler, automationFilter);
        combinedItemHandlerExtern = new CombinedInternalInventory(topItemHandlerExtern, bottomItemHandlerExtern,
                sideItemHandlerExtern);
    }

    /**
     * Out of {@link #MAX_PROCESSING_STEPS}.
     */
    private int getStepsPerTick() {
        int cards = upgrades.getInstalledUpgrades(AEItems.SPEED_CARD);
        // The last card halves the time again
        return cards < SPEED_CARDS ? 1 + 3 * cards : 26;
    }

    private int getParallelOperations() {
        return getBlockState().getBlock() instanceof AdvancedInscriberBlock block ? block.getOperations() : 1;
    }

    @Override
    public int getProcessingTime() {
        return processingTime;
    }

    @Override
    public int getMaxProcessingTime() {
        return MAX_PROCESSING_STEPS;
    }

    @Override
    public boolean isTopLocked() {
        return topLocked;
    }

    @Override
    public void setTopLocked(boolean locked) {
        topLocked = locked;
        saveChanges();
    }

    @Override
    public boolean isBottomLocked() {
        return bottomLocked;
    }

    @Override
    public void setBottomLocked(boolean locked) {
        bottomLocked = locked;
        saveChanges();
    }

    private boolean isSeparateSides() {
        return configManager.getSetting(Settings.INSCRIBER_SEPARATE_SIDES) == YesNo.YES;
    }

    private ItemStack getInput() {
        return sideItemHandler.getStackInSlot(0);
    }

    private ItemStack getOutput() {
        return sideItemHandler.getStackInSlot(1);
    }

    private boolean hasAutoExportWork() {
        return !getOutput().isEmpty() && configManager.getSetting(Settings.AUTO_EXPORT) == YesNo.YES;
    }

    private boolean hasCraftWork() {
        var task = getTask();
        if (task != null) {
            // Only process if the result would fit.
            return sideItemHandler.insertItem(1, task.getResultItem().copy(), true).isEmpty();
        }

        processingTime = 0;
        return false;
    }

    @Nullable
    public InscriberRecipe getTask() {
        if (cachedTask == null && level != null && !getInput().isEmpty()) {
            cachedTask = InscriberRecipes.findRecipe(level, getInput(), topItemHandler.getStackInSlot(0),
                    bottomItemHandler.getStackInSlot(0), true);
        }
        return cachedTask;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(TickRates.Inscriber, !hasAutoExportWork() && !hasCraftWork());
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        var speed = getStepsPerTick();
        var cycle = MAX_PROCESSING_STEPS / speed + 1;
        if (cycle != animationCycle) {
            animationCycle = cycle;
            markForUpdate();
        }

        if (hasCraftWork()) {
            if (usePower(20 * speed)) {
                processingTime += speed * Math.max(1, ticksSinceLastCall);
            }
            if (processingTime > MAX_PROCESSING_STEPS) {
                craft();
            }
        }

        if (pushOutResult()) {
            return TickRateModulation.URGENT;
        }

        return hasCraftWork() ? TickRateModulation.URGENT
                : hasAutoExportWork() ? TickRateModulation.SLOWER : TickRateModulation.SLEEP;
    }

    private void craft() {
        processingTime = 0;
        var task = getTask();
        if (task != null) {
            var batch = InscriberBlockEntity.getBatchSize(task, getParallelOperations(), topItemHandler,
                    bottomItemHandler, sideItemHandler);
            var result = task.getResultItem().copyWithCount(task.getResultItem().getCount() * batch);
            if (sideItemHandler.insertItem(1, result, false).isEmpty()) {
                crafts = (crafts + 1) & 0xFF;
                if (task.getProcessType() == InscriberProcessType.PRESS) {
                    topItemHandler.extractItem(0, batch, false);
                    bottomItemHandler.extractItem(0, batch, false);
                }
                sideItemHandler.extractItem(0, batch, false);
            }
        }
        saveChanges();
    }

    /**
     * Uses the energy buffer of the block first, then the network's.
     */
    private boolean usePower(int amount) {
        var threshold = amount - 0.01;
        IEnergySource source = this;
        if (source.extractAEPower(amount, Actionable.SIMULATE, PowerMultiplier.CONFIG) <= threshold) {
            var grid = getMainNode().getGrid();
            if (grid == null) {
                return false;
            }
            source = grid.getEnergyService();
            if (source.extractAEPower(amount, Actionable.SIMULATE, PowerMultiplier.CONFIG) <= threshold) {
                return false;
            }
        }
        source.extractAEPower(amount, Actionable.MODULATE, PowerMultiplier.CONFIG);
        return true;
    }

    private boolean pushOutResult() {
        if (!hasAutoExportWork()) {
            return false;
        }

        var pushSides = EnumSet.allOf(Direction.class);
        if (isSeparateSides()) {
            pushSides.remove(getTop());
            pushSides.remove(getTop().getOpposite());
        }

        for (var dir : pushSides) {
            var target = InternalInventory.wrapExternal(level, getBlockPos().relative(dir), dir.getOpposite());
            if (target != null) {
                int before = getOutput().getCount();
                sideItemHandler.insertItem(1, target.addItems(sideItemHandler.extractItem(1, 64, false)), false);
                if (getOutput().getCount() != before) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Client-side: the ticks an operation takes, so that the press is back up before the next one.
     */
    public int getAnimationCycle() {
        return animationCycle;
    }

    /**
     * Client-side: when the last operation was done, which is when the press started to come down.
     */
    public long getSmashStart() {
        return smashStart;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inventory, int slot) {
        if (slot == 0) {
            var stack = inventory.getStackInSlot(0);
            if (!ItemStack.isSameItemSameComponents(stack, lastStacks.get(inventory))) {
                // Another recipe, so start over
                processingTime = 0;
                cachedTask = null;
            }
            lastStacks.put(inventory, stack.copy());
        }
        markForUpdate();
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
    }

    private void onConfigChanged(IConfigManager manager, Setting<?> setting) {
        if (setting == Settings.AUTO_EXPORT) {
            getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
        }
        if (setting == Settings.INSCRIBER_SEPARATE_SIDES) {
            // The exposed inventories changed
            invalidateCapabilities();
        }
        if (setting == Settings.INSCRIBER_INPUT_CAPACITY) {
            var capacity = configManager.getSetting(Settings.INSCRIBER_INPUT_CAPACITY).capacity;
            topItemHandler.setMaxStackSize(0, capacity);
            bottomItemHandler.setMaxStackSize(0, capacity);
            sideItemHandler.setMaxStackSize(0, capacity);
        }
        saveChanges();
    }

    @Override
    public IConfigManager getConfigManager() {
        return configManager;
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return inv;
    }

    @Override
    public InternalInventory getExposedInventoryForSide(Direction facing) {
        if (isSeparateSides()) {
            if (facing == getTop()) {
                return topItemHandlerExtern;
            } else if (facing == getTop().getOpposite()) {
                return bottomItemHandlerExtern;
            }
            return sideItemHandlerExtern;
        }
        return combinedItemHandlerExtern;
    }

    @Override
    public @Nullable InternalInventory getSubInventory(ResourceLocation id) {
        if (id.equals(ISegmentedInventory.STORAGE)) {
            return getInternalInventory();
        } else if (id.equals(ISegmentedInventory.UPGRADES)) {
            return upgrades;
        }
        return super.getSubInventory(id);
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.COVERED;
    }

    /** A crank turns it from any side. */
    public ICrankable getCrankable() {
        return new Crankable();
    }

    /**
     * Gives back what a MEGA Advanced Inscriber held and no longer has a place.
     */
    public void returnLeftovers(Player player) {
        if (!leftovers.isEmpty()) {
            for (var stack : leftovers) {
                player.getInventory().placeItemBackInInventory(stack);
            }
            leftovers.clear();
            saveChanges();
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        configManager.writeToNBT(data, registries);
        data.putBoolean("topLocked", topLocked);
        data.putBoolean("bottomLocked", bottomLocked);
        data.putInt("processingTime", processingTime);
        if (!leftovers.isEmpty()) {
            var list = new ListTag();
            for (var stack : leftovers) {
                list.add(stack.save(registries));
            }
            data.put("leftovers", list);
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        configManager.readFromNBT(data, registries);
        topLocked = !data.contains("topLocked") || data.getBoolean("topLocked");
        bottomLocked = !data.contains("bottomLocked") || data.getBoolean("bottomLocked");
        processingTime = data.getInt("processingTime");
        lastStacks.put(topItemHandler, topItemHandler.getStackInSlot(0));
        lastStacks.put(bottomItemHandler, bottomItemHandler.getStackInSlot(0));
        lastStacks.put(sideItemHandler, getInput());
        cachedTask = null;

        leftovers.clear();
        for (var tag : data.getList("leftovers", Tag.TAG_COMPOUND)) {
            ItemStack.parse(registries, tag).ifPresent(leftovers::add);
        }
        // TODO 1.22: Remove compat with the four jobs of the MEGA Advanced Inscriber.
        var savedInv = data.getCompound("inv");
        for (var slot = inv.size(); savedInv.contains("item" + slot); slot++) {
            var stack = ItemStack.parseOptional(registries, savedInv.getCompound("item" + slot));
            if (!stack.isEmpty()) {
                leftovers.add(stack);
            }
        }
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        animationCycle = data.readVarInt();
        for (int i = 0; i < inv.size(); i++) {
            inv.setItemDirect(i, ItemStack.OPTIONAL_STREAM_CODEC.decode(data));
        }
        cachedTask = null;

        int newCrafts = data.readUnsignedByte();
        if (synced && newCrafts != crafts) {
            smashStart = System.currentTimeMillis();
        }
        crafts = newCrafts;
        synced = true;
        return changed;
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeVarInt(animationCycle);
        for (int i = 0; i < inv.size(); i++) {
            ItemStack.OPTIONAL_STREAM_CODEC.encode(data, inv.getStackInSlot(i));
        }
        data.writeByte(crafts);
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var upgrade : upgrades) {
            drops.add(upgrade);
        }
        drops.addAll(leftovers);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
        leftovers.clear();
    }

    private class BaseFilter implements IAEItemFilter {
        @Override
        public boolean allowInsert(InternalInventory inventory, int slot, ItemStack stack) {
            // Slots and automation don't insert into the output, only the inscriber itself does
            if (slot == 1) {
                return true;
            }
            return level != null && InscriberRecipes.acceptsPart(level, topItemHandler.getStackInSlot(0), getInput(),
                    bottomItemHandler.getStackInSlot(0), stack,
                    inventory == topItemHandler ? 0 : inventory == bottomItemHandler ? 1 : 2);
        }
    }

    /**
     * Automation can always take the output. It can take an unlocked press from its own side when the sides are
     * separate, and otherwise once there is no input left, to swap it for the next recipe.
     */
    private class AutomationFilter implements IAEItemFilter {
        @Override
        public boolean allowExtract(InternalInventory inventory, int slot, int amount) {
            if (inventory == sideItemHandler) {
                return slot == 1;
            }
            var locked = inventory == topItemHandler ? topLocked : bottomLocked;
            return !locked && (isSeparateSides() || getInput().isEmpty());
        }

        @Override
        public boolean allowInsert(InternalInventory inventory, int slot, ItemStack stack) {
            return inventory != sideItemHandler || slot != 1;
        }
    }
}
