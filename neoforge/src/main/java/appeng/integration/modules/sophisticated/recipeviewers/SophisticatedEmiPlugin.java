package appeng.integration.modules.sophisticated.recipeviewers;

import net.neoforged.fml.ModList;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;

/**
 * EMI also loads this without Sophisticated Core, so it must not name any of its classes.
 */
@EmiEntrypoint
public class SophisticatedEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (ModList.get().isLoaded("sophisticatedcore")) {
            SophisticatedEmi.registerTransfer(registry);
        }
    }
}
