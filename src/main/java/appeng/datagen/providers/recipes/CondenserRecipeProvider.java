package appeng.datagen.providers.recipes;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

import appeng.core.definitions.AEItems;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;

public class CondenserRecipeProvider extends AE2RecipeProvider {
    public CondenserRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput consumer) {
        // No required_power: these two follow the AE2 config
        consumer.accept(CondenserRecipes.MATTER_BALL,
                new CondenserRecipe(AEItems.MATTER_BALL.stack(), Optional.empty(), List.of()), null);
        consumer.accept(CondenserRecipes.SINGULARITY,
                new CondenserRecipe(AEItems.SINGULARITY.stack(), Optional.empty(), List.of()), null);
    }

    @Override
    public String getName() {
        return "AE2 Condenser Recipes";
    }
}
