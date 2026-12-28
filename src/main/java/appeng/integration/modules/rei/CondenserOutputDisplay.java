package appeng.integration.modules.rei;

import java.util.List;
import java.util.Optional;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;

import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;

public class CondenserOutputDisplay implements Display {

    private final RecipeHolder<CondenserRecipe> holder;

    private final List<EntryIngredient> output;

    private final List<EntryStack<ItemStack>> viableStorageComponents;

    public CondenserOutputDisplay(RecipeHolder<CondenserRecipe> holder) {
        this.holder = holder;
        this.output = List.of(EntryIngredients.of(holder.value().result()));
        this.viableStorageComponents = CondenserRecipes.viableCatalysts(holder.value()).stream()
                .map(EntryStacks::of)
                .toList();
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of();
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return output;
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return CondenserCategory.ID;
    }

    @Override
    public Optional<ResourceLocation> getDisplayLocation() {
        return Optional.of(holder.id());
    }

    public RecipeHolder<CondenserRecipe> getRecipe() {
        return holder;
    }

    public List<EntryStack<ItemStack>> getViableStorageComponents() {
        return viableStorageComponents;
    }
}
