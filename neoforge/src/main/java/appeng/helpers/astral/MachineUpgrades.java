package appeng.helpers.astral;

import java.util.ArrayDeque;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.core.definitions.astral.AstralContent;
import appeng.core.localization.PlayerMessages;

/** Physical cards are separate from recipe inventories, capabilities and memory card settings. */
public final class MachineUpgrades extends SimpleContainer {
    public static final int SLOTS = 2;
    private static final String KEY = "starlightUpgrades";
    private static final String LAYOUT = "starlightSlots";

    public MachineUpgrades(Runnable changed) {
        super(SLOTS);
        addListener(ignored -> changed.run());
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.is(AstralContent.STARLIGHT_ACCELERATION_CARD.get());
    }

    public int speed() {
        int speed = 1;
        for (int i = 0; i < SLOTS; i++)
            if (canPlaceItem(i, getItem(i)))
                speed *= 2;
        return speed;
    }

    /** Keep progress in base ticks so changing cards cannot erase or grant past work. */
    public int advance(int progress, int duration) {
        return (int) Math.min(duration, (long) progress + speed());
    }

    /** Only occupied slot indices go on the memory card. Zero explicitly requests empty slots. */
    public void saveLayout(CompoundTag settings) {
        int mask = 0;
        for (int i = 0; i < SLOTS; i++)
            if (!getItem(i).isEmpty())
                mask |= 1 << i;
        settings.putInt(LAYOUT, mask);
    }

    /** A legacy or invalid layout leaves the existing slots alone. */
    public static int layoutMask(CompoundTag settings) {
        if (!settings.contains(LAYOUT, Tag.TAG_INT))
            return -1;
        int mask = settings.getInt(LAYOUT);
        return mask >= 0 && mask < (1 << SLOTS) ? mask : -1;
    }

    public void applyLayout(CompoundTag settings, Player player) {
        int mask = layoutMask(settings);
        if (mask < 0 || player.level().isClientSide() || player.isSpectator())
            return;

        // Reuse installed cards first, including their custom components, even when moving between slots.
        var spare = new ArrayDeque<ItemStack>();
        for (int i = 0; i < SLOTS; i++) {
            if ((mask & (1 << i)) == 0 && !getItem(i).isEmpty())
                spare.add(removeItem(i, 1));
        }
        int missing = 0;
        for (int i = 0; i < SLOTS; i++) {
            if ((mask & (1 << i)) == 0 || !getItem(i).isEmpty())
                continue;
            var card = spare.isEmpty() ? takeCard(player) : spare.remove();
            if (card.isEmpty())
                missing++;
            else
                setItem(i, card);
        }
        for (var card : spare)
            player.getInventory().placeItemBackInInventory(card);
        if (missing > 0) {
            player.displayClientMessage(PlayerMessages.MissingUpgrades.text(
                    AstralContent.STARLIGHT_ACCELERATION_CARD.get().getDescription(), missing), false);
        }
    }

    private static ItemStack takeCard(Player player) {
        if (player.getAbilities().instabuild)
            return AstralContent.STARLIGHT_ACCELERATION_CARD.toStack();
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.items.size(); i++) {
            if (inventory.getItem(i).is(AstralContent.STARLIGHT_ACCELERATION_CARD.get()))
                return inventory.removeItem(i, 1);
        }
        return ItemStack.EMPTY;
    }

    public void save(CompoundTag tag, HolderLookup.Provider registries) {
        if (isEmpty())
            return;
        var cards = new CompoundTag();
        for (int i = 0; i < SLOTS; i++) {
            if (!getItem(i).isEmpty())
                cards.put(Integer.toString(i), getItem(i).save(registries));
        }
        tag.put(KEY, cards);
    }

    public void load(CompoundTag tag, HolderLookup.Provider registries) {
        var cards = tag.getCompound(KEY);
        for (int i = 0; i < SLOTS; i++) {
            var card = ItemStack.parseOptional(registries, cards.getCompound(Integer.toString(i)));
            getItems().set(i, canPlaceItem(i, card) ? card.copyWithCount(1) : ItemStack.EMPTY);
        }
    }

    public void addDrops(List<ItemStack> drops) {
        for (int i = 0; i < SLOTS; i++)
            if (!getItem(i).isEmpty())
                drops.add(getItem(i).copy());
    }

    public void drop(Level level, BlockPos pos) {
        if (!level.isClientSide() && !isEmpty())
            Containers.dropContents(level, pos, this);
    }
}
