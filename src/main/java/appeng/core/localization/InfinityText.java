/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.core.localization;


public enum InfinityText implements LocalizationEnum {
    CellName("ME Infinity %s Cell"),
    Content("Content: %s"),
    Hint("Infinite supply. Inserted content is destroyed.");

    private final String englishText;

    InfinityText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.infinity_cell." + name();
    }
}
