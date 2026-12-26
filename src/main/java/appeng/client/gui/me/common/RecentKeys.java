package appeng.client.gui.me.common;

import java.util.HashMap;
import java.util.Map;

import appeng.api.stacks.AEKey;

/**
 * Remembers on the client which keys recently changed in terminals, for sorting by recently changed.
 */
public final class RecentKeys {
    private static final Map<AEKey, Long> AMOUNTS = new HashMap<>();
    private static final Map<AEKey, Long> ORDER = new HashMap<>();
    private static long counter;

    private RecentKeys() {
    }

    static void update(AEKey what, long amount, boolean fullUpdate) {
        var previous = AMOUNTS.put(what, amount);
        // Keys first seen when a terminal is opened are not considered to be new
        if (previous == null ? !fullUpdate && amount > 0 : previous != amount) {
            ORDER.put(what, ++counter);
        }
    }

    /**
     * @return Higher values for more recent changes, 0 if no change was seen.
     */
    static long getOrder(AEKey what) {
        return ORDER.getOrDefault(what, 0L);
    }

    public static void clear() {
        AMOUNTS.clear();
        ORDER.clear();
        counter = 0;
    }
}
