package appeng.resourcecells.compat;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;

/**
 * Only use this if Neo Vitae is installed.
 */
public final class NeoVitaeCompat {
    private NeoVitaeCompat() {
    }

    public static void init() {
        ContainerItemStrategy.register(ResourceType.BLOOD.keyType(), SimpleKey.Blood.class,
                new BloodContainerStrategy());
    }
}
