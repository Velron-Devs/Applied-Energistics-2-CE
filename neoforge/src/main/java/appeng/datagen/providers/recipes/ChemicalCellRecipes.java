package appeng.datagen.providers.recipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.NotCondition;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.integration.modules.mekanism.ChemicalCells;
import appeng.integration.modules.mekanism.MekanismSupport;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.recipes.game.StorageCellUpgradeRecipe;

/**
 * Recipes of the chemical cells. Added through CraftingRecipes, since only one recipe provider can be registered.
 */
abstract class ChemicalCellRecipes extends AE2RecipeProvider {
    private static final TagKey<Item> OSMIUM = TagKey.create(Registries.ITEM,
            ResourceLocation.parse("c:ingots/osmium"));

    private ChemicalCellRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    static void addRecipes(RecipeOutput consumer) {
        // Larger ones are made in the Combiner, see data/ae2/recipe/resources
        var firstHousing = ChemicalCells.housings().iterator().next();
        var output = consumer.withConditions(
                new ModLoadedCondition(MekanismSupport.MOD_ID),
                new NotCondition(new ModLoadedCondition(MekanismSupport.APPLIED_MEKANISTICS_ID)));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, firstHousing)
                .pattern("aba")
                .pattern("b b")
                .pattern("ccc")
                .define('a', AEBlocks.QUARTZ_GLASS)
                .define('b', ConventionTags.REDSTONE)
                .define('c', OSMIUM)
                .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                .save(output, AppEng.makeId("network/cells/chemical_cell_housing"));

        var cells = ChemicalCells.cells();
        for (int i = 0; i < cells.size(); i++) {
            var entry = cells.get(i);
            var cell = entry.cell();
            var typeless = entry.typelessCell();
            var portable = entry.portableCell();
            var housing = ChemicalCells.housing(entry.tier());
            var component = entry.tier().componentSupplier().get();
            var name = "chemical_storage_cell_" + entry.tier().idSuffix();
            var typelessName = "typeless_" + name;

            if (housing == firstHousing) {
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cell)
                        .pattern("aba")
                        .pattern("bcb")
                        .pattern("ddd")
                        .define('a', AEBlocks.QUARTZ_GLASS)
                        .define('b', ConventionTags.REDSTONE)
                        .define('c', component)
                        .define('d', OSMIUM)
                        .unlockedBy("has_component", has(component))
                        .save(output, AppEng.makeId("network/cells/" + name));
            }
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                    .requires(housing)
                    .requires(component)
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + name + "_storage"));

            if (housing == firstHousing) {
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, typeless)
                        .pattern("aba")
                        .pattern("bcb")
                        .pattern("ded")
                        .define('a', AEBlocks.QUARTZ_GLASS)
                        .define('b', ConventionTags.REDSTONE)
                        .define('c', component)
                        .define('d', OSMIUM)
                        .define('e', AEItems.ENGINEERING_PROCESSOR)
                        .unlockedBy("has_component", has(component))
                        .save(output, AppEng.makeId("network/cells/" + typelessName));
            }
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, typeless)
                    .requires(housing)
                    .requires(component)
                    .requires(AEItems.ENGINEERING_PROCESSOR)
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + typelessName + "_storage"));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, portable)
                    .requires(ConventionTags.ME_CHEST)
                    .requires(component)
                    .requires(ConventionTags.ENERGY_CELL)
                    .requires(housing)
                    .unlockedBy("has_" + housing.id().getPath(), has(housing))
                    .unlockedBy("has_energy_cell", has(AEBlocks.ENERGY_CELL))
                    .save(output, portable.get().getRecipeId());

            output.accept(AppEng.makeId("upgrade/" + name + "_disassembly"),
                    new StorageCellDisassemblyRecipe(cell.asItem(),
                            List.of(component.getDefaultInstance(), housing.stack())),
                    null);
            output.accept(AppEng.makeId("upgrade/" + typelessName + "_disassembly"),
                    new StorageCellDisassemblyRecipe(typeless.asItem(),
                            List.of(component.getDefaultInstance(), housing.stack(),
                                    AEItems.ENGINEERING_PROCESSOR.stack())),
                    null);

            // Disassembly of the typed cell is above, this one is for the portable cell
            var portableParts = new ArrayList<ItemStack>();
            portableParts.add(AEBlocks.ME_CHEST.stack());
            portableParts.add(AEBlocks.ENERGY_CELL.stack());
            portableParts.add(housing.stack());
            portableParts.add(component.getDefaultInstance());
            output.accept(portable.id().withPrefix("cell_upgrade/"),
                    new StorageCellDisassemblyRecipe(portable.asItem(), portableParts),
                    null);

            // Direct upgrades to the next sizes
            for (int j = i + 1; j < Math.min(cells.size(), i + 1 + UpgradeRecipes.MAX_UPGRADE_STEPS); j++) {
                var to = cells.get(j);
                var suffix = to.tier().idSuffix();
                var toComponent = to.tier().componentSupplier().get();
                var newHousing = ChemicalCells.housing(to.tier());
                var changed = housing != newHousing;
                var added = changed ? Optional.<Item>of(newHousing.asItem()) : Optional.<Item>empty();
                var returned = changed ? Optional.<Item>of(housing.asItem()) : Optional.<Item>empty();
                output.accept(cell.id().withPath(path -> "upgrade/" + path + "_to_" + suffix),
                        new StorageCellUpgradeRecipe(cell.asItem(), toComponent, to.cell().asItem(), component, added,
                                returned),
                        null);
                output.accept(portable.id().withPath(path -> "upgrade/" + path + "_to_" + suffix),
                        new StorageCellUpgradeRecipe(portable.asItem(), toComponent, to.portableCell().asItem(),
                                component, added, returned),
                        null);
            }
        }
    }
}
