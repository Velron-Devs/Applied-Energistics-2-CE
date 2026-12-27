package appeng.init.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;

import appeng.core.AppEng;

/**
 * FABRIC: What add_certus_quartz_ores.json, a biome modifier, does on NeoForge.
 */
public final class InitOres {
    private InitOres() {
    }

    public static void init() {
        // This mod has the ores on its own
        if (FabricLoader.getInstance().isModLoaded("ae2cs")) {
            return;
        }
        for (var ore : new String[] { "certus_quartz_ore", "charged_certus_quartz_ore" }) {
            BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.UNDERGROUND_ORES,
                    ResourceKey.create(Registries.PLACED_FEATURE, AppEng.makeId(ore)));
        }
    }
}
