package appeng.api.integrations.occultism.emi;

import appeng.core.definitions.occult.OccultModule;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;

/**
 * EMI finds its plugins by annotation, so this one only forwards to the real plugin when Occultism is installed.
 */
@EmiEntrypoint
public class OccultEmiEntry implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        if (OccultModule.isActive()) {
            new OccultaeEmiPlugin().register(registry);
        }
    }
}
