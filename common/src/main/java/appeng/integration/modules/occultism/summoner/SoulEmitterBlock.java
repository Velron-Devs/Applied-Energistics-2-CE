package appeng.integration.modules.occultism.summoner;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.stacks.GenericStack;
import appeng.block.AEBaseEntityBlock;
import appeng.integration.modules.occultism.MobSouls;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class SoulEmitterBlock extends AEBaseEntityBlock<SoulEmitterBlockEntity> {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public SoulEmitterBlock() {
        super(metalProps());
        registerDefaultState(defaultBlockState().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction side) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction side) {
        return getSignal(state, level, pos, side);
    }

    /**
     * A spawn egg or Soul Gem sets the mob right away.
     */
    @Override
    protected ItemInteractionResult useItemOn(ItemStack heldItem, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        var soul = MobSouls.getFilter(heldItem);
        var emitter = getBlockEntity(level, pos);
        if (soul == null || emitter == null) {
            return super.useItemOn(heldItem, state, level, pos, player, hand, hit);
        }
        if (!level.isClientSide()) {
            emitter.getConfig().setStack(0, new GenericStack(soul, 1));
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var emitter = getBlockEntity(level, pos);
        if (emitter == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(SoulEmitterMenu.TYPE, player, MenuLocators.forBlockEntity(emitter));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
