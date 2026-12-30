/*
 * Ported from AE2 Inventory Connector (https://github.com/ledokua/ae2_inventory_connector) by LeDok.
 * MIT License, see META-INF/licenses/AE2InventoryConnector.txt.
 */
package appeng.core.definitions.connector;

import java.util.EnumMap;
import java.util.Map;

import appeng.block.AEBaseBlock;
import appeng.block.connector.ConnectorBlock;
import appeng.block.connector.ConnectorType;
import appeng.blockentity.connector.ConnectorBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.BlockDefinition;
import appeng.me.storage.connector.ConnectorIndex;
import appeng.platform.LoaderInfo;

/**
 * The ME connectors for storage mods. A connector whose mod is missing has no block.
 */
public final class ConnectorModule {
    private static final Map<ConnectorType, BlockDefinition<ConnectorBlock>> BLOCKS = new EnumMap<>(
            ConnectorType.class);

    private ConnectorModule() {
    }

    public static Map<ConnectorType, BlockDefinition<ConnectorBlock>> blocks() {
        return BLOCKS;
    }

    /**
     * @return Whether there is any connector, and so any need for the events of {@link ConnectorIndex}.
     */
    public static boolean init() {
        for (var type : ConnectorType.values()) {
            if (LoaderInfo.isModLoaded(type.modId())) {
                BLOCKS.put(type, AEBlocks.block(type.englishName(), AppEng.makeId(type.id()),
                        () -> new ConnectorBlock(AEBaseBlock.metalProps(), type)));
            }
        }
        if (BLOCKS.isEmpty()) {
            return false;
        }
        AEBlockEntities.create("inventory_connector", ConnectorBlockEntity.class,
                ConnectorBlockEntity::new, BLOCKS.values().toArray(BlockDefinition[]::new));
        ConnectorIndex.init();
        return true;
    }
}
