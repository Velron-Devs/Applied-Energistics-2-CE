package appeng.crafting.compacting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import appeng.core.AELog;
import appeng.platform.LoaderInfo;

/** The readers of the drawer mods that are installed. */
final class DrawerPools {
    private static List<BiConsumer<Object, PoolCollector>> readers;

    private DrawerPools() {
    }

    static synchronized boolean isAvailable() {
        return !readers().isEmpty();
    }

    static synchronized void collect(Object handler, PoolCollector out) {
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

    private static List<BiConsumer<Object, PoolCollector>> readers() {
        if (readers == null) {
            readers = new ArrayList<>(2);
            // The readers are only loaded when their mod is present
            addIfLoaded("storagedrawers", () -> StorageDrawersPools::collect);
            addIfLoaded("functionalstorage", () -> FunctionalStoragePools::collect);
        }
        return readers;
    }

    private static void addIfLoaded(String modId, Supplier<BiConsumer<Object, PoolCollector>> reader) {
        if (!LoaderInfo.isModLoaded(modId)) {
            return;
        }
        try {
            readers.add(reader.get());
        } catch (Throwable t) {
            AELog.error(t, "Could not enable the compacting drawer support for " + modId);
        }
    }
}
