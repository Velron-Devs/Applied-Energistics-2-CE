/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.blockentity.misc;

import java.util.Arrays;
import java.util.stream.Stream;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import appeng.api.ids.AEComponents;
import appeng.core.definitions.AEItems;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.handlers.InscriberProcessType;
import appeng.recipes.handlers.InscriberRecipe;

/**
 * This class indexes all inscriber recipes to find valid inputs for the top and bottom optional slots. This speeds up
 * checks whether inputs for those two slots are valid.
 */
public final class InscriberRecipes {

    private InscriberRecipes() {
    }

    /**
     * Returns an unmodifiable view of all registered inscriber recipes.
     */
    public static Iterable<RecipeHolder<InscriberRecipe>> getRecipes(Level level) {
        return level.getRecipeManager().byType(AERecipeTypes.INSCRIBER);
    }

    @Nullable
    public static InscriberRecipe findRecipe(Level level, ItemStack input, ItemStack plateA, ItemStack plateB,
            boolean supportNamePress) {
        if (supportNamePress) {
            boolean isNameA = AEItems.NAME_PRESS.is(plateA);
            boolean isNameB = AEItems.NAME_PRESS.is(plateB);

            if (isNameA && isNameB || isNameA && plateB.isEmpty()) {
                return makeNamePressRecipe(input, plateA, plateB);
            } else if (plateA.isEmpty() && isNameB) {
                return makeNamePressRecipe(input, plateB, plateA);
            }
        }

        for (var holder : getRecipes(level)) {
            var recipe = holder.value();
            // The recipe can be flipped at will
            final boolean matchA = testPress(recipe, recipe.getTopOptional(), plateA)
                    && testPress(recipe, recipe.getBottomOptional(), plateB);
            final boolean matchB = testPress(recipe, recipe.getTopOptional(), plateB)
                    && testPress(recipe, recipe.getBottomOptional(), plateA);

            if ((matchA || matchB) && recipe.getMiddleInput().test(input)) {
                return recipe;
            }
        }

        return null;
    }

    private static InscriberRecipe makeNamePressRecipe(ItemStack input, ItemStack plateA, ItemStack plateB) {
        Component name = null;

        if (!plateA.isEmpty()) {
            var plateAName = plateA.get(AEComponents.NAME_PRESS_NAME);
            if (plateAName != null) {
                name = plateAName;
            }
        }

        if (!plateB.isEmpty()) {
            var plateBName = plateB.get(AEComponents.NAME_PRESS_NAME);
            if (plateBName != null) {
                if (name == null) {
                    name = plateBName;
                } else {
                    name = name.copy().append(" ").append(plateBName);
                }
            }
        }

        var startingItem = Ingredient.of(input.copy());
        var renamedItem = input.copyWithCount(1);

        if (name != null) {
            renamedItem.set(DataComponents.CUSTOM_NAME, name);
        } else {
            renamedItem.remove(DataComponents.CUSTOM_NAME);
        }

        final InscriberProcessType type = InscriberProcessType.INSCRIBE;

        return new InscriberRecipe(startingItem, renamedItem,
                plateA.isEmpty() ? Ingredient.EMPTY : Ingredient.of(plateA),
                plateB.isEmpty() ? Ingredient.EMPTY : Ingredient.of(plateB), type);
    }

    /**
     * Checks if there is an inscriber recipe that supports the given combination of top/bottom presses. Both the given
     * combination and the reverse will be searched.
     */
    public static boolean isValidOptionalIngredientCombination(Level level, ItemStack pressA, ItemStack pressB) {
        for (var holder : getRecipes(level)) {
            var recipe = holder.value();
            if (testPress(recipe, recipe.getTopOptional(), pressA)
                    && testPress(recipe, recipe.getBottomOptional(), pressB)
                    || testPress(recipe, recipe.getTopOptional(), pressB)
                            && testPress(recipe, recipe.getBottomOptional(), pressA)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks if there is an inscriber recipe that would use the given item stack as an optional ingredient. Bottom and
     * top can be used interchangeably here, because the inscriber will flip the recipe if needed.
     */
    public static boolean isValidOptionalIngredient(Level level, ItemStack is) {
        for (var holder : getRecipes(level)) {
            var recipe = holder.value();
            if (testPress(recipe, recipe.getTopOptional(), is) || testPress(recipe, recipe.getBottomOptional(), is)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks whether a stack may go into a slot of an inscriber, which is if there is a recipe that has it there
     * together with what the other slots already hold.
     *
     * @param slot 0 for the top press, 1 for the bottom press, 2 for the input.
     */
    public static boolean acceptsPart(Level level, ItemStack top, ItemStack middle, ItemStack bottom, ItemStack stack,
            int slot) {
        if (slot == 2) {
            if (AEItems.NAME_PRESS.is(top) || AEItems.NAME_PRESS.is(bottom)) {
                // can always rename anything
                return true;
            }
            middle = stack;
        } else {
            if (AEItems.NAME_PRESS.is(stack)) {
                return true;
            }
            if (slot == 0) {
                top = stack;
            } else {
                bottom = stack;
            }
        }

        for (var holder : getRecipes(level)) {
            var recipe = holder.value();
            if (!middle.isEmpty() && !recipe.getMiddleInput().test(middle)) {
                continue;
            }

            var topPress = recipe.getTopOptional();
            var bottomPress = recipe.getBottomOptional();
            if (bottom.isEmpty() || top.isEmpty()) {
                var press = bottom.isEmpty() ? top : bottom;
                if (press.isEmpty() || testPress(recipe, topPress, press) || testPress(recipe, bottomPress, press)) {
                    return true;
                }
            } else if (testPress(recipe, topPress, top) && testPress(recipe, bottomPress, bottom)
                    || testPress(recipe, bottomPress, top) && testPress(recipe, topPress, bottom)) {
                return true;
            }
        }
        return false;
    }

    /**
     * The universal press takes the place of any press, whichever mod it is from. Inscribing never uses up its presses,
     * so everything that goes into their slots is one. It doesn't work in pressing recipes, as a name press, or to copy
     * another press, since it wouldn't be clear which.
     */
    private static boolean testPress(InscriberRecipe recipe, Ingredient press, ItemStack stack) {
        return press.test(stack) || AEItems.UNIVERSAL_PRESS.is(stack) && isUniversalPressAllowed(recipe, press);
    }

    /**
     * The items to show for a press in a recipe viewer.
     */
    public static Ingredient getDisplayedPress(InscriberRecipe recipe, Ingredient press) {
        if (!isUniversalPressAllowed(recipe, press)) {
            return press;
        }
        return Ingredient
                .of(Stream.concat(Arrays.stream(press.getItems()), Stream.of(AEItems.UNIVERSAL_PRESS.stack())));
    }

    private static boolean isUniversalPressAllowed(InscriberRecipe recipe, Ingredient press) {
        return recipe.getProcessType() == InscriberProcessType.INSCRIBE && !press.isEmpty()
                && !press.test(recipe.getResultItem()) && !press.test(AEItems.NAME_PRESS.stack());
    }
}
