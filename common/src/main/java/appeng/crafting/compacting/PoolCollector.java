package appeng.crafting.compacting;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

import it.unimi.dsi.fastutil.objects.Object2LongMap;

import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.me.storage.ItemHandlerSource;

/** Gathers the compacting pools behind a network's storage buses and connectors. */
public final class PoolCollector {
    /** Keyed by the drawer's own storage object: the same drawer seen twice is one pool. */
    private final Map<Object, CompactingPool> pools = new IdentityHashMap<>();

    /** The pools a network's storage can reach. Must run on the server thread. */
    public static PoolSnapshot collect(MEStorage network) {
        if (!DrawerPools.isAvailable()) {
            return PoolSnapshot.EMPTY;
        }
        var collector = new PoolCollector();
        ItemHandlerSource.visit(network, handler -> DrawerPools.collect(handler, collector),
                Collections.newSetFromMap(new IdentityHashMap<>()));
        return new PoolSnapshot(collector.pools.values());
    }

    /**
     * @param identity   the object holding the drawer's stock, identical whichever way the drawer is reached
     * @param baseAmount the stock, in the smallest unit
     * @param factors    smallest units per item, for each tier
     */
    void add(Object identity, long baseAmount, Object2LongMap<AEKey> factors) {
        // A single tier shares its stock with nothing
        if (factors.size() < 2 || baseAmount < 0) {
            return;
        }
        pools.putIfAbsent(identity, new CompactingPool(baseAmount, factors));
    }
}
