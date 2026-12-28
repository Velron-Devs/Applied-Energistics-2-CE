package appeng.core.localization;


public enum SpawnerText implements LocalizationEnum {
    StatusIdle("Idle"),
    StatusWorking("Working"),
    StatusNoPower("Missing Energy"),
    PowerUsage("Power Usage: %s AE/t"),
    StorageMode("Storage Mode"),
    StorageModeNetwork("Products are output to the ME network."),
    StorageModeAdjacent("Products only go to the enabled adjacent containers. Nothing is kept when they are full."),
    OutputSides("Output Sides"),
    OutputSidesOpen("Configure output sides"),
    SideEnabled("Enabled"),
    SideDisabled("Disabled"),
    ControllerConflict("Controller Conflict"),
    TankAmount("%s / %s mB"),
    TankEmpty("Fluid Tank"),
    TargetFluid("Target Fluid: %s (click to cycle)"),
    DiskStored("Stored: %s"),
    DiskFull("Disk is full"),
    DiskRecorded("Kill data synced"),
    DiskTitle("Monster Disk"),
    DiskHealth("Health: %s"),
    CrystalInfo("With an Experience Conversion Card in the Spawner Controller, destroyed products are turned into Experience Crystals."),
    UpgradeGroupLooting("Spawner Looting Cards"),
    ExperienceFluid("Experience Fluid", "fluid_type.ae2.experience"),
    ExperienceFluidBlock("Experience Fluid", "block.ae2.experience_fluid_block");

    private final String englishText;
    private final String key;

    SpawnerText(String englishText) {
        this.englishText = englishText;
        this.key = null;
    }

    SpawnerText(String englishText, String key) {
        this.englishText = englishText;
        this.key = key;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return key != null ? key : "gui.ae2.spawner." + name();
    }
}
