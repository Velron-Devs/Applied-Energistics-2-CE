package appeng.resourcecells.compat.client;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.EmiStack;

import appeng.core.definitions.ResourceContent;
import appeng.resourcecells.ResourceType;

/**
 * Lists the Fluix Mana Pool as a place for mana infusion. EMI also loads this without Botania.
 */
@EmiEntrypoint
public class BotaniaEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (ResourceType.MANA.isModLoaded()) {
            registry.addWorkstation(velrondevs.botania.client.integration.emi.BotaniaEmiPlugin.MANA_INFUSION,
                    EmiStack.of(ResourceContent.FLUIX_MANA_POOL.stack()));
        }
    }
}
