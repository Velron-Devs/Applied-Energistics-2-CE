package appeng.api.inventories;

import java.util.Iterator;
import java.util.function.Predicate;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.config.FuzzyMode;

public interface InternalInventory extends Iterable<ItemStack>, ItemTransfer {
    @Nullable
    static ItemTransfer wrapExternal(Level level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }

    static InternalInventory empty() {
        throw new AssertionError();
    }

    default void clear() {
    }

    default boolean isEmpty() {
        throw new AssertionError();
    }

    default Container toContainer() {
        throw new AssertionError();
    }

    int size();

    default int getSlotLimit(int slot) {
        throw new AssertionError();
    }

    ItemStack getStackInSlot(int slotIndex);

    void setItemDirect(int slotIndex, ItemStack stack);

    default boolean isItemValid(int slot, ItemStack stack) {
        throw new AssertionError();
    }

    default InternalInventory getSubInventory(int fromSlotInclusive, int toSlotExclusive) {
        throw new AssertionError();
    }

    default InternalInventory getSlotInv(int slotIndex) {
        throw new AssertionError();
    }

    default int getRedstoneSignal() {
        throw new AssertionError();
    }

    default Iterator<ItemStack> iterator() {
        throw new AssertionError();
    }

    default ItemStack addItems(ItemStack stack) {
        throw new AssertionError();
    }

    default ItemStack simulateAdd(ItemStack stack) {
        throw new AssertionError();
    }

    default ItemStack addItems(ItemStack stack, boolean simulate) {
        throw new AssertionError();
    }

    default ItemStack removeItems(int amount, ItemStack filter, @Nullable Predicate<ItemStack> destination) {
        throw new AssertionError();
    }

    default ItemStack simulateRemove(int amount, ItemStack filter, Predicate<ItemStack> destination) {
        throw new AssertionError();
    }

    default ItemStack removeSimilarItems(int amount, ItemStack filter, FuzzyMode fuzzyMode,
            Predicate<ItemStack> destination) {
        throw new AssertionError();
    }

    default ItemStack simulateSimilarRemove(int amount, ItemStack filter, FuzzyMode fuzzyMode,
            Predicate<ItemStack> destination) {
        throw new AssertionError();
    }

    default ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        throw new AssertionError();
    }

    default ItemStack extractItem(int slot, int amount, boolean simulate) {
        throw new AssertionError();
    }

    @ApiStatus.Internal
    default void sendChangeNotification(int slot) {
    }
}
