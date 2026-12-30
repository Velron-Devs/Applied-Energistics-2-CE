package appeng.platform;

import java.nio.file.Path;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

/**
 * What the loader knows about the game it runs.
 */
public final class LoaderInfo {
    private LoaderInfo() {
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    /** Whether this is a run of the data generators, which need the content for every optional mod. */
    public static boolean isDataGeneration() {
        return DatagenModLoader.isRunningDataGen();
    }

    public static Path getGameDir() {
        return FMLPaths.GAMEDIR.get();
    }

    public static Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }
}
