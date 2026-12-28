package appeng.core.localization;


public enum CraftingAssemblerText implements LocalizationEnum {
    UsePatterns("Use processing patterns"),
    PutCatalyst("Put the catalyst on top"),
    UpgradeGroup("Assemblers for other mods");

    private final String englishText;

    CraftingAssemblerText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.crafting_assembler." + name();
    }
}
