package appeng.integration.modules.mekanism;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;

/**
 * EMI also loads this without Mekanism, so it must not name any of its classes.
 */
@EmiEntrypoint
public class ChemicalEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (MekanismSupport.isModLoaded()) {
            ChemicalEmiConverter.register();
        }
    }
}
