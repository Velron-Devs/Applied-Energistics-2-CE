package appeng.api.integrations.occultism.jade;

import appeng.core.definitions.occult.OccultModule;

import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * Jade finds its plugins by annotation, so this one only forwards to the real plugin when Occultism is installed.
 */
@WailaPlugin("occultism")
public class OccultJadeEntry implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        if (OccultModule.isActive()) {
            new OccultaeJadePlugin().register(registration);
        }
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        if (OccultModule.isActive()) {
            new OccultaeJadePlugin().registerClient(registration);
        }
    }
}
