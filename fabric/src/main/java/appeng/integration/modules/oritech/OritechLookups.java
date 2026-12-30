package appeng.integration.modules.oritech;

import net.minecraft.world.level.block.entity.BlockEntityType;

import rearth.oritech.init.OritechConfig;

import appeng.api.AECapabilities;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.core.definitions.OritechBlockType;

/**
 * How other blocks see the ME blocks for Oritech, and pattern provider addons its machines.
 */
public final class OritechLookups {
    private OritechLookups() {
    }

    /** Whether the config of Oritech counts extenders by layers. */
    public static boolean hasLayeredExtenders() {
        return OritechConfig.layeredExtenders.get();
    }

    /**
     * Once the block entities of AE2 are registered.
     */
    public static void init() {
        OritechCompat.registerCoreStorages();
        var hosts = OritechCompat.gridNodeHosts();
        for (var type : hosts) {
            AECapabilities.IN_WORLD_GRID_NODE_HOST.registerForBlockEntity(
                    (blockEntity, context) -> (IInWorldGridNodeHost) blockEntity, type);
        }
        // A fallback, as Oritech may register its block entities later than this
        AECapabilities.ME_STORAGE.registerFallback((level, pos, state, blockEntity, side) -> {
            if (blockEntity == null || !hosts.contains(blockEntity.getType())
                    && !isOritech(blockEntity.getType())) {
                return null;
            }
            return OritechCompat.machineInput(blockEntity, side);
        });
    }

    private static boolean isOritech(BlockEntityType<?> type) {
        var id = BlockEntityType.getKey(type);
        return id != null && id.getNamespace().equals(OritechBlockType.MOD_ID);
    }
}
