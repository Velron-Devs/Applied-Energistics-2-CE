package appeng.api.integrations.functionalstorage;

import appeng.me.storage.connector.StorageIdentity;

import java.util.Set;

import com.buuz135.functionalstorage.block.tile.EnderDrawerTile;
import com.buuz135.functionalstorage.block.tile.StorageControllerExtensionTile;
import com.buuz135.functionalstorage.block.tile.StorageControllerTile;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;

/** Functional Storage. Only loaded with the mod. */
public final class FunctionalIdentity {
    private FunctionalIdentity() {
    }

    /** A controller access point without a loaded controller. */
    public static boolean isDeadProxy(ServerLevel level, @Nullable BlockEntity be) {
        return be instanceof StorageControllerExtensionTile<?> extension && controllerOf(level, extension) == null;
    }

    @Nullable
    public static StorageIdentity resolve(ServerLevel level, BlockPos pos, @Nullable BlockEntity be) {
        if (be instanceof StorageControllerTile<?> controller) {
            return controller(level, controller);
        }
        if (be instanceof StorageControllerExtensionTile<?> extension) {
            var controller = controllerOf(level, extension);
            return controller == null ? null : controller(level, controller);
        }
        if (be instanceof EnderDrawerTile) {
            var keys = StorageIdentity.singleKeys(level, pos, be.getBlockState());
            addSharedKeys(be, keys);
            return new StorageIdentity(keys, java.util.List.of(), false);
        }
        return null;
    }

    /** Ender drawers of one frequency share their contents. */
    public static void addSharedKeys(@Nullable BlockEntity be, Set<Object> keys) {
        if (be instanceof EnderDrawerTile drawer && drawer.getFrequency() != null) {
            keys.add("functional_ender:" + drawer.getFrequency());
        }
    }

    @Nullable
    private static StorageControllerTile<?> controllerOf(ServerLevel level, StorageControllerExtensionTile<?> be) {
        var pos = be.getControllerPos();
        return pos != null && level.isLoaded(pos)
                && level.getBlockEntity(pos) instanceof StorageControllerTile<?> controller ? controller : null;
    }

    private static StorageIdentity controller(ServerLevel level, StorageControllerTile<?> controller) {
        var storages = controller.getConnectedDrawers().getConnectedDrawers().stream().map(BlockPos::of).toList();
        return StorageIdentity.controller(level, controller.getBlockPos(), storages);
    }
}
