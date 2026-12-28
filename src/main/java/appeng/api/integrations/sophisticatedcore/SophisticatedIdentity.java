package appeng.api.integrations.sophisticatedcore;

import appeng.me.storage.connector.StorageIdentity;

import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedcore.controller.IControllableStorage;
import net.p3pp3rf1y.sophisticatedcore.controller.IControllerBoundable;
import net.p3pp3rf1y.sophisticatedcore.linkedstorage.ILinkedStorageBlockEndpoint;

/** Sophisticated Storage and Backpacks. Only loaded with Sophisticated Core. */
public final class SophisticatedIdentity {
    private SophisticatedIdentity() {
    }

    @Nullable
    public static StorageIdentity resolve(ServerLevel level, BlockPos pos, @Nullable BlockEntity be) {
        if (be instanceof ControllerBlockEntityBase controller) {
            return StorageIdentity.controller(level, pos, controller.getStoragePositions());
        }
        if (be instanceof IControllableStorage) {
            var keys = StorageIdentity.singleKeys(level, pos, be.getBlockState());
            addSharedKeys(level, be, keys);
            return new StorageIdentity(keys, java.util.List.of(), false);
        }
        // Storage I/O blocks give access to their controller
        if (be instanceof IControllerBoundable proxy) {
            var controllerPos = proxy.getControllerPos().orElse(null);
            if (controllerPos != null && level.isLoaded(controllerPos)
                    && level.getBlockEntity(controllerPos) instanceof ControllerBlockEntityBase controller) {
                return StorageIdentity.controller(level, controllerPos, controller.getStoragePositions());
            }
        }
        return null;
    }

    public static void addSharedKeys(ServerLevel level, @Nullable BlockEntity be, Set<Object> keys) {
        // Double chests of Sophisticated Storage keep everything in their main half
        if (be instanceof IControllableStorage storage) {
            keys.add(GlobalPos.of(level.dimension(), storage.getControlledStorageBlockPos().immutable()));
        }
        // Ender linked storages show the same contents in several places
        if (be instanceof ILinkedStorageBlockEndpoint endpoint) {
            var data = endpoint.getLinkedStorageEndpointData();
            if (data != null) {
                keys.add("sophisticated_linked:" + data.groupId());
            }
        }
    }
}
