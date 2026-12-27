package appeng.block.crafting;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.crafting.MegaMolecularAssemblerBlockEntity;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.MegaMolecularAssemblerMenu;
import appeng.menu.locator.MenuLocators;

public class MegaMolecularAssemblerBlock extends AEBaseEntityBlock<MegaMolecularAssemblerBlockEntity> {
    public MegaMolecularAssemblerBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(MolecularAssemblerBlock.POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(MolecularAssemblerBlock.POWERED);
    }

    @Override
    protected BlockState updateBlockStateFromBlockEntity(BlockState currentState,
            MegaMolecularAssemblerBlockEntity be) {
        return currentState.setValue(MolecularAssemblerBlock.POWERED, be.isPowered());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var be = getBlockEntity(level, pos);
        if (be == null) {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }
        if (!level.isClientSide()) {
            MenuOpener.open(MegaMolecularAssemblerMenu.TYPE, player, MenuLocators.forBlockEntity(be));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
