package appeng.platform;

import java.nio.file.Path;

public final class LoaderInfo {
    public static boolean isModLoaded(String modId) {
        throw new AssertionError();
    }

    /** Whether this is a run of the data generators, which need the content for every optional mod. */
    public static boolean isDataGeneration() {
        throw new AssertionError();
    }

    public static Path getGameDir() {
        throw new AssertionError();
    }

    public static Path getConfigDir() {
        throw new AssertionError();
    }
}
