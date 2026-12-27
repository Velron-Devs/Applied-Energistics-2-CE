package appeng.menu.me.wireless;

import net.minecraft.world.inventory.Slot;

import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.slot.RestrictedInputSlot;

public final class WirelessSlots {
    private WirelessSlots() {
    }

    /**
     * The slot for the entangled singularity used by the quantum bridge card. It is shown along with the upgrade slots.
     */
    public static Slot singularity(WirelessTerminalMenuHost<?> host) {
        var slot = new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.QE_SINGULARITY,
                host.getSingularityInventory(), 0);
        slot.setNotDraggable();
        return slot;
    }
}
