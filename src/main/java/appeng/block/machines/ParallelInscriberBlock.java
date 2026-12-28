package appeng.block.machines;

import net.minecraft.world.level.block.state.BlockBehaviour;

import appeng.block.misc.InscriberBlock;
import appeng.block.OptionalBlock;

public class ParallelInscriberBlock extends InscriberBlock implements OptionalBlock {
    private final int parallel;

    public ParallelInscriberBlock(BlockBehaviour.Properties properties, int parallel) {
        super(properties);
        this.parallel = parallel;
    }

    public int parallel() {
        return parallel;
    }
}
