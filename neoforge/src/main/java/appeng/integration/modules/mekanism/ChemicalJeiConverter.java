package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import mekanism.api.IMekanismAccess;
import mekanism.api.chemical.ChemicalStack;
import mezz.jei.api.ingredients.IIngredientType;

import appeng.api.integrations.jei.IngredientConverter;
import appeng.api.integrations.jei.IngredientConverters;
import appeng.api.stacks.GenericStack;

public final class ChemicalJeiConverter implements IngredientConverter<ChemicalStack> {
    private final IIngredientType<ChemicalStack> ingredientType = IMekanismAccess.INSTANCE.jeiHelper()
            .getChemicalStackHelper().getIngredientType();

    public static void register() {
        IngredientConverters.register(new ChemicalJeiConverter());
    }

    @Override
    public IIngredientType<ChemicalStack> getIngredientType() {
        return ingredientType;
    }

    @Override
    public @Nullable ChemicalStack getIngredientFromStack(GenericStack genericStack) {
        if (genericStack.what() instanceof ChemicalKey key) {
            return key.withAmount(Math.max(1, genericStack.amount()));
        }
        return null;
    }

    @Override
    public @Nullable GenericStack getStackFromIngredient(ChemicalStack chemicalStack) {
        var what = ChemicalKey.of(chemicalStack);
        return what == null ? null : new GenericStack(what, chemicalStack.getAmount());
    }
}
