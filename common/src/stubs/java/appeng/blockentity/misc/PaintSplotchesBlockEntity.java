package appeng.blockentity.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import appeng.api.util.AEColor;
import appeng.blockentity.AEBaseBlockEntity;

public class PaintSplotchesBlockEntity extends AEBaseBlockEntity {

    public PaintSplotchesBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public void neighborChanged() {
    }

    public void cleanSide(Direction side) {
    }

    public void addBlot(AEColor color, boolean lit, Direction side, Vec3 hitVec) {
    }

}
