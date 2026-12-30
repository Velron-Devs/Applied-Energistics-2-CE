package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import dev.emi.emi.api.stack.EmiStack;
import mekanism.api.IMekanismAccess;
import mekanism.api.chemical.Chemical;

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
            return IMekanismAccess.INSTANCE.emiHelper().createEmiStack(key.withAmount(Math.max(1, stack.amount())));
        }

        return null;
    }

    @Override
    public @Nullable GenericStack toGenericStack(EmiStack stack) {
        var chemical = IMekanismAccess.INSTANCE.emiHelper().asChemicalStack(stack).orElse(null);
        if (chemical != null) {
            var what = ChemicalKey.of(chemical);
            if (what != null) {
                return new GenericStack(what, stack.getAmount());
            }
        }

        return null;
    }
}
