package appeng.integration.modules.jei;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;

import mezz.jei.api.fabric.constants.FabricTypes;
import mezz.jei.api.fabric.ingredients.fluids.IJeiFluidIngredient;
import mezz.jei.api.ingredients.IIngredientType;

import appeng.api.integrations.jei.IngredientConverter;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;

class FluidIngredientConverter implements IngredientConverter<IJeiFluidIngredient> {
    private record Ingredient(FluidVariant getFluidVariant, long getAmount) implements IJeiFluidIngredient {
    }

    @Override
    public IIngredientType<IJeiFluidIngredient> getIngredientType() {
        return FabricTypes.FLUID_STACK;
    }

    @Nullable
    @Override
    public IJeiFluidIngredient getIngredientFromStack(GenericStack stack) {
        if (stack.what() instanceof AEFluidKey fluidKey) {
            return new Ingredient(fluidKey.toVariant(), Math.max(1, stack.amount()));
        }
        return null;
    }

    @Nullable
    @Override
    public GenericStack getStackFromIngredient(IJeiFluidIngredient ingredient) {
        var key = AEFluidKey.of(ingredient.getFluidVariant());
        return key != null ? new GenericStack(key, ingredient.getAmount()) : null;
    }
}
