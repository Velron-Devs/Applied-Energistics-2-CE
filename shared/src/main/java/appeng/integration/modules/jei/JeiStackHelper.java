package appeng.integration.modules.jei;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.Rect2i;

import mezz.jei.api.gui.builder.IClickableIngredientFactory;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.runtime.IClickableIngredient;

import appeng.api.integrations.jei.IngredientConverter;
import appeng.api.integrations.jei.IngredientConverters;
import appeng.api.stacks.GenericStack;

public final class JeiStackHelper {
    private JeiStackHelper() {
    }

    @Nullable
    public static GenericStack toGenericStack(ITypedIngredient<?> ingredient) {
        for (var converter : IngredientConverters.getConverters()) {
            var stack = convert(converter, ingredient);
            if (stack != null) {
                return stack;
            }
        }
        return null;
    }

    @Nullable
    private static <T> GenericStack convert(IngredientConverter<T> converter, ITypedIngredient<?> ingredient) {
        return ingredient.getIngredient(converter.getIngredientType())
                .map(converter::getStackFromIngredient)
                .orElse(null);
    }

    public static List<GenericStack> toGenericStacks(IRecipeSlotView slot) {
        return slot.getAllIngredients()
                .map(JeiStackHelper::toGenericStack)
                .filter(Objects::nonNull)
                .toList();
    }

    static Optional<? extends IClickableIngredient<?>> toClickableIngredient(IClickableIngredientFactory factory,
            GenericStack stack, Rect2i area) {
        for (var converter : IngredientConverters.getConverters()) {
            var result = toClickable(converter, factory, stack, area);
            if (result.isPresent()) {
                return result;
            }
        }
        return Optional.empty();
    }

    private static <T> Optional<IClickableIngredient<T>> toClickable(IngredientConverter<T> converter,
            IClickableIngredientFactory factory, GenericStack stack, Rect2i area) {
        var ingredient = converter.getIngredientFromStack(stack);
        if (ingredient == null) {
            return Optional.empty();
        }
        return factory.createBuilder(converter.getIngredientType(), ingredient).buildWithArea(area);
    }
}
