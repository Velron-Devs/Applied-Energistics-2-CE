package appeng.api.integrations.botania;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.block.Wandable;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.SparkAttachable;
import velrondevs.botania.common.integration.corporea.CorporeaNodeDetectors;

import appeng.api.AECapabilities;
import appeng.api.client.StorageCellModels;
import appeng.api.features.P2PTunnelAttunement;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.ItemDefinition;
import appeng.core.localization.GuiText;
import appeng.items.parts.PartItem;
import appeng.api.parts.PartModels;
import appeng.items.parts.PartModelsHelper;
import appeng.items.storage.StorageTier;
import appeng.items.tools.powered.PortableCellItem;
import appeng.items.tools.powered.powersink.PoweredItemCapabilities;
import appeng.menu.me.common.MEStorageMenu;
import appeng.resourcecells.ResourceType;

/**
 * The Botania blocks and items: the Fluix Mana Pool, the mana P2P tunnel, portable mana cells, and Botania devices
 * working with ME Interfaces and Corporea. Ported from Applied Botanics by ramidzkh. Only load this class if
 * {@link BotaniaMod#isActive()}.
 */
public final class BotaniaIntegration {
    private static BlockDefinition<FluixPoolBlock> fluixPool;
    private static DeferredHolder<BlockEntityType<?>, BlockEntityType<FluixPoolBlockEntity>> fluixPoolBlockEntity;
    private static ItemDefinition<PartItem<ManaP2PTunnelPart>> manaP2PTunnel;
    private static final List<ItemDefinition<PortableCellItem>> PORTABLE_CELLS = new ArrayList<>();

    private BotaniaIntegration() {
    }

    public static BlockDefinition<FluixPoolBlock> fluixPool() {
        return fluixPool;
    }

    static BlockEntityType<FluixPoolBlockEntity> fluixPoolBlockEntity() {
        return fluixPoolBlockEntity.get();
    }

    static List<ItemDefinition<PortableCellItem>> portableCells() {
        return PORTABLE_CELLS;
    }

    public static void init(IEventBus modEventBus) {
        register();
        modEventBus.addListener(BotaniaIntegration::registerCapabilities);
        modEventBus.addListener(EventPriority.LOWEST, BotaniaIntegration::registerGenericAdapters);
        modEventBus.addListener(BotaniaIntegration::registerPartCapabilities);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(BotaniaIntegration::setup));
        // Added last, so that it is asked before the detector for plain item handlers
        modEventBus.addListener((FMLLoadCompleteEvent event) -> event
                .enqueueWork(() -> CorporeaNodeDetectors.register(MECorporeaNode::find)));
        if (FMLEnvironment.dist.isClient()) {
            BotaniaClientIntegration.init(modEventBus);
        }
    }

    private static void register() {
        fluixPool = AEBlocks.block("Fluix Mana Pool", AppEng.makeId("fluix_mana_pool"), FluixPoolBlock::new,
                BlockItem::new);
        fluixPoolBlockEntity = AEBlockEntities.DR.register("fluix_mana_pool", () -> BlockEntityType.Builder
                .of(FluixPoolBlockEntity::new, fluixPool.block()).build(null));

        PartModels.registerModels(PartModelsHelper.createModels(ManaP2PTunnelPart.class));
        manaP2PTunnel = AEItems.item("Mana P2P Tunnel", AppEng.makeId("mana_p2p_tunnel"),
                properties -> new PartItem<>(properties, ManaP2PTunnelPart.class, ManaP2PTunnelPart::new));

        for (var tier : List.of(StorageTier.SIZE_1K, StorageTier.SIZE_4K, StorageTier.SIZE_16K,
                StorageTier.SIZE_64K, StorageTier.SIZE_256K)) {
            PORTABLE_CELLS.add(AEItems.item(tier.namePrefix() + " Portable Mana Cell",
                    AppEng.makeId("portable_mana_cell_" + tier.idSuffix()),
                    properties -> new PortableCellItem(ResourceType.MANA.keyType(), 1,
                            MEStorageMenu.PORTABLE_FLUID_CELL_TYPE, tier, properties.stacksTo(1), 0x00c6ff)));
        }
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        var type = fluixPoolBlockEntity.get();
        event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, type,
                (be, context) -> (IInWorldGridNodeHost) be);
        event.registerBlockEntity(BotaniaCapabilities.MANA_RECEIVER, type, (be, side) -> (ManaReceiver) be);
        event.registerBlockEntity(BotaniaCapabilities.SPARK_ATTACHABLE, type, (be, side) -> (SparkAttachable) be);
        event.registerBlockEntity(BotaniaCapabilities.WANDABLE, type, (be, context) -> (Wandable) be);

        for (var cell : PORTABLE_CELLS) {
            var item = cell.get();
            event.registerItem(Capabilities.EnergyStorage.ITEM,
                    (stack, context) -> new PoweredItemCapabilities(stack, item), item);
            event.registerItem(BotaniaCapabilities.MANA_ITEM, (stack, context) -> PortableCellManaItem.of(stack),
                    item);
        }
    }

    private static void registerGenericAdapters(RegisterCapabilitiesEvent event) {
        for (var block : BuiltInRegistries.BLOCK) {
            if (event.isBlockRegistered(AECapabilities.GENERIC_INTERNAL_INV, block)) {
                registerGenericAdapter(event, block, BotaniaCapabilities.MANA_RECEIVER);
                registerGenericAdapter(event, block, BotaniaCapabilities.SPARK_ATTACHABLE);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> void registerGenericAdapter(RegisterCapabilitiesEvent event,
            net.minecraft.world.level.block.Block block, BlockCapability<T, Direction> capability) {
        event.registerBlock(capability, (level, pos, state, blockEntity, side) -> {
            var inv = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity, side);
            return inv != null ? (T) new GenericInvManaPool(inv, level, pos) : null;
        }, block);
    }

    private static void registerPartCapabilities(RegisterPartCapabilitiesEvent event) {
        event.register(BotaniaCapabilities.MANA_RECEIVER, (part, side) -> part.getExposedApi(),
                ManaP2PTunnelPart.class);
        event.register(BotaniaCapabilities.SPARK_ATTACHABLE, (part, side) -> part.getSparkAttachable(),
                ManaP2PTunnelPart.class);
    }

    private static void setup() {
        P2PTunnelAttunement.registerAttunementTag(manaP2PTunnel);

        var group = GuiText.PortableCells.getTranslationKey();
        AEKeyType manaType = ResourceType.MANA.keyType();
        for (var cell : PORTABLE_CELLS) {
            Upgrades.add(AEItems.VOID_CARD, cell, 1, group);
            Upgrades.add(AEItems.ENERGY_CARD, cell, 2, group);
            var tier = cell.get().getTier();
            // The fluid cell models, like the mana storage cells
            StorageCellModels.registerModel(cell,
                    AppEng.makeId("block/drive/cells/" + tier.idSuffix() + "_fluid_cell"));
        }
    }
}
