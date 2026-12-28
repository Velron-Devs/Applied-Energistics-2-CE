package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;

import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.items.storage.infinity.InfinityCellType;
import appeng.core.definitions.infinity.InfinityCells;

/**
 * Recipes of the infinity cells: the material around a storage component, above a cell housing. The size of the component
 * depends on how valuable the material is.
 */
public class InfinityRecipes extends AE2RecipeProvider {
    public InfinityRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        InfinityCells.cells().forEach((type, cell) -> {
            // The items of other mods are not present during data generation, see InfinityModRecipes
            if (type.requiredMod() == null) {
                build(output, type);
            }
        });
    }

    private void build(RecipeOutput output, InfinityCellType type) {
        var component = BuiltInRegistries.ITEM.get(type.componentId());
        var housing = type.fluid() ? AEItems.FLUID_CELL_HOUSING : AEItems.ITEM_CELL_HOUSING;

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, InfinityCells.cells().get(type))
                .pattern("mmm")
                .pattern("mcm")
                .pattern("mhm")
                .define('m', BuiltInRegistries.ITEM.get(type.ingredient()))
                .define('c', component)
                .define('h', housing)
                .unlockedBy("has_cell_component_" + type.component(), has(component))
                .save(output, AppEng.makeId("infinity/" + type.id()));
    }

    @Override
    public String getName() {
        return "AE2 Infinity Cell Recipes";
    }
}
