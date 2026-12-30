package appeng.integration.modules.avaritia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import committee.nova.mods.avaritia.api.common.crafting.ICompressorRecipe;
import committee.nova.mods.avaritia.api.common.crafting.ITierCraftingRecipe;
import committee.nova.mods.avaritia.api.common.crafting.TierInput;
import committee.nova.mods.avaritia.common.crafting.recipe.ShapedTableCraftingRecipe;
import committee.nova.mods.avaritia.init.registry.ModRecipeTypes;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.helpers.crafting.CraftResult;
import appeng.helpers.crafting.IngredientMatcher;

/** Recipes of Re:Avaritia. Only loaded when the mod is installed. */
public final class AvaritiaRecipes {
    private AvaritiaRecipes() {
    }

    public static Optional<CraftResult> solve(Level level, CraftingAssemblerType machine, Map<AEItemKey, Long> inputs,
            ItemStack catalyst, AEItemKey output, long count) {
        if (machine == CraftingAssemblerType.NEUTRON_COMPRESSOR) {
            return compressor(level, inputs, output, count);
        }
        for (RecipeHolder<ITierCraftingRecipe> holder : level.getRecipeManager()
                .getAllRecipesFor(ModRecipeTypes.CRAFTING_TABLE_RECIPE.get())) {
            ITierCraftingRecipe recipe = holder.value();
            if (!recipe.getResultItem(level.registryAccess()).is(output.getItem())) {
                continue;
            }
            TierInput input = tableInput(recipe, machine, inputs);
            if (input == null || !recipe.matches(input, level)) {
                continue;
            }
            ItemStack result = recipe.assemble(input, level.registryAccess());
            if (result.getCount() == count && output.matches(result)) {
                return Optional.of(CraftResult.of(result, recipe.getRemainingItems(input), 0, 100));
            }
        }
        return Optional.empty();
    }

    @Nullable
    private static TierInput tableInput(ITierCraftingRecipe recipe, CraftingAssemblerType machine,
            Map<AEItemKey, Long> inputs) {
        int size = machine.gridSize();
        List<Ingredient> ingredients = recipe.getIngredients();
        int width = size;
        if (recipe instanceof ShapedTableCraftingRecipe shaped) {
            width = shaped.getWidth();
            if (width > size || shaped.getHeight() > size) {
                return null;
            }
        } else if (ingredients.size() > size * size) {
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
        return TierInput.of(size, size, grid, machine.tableTier());
    }

    private static Optional<CraftResult> compressor(Level level, Map<AEItemKey, Long> inputs, AEItemKey output,
            long count) {
        if (inputs.size() != 1) {
            return Optional.empty();
        }
        Map.Entry<AEItemKey, Long> given = inputs.entrySet().iterator().next();
        ItemStack material = given.getKey().toStack();
        for (RecipeHolder<ICompressorRecipe> holder : level.getRecipeManager()
                .getAllRecipesFor(ModRecipeTypes.COMPRESSOR_RECIPE.get())) {
            ICompressorRecipe recipe = holder.value();
            if (recipe.getInputCount() != given.getValue() || !recipe.getInput().test(material)) {
                continue;
            }
            ItemStack result = recipe.assemble(CraftingInput.of(1, 1, List.of(material)), level.registryAccess());
            if (result.getCount() == count && output.matches(result)) {
                int duration = (int) Math.clamp(recipe.getTimeCost() * 10L, 100, 100_000);
                return Optional.of(CraftResult.of(result, List.of(), 0, duration));
            }
        }
        return Optional.empty();
    }
}
