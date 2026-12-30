package appeng.integration.modules.mekanism;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

/**
 * Chemicals of Mekanism (and Modern Mekanism, which uses the same mod id) on the ME network. Ported from Applied
 * Mekanistics.
 * <p>
 * This class must not reference any class of Mekanism.
 */
public final class MekanismSupport {
    public static final String MOD_ID = "mekanism";
    /** The original addon. If it is installed, it provides all of this and we register nothing. */
    public static final String APPLIED_MEKANISTICS_ID = "appmek";

    private MekanismSupport() {
    }

    /**
     * @return True if the Mekanism classes may be used and our chemical support is active.
     */
    public static boolean isModLoaded() {
        return ModList.get().isLoaded(MOD_ID) && !ModList.get().isLoaded(APPLIED_MEKANISTICS_ID);
    }

    /**
     * @return True if items and blocks should be registered. Data generation always registers them.
     */
    public static boolean isAvailable() {
        return isModLoaded() || DatagenModLoader.isRunningDataGen();
    }
}
