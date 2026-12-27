package appeng.api.integrations.jei;

import org.jetbrains.annotations.Nullable;

import mezz.jei.api.ingredients.IIngredientType;

import appeng.api.stacks.GenericStack;

/**
 * Converts between JEI ingredients and AE2 {@link GenericStack stacks}. Register instances using
 * {@link IngredientConverters}.
 */
public interface IngredientConverter<T> {
    /**
     * @return The JEI ingredient type handled by this converter.
     */
    IIngredientType<T> getIngredientType();

    /**
     * @return Null if this converter cannot handle the stack.
     */
    @Nullable
    T getIngredientFromStack(GenericStack stack);

    /**
     * @return Null if the ingredient cannot be represented as a stack.
     */
    @Nullable
    GenericStack getStackFromIngredient(T ingredient);
}
