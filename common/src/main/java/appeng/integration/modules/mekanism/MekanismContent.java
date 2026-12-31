package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import appeng.api.parts.PartModels;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.items.parts.PartItem;
import appeng.items.parts.PartModelsHelper;

/**
 * The chemical P2P tunnel and the Mekanistic Pattern Provider. They only exist while Mekanism is installed, except
 * during data generation.
 */
public final class MekanismContent {
    private static final String PROVIDER_NAME = "ME Mekanistic Pattern Provider";

    @Nullable
    private static ItemDefinition<PartItem<ChemicalP2PTunnelPart>> p2pTunnel;
    @Nullable
    private static BlockDefinition<MekanisticPatternProviderBlock> providerBlock;
    @Nullable
    private static ItemDefinition<PartItem<MekanisticPatternProviderPart>> providerPart;
    @Nullable
    private static DeferredBlockEntityType<MekanisticPatternProviderBlockEntity> providerBlockEntity;

    private MekanismContent() {
    }

    /** Null without Mekanism. */
    @Nullable
    public static ItemDefinition<PartItem<ChemicalP2PTunnelPart>> p2pTunnel() {
        return p2pTunnel;
    }

    /** Null without Mekanism. */
    @Nullable
    public static BlockDefinition<MekanisticPatternProviderBlock> providerBlock() {
        return providerBlock;
    }

    /** Null without Mekanism. */
    @Nullable
    public static ItemDefinition<PartItem<MekanisticPatternProviderPart>> providerPart() {
        return providerPart;
    }

    /** Null without Mekanism. */
    @Nullable
    public static DeferredBlockEntityType<MekanisticPatternProviderBlockEntity> providerBlockEntity() {
        return providerBlockEntity;
    }

    public static void init() {
        ChemicalCells.init();

        PartModels.registerModels(PartModelsHelper.createModels(ChemicalP2PTunnelPart.class));
        p2pTunnel = AEItems.item("Chemical P2P Tunnel", AppEng.makeId("chemical_p2p_tunnel"),
                properties -> new PartItem<>(properties, ChemicalP2PTunnelPart.class, ChemicalP2PTunnelPart::new));

        providerBlock = AEBlocks.block(PROVIDER_NAME, AppEng.makeId("mekanistic_pattern_provider"),
                MekanisticPatternProviderBlock::new);
        PartModels.registerModels(PartModelsHelper.createModels(MekanisticPatternProviderPart.class));
        providerPart = AEItems.item(PROVIDER_NAME + " Panel", AppEng.makeId("cable_mekanistic_pattern_provider"),
                properties -> new PartItem<>(properties, MekanisticPatternProviderPart.class,
                        MekanisticPatternProviderPart::new));
        providerBlockEntity = AEBlockEntities.create("mekanistic_pattern_provider",
                MekanisticPatternProviderBlockEntity.class, MekanisticPatternProviderBlockEntity::new, providerBlock);
    }

    public static void registerHotkeys() {
        ChemicalCells.registerHotkeys();
    }
}
