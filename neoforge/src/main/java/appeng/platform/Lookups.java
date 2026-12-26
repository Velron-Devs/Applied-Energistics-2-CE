package appeng.platform;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;

/**
 * Finds what a block offers to others: through NeoForge's capabilities here, and through Fabric's API lookups there.
 */
public final class Lookups {
    private Lookups() {
    }

    @Nullable
    public static <T, C> T find(BlockCapability<T, C> lookup, Level level, BlockPos pos, C context) {
        return level.getCapability(lookup, pos, context);
    }

    @Nullable
    public static <T, C> T find(BlockCapability<T, C> lookup, Level level, BlockPos pos, @Nullable BlockState state,
            @Nullable BlockEntity blockEntity, C context) {
        return level.getCapability(lookup, pos, state, blockEntity, context);
    }

    /**
     * Call this when what a block entity offers has changed, so that nobody keeps using the old one.
     */
    public static void invalidate(BlockEntity blockEntity) {
        blockEntity.invalidateCapabilities();
    }
}
