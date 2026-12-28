package appeng.crafting.compacting;

import com.buuz135.functionalstorage.inventory.CompactingInventoryHandler;
import com.buuz135.functionalstorage.inventory.ControllerInventoryHandler;

import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;

/**
 * Functional Storage: a compacting drawer's item handler holds its stock in the smallest unit; a controller's handler
 * flattens the handlers of its drawers. Only loaded with the mod.
 */
final class FunctionalStoragePools {
    private FunctionalStoragePools() {
    }

    static void collect(IItemHandler handler, PoolCollector out) {
        if (handler instanceof CompactingInventoryHandler compacting) {
            addPool(compacting, out);
        } else if (handler instanceof ControllerInventoryHandler controller) {
            for (var drawer : controller.getDrawers().getItemHandlers()) {
                if (drawer instanceof CompactingInventoryHandler compacting) {
                    addPool(compacting, out);
                }
            }
        }
    }

    private static void addPool(CompactingInventoryHandler handler, PoolCollector out) {
        // Creative drawers never run out
        if (handler.isCreative() || !handler.isSetup()) {
            return;
        }

        // getNeeded(): smallest units per item (nugget 1, ingot 9, block 81)
        var factors = new Object2LongOpenHashMap<AEKey>();
        for (var result : handler.getResultList()) {
            var key = AEItemKey.of(result.getResult());
            if (key != null && result.getNeeded() > 0) {
                factors.put(key, result.getNeeded());
            }
        }
        out.add(handler, handler.getAmount(), factors);
    }
}
