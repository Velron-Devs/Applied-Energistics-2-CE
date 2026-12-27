package appeng.resourcecells.compat;

import com.google.common.primitives.Ints;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;

/**
 * Handles all slots of an interface or pattern provider as one container of a single resource.
 */
public final class GenericStackAmounts {
    private GenericStackAmounts() {
    }

    public static int insert(GenericInternalInventory inventory, AEKey what, int amount, Actionable mode) {
        long inserted = 0;
        for (int slot = 0; slot < inventory.size() && inserted < amount; slot++) {
            inserted += inventory.insert(slot, what, amount - inserted, mode);
        }
        return (int) inserted;
    }

    public static int extract(GenericInternalInventory inventory, AEKey what, int amount, Actionable mode) {
        long extracted = 0;
        for (int slot = 0; slot < inventory.size() && extracted < amount; slot++) {
            extracted += inventory.extract(slot, what, amount - extracted, mode);
        }
        return (int) extracted;
    }

    /**
     * @return What fits into the slots that are empty or already hold it.
     */
    public static int capacity(GenericInternalInventory inventory, AEKey what) {
        long slots = 0;
        for (int slot = 0; slot < inventory.size(); slot++) {
            var key = inventory.getKey(slot);
            if (key == null || key.equals(what)) {
                slots++;
            }
        }
        return Ints.saturatedCast(slots * inventory.getMaxAmount(what));
    }
}
