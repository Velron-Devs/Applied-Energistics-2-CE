/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.core.localization;


public enum SoulCardText implements LocalizationEnum {
    Accelerating("Accelerating"),
    Idle("Idle"),
    NoSouls("Not enough souls"),
    Occupied("Target in use"),
    InvalidTarget("Invalid target"),
    Offline("Network offline");

    private final String englishText;

    SoulCardText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.soul_card." + name();
    }
}
