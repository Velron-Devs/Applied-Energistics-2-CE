package appeng.api.integrations.botania;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

/**
 * Whether the Botania features are registered. This class must not reference any class of Botania, so that it can be
 * used without it.
 * <p>
 * The Botania blocks and items are not registered during data generation, which runs without Botania: their models,
 * recipes, loot and tags are written by hand in {@code src/main/resources}.
 */
public final class BotaniaMod {
    public static final String MOD_ID = "botania";
    /**
     * Applied Botanics, which already provides these features.
     */
    private static final String APPLIED_BOTANICS = "appbot";

    private BotaniaMod() {
    }

    public static boolean isActive() {
        var mods = ModList.get();
        return mods.isLoaded(MOD_ID) && !mods.isLoaded(APPLIED_BOTANICS) && !DatagenModLoader.isRunningDataGen();
    }
}
