package appeng.integration.modules.extendedcrafting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.blakebr0.extendedcrafting.api.TableCraftingInput;
import com.blakebr0.extendedcrafting.api.crafting.ICombinationRecipe;
import com.blakebr0.extendedcrafting.api.crafting.ICompressorRecipe;
import com.blakebr0.extendedcrafting.api.crafting.IEnderCrafterRecipe;
import com.blakebr0.extendedcrafting.api.crafting.IFluxCrafterRecipe;
import com.blakebr0.extendedcrafting.api.crafting.ITableRecipe;
import com.blakebr0.extendedcrafting.crafting.recipe.ShapedEnderCrafterRecipe;
import com.blakebr0.extendedcrafting.crafting.recipe.ShapedFluxCrafterRecipe;
import com.blakebr0.extendedcrafting.crafting.recipe.ShapedTableRecipe;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.helpers.crafting.CraftResult;
import appeng.helpers.crafting.IngredientMatcher;

/** Recipes of Extended Crafting. Only loaded when the mod is installed. */
public final class ExtendedRecipes {
    /** These recipes are powered in FE; 2 FE are 1 AE. */
    private static final double AE_PER_FE = 0.5;

    private ExtendedRecipes() {
    }

    /** How to lay out the ingredients of a recipe into the input it expects. */
    private interface InputFactory<I extends RecipeInput, R extends Recipe<I>> {
        @Nullable
        I create(R recipe);
    }

    private interface EnergyCost<R> {
        int fe(R recipe);
    }

    public static Optional<CraftResult> solve(Level level, CraftingAssemblerType machine, Map<AEItemKey, Long> inputs,
            ItemStack catalyst, AEItemKey output, long count) {
        return switch (machine) {
            case ENDER_CRAFTER -> find(level, type("ender_crafter"), output, count,
                    (IEnderCrafterRecipe recipe) -> threeByThree(recipe.getIngredients(),
                            recipe instanceof ShapedEnderCrafterRecipe shaped ? shaped.getWidth() : 3, inputs),
                    recipe -> 0);
            case FLUX_CRAFTER -> find(level, type("flux_crafter"), output, count,
                    (IFluxCrafterRecipe recipe) -> threeByThree(recipe.getIngredients(),
                            recipe instanceof ShapedFluxCrafterRecipe shaped ? shaped.getWidth() : 3, inputs),
                    IFluxCrafterRecipe::getPowerRequired);
            case COMPRESSOR -> find(level, type("compressor"), output, count,
                    (ICompressorRecipe recipe) -> compressorInput(recipe, inputs, catalyst),
                    ICompressorRecipe::getPowerCost);
            case COMBINATION -> find(level, type("combination"), output, count,
                    (ICombinationRecipe recipe) -> combinationInput(recipe, inputs),
                    ICombinationRecipe::getPowerCost);
            default -> find(level, type("table"), output, count,
                    (ITableRecipe recipe) -> tableInput(recipe, machine, inputs),
                    recipe -> 0);
        };
    }

    /** By name, as the class that has them differs between the loaders. */
    @SuppressWarnings("unchecked")
    private static <R extends Recipe<?>> RecipeType<R> type(String name) {
        return (RecipeType<R>) BuiltInRegistries.RECIPE_TYPE
                .get(ResourceLocation.fromNamespaceAndPath("extendedcrafting", name));
    }

    private static <I extends RecipeInput, R extends Recipe<I>> Optional<CraftResult> find(Level level,
            RecipeType<R> type, AEItemKey output, long count, InputFactory<I, R> factory, EnergyCost<R> energy) {
        for (RecipeHolder<R> holder : level.getRecipeManager().getAllRecipesFor(type)) {
            R recipe = holder.value();
            if (!recipe.getResultItem(level.registryAccess()).is(output.getItem())) {
                continue;
            }
            I input = factory.create(recipe);
            if (input == null || !recipe.matches(input, level)) {
                continue;
            }
            ItemStack result = recipe.assemble(input, level.registryAccess());
            if (result.getCount() != count || !output.matches(result)) {
                continue;
            }
            // The compressor consumes all of the material and keeps the catalyst in the machine.
            List<ItemStack> remainders = recipe instanceof ICompressorRecipe
                    ? List.of()
                    : recipe.getRemainingItems(input);
            return Optional.of(CraftResult.of(result, remainders, energy.fe(recipe) * AE_PER_FE, 100));
        }
        return Optional.empty();
    }

    @Nullable
    private static TableCraftingInput tableInput(ITableRecipe recipe, CraftingAssemblerType machine,
            Map<AEItemKey, Long> inputs) {
        int size = machine.gridSize();
        int width = size;
        if (recipe instanceof ShapedTableRecipe shaped) {
            width = shaped.getWidth();
            if (shaped.getHeight() > size) {
                return null;
            }
        }
        List<ItemStack> grid = grid(recipe.getIngredients(), width, size, inputs);
        return grid == null ? null : TableCraftingInput.of(size, size, grid, machine.tableTier());
    }

    @Nullable
    private static CraftingInput threeByThree(List<Ingredient> ingredients, int width, Map<AEItemKey, Long> inputs) {
        List<ItemStack> grid = grid(ingredients, width, 3, inputs);
        return grid == null ? null : CraftingInput.of(3, 3, grid);
    }

    /** Square grid with the recipe in the top left. */
    @Nullable
    private static List<ItemStack> grid(List<Ingredient> ingredients, int width, int size,
            Map<AEItemKey, Long> inputs) {
        if (width < 1 || width > size || ingredients.size() > width * size) {
            return null;
        }
        List<ItemStack> items = IngredientMatcher.assign(ingredients, inputs);
        if (items == null) {
            return null;
        }
        List<ItemStack> grid = new ArrayList<>(Collections.nCopies(size * size, ItemStack.EMPTY));
        for (int i = 0; i < items.size(); i++) {
            grid.set(i / width * size + i % width, items.get(i));
        }
        return grid;
    }

    @Nullable
    private static CraftingInput compressorInput(ICompressorRecipe recipe, Map<AEItemKey, Long> inputs,
            ItemStack catalyst) {
        if (inputs.size() != 1 || catalyst.isEmpty() || !recipe.getCatalyst().test(catalyst)) {
            return null;
        }
        Map.Entry<AEItemKey, Long> given = inputs.entrySet().iterator().next();
        // The ingredient also checks the amount
        ItemStack material = given.getKey().toStack(Math.clamp(given.getValue(), 1, Integer.MAX_VALUE));
        List<Ingredient> ingredients = recipe.getIngredients();
        if (ingredients.isEmpty() || given.getValue() != recipe.getCount(0) || !ingredients.get(0).test(material)) {
            return null;
        }
        return CraftingInput.of(2, 1, List.of(material, catalyst.copyWithCount(1)));
    }

    /** The core input comes first, followed by the pedestal ones. */
    @Nullable
    private static CraftingInput combinationInput(ICombinationRecipe recipe, Map<AEItemKey, Long> inputs) {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(recipe.getInput());
        recipe.getIngredients().stream().filter(ingredient -> !ingredient.isEmpty()).forEach(ingredients::add);
        List<ItemStack> items = IngredientMatcher.assign(ingredients, inputs);
        return items == null ? null : CraftingInput.of(items.size(), 1, items);
    }
}
