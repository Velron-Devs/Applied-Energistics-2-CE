package appeng.integration.modules.occultism.ascension;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.integration.modules.occultism.chamber.ChamberTier;

/**
 * A machine that takes the Ascension Seals.
 */
public abstract class AscendableBlock<T extends AEBaseBlockEntity> extends AEBaseEntityBlock<T> {
    protected AscendableBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(Ascension.PROPERTY, ChamberTier.FOLIOT));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(Ascension.PROPERTY);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.getItem() instanceof AscensionSealItem seal) {
            // Otherwise, its screen would open
            seal.apply(level, pos, stack, player);
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }
}
