package appeng.helpers.machines;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.IGrid;
import appeng.api.networking.energy.IAEPowerStorage;

/** Fills a private machine buffer from the grid. */
public final class GridCharging {
    private GridCharging() {
    }

    public static void charge(IAEPowerStorage buffer, IGrid grid) {
        double room = buffer.getAEMaxPower() - buffer.getAECurrentPower();
        if (room > 0) {
            double taken = grid.getEnergyService().extractAEPower(room, Actionable.MODULATE, PowerMultiplier.ONE);
            if (taken > 0) {
                buffer.injectAEPower(Math.min(taken, room), Actionable.MODULATE);
            }
        }
    }
}
