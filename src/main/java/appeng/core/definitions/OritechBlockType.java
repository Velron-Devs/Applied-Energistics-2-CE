package appeng.core.definitions;

/**
 * The ME blocks for Oritech machines. Data generation uses these names without Oritech installed, so this class must not
 * refer to it.
 */
public enum OritechBlockType {
    ME_DOCK("me_dock", "ME Dock"),
    ME_PATTERN_PROVIDER_ADDON("me_pattern_provider_addon", "ME Pattern Provider Addon"),
    ME_INTERFACE_ADDON("me_interface_addon", "ME Interface Addon"),
    ME_PATTERN_CORE("me_pattern_core", "ME Pattern Core"),
    ME_INTERFACE_CORE("me_interface_core", "ME Interface Core");

    public static final String MOD_ID = "oritech";

    private final String id;
    private final String englishName;

    OritechBlockType(String id, String englishName) {
        this.id = id;
        this.englishName = englishName;
    }

    public String id() {
        return id;
    }

    public String englishName() {
        return englishName;
    }
}
