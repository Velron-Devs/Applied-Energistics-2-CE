package appeng.resourcecells;

import appeng.core.localization.LocalizationEnum;

public enum ResourceText implements LocalizationEnum {
    ENERGY("Energy"),
    XP("Experience"),
    SOURCE("Source"),
    MANA("Mana"),
    BLOOD("Blood (LP)"),
    SOUL("Souls"),
    XP_CELL_HINT("Right-click: store your experience. Sneak + right-click: take it back.");

    private final String englishText;

    ResourceText(String englishText) {
        this.englishText = englishText;
    }

    public static ResourceText of(ResourceType resource) {
        return valueOf(resource.name());
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.resource." + name();
    }
}
