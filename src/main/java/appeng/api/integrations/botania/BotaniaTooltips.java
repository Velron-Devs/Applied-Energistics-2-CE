package appeng.api.integrations.botania;

import appeng.api.integrations.igtooltip.BaseClassRegistration;
import appeng.api.integrations.igtooltip.TooltipProvider;

/**
 * Shows the network status of the Fluix Mana Pool.
 */
@SuppressWarnings("UnstableApiUsage")
public class BotaniaTooltips implements TooltipProvider {
    @Override
    public void registerBlockEntityBaseClasses(BaseClassRegistration registration) {
        if (BotaniaMod.isActive()) {
            registration.addBaseBlockEntity(FluixPoolBlockEntity.class, FluixPoolBlock.class);
        }
    }
}
