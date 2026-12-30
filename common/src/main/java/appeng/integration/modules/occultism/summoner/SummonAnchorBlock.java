package appeng.integration.modules.occultism.summoner;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

import appeng.block.AEBaseBlock;

/**
 * Where a Summoner can bring its mobs, instead of right above it.
 */
public class SummonAnchorBlock extends AEBaseBlock {
    public SummonAnchorBlock() {
        super(metalProps());
    }

    /**
     * Doesn't load the chunk.
     */
    static boolean isAt(Level level, BlockPos pos) {
        return level.isLoaded(pos) && level.getBlockState(pos).getBlock() instanceof SummonAnchorBlock;
    }
}
