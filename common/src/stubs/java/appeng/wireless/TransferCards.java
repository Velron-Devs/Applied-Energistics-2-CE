package appeng.wireless;

import net.minecraft.world.item.ItemStack;

import appeng.api.config.FuzzyMode;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.util.ConfigInventory;

public final class TransferCards {
    public static final int BASE_FILTER_SLOTS = 18;
    public static final int FILTER_SLOTS_PER_CAPACITY_CARD = 9;

    public static int FILTER_SLOTS;
    public static int INVENTORY_SLOTS;

    public enum Kind {
        IMPORT, EXPORT;

    }

    public static ItemStack getCard(ItemStack terminal, Kind kind) {
        throw new AssertionError();
    }

    public static void saveCard(ItemStack terminal, Kind kind, ItemStack card) {
    }

    public static IUpgradeInventory getUpgrades(ItemStack card, Kind kind, Runnable changed) {
        throw new AssertionError();
    }

    public static int getActiveFilterSlots(IUpgradeInventory upgrades) {
        throw new AssertionError();
    }

    public static ConfigInventory getFilter(ItemStack card, Runnable changed) {
        throw new AssertionError();
    }

    public static FuzzyMode getFuzzyMode(ItemStack card) {
        throw new AssertionError();
    }

    public static int[] getSelectedSlots(ItemStack card) {
        throw new AssertionError();
    }

    public static void setSelectedSlots(ItemStack card, int[] slots) {
    }

}
