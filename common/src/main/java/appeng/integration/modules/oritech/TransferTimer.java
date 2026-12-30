/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import java.util.function.Supplier;

import appeng.api.networking.ticking.TickRateModulation;

/**
 * Paces the transfers of a block. Oritech machines cannot tell us about changes, so they are polled, and less often
 * while there is nothing to move.
 */
public final class TransferTimer {
    private static final int MIN_DELAY = 5;
    private static final int MAX_DELAY = 40;

    private int delay = MIN_DELAY;
    private int wait;

    public void tick(Supplier<TickRateModulation> work) {
        if (--wait > 0) {
            return;
        }
        delay = switch (work.get()) {
            case URGENT, FASTER -> MIN_DELAY;
            case SAME -> delay;
            case SLOWER -> Math.min(MAX_DELAY, delay + MIN_DELAY);
            case IDLE, SLEEP -> MAX_DELAY;
        };
        wait = delay;
    }

    public void wake() {
        wait = 0;
    }
}
