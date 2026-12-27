package appeng.block.networking;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;

import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.integration.abstraction.IAEFacade;

public class CableBusBlock extends AEBaseEntityBlock<CableBusBlockEntity> implements IAEFacade, SimpleWaterloggedBlock {
    public CableBusBlock() {
        super(glassProps());
    }

    public boolean recolorBlock(BlockGetter level, BlockPos pos, Direction side, DyeColor color, Player who) {
        throw new AssertionError();
    }

    public BlockState getFacadeState(BlockGetter level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }

    public BlockState getStateForPlacement(Level level, BlockPos pos) {
        throw new AssertionError();
    }

}
