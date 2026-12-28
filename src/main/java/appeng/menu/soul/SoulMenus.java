/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.menu.soul;

import org.jetbrains.annotations.Nullable;

import appeng.api.integrations.industrialforegoingsouls.SoulDistributor;
import appeng.helpers.soul.AccelerationStatus;
import appeng.parts.AEBasePart;

/** What the menus of the machines that take a Soul Card share. */
public final class SoulMenus {
    public static final String ACTION = "soulCardMultiplier";

    private SoulMenus() {
    }

    @Nullable
    private static SoulDistributor get(Object host) {
        return host instanceof AEBasePart part ? part.getSoulDistributor() : null;
    }

    /** Ordinal of the {@link AccelerationStatus}, or -1 if the host has no Soul Card. */
    public static int status(Object host) {
        var distributor = get(host);
        return distributor != null && distributor.hasCard() ? distributor.getStatus().ordinal() : -1;
    }

    public static int multiplier(Object host) {
        var distributor = get(host);
        return distributor != null ? distributor.getMultiplier() : 1;
    }

    public static void setMultiplier(Object host, int multiplier) {
        var distributor = get(host);
        if (distributor != null && distributor.hasCard()) {
            distributor.setMultiplier(multiplier);
        }
    }
}
