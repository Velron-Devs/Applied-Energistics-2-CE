package appeng.api.integrations.botania;

import velrondevs.botania.api.mana.ManaCollector;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.SparkAttachable;

public final class ManaSpace {
    private ManaSpace() {
    }

    /**
     * @return How much mana the receiver can still take. Receivers that don't tell are reported as full, so that no mana
     *         is lost in them.
     */
    public static int of(ManaReceiver receiver) {
        if (receiver instanceof ManaPool pool) {
            return Math.max(0, pool.getMaxMana() - pool.getCurrentMana());
        } else if (receiver instanceof ManaCollector collector) {
            return Math.max(0, collector.getMaxMana() - collector.getCurrentMana());
        } else if (receiver instanceof SparkAttachable attachable) {
            return Math.max(0, attachable.getAvailableSpaceForMana());
        }
        return 0;
    }
}
