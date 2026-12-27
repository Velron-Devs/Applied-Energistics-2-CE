package appeng.me.cluster.implementations;

import java.util.Iterator;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;

import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionHost;
import appeng.blockentity.qnb.QuantumBridgeBlockEntity;
import appeng.me.cluster.IAECluster;

public class QuantumCluster implements IAECluster, IActionHost {
    public QuantumCluster(BlockPos min, BlockPos max) {
    }

    public void updateStatus(boolean updateGrid) {
    }

    public BlockPos getBoundsMin() {
        throw new AssertionError();
    }

    public BlockPos getBoundsMax() {
        throw new AssertionError();
    }

    public boolean isDestroyed() {
        throw new AssertionError();
    }

    public void destroy() {
    }

    public Iterator<QuantumBridgeBlockEntity> getBlockEntities() {
        throw new AssertionError();
    }

    void setCenter(QuantumBridgeBlockEntity c) {
    }

    QuantumBridgeBlockEntity[] getRing() {
        throw new AssertionError();
    }

    @Nullable
    public IGridNode getActionableNode() {
        throw new AssertionError();
    }
}
