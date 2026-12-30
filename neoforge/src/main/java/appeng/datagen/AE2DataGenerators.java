/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.datagen;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import appeng.core.AppEng;
import appeng.core.definitions.AEDamageTypes;
import appeng.datagen.providers.OritechDataProvider;
import appeng.datagen.providers.advancements.AdvancementGenerator;
import appeng.datagen.providers.datamaps.RaidHeroGiftsProvider;
import appeng.datagen.providers.localization.LocalizationProvider;
import appeng.datagen.providers.localization.languages.BrazilianPortugueseLanguageProvider;
import appeng.datagen.providers.localization.languages.BritishEnglishLanguageProvider;
import appeng.datagen.providers.localization.languages.CzechLanguageProvider;
import appeng.datagen.providers.localization.languages.FrenchLanguageProvider;
import appeng.datagen.providers.localization.languages.GermanLanguageProvider;
import appeng.datagen.providers.localization.languages.HungarianLanguageProvider;
import appeng.datagen.providers.localization.languages.ItalianLanguageProvider;
import appeng.datagen.providers.localization.languages.JapaneseLanguageProvider;
import appeng.datagen.providers.localization.languages.KoreanLanguageProvider;
import appeng.datagen.providers.localization.languages.RomanianLanguageProvider;
import appeng.datagen.providers.localization.languages.RussianLanguageProvider;
import appeng.datagen.providers.localization.languages.SimplifiedChineseLanguageProvider;
import appeng.datagen.providers.localization.languages.SpanishLanguageProvider;
import appeng.datagen.providers.localization.languages.SwedishLanguageProvider;
import appeng.datagen.providers.localization.languages.TraditionalChineseLanguageProvider;
import appeng.datagen.providers.localization.languages.TurkishLanguageProvider;
import appeng.datagen.providers.localization.languages.UkrainianLanguageProvider;
import appeng.datagen.providers.loot.AE2LootTableProvider;
import appeng.datagen.providers.loot.AgricultureLootTables;
import appeng.datagen.providers.models.AgricultureModels;
import appeng.datagen.providers.models.BlockModelProvider;
import appeng.datagen.providers.models.CableModelProvider;
import appeng.datagen.providers.models.CraftingAssemblerModels;
import appeng.datagen.providers.models.DecorationModelProvider;
import appeng.datagen.providers.models.ItemModelProvider;
import appeng.datagen.providers.models.MultiplierModels;
import appeng.datagen.providers.models.PartModelProvider;
import appeng.datagen.providers.recipes.AgricultureRecipes;
import appeng.datagen.providers.recipes.ChargerRecipes;
import appeng.datagen.providers.recipes.CondenserRecipeProvider;
import appeng.datagen.providers.recipes.CraftingAssemblerData;
import appeng.datagen.providers.recipes.CraftingRecipes;
import appeng.datagen.providers.recipes.DecorationBlockRecipes;
import appeng.datagen.providers.recipes.DecorationRecipes;
import appeng.datagen.providers.recipes.EntropyRecipes;
import appeng.datagen.providers.recipes.InscriberRecipes;
import appeng.datagen.providers.recipes.MatterCannonAmmoProvider;
import appeng.datagen.providers.recipes.MegaRecipes;
import appeng.datagen.providers.recipes.MultiplierData;
import appeng.datagen.providers.recipes.QuartzCuttingRecipesProvider;
import appeng.datagen.providers.recipes.SmeltingRecipes;
import appeng.datagen.providers.recipes.SmithingRecipes;
import appeng.datagen.providers.recipes.TransformRecipes;
import appeng.datagen.providers.recipes.UpgradeRecipes;
import appeng.datagen.providers.tags.BiomeTagsProvider;
import appeng.datagen.providers.tags.BlockTagsProvider;
import appeng.datagen.providers.tags.DataComponentTypeTagProvider;
import appeng.datagen.providers.tags.FluidTagsProvider;
import appeng.datagen.providers.tags.ItemTagsProvider;
import appeng.datagen.providers.tags.PoiTypeTagsProvider;
import appeng.init.worldgen.InitBiomes;
import appeng.init.worldgen.InitDimensionTypes;
import appeng.init.worldgen.InitStructures;

@EventBusSubscriber(modid = AppEng.MOD_ID)
public class AE2DataGenerators {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var registries = event.getLookupProvider();
        var localization = new LocalizationProvider(generator);
        var pack = generator.getVanillaPack(true);
        var existingFileHelper = event.getExistingFileHelper();

        // Worldgen et al
        pack.addProvider(output -> new DatapackBuiltinEntriesProvider(output, registries,
                createDatapackEntriesBuilder(), Set.of(AppEng.MOD_ID)));

        // Loot
        pack.addProvider(packOutput -> new AE2LootTableProvider(packOutput, registries));

        // Tags
        var blockTagsProvider = pack
                .addProvider(packOutput -> new BlockTagsProvider(packOutput, registries, existingFileHelper));
        pack.addProvider(
                packOutput -> new ItemTagsProvider(packOutput, registries, blockTagsProvider.contentsGetter(),
                        existingFileHelper));
        pack.addProvider(packOutput -> new FluidTagsProvider(packOutput, registries, existingFileHelper));
        pack.addProvider(packOutput -> new BiomeTagsProvider(packOutput, registries, existingFileHelper));
        pack.addProvider(packOutput -> new PoiTypeTagsProvider(packOutput, registries, existingFileHelper));
        pack.addProvider(packOutput -> new DataComponentTypeTagProvider(packOutput, registries, existingFileHelper,
                localization));

        // Models
        pack.addProvider(packOutput -> new BlockModelProvider(packOutput, existingFileHelper));
        pack.addProvider(packOutput -> new DecorationModelProvider(packOutput, existingFileHelper));
        pack.addProvider(packOutput -> new ItemModelProvider(packOutput, existingFileHelper));
        pack.addProvider(packOutput -> new CableModelProvider(packOutput, existingFileHelper));
        pack.addProvider(packOutput -> new PartModelProvider(packOutput, existingFileHelper));
        pack.addProvider(packOutput -> new appeng.datagen.providers.models.TierModels(packOutput, existingFileHelper));
        pack.addProvider(
                packOutput -> new appeng.datagen.providers.models.InfinityModels(packOutput, existingFileHelper));

        pack.addProvider(
                packOutput -> new appeng.datagen.providers.models.SpawnerModels(packOutput, existingFileHelper));

        // Misc
        pack.addProvider(packOutput -> new AdvancementProvider(packOutput, registries, existingFileHelper, List.of(
                new AdvancementGenerator(localization))));

        // Recipes
        pack.addProvider(bindRegistries(DecorationRecipes::new, registries));
        pack.addProvider(bindRegistries(DecorationBlockRecipes::new, registries));
        pack.addProvider(bindRegistries(MatterCannonAmmoProvider::new, registries));
        pack.addProvider(bindRegistries(EntropyRecipes::new, registries));
        pack.addProvider(bindRegistries(InscriberRecipes::new, registries));
        pack.addProvider(bindRegistries(SmeltingRecipes::new, registries));
        pack.addProvider(bindRegistries(CraftingRecipes::new, registries));
        pack.addProvider(bindRegistries(SmithingRecipes::new, registries));
        pack.addProvider(bindRegistries(TransformRecipes::new, registries));
        pack.addProvider(bindRegistries(ChargerRecipes::new, registries));
        pack.addProvider(bindRegistries(QuartzCuttingRecipesProvider::new, registries));
        pack.addProvider(bindRegistries(UpgradeRecipes::new, registries));
        pack.addProvider(bindRegistries(MegaRecipes::new, registries));
        pack.addProvider(bindRegistries(CondenserRecipeProvider::new, registries));
        pack.addProvider(bindRegistries(appeng.datagen.providers.recipes.TierRecipes::new, registries));
        pack.addProvider(bindRegistries(appeng.datagen.providers.recipes.InfinityRecipes::new, registries));
        pack.addProvider(bindRegistries(appeng.datagen.providers.recipes.SpawnerRecipes::new, registries));
        pack.addProvider(
                packOutput -> new appeng.datagen.providers.models.MachinesModels(packOutput, existingFileHelper));
        pack.addProvider(bindRegistries(appeng.datagen.providers.recipes.MachinesRecipes::new, registries));
        pack.addProvider(appeng.datagen.providers.loot.MachinesLootTables::new);

        // Integrations with other mods
        pack.addProvider(packOutput -> new CraftingAssemblerModels(packOutput, existingFileHelper));
        pack.addProvider(CraftingAssemblerData::new);
        pack.addProvider(packOutput -> new AgricultureModels(packOutput, existingFileHelper));
        pack.addProvider(bindRegistries(AgricultureRecipes::new, registries));
        pack.addProvider(AgricultureLootTables::new);
        pack.addProvider(OritechDataProvider::new);
        pack.addProvider(packOutput -> new MultiplierModels(packOutput, existingFileHelper));
        pack.addProvider(MultiplierData::new);

        // DataMaps
        pack.addProvider(bindRegistries(RaidHeroGiftsProvider::new, registries));

        // Languages other than English
        pack.addProvider(BrazilianPortugueseLanguageProvider::new);
        pack.addProvider(BritishEnglishLanguageProvider::new);
        pack.addProvider(CzechLanguageProvider::new);
        pack.addProvider(FrenchLanguageProvider::new);
        pack.addProvider(GermanLanguageProvider::new);
        pack.addProvider(HungarianLanguageProvider::new);
        pack.addProvider(ItalianLanguageProvider::new);
        pack.addProvider(JapaneseLanguageProvider::new);
        pack.addProvider(KoreanLanguageProvider::new);
        pack.addProvider(RomanianLanguageProvider::new);
        pack.addProvider(RussianLanguageProvider::new);
        pack.addProvider(SimplifiedChineseLanguageProvider::new);
        pack.addProvider(SwedishLanguageProvider::new);
        pack.addProvider(TraditionalChineseLanguageProvider::new);
        pack.addProvider(TurkishLanguageProvider::new);
        pack.addProvider(UkrainianLanguageProvider::new);
        pack.addProvider(packOutput -> new SpanishLanguageProvider(packOutput, SpanishLanguageProvider.SPAIN));
        pack.addProvider(packOutput -> new SpanishLanguageProvider(packOutput, SpanishLanguageProvider.MEXICO));

        // Must run last
        pack.addProvider(packOutput -> localization);
    }

    private static RegistrySetBuilder createDatapackEntriesBuilder() {
        return new RegistrySetBuilder()
                .add(Registries.DIMENSION_TYPE, InitDimensionTypes::init)
                .add(Registries.STRUCTURE, InitStructures::initDatagenStructures)
                .add(Registries.STRUCTURE_SET, InitStructures::initDatagenStructureSets)
                .add(Registries.BIOME, InitBiomes::init)
                .add(Registries.DAMAGE_TYPE, AEDamageTypes::init);
    }

    private static <T extends DataProvider> DataProvider.Factory<T> bindRegistries(
            BiFunction<PackOutput, CompletableFuture<HolderLookup.Provider>, T> factory,
            CompletableFuture<HolderLookup.Provider> factories) {
        return packOutput -> factory.apply(packOutput, factories);
    }
}
