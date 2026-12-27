package appeng.platform;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class Lookups {
    @Nullable
    public static <T, C> T find(BlockLookup<T, C> lookup, Level level, BlockPos pos, C context) {
        throw new AssertionError();
    }

    @Nullable
    public static <T, C> T find(BlockLookup<T, C> lookup, Level level, BlockPos pos, @Nullable BlockState state,
            @Nullable BlockEntity blockEntity, C context) {
        throw new AssertionError();
    }

    public static void invalidate(BlockEntity blockEntity) {
    }
}
