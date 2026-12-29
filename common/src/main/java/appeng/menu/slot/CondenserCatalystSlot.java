package appeng.menu.slot;

import java.util.function.Predicate;

import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.InternalInventory;

/**
 * The component slot of the matter condenser. Besides storage components it takes whatever the selected recipe names as
 * its catalyst.
 */
public class CondenserCatalystSlot extends RestrictedInputSlot {

    private final Predicate<ItemStack> catalyst;

    public CondenserCatalystSlot(InternalInventory inv, int invSlot, Predicate<ItemStack> catalyst) {
        super(PlacableItemType.STORAGE_COMPONENT, inv, invSlot);
        this.catalyst = catalyst;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return super.mayPlace(stack)
                || getMenu().isValidForSlot(this, stack) && catalyst.test(stack);
    }
}
