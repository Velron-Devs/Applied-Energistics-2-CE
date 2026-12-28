/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.helpers.soul;

import appeng.core.localization.SoulCardText;

/** What a soul card is currently doing, shown by the button in the machine screen. */
public enum AccelerationStatus {
    ACTIVE(SoulCardText.Accelerating),
    IDLE(SoulCardText.Idle),
    NO_SOULS(SoulCardText.NoSouls),
    OCCUPIED(SoulCardText.Occupied),
    INVALID_TARGET(SoulCardText.InvalidTarget),
    OFFLINE(SoulCardText.Offline);

    private final SoulCardText text;

    AccelerationStatus(SoulCardText text) {
        this.text = text;
    }

    public SoulCardText text() {
        return text;
    }
}
