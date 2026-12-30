package appeng.integration.modules.astralsorcery.tooltip;

import net.minecraft.resources.ResourceLocation;

import appeng.api.integrations.igtooltip.ClientRegistration;
import appeng.api.integrations.igtooltip.CommonRegistration;
import appeng.api.integrations.igtooltip.TooltipProvider;
import appeng.block.astral.MEChaliceBlock;
import appeng.block.astral.MELumenArrayBlock;
import appeng.block.astral.MEStarlightInfuserBlock;
import appeng.block.astral.METreeBeaconBlock;
import appeng.block.astral.StarlightTransmutationBlock;
import appeng.blockentity.astral.MEChaliceBlockEntity;
import appeng.blockentity.astral.MELumenArrayBlockEntity;
import appeng.blockentity.astral.MEStarlightInfuserBlockEntity;
import appeng.blockentity.astral.METreeBeaconBlockEntity;
import appeng.blockentity.astral.StarlightTransmutationBlockEntity;
import appeng.core.definitions.astral.AstralModule;
import appeng.integration.modules.igtooltip.TooltipIds;
import appeng.integration.modules.igtooltip.blocks.GridNodeStateDataProvider;

@SuppressWarnings("UnstableApiUsage")
public final class AstralMachineTooltips implements TooltipProvider {
    private static final GridNodeStateDataProvider GRID_STATE = new GridNodeStateDataProvider();

    @Override
    public void registerCommon(CommonRegistration registration) {
        if (!AstralModule.isActive()) {
            return;
        }
        // Jade indexes server providers by UID. AE2's base-class shortcut reuses ae2:grid_node
        // for every class, so its class-specific adapters overwrite each other during sync.
        registration.addBlockEntityData(dataId("transmutation"), StarlightTransmutationBlockEntity.class, GRID_STATE);
        registration.addBlockEntityData(dataId("lumen_array"), MELumenArrayBlockEntity.class, GRID_STATE);
        registration.addBlockEntityData(dataId("chalice"), MEChaliceBlockEntity.class, GRID_STATE);
        registration.addBlockEntityData(dataId("tree_beacon"), METreeBeaconBlockEntity.class, GRID_STATE);
        registration.addBlockEntityData(dataId("starlight_infuser"), MEStarlightInfuserBlockEntity.class, GRID_STATE);
    }

    @Override
    public void registerClient(ClientRegistration registration) {
        if (!AstralModule.isActive()) {
            return;
        }
        // The client ID is a shared display setting, not a server-data identity.
        registration.addBlockEntityBody(StarlightTransmutationBlockEntity.class, StarlightTransmutationBlock.class,
                TooltipIds.GRID_NODE_STATE, GRID_STATE);
        registration.addBlockEntityBody(MELumenArrayBlockEntity.class, MELumenArrayBlock.class,
                TooltipIds.GRID_NODE_STATE, GRID_STATE);
        registration.addBlockEntityBody(MEChaliceBlockEntity.class, MEChaliceBlock.class,
                TooltipIds.GRID_NODE_STATE, GRID_STATE);
        registration.addBlockEntityBody(METreeBeaconBlockEntity.class, METreeBeaconBlock.class,
                TooltipIds.GRID_NODE_STATE, GRID_STATE);
        registration.addBlockEntityBody(MEStarlightInfuserBlockEntity.class, MEStarlightInfuserBlock.class,
                TooltipIds.GRID_NODE_STATE, GRID_STATE);
    }

    private static ResourceLocation dataId(String machine) {
        return ResourceLocation.fromNamespaceAndPath("ae2", machine + "_grid_node");
    }
}
