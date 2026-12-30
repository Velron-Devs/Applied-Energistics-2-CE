package appeng.integration.modules.sophisticated.recipeviewers;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;

import appeng.platform.LoaderInfo;

/**
 * EMI also loads this without Sophisticated Core, so it must not name any of its classes.
 */
@EmiEntrypoint
public class SophisticatedEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (LoaderInfo.isModLoaded("sophisticatedcore")) {
            SophisticatedEmi.registerTransfer(registry);
        }
    }
}
