package appeng.integration.modules.occultism.summoner;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.integration.modules.occultism.ascension.AscendableBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class SummonerBlock extends AscendableBlock<SummonerBlockEntity> {
    public SummonerBlock() {
        super(metalProps().lightLevel(state -> 7));
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos,
            boolean isMoving) {
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
        var summoner = getBlockEntity(level, pos);
        if (summoner != null && !level.isClientSide()) {
            summoner.setPowered(level.hasNeighborSignal(pos));
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var summoner = getBlockEntity(level, pos);
        if (summoner == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(SummonerMenu.TYPE, player, MenuLocators.forBlockEntity(summoner));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
