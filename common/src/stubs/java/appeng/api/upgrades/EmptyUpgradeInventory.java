package appeng.api.upgrades;

import java.util.Iterator;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

final class EmptyUpgradeInventory implements IUpgradeInventory {
    public static EmptyUpgradeInventory INSTANCE;

    public ItemLike getUpgradableItem() {
        throw new AssertionError();
    }

    public int getInstalledUpgrades(ItemLike u) {
        throw new AssertionError();
    }

    public int getMaxInstalled(ItemLike u) {
        throw new AssertionError();
    }

    public int size() {
        throw new AssertionError();
    }

    public ItemStack getStackInSlot(int slotIndex) {
        throw new AssertionError();
    }

    public void setItemDirect(int slotIndex, ItemStack stack) {
    }

    public Iterator<ItemStack> iterator() {
        throw new AssertionError();
    }

    public void readFromNBT(CompoundTag data, String subtag, HolderLookup.Provider registries) {
    }

    public void writeToNBT(CompoundTag data, String subtag, HolderLookup.Provider registries) {
    }
}
