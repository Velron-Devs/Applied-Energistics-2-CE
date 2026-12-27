package appeng.blockentity.crafting;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.IPowerChannelState;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.me.cluster.IAEMultiBlock;
import appeng.me.cluster.implementations.CraftingCPUCluster;

public class CraftingBlockEntity extends AENetworkedBlockEntity
        implements IAEMultiBlock<CraftingCPUCluster>, IPowerChannelState, IConfigurableObject {
    public CraftingBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public long getStorageBytes() {
        throw new AssertionError();
    }

    public int getAcceleratorThreads() {
        throw new AssertionError();
    }

    public void updateMultiBlock(BlockPos changedPos) {
    }

    public void updateStatus(CraftingCPUCluster c) {
    }

    public void updateSubType(boolean updateFormed) {
    }

    public boolean isFormed() {
        throw new AssertionError();
    }

    public void disconnect(boolean update) {
    }

    public CraftingCPUCluster getCluster() {
        throw new AssertionError();
    }

    public boolean isValid() {
        throw new AssertionError();
    }

    public void breakCluster() {
    }

    public boolean isPowered() {
        throw new AssertionError();
    }

    public boolean isActive() {
        throw new AssertionError();
    }

    public boolean isCoreBlock() {
        throw new AssertionError();
    }

    public void setCoreBlock(boolean isCoreBlock) {
    }

    public CompoundTag getPreviousState() {
        throw new AssertionError();
    }

    public void setPreviousState(CompoundTag previousState) {
    }

    public IConfigManager getConfigManager() {
        throw new AssertionError();
    }
}
