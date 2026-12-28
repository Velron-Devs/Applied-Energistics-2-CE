package appeng.core.localization;


public enum AgricultureText implements LocalizationEnum {
    StatusIdle("Idle"),
    StatusWorking("Working"),
    StatusMissing("Missing power or water"),
    WaterCost("Water: 1 bucket per cycle"),
    PowerCost("Power: 200 AE per cycle"),
    WaterTank("Water tank: %s/200 b"),
    StorageMode("Storage Mode"),
    StoreInNetwork("Products go into the ME network"),
    PushToSides("Products are only pushed to the chosen sides; overflow is lost"),
    OutputSides("Output Sides"),
    OpenOutputSides("Choose Output Sides"),
    ClearOutputSides("Clear"),
    SideEnabled("%s: enabled"),
    SideDisabled("%s: disabled"),
    Front("Front"),
    Back("Back"),
    Top("Top"),
    Bottom("Bottom"),
    Left("Left"),
    Right("Right"),
    CropCategory("Crop Assembly Chamber"),
    BiomaterialCategory("Biomaterial Synthesis Chamber"),
    NotConsumed("Input is not consumed"),
    DropsAreExamples("Crop drops are examples");

    private final String englishText;

    AgricultureText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.agriculture." + name();
    }
}
