/*
 * Ported from AE2 Inventory Connector (https://github.com/ledokua/ae2_inventory_connector) by LeDok.
 * MIT License, see META-INF/licenses/AE2InventoryConnector.txt.
 */

package appeng.core.definitions.connector;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.EnumMap;
import java.util.Map;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.block.connector.ConnectorBlock;
import appeng.block.connector.ConnectorType;
import appeng.blockentity.connector.ConnectorBlockEntity;
import appeng.core.AppEng;
import appeng.core.ConnectorConfig;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.BlockDefinition;
import appeng.me.storage.connector.ConnectorIndex;

/**
 * The ME connectors for storage mods. A connector whose mod is missing has no block, except during data generation.
 */
public final class ConnectorModule {
    private static final Map<ConnectorType, BlockDefinition<ConnectorBlock>> BLOCKS = new EnumMap<>(
            ConnectorType.class);

    private ConnectorModule() {
    }

    public static Map<ConnectorType, BlockDefinition<ConnectorBlock>> blocks() {
        return BLOCKS;
    }

    @SuppressWarnings("unchecked")
    public static void init(IEventBus modEventBus, ModContainer container) {
        for (var type : ConnectorType.values()) {
            if (DatagenModLoader.isRunningDataGen() || ModList.get().isLoaded(type.modId())) {
                BLOCKS.put(type, AEBlocks.block(type.englishName(), AppEng.makeId(type.id()),
                        () -> new ConnectorBlock(metalProps(), type)));
            }
        }
        if (BLOCKS.isEmpty()) {
            return;
        }

        AEBlockEntities.create("inventory_connector", ConnectorBlockEntity.class,
                ConnectorBlockEntity::new, BLOCKS.values().toArray(BlockDefinition[]::new));

        container.registerConfig(ModConfig.Type.SERVER, ConnectorConfig.SPEC, "ae2-connector-server.toml");
        modEventBus.addListener((ModConfigEvent.Loading event) -> onConfigChanged(event));
        modEventBus.addListener((ModConfigEvent.Reloading event) -> onConfigChanged(event));
        ConnectorIndex.registerEvents(NeoForge.EVENT_BUS);
    }

    private static void onConfigChanged(ModConfigEvent event) {
        if (event.getConfig().getSpec() == ConnectorConfig.SPEC) {
            ConnectorConfig.reloadBlacklist();
            ConnectorIndex.queueRescanAll();
        }
    }
}
