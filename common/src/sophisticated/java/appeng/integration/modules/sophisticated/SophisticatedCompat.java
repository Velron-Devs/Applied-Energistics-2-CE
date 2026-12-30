package appeng.integration.modules.sophisticated;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * The registered items. Must only be touched if Sophisticated Core is loaded. Each loader registers them in its
 * SophisticatedInit.
 */
public final class SophisticatedCompat {
    public static final Map<RemoteKind, Supplier<RemoteUpgradeItem>> UPGRADES = new EnumMap<>(RemoteKind.class);

    private SophisticatedCompat() {
    }
}
