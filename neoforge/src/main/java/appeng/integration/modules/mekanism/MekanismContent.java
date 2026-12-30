package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.parts.PartModels;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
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

    public static void init(IEventBus modEventBus) {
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

        modEventBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                AECapabilities.GENERIC_INTERNAL_INV, providerBlockEntity.get(),
                (be, context) -> be.getLogic().getReturnInv()));
        if (FMLEnvironment.dist.isClient()) {
            MekanismClient.register(modEventBus);
        }
        modEventBus.addListener((RegisterPartCapabilitiesEvent event) -> {
            event.register(AECapabilities.GENERIC_INTERNAL_INV, (part, context) -> part.getLogic().getReturnInv(),
                    MekanisticPatternProviderPart.class);
            if (MekanismSupport.isModLoaded()) {
                registerChemicalTunnel(event);
            }
        });
    }

    public static void registerHotkeys() {
        ChemicalCells.registerHotkeys();
    }

    // Separate method, so that the capability is only looked up with Mekanism present
    private static void registerChemicalTunnel(RegisterPartCapabilitiesEvent event) {
        event.register(MekanismCapabilities.CHEMICAL_BLOCK, (part, context) -> part.getExposedApi(),
                ChemicalP2PTunnelPart.class);
    }
}
