package appeng.blockentity.machines;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.block.machines.ParallelInscriberBlock;
import appeng.blockentity.misc.InscriberBlockEntity;

/**
 * An inscriber that finishes up to 8 or 64 operations at once, for the time and energy of one. A batch is still limited
 * to what fits in the output slot.
 */
public class ParallelInscriberBlockEntity extends InscriberBlockEntity {
    public ParallelInscriberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    protected int getParallelOperations() {
        return getBlockState().getBlock() instanceof ParallelInscriberBlock block ? block.parallel() : 1;
    }
}
