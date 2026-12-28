package appeng.me.storage.connector;

import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Server wide record of which connector mounts which storage. Each storage is mounted by at most one connector, so it
 * can never be counted twice, even across networks that see each other through storage buses.
 */
final class InventoryClaims {
    private record Claim(InventorySet owner, boolean aggregate) {
    }

    private static final Map<Object, Claim> CLAIMS = new HashMap<>();
    private static final Map<InventorySet, Set<Object>> OWNED = new IdentityHashMap<>();
    /** Connectors that were refused a storage, to be told when it gets free. */
    private static final Map<Object, Set<InventorySet>> WAITING = new HashMap<>();

    private InventoryClaims() {
    }

    /**
     * Reserves all keys or none. A controller takes over storages another connector had mounted one by one.
     */
    static boolean claim(InventorySet set, Set<Object> keys, boolean aggregate) {
        for (var key : keys) {
            var claim = CLAIMS.get(key);
            if (claim != null && (claim.owner == set || !aggregate || claim.aggregate)) {
                if (claim.owner != set) {
                    WAITING.computeIfAbsent(key, k -> new HashSet<>()).add(set);
                }
                return false;
            }
        }
        for (var key : keys) {
            var claim = CLAIMS.put(key, new Claim(set, aggregate));
            if (claim != null) {
                var previous = OWNED.get(claim.owner);
                if (previous != null) {
                    previous.remove(key);
                }
                claim.owner.markTopologyDirty();
            }
            OWNED.computeIfAbsent(set, s -> new HashSet<>()).add(key);
        }
        return true;
    }

    /** Drops the claims of a connector. Call {@link #wake} with the result once it has claimed again. */
    static Set<Object> release(InventorySet set) {
        var keys = OWNED.remove(set);
        for (var waiting : WAITING.values()) {
            waiting.remove(set);
        }
        WAITING.values().removeIf(Set::isEmpty);
        if (keys == null) {
            return Set.of();
        }
        keys.forEach(CLAIMS::remove);
        return keys;
    }

    static void wake(Set<Object> released) {
        for (var key : released) {
            if (!CLAIMS.containsKey(key)) {
                var waiting = WAITING.remove(key);
                if (waiting != null) {
                    List.copyOf(waiting).forEach(InventorySet::markTopologyDirty);
                }
            }
        }
    }

    static void clear() {
        CLAIMS.clear();
        OWNED.clear();
        WAITING.clear();
    }
}
