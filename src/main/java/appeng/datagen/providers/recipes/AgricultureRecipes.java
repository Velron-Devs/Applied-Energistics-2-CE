package appeng.datagen.providers.recipes;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.helpers.agriculture.Templates;

public class AgricultureRecipes extends AE2RecipeProvider {
    public AgricultureRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput recipeOutput) {
        var output = recipeOutput.withConditions(new ModLoadedCondition("mysticalagriculture"));
        var cropChamber = AgricultureModule.cropChamber();
        var biomaterialChamber = AgricultureModule.biomaterialChamber();
        var milkProtein = AgricultureModule.milkProtein();
        var fungusMixture = AgricultureModule.fungusMixture();

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, cropChamber)
                .pattern("EAE")
                .pattern("EME")
                .pattern("EAE")
                .define('E', AEBlocks.ENERGY_CELL)
                .define('A', AEBlocks.GROWTH_ACCELERATOR)
                .define('M', AEBlocks.MOLECULAR_ASSEMBLER)
                .unlockedBy("has_assembler", has(AEBlocks.MOLECULAR_ASSEMBLER))
                .save(output, AppEng.makeId("agriculture/crop_assembly_chamber"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, biomaterialChamber)
                .pattern("FFF")
                .pattern("FMF")
                .pattern("FFF")
                .define('F', AEItems.FLUIX_CRYSTAL)
                .define('M', AEBlocks.MOLECULAR_ASSEMBLER)
                .unlockedBy("has_assembler", has(AEBlocks.MOLECULAR_ASSEMBLER))
                .save(output, AppEng.makeId("agriculture/biomaterial_synthesis_chamber"));

        card(output, AgricultureModule.amplificationCard(), cropChamber, "amplification_card");
        card(output, AgricultureModule.yieldSynthesisCard(), biomaterialChamber, "yield_synthesis_card");

        var mushrooms = Ingredient.of(Templates.MUSHROOMS.toArray(ItemLike[]::new));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, fungusMixture)
                .requires(mushrooms)
                .requires(mushrooms)
                .unlockedBy("has_mushroom", has(Items.BROWN_MUSHROOM))
                .save(output, AppEng.makeId("agriculture/fungus_mixture"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Items.MUSHROOM_STEW)
                .requires(fungusMixture)
                .requires(Items.BOWL)
                .unlockedBy("has_mixture", has(fungusMixture))
                .save(output, AppEng.makeId("agriculture/mushroom_stew"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.MILK_BUCKET)
                .requires(milkProtein)
                .requires(Items.WATER_BUCKET)
                .unlockedBy("has_protein", has(milkProtein))
                .save(output, AppEng.makeId("agriculture/milk_bucket"));
    }

    private void card(RecipeOutput output, ItemLike card, ItemLike machine, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, card)
                .pattern("MCM")
                .pattern("CAC")
                .pattern("MCM")
                .define('M', machine)
                .define('C', AEBlocks.CRAFTING_ACCELERATOR)
                .define('A', AEItems.ADVANCED_CARD)
                .unlockedBy("has_machine", has(machine))
                .save(output, AppEng.makeId("agriculture/" + name));
    }

    @Override
    public String getName() {
        return "AE2 Agriculture Recipes";
    }
}
