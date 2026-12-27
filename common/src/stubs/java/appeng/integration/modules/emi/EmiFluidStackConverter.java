package appeng.integration.modules.emi;

import org.jetbrains.annotations.Nullable;

import dev.emi.emi.api.stack.EmiStack;

import appeng.api.integrations.emi.EmiStackConverter;
import appeng.api.stacks.GenericStack;

class EmiFluidStackConverter implements EmiStackConverter {
    public Class<?> getKeyType() {
        throw new AssertionError();
    }

    @Nullable
    public EmiStack toEmiStack(GenericStack stack) {
        throw new AssertionError();
    }

    @Nullable
    public GenericStack toGenericStack(EmiStack stack) {
        throw new AssertionError();
    }
}
