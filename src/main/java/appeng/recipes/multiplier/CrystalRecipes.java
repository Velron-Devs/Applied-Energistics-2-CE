/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.recipes.multiplier;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import appeng.core.definitions.multiplier.MultiplierModule;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.handlers.InscriberProcessType;
import appeng.recipes.handlers.InscriberRecipe;

/**
 * Recipe lookups, including the ones that are derived instead of written as data.
 */
public final class CrystalRecipes {
    private static final int INSCRIBER_ENERGY = 15;
    private static final int INSCRIBER_TICKS = 100;

    /** Crystals of addons, used when the item exists and no data recipe covers it. */
    private record AddonCrystal(ResourceLocation id, int energy, int ticks) {
    }

    private static final List<AddonCrystal> ADDON_CRYSTALS = List.of(
            new AddonCrystal(ResourceLocation.fromNamespaceAndPath("appflux", "redstone_crystal"), 320, 280),
            new AddonCrystal(ResourceLocation.fromNamespaceAndPath("extendedae_plus", "lattra_crystal"), 340, 300));

    private CrystalRecipes() {
    }

    @Nullable
    public static MultiplicationRecipe multiplication(Level level, ItemStack seed) {
        if (seed.isEmpty()) {
            return null;
        }
        for (var holder : level.getRecipeManager().getAllRecipesFor(MultiplierModule.multiplicationType())) {
            if (holder.value().seed().test(seed)) {
                return holder.value();
            }
        }
        var id = BuiltInRegistries.ITEM.getKey(seed.getItem());
        for (var crystal : ADDON_CRYSTALS) {
            if (crystal.id().equals(id)) {
                return addonRecipe(seed, crystal);
            }
        }
        return null;
    }

    public static List<MultiplicationRecipe> allMultiplications(Level level) {
        var result = new ArrayList<>(level.getRecipeManager()
                .getAllRecipesFor(MultiplierModule.multiplicationType()).stream().map(RecipeHolder::value).toList());
        for (var crystal : ADDON_CRYSTALS) {
            BuiltInRegistries.ITEM.getOptional(crystal.id())
                    .ifPresent(item -> result.add(addonRecipe(new ItemStack(item), crystal)));
        }
        return result;
    }

    private static MultiplicationRecipe addonRecipe(ItemStack seed, AddonCrystal crystal) {
        return new MultiplicationRecipe(Ingredient.of(seed.getItem()), new ItemStack(seed.getItem(), 2),
                crystal.energy(), crystal.ticks(), MultiplicationRecipe.DEFAULT_CRYSTALS_PER_LANE);
    }

    /** Data recipes first, then inscriber recipes that only spend their middle input. */
    @Nullable
    public static ProcessingRecipe processing(Level level, ItemStack input) {
        if (input.isEmpty()) {
            return null;
        }
        for (var holder : level.getRecipeManager().getAllRecipesFor(MultiplierModule.processingType())) {
            if (holder.value().input().test(input)) {
                return holder.value();
            }
        }
        for (var holder : level.getRecipeManager().getAllRecipesFor(AERecipeTypes.INSCRIBER)) {
            var recipe = holder.value();
            if (isMirrored(recipe) && recipe.getMiddleInput().test(input)) {
                return mirror(recipe);
            }
        }
        return null;
    }

    public static List<ProcessingRecipe> allProcessing(Level level) {
        var result = new ArrayList<>(level.getRecipeManager()
                .getAllRecipesFor(MultiplierModule.processingType()).stream().map(RecipeHolder::value).toList());
        for (var holder : level.getRecipeManager().getAllRecipesFor(AERecipeTypes.INSCRIBER)) {
            if (isMirrored(holder.value())) {
                result.add(mirror(holder.value()));
            }
        }
        return result;
    }

    /** Press copies are excluded. */
    private static boolean isMirrored(InscriberRecipe recipe) {
        var result = recipe.getResultItem();
        return recipe.getProcessType() == InscriberProcessType.INSCRIBE
                && !recipe.getTopOptional().isEmpty()
                && recipe.getBottomOptional().isEmpty()
                && !result.is(ConventionTags.INSCRIBER_PRESSES)
                && !recipe.getTopOptional().test(result);
    }

    private static ProcessingRecipe mirror(InscriberRecipe recipe) {
        return new ProcessingRecipe(recipe.getMiddleInput(), recipe.getResultItem(), INSCRIBER_ENERGY,
                INSCRIBER_TICKS);
    }
}
