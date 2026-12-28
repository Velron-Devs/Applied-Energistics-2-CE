package appeng.crafting.compacting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.core.AELog;

/** The readers of the drawer mods that are installed. */
final class DrawerPools {
    private static List<BiConsumer<IItemHandler, PoolCollector>> readers;

    private DrawerPools() {
    }

    static synchronized boolean isAvailable() {
        return !readers().isEmpty();
    }

    static synchronized void collect(IItemHandler handler, PoolCollector out) {
        for (var iterator = readers().iterator(); iterator.hasNext();) {
            var reader = iterator.next();
            try {
                reader.accept(handler, out);
            } catch (Throwable t) {
                // A drawer mod changed under us: give up on it rather than break crafting
                AELog.error(t, "Reading compacting drawers failed, support for this drawer mod is now disabled");
                iterator.remove();
            }
        }
    }

    private static List<BiConsumer<IItemHandler, PoolCollector>> readers() {
        if (readers == null) {
            readers = new ArrayList<>(2);
            // The readers are only loaded when their mod is present
            addIfLoaded("storagedrawers", () -> StorageDrawersPools::collect);
            addIfLoaded("functionalstorage", () -> FunctionalStoragePools::collect);
        }
        return readers;
    }

    private static void addIfLoaded(String modId, Supplier<BiConsumer<IItemHandler, PoolCollector>> reader) {
        if (ModList.get() == null || !ModList.get().isLoaded(modId)) {
            return;
        }
        try {
            readers.add(reader.get());
        } catch (Throwable t) {
            AELog.error(t, "Could not enable the compacting drawer support for " + modId);
        }
    }
}
