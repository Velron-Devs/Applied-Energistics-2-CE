package appeng.platform;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.lookup.v1.block.BlockApiLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Finds what a block offers to others: through Fabric's API lookups here, and through NeoForge's capabilities there.
 */
public final class Lookups {
    private Lookups() {
    }

    @Nullable
    public static <T, C> T find(BlockApiLookup<T, C> lookup, Level level, BlockPos pos, C context) {
        return lookup.find(level, pos, context);
    }

    @Nullable
    public static <T, C> T find(BlockApiLookup<T, C> lookup, Level level, BlockPos pos, @Nullable BlockState state,
            @Nullable BlockEntity blockEntity, C context) {
        return lookup.find(level, pos, state, blockEntity, context);
    }

    /**
     * Call this when what a block entity offers has changed. Nothing to do on Fabric: its lookups are made again each
     * time.
     */
    public static void invalidate(BlockEntity blockEntity) {
    }
}
