package appeng.datagen.providers.recipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.resourcecells.ResourceType;

/**
 * Recipes of the energy, experience, source, mana and blood cells. Added through CraftingRecipes, since only one recipe
 * provider can be registered.
 */
abstract class ResourceCellRecipes extends AE2RecipeProvider {
    private ResourceCellRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    static void addRecipes(RecipeOutput consumer) {
        for (var resource : ResourceType.values()) {
            var housing = ResourceCells.housing(resource);
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, housing)
                    .pattern("aba")
                    .pattern("b b")
                    .pattern("ccc")
                    .define('a', AEBlocks.QUARTZ_GLASS)
                    .define('b', ConventionTags.REDSTONE)
                    .define('c', resource.housingMaterial())
                    .unlockedBy("has_dusts/redstone", has(ConventionTags.REDSTONE))
                    .save(conditional(consumer, resource),
                            AppEng.makeId("network/cells/" + resource.id() + "_cell_housing"));
        }

        for (var entry : ResourceCells.CELLS) {
            var resource = entry.resource();
            var cell = entry.cell();
            var component = entry.tier().componentSupplier().get();
            var housing = ResourceCells.housing(resource);
            var name = resource.id() + "_storage_cell_" + entry.tier().idSuffix();
            var output = conditional(consumer, resource);

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cell)
                    .pattern("aba")
                    .pattern("bcb")
                    .pattern("ddd")
                    .define('a', AEBlocks.QUARTZ_GLASS)
                    .define('b', ConventionTags.REDSTONE)
                    .define('c', component)
                    .define('d', resource.housingMaterial())
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + name));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, cell)
                    .requires(housing)
                    .requires(component)
                    .unlockedBy("has_component", has(component))
                    .save(output, AppEng.makeId("network/cells/" + name + "_storage"));

            output.accept(AppEng.makeId("upgrade/" + name + "_disassembly"),
                    new StorageCellDisassemblyRecipe(cell.asItem(),
                            List.of(component.getDefaultInstance(), housing.stack())),
                    null);
        }
    }

    private static RecipeOutput conditional(RecipeOutput consumer, ResourceType resource) {
        var mod = resource.requiredMod();
        return mod == null ? consumer : consumer.withConditions(new ModLoadedCondition(mod));
    }
}
