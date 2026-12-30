package appeng.core.definitions.connector;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import appeng.core.AppEng;

public final class ConnectorTags {
    /** Blocks the scan passes through without using them as inventories. */
    public static final TagKey<Block> TRIMS = TagKey.create(Registries.BLOCK,
            AppEng.makeId("inventory_connector_trims"));
    /** Blocks never used as inventories (proxies, other connectors...). */
    public static final TagKey<Block> SKIP = TagKey.create(Registries.BLOCK, AppEng.makeId("inventory_connector_skip"));

    private ConnectorTags() {
    }
}
