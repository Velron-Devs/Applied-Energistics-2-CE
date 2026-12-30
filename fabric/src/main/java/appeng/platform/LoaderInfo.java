package appeng.platform;

import java.nio.file.Path;

import net.fabricmc.loader.api.FabricLoader;

/**
 * What the loader knows about the game it runs.
 */
public final class LoaderInfo {
    private LoaderInfo() {
    }

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    /** Whether this is a run of the data generators, which need the content for every optional mod. */
    public static boolean isDataGeneration() {
        return false;
    }

    public static Path getGameDir() {
        return FabricLoader.getInstance().getGameDir();
    }

    public static Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
