package appeng.me.storage.connector;

import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;

public final class FunctionalIdentity {
    public static boolean isDeadProxy(ServerLevel level, @Nullable BlockEntity be) {
        throw new AssertionError();
    }

    @Nullable
    public static StorageIdentity resolve(ServerLevel level, BlockPos pos, @Nullable BlockEntity be) {
        throw new AssertionError();
    }

    public static void addSharedKeys(@Nullable BlockEntity be, Set<Object> keys) {
        throw new AssertionError();
    }
}
