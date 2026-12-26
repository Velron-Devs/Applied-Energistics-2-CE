package appeng.hooks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;

public interface ICustomPickBlock {

    /**
     * FABRIC: Same signature as NeoForge's IBlockExtension#getCloneItemStack, invoked through Fabric's
     * ClientPickBlockGatherCallback.
     */
    ItemStack getCloneItemStack(BlockState state,
            HitResult target,
            LevelReader level,
            BlockPos pos,
            Player player);

    /**
     * What picking the given block gives, as NeoForge's BlockState#getCloneItemStack.
     */
    static ItemStack pick(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        if (state.getBlock() instanceof ICustomPickBlock customPickBlock) {
            return customPickBlock.getCloneItemStack(state, target, level, pos, player);
        }
        return state.getBlock().getCloneItemStack(level, pos, state);
    }

}
