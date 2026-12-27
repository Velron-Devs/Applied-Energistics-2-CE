package appeng.integration.modules.rei;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;

import appeng.core.AppEng;
import appeng.recipes.handlers.CrystalGrowthRecipe;

public record CrystalGrowthDisplay(RecipeHolder<CrystalGrowthRecipe> holder) implements Display {
    public static final CategoryIdentifier<CrystalGrowthDisplay> ID = CategoryIdentifier
            .of(AppEng.makeId("crystal_growth"));

    /**
     * The budding blocks, from best to most worn.
     */
    public List<EntryIngredient> getStages() {
        var stages = new ArrayList<EntryIngredient>();
        for (int stage = CrystalGrowthRecipe.FLAWLESS; stage <= CrystalGrowthRecipe.DAMAGED; stage++) {
            holder.value().stage(stage).ifPresent(item -> stages.add(EntryIngredients.of(item)));
        }
        return stages;
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        var inputs = getStages();
        holder.value().base().ifPresent(item -> inputs.add(EntryIngredients.of(item)));
        holder.value().catalyst().ifPresent(item -> inputs.add(EntryIngredients.of(item)));
        return inputs;
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(EntryIngredients.of(holder.value().getResultItem()));
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return ID;
    }

    @Override
    public Optional<ResourceLocation> getDisplayLocation() {
        return Optional.of(holder.id());
    }
}
