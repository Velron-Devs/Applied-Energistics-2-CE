package appeng.integration.modules.occultism.cable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.util.AECableType;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.blockentity.networking.CableBusBlockEntity;

public class EtherealCableBlockEntity extends AENetworkedBlockEntity {
    /** What the color shows. */
    public enum Status {
        OFFLINE,
        ONLINE,
        FULL
    }

    /**
     * What it touches, with a bit for each side.
     */
    public record Connections(int cables, int devices) {
        public static Connections find(BlockGetter level, BlockPos pos) {
            var cables = 0;
            var devices = 0;
            for (var side : Direction.values()) {
                var other = level.getBlockEntity(pos.relative(side));
                var bit = 1 << side.ordinal();
                if (other instanceof EtherealCableBlockEntity) {
                    cables |= bit;
                } else if (other instanceof CableBusBlockEntity bus) {
                    var part = bus.getPart(side.getOpposite());
                    if (part == null && bus.getPart(null) != null) {
                        cables |= bit;
                    } else if (part != null && part.getExternalFacingNode() != null) {
                        devices |= bit;
                    }
                } else if (other instanceof IInWorldGridNodeHost host
                        && host.getCableConnectionType(side.getOpposite()) != AECableType.NONE) {
                    devices |= bit;
                }
            }
            return new Connections(cables, devices);
        }

        public boolean hasCable(Direction side) {
            return (cables & 1 << side.ordinal()) != 0;
        }

        public boolean hasDevice(Direction side) {
            return (devices & 1 << side.ordinal()) != 0;
        }

        int getIndex() {
            return cables << 6 | devices;
        }
    }

    private Status status = Status.OFFLINE;

    public EtherealCableBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setIdlePowerUsage(0)
                .setFlags(isDense() ? GridFlags.DENSE_CAPACITY : GridFlags.PREFERRED);
    }

    public boolean isDense() {
        return getBlockState().getBlock() instanceof EtherealCableBlock block && block.isDense();
    }

    public Status getStatus() {
        return status;
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return isDense() ? AECableType.DENSE_SMART : AECableType.SMART;
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        super.onMainNodeStateChanged(reason);
        var node = getMainNode().getNode();
        if (node != null && !node.getGrid().getPathingService().isNetworkBooting()) {
            var changed = !node.isActive() ? Status.OFFLINE
                    : node.getUsedChannels() >= node.getMaxChannels() ? Status.FULL : Status.ONLINE;
            if (changed != status) {
                status = changed;
                markForUpdate();
            }
        }
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeEnum(status);
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        super.readFromStream(data);
        status = data.readEnum(Status.class);
        return false;
    }
}
