package appeng.blockentity.spatial;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.me.cluster.IAEMultiBlock;
import appeng.me.cluster.implementations.SpatialPylonCluster;

public class SpatialPylonBlockEntity extends AENetworkedBlockEntity implements IAEMultiBlock<SpatialPylonCluster> {

    public SpatialPylonBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public void neighborChanged(BlockPos changedPos) {
    }

    public void disconnect(boolean b) {
    }

    public SpatialPylonCluster getCluster() {
        throw new AssertionError();
    }

    public boolean isValid() {
        throw new AssertionError();
    }

    public void updateStatus(SpatialPylonCluster c) {
    }

    public void recalculateDisplay() {
    }

    public ClientState getClientState() {
        throw new AssertionError();
    }

    public record ClientState(boolean powered, boolean online, AxisPosition axisPosition, Direction.Axis axis) {

    }

    public enum AxisPosition {
        NONE, START, MIDDLE, END;
    }
}
