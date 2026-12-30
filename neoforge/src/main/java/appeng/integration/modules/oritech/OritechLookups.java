package appeng.integration.modules.oritech;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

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

    public static void init(IEventBus modEventBus) {
        OritechCompat.registerCoreStorages();
        modEventBus.addListener(OritechLookups::register);
    }

    private static void register(RegisterCapabilitiesEvent event) {
        for (var type : OritechCompat.gridNodeHosts()) {
            event.registerBlockEntity(AECapabilities.IN_WORLD_GRID_NODE_HOST, type,
                    (blockEntity, context) -> (IInWorldGridNodeHost) blockEntity);
            registerMachineInput(event, type);
        }
        for (var entry : BuiltInRegistries.BLOCK_ENTITY_TYPE.entrySet()) {
            if (entry.getKey().location().getNamespace().equals(OritechBlockType.MOD_ID)) {
                registerMachineInput(event, entry.getValue());
            }
        }
    }

    private static void registerMachineInput(RegisterCapabilitiesEvent event, BlockEntityType<?> type) {
        event.registerBlockEntity(AECapabilities.ME_STORAGE, type, OritechCompat::machineInput);
    }
}
