package appeng.wireless;

import java.util.function.Supplier;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import appeng.api.inventories.InternalInventory;
import appeng.items.contents.StackDependentSupplier;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;
import appeng.util.inv.SupplierInternalInventory;

/**
 * Inventories stored in a component of a terminal item.
 */
public final class WirelessInventories {
    private WirelessInventories() {
    }

    public static InternalInventory create(Supplier<ItemStack> stack, DataComponentType<ItemContainerContents> type,
            int size, int slotLimit, boolean clientSide) {
        return new SupplierInternalInventory<InternalInventory>(new StackDependentSupplier<>(stack, current -> {
            var inv = new AppEngInternalInventory(new InternalInventoryHost() {
                @Override
                public void saveChangedInventory(AppEngInternalInventory changed) {
                    current.set(type, changed.toItemContainerContents());
                }

                @Override
                public boolean isClientSide() {
                    return clientSide;
                }
            }, size, slotLimit);
            inv.fromItemContainerContents(current.getOrDefault(type, ItemContainerContents.EMPTY));
            return inv;
        }));
    }
}
