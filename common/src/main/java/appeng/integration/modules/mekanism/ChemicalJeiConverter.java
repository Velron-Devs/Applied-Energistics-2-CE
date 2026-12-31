package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.client.recipe_viewer.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredientType;

import appeng.api.integrations.jei.IngredientConverter;
import appeng.api.integrations.jei.IngredientConverters;
import appeng.api.stacks.GenericStack;

public final class ChemicalJeiConverter implements IngredientConverter<ChemicalStack> {
    public static void register() {
        IngredientConverters.register(new ChemicalJeiConverter());
    }

    @Override
    public IIngredientType<ChemicalStack> getIngredientType() {
        // Not through IMekanismAccess: the one of Mekanism Fabricated has no JEI helper
        return MekanismJEI.TYPE_CHEMICAL;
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
