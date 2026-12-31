package appeng.integration.modules.mekanism;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.parts.RegisterPartCapabilitiesEvent;

/**
 * How other blocks see the chemicals of ME blocks, and storage buses the QIO dashboard. Only load this class if
 * {@link MekanismSupport#isModLoaded()}.
 */
final class MekanismLookups {
    private MekanismLookups() {
    }

    static void init(IEventBus modEventBus) {
        modEventBus.addListener((RegisterPartCapabilitiesEvent event) -> event.register(
                MekanismCapabilities.CHEMICAL_BLOCK, (part, context) -> part.getExposedApi(),
                ChemicalP2PTunnelPart.class));
        modEventBus.addListener(EventPriority.LOWEST, MekanismLookups::registerGenericAdapters);
        modEventBus.addListener(MekanismLookups::registerDashboard);
    }

    private static void registerGenericAdapters(RegisterCapabilitiesEvent event) {
        for (var block : BuiltInRegistries.BLOCK) {
            if (event.isBlockRegistered(AECapabilities.GENERIC_INTERNAL_INV, block)) {
                event.registerBlock(MekanismCapabilities.CHEMICAL_BLOCK, (level, pos, state, blockEntity, context) -> {
                    var inv = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity,
                            context);
                    return inv != null ? new GenericStackChemicalStorage(inv) : null;
                }, block);
            }
        }
    }

    private static void registerDashboard(RegisterCapabilitiesEvent event) {
        event.registerBlock(AECapabilities.ME_STORAGE,
                (level, pos, state, be, side) -> QioStorageAdapter.find(level, pos, be, side),
                BuiltInRegistries.BLOCK
                        .get(ResourceLocation.fromNamespaceAndPath(MekanismSupport.MOD_ID, "qio_dashboard")));
    }
}
