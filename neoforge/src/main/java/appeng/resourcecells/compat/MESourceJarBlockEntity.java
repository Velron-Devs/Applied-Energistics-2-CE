package appeng.resourcecells.compat;

import java.util.Set;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.orientation.BlockOrientation;
import appeng.api.orientation.RelativeSide;
import appeng.blockentity.ServerTickingBlockEntity;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.resourcecells.NetworkMirror;
import appeng.resourcecells.ResourceType;

/**
 * A source jar that holds the source of the network.
 * <p>
 * Taken from Ars Énergistique (LGPL-3.0, 62832).
 */
public class MESourceJarBlockEntity extends AENetworkedBlockEntity implements ServerTickingBlockEntity, NetworkMirror {
    /** As much as a source jar holds. With this much in the network, it looks full. */
    static final int FULL = 10000;

    private final NetworkResource network = new NetworkResource(getMainNode(), ResourceType.SOURCE.key());
    private final ISourceCap sourceCap = new SourceCap();
    private int visibleFill;

    public MESourceJarBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL);
    }

    @Override
    public IGrid getMirroredGrid() {
        return getMainNode().getGrid();
    }

    public ISourceCap getSourceCap() {
        return sourceCap;
    }

    /**
     * @return How full it looks, up to {@link #FULL}.
     */
    public int getVisibleFill() {
        return visibleFill;
    }

    @Override
    public void serverTick() {
        if (level.getGameTime() % 5 != 0) {
            return;
        }
        var fill = Math.min(network.stored(), FULL);
        if (fill != visibleFill) {
            visibleFill = fill;
            markForUpdate();
            // Also updates comparators
            setChanged();
        }
    }

    @Override
    public Set<Direction> getGridConnectableSides(BlockOrientation orientation) {
        return Set.of(Direction.UP, Direction.DOWN, orientation.getSide(RelativeSide.BACK));
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeVarInt(visibleFill);
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        var oldFill = visibleFill;
        visibleFill = data.readVarInt();
        return changed || oldFill != visibleFill;
    }

    @Override
    protected void saveVisualState(CompoundTag data) {
        super.saveVisualState(data);
        data.putInt("fill", visibleFill);
    }

    @Override
    protected void loadVisualState(CompoundTag data) {
        super.loadVisualState(data);
        visibleFill = data.getInt("fill");
    }

    private class SourceCap implements ISourceCap {
        @Override
        public boolean canAcceptSource(int source) {
            return receiveSource(source, true) > 0;
        }

        @Override
        public boolean canProvideSource(int source) {
            return extractSource(source, true) > 0;
        }

        @Override
        public int getMaxExtract() {
            return Integer.MAX_VALUE;
        }

        @Override
        public int getMaxReceive() {
            return Integer.MAX_VALUE;
        }

        @Override
        public int getSource() {
            return network.stored();
        }

        @Override
        public int getSourceCapacity() {
            return network.capacity();
        }

        @Override
        public void setSource(int source) {
        }

        @Override
        public void setMaxSource(int max) {
        }

        @Override
        public int receiveSource(int source, boolean simulate) {
            return network.insert(source, simulate);
        }

        @Override
        public int extractSource(int source, boolean simulate) {
            return network.extract(source, simulate);
        }
    }
}
