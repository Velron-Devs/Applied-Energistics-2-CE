package appeng.blockentity.qnb;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.blockentity.ServerTickingBlockEntity;
import appeng.blockentity.grid.AENetworkedInvBlockEntity;
import appeng.me.cluster.IAEMultiBlock;
import appeng.me.cluster.implementations.QuantumCluster;

public class QuantumBridgeBlockEntity extends AENetworkedInvBlockEntity
        implements IAEMultiBlock<QuantumCluster>, ServerTickingBlockEntity {

    public QuantumBridgeBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public void serverTick() {
    }

    public InternalInventory getInternalInventory() {
        throw new AssertionError();
    }

    public InternalInventory getExposedInventoryForSide(Direction side) {
        throw new AssertionError();
    }

    public void disconnect(boolean affectWorld) {
    }

    public QuantumCluster getCluster() {
        throw new AssertionError();
    }

    public boolean isValid() {
        throw new AssertionError();
    }

    public void updateStatus(QuantumCluster c, byte flags, boolean affectWorld) {
    }

    public boolean isCorner() {
        throw new AssertionError();
    }

    public boolean isFormed() {
        throw new AssertionError();
    }

    public void neighborUpdate(BlockPos fromPos) {
    }

    public boolean hasQES() {
        throw new AssertionError();
    }

    public void breakClusterOnRemove() {
    }

    public byte getCorner() {
        throw new AssertionError();
    }

    public static boolean isValidEntangledSingularity(ItemStack stack) {
        throw new AssertionError();
    }

    public static void assignFrequency(ItemStack stack) {
    }
}
