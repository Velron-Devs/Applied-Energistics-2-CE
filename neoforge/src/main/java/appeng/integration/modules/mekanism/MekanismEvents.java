package appeng.integration.modules.mekanism;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.parts.RegisterPartCapabilitiesEvent;

/**
 * The capabilities of the ME blocks for Mekanism. Data generation loads this class without Mekanism, so it must not
 * mention its types: what does is in {@link MekanismLookups}.
 */
public final class MekanismEvents {
    private MekanismEvents() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV, MekanismContent.providerBlockEntity().get(),
                (be, context) -> be.getLogic().getReturnInv()));
        modEventBus.addListener((RegisterPartCapabilitiesEvent event) -> event.register(
                AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.getLogic().getReturnInv(),
                MekanisticPatternProviderPart.class));
        if (MekanismSupport.isModLoaded()) {
            MekanismLookups.init(modEventBus);
        }
    }
}
