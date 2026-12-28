package appeng.api.integrations.botania;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.EmiStack;

/**
 * Lists the Fluix Mana Pool as a place for mana infusion.
 */
@EmiEntrypoint
public class BotaniaEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (BotaniaMod.isActive()) {
            registry.addWorkstation(velrondevs.botania.client.integration.emi.BotaniaEmiPlugin.MANA_INFUSION,
                    EmiStack.of(BotaniaIntegration.fluixPool().stack()));
        }
    }
}
