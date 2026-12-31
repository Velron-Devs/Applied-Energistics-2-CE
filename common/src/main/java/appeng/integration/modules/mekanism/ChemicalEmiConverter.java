package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import dev.emi.emi.api.stack.EmiStack;
import mekanism.api.chemical.Chemical;
import mekanism.client.recipe_viewer.emi.ChemicalEmiStack;

import appeng.api.integrations.emi.EmiStackConverter;
import appeng.api.integrations.emi.EmiStackConverters;
import appeng.api.stacks.GenericStack;

public final class ChemicalEmiConverter implements EmiStackConverter {

    public static void register() {
        EmiStackConverters.register(new ChemicalEmiConverter());
    }

    @Override
    public Class<?> getKeyType() {
        return Chemical.class;
    }

    @Override
    public @Nullable EmiStack toEmiStack(GenericStack stack) {
        if (stack.what() instanceof ChemicalKey key) {
            // Not through IMekanismAccess: the one of Mekanism Fabricated has no EMI helper
            return new ChemicalEmiStack(key.withAmount(Math.max(1, stack.amount())));
        }

        return null;
    }

    @Override
    public @Nullable GenericStack toGenericStack(EmiStack stack) {
        if (stack.getKey() instanceof Chemical chemical) {
            var what = ChemicalKey.of(chemical);
            if (what != null) {
                return new GenericStack(what, stack.getAmount());
            }
        }

        return null;
    }
}
