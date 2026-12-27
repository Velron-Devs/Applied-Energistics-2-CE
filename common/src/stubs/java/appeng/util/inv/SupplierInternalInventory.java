package appeng.util.inv;

import java.util.Iterator;
import java.util.function.Supplier;

import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.InternalInventory;

public class SupplierInternalInventory<T extends InternalInventory> implements InternalInventory {
    public SupplierInternalInventory(Supplier<T> delegate) {
    }

    protected final T getDelegate() {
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

    public ItemStack addItems(ItemStack stack, boolean simulate) {
        throw new AssertionError();
    }

}
