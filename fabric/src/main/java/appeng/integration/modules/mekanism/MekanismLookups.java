package appeng.integration.modules.mekanism;

import team.reborn.energy.api.EnergyStorage;

import appeng.api.AECapabilities;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.items.tools.powered.powersink.PoweredItemCapabilities;

/**
 * How other blocks see the ME blocks for Mekanism, and storage buses its QIO dashboard. Only load this class if
 * {@link MekanismSupport#isModLoaded()}.
 */
public final class MekanismLookups {
    private MekanismLookups() {
    }

    /**
     * Before the lookups of the parts are registered, and once the content is.
     */
    public static void init() {
        AECapabilities.GENERIC_INTERNAL_INV.registerForBlockEntity((be, context) -> be.getLogic().getReturnInv(),
                MekanismContent.providerBlockEntity().get());
        RegisterPartCapabilitiesEvent.EVENT.register(event -> {
            event.register(AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.getLogic().getReturnInv(),
                    MekanisticPatternProviderPart.class);
            event.register(MekanismCapabilities.CHEMICAL_BLOCK, (part, context) -> part.getExposedApi(),
                    ChemicalP2PTunnelPart.class);
        });
        for (var cell : ChemicalCells.cells()) {
            EnergyStorage.ITEM.registerForItems((stack, context) -> new PoweredItemCapabilities(context),
                    cell.portableCell());
        }

        MekanismCapabilities.CHEMICAL_BLOCK.registerFallback((level, pos, state, blockEntity, side) -> {
            var inv = AECapabilities.GENERIC_INTERNAL_INV.find(level, pos, state, blockEntity, side);
            return inv != null ? new GenericStackChemicalStorage(inv) : null;
        });
        // A fallback, as Mekanism may register its blocks later than this
        AECapabilities.ME_STORAGE.registerFallback(
                (level, pos, state, blockEntity, side) -> QioStorageAdapter.find(level, pos, blockEntity, side));
    }
}
