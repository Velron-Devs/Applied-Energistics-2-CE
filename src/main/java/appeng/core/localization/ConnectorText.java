package appeng.core.localization;


public enum ConnectorText implements LocalizationEnum {
    Tooltip("Mounts the %s storage around it as ME storage. Needs a channel."),
    Usage("Slots used: %s/%s, inventories: %s, item types: %s"),
    UsageOffline("Offline, no power or channel"),
    Duplicates("%s skipped, already connected elsewhere");

    private final String englishText;

    ConnectorText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.inventory_connector." + name();
    }
}
