package appeng.blockentity.machines;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.me.helpers.MachineSource;
import appeng.util.inv.AppEngInternalInventory;

/**
 * Shared parts of the extra machines: they need a channel, and pay from a private buffer that the network and FE cables
 * fill.
 */
public abstract class MachineBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, IUpgradeableObject {
    protected static final double BUFFER = 256_000;

    protected final IActionSource source = new MachineSource(this);

    protected MachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, double buffer) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL).setIdlePowerUsage(0)
                .addService(IGridTickable.class, this);
        setInternalMaxPower(buffer);
        setInternalPublicPowerStorage(false);
    }

    @Override
    public InternalInventory getInternalInventory() {
        return InternalInventory.empty();
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        saveChanges();
        wake();
    }

    protected final void wake() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    public boolean isOnline() {
        return getMainNode().isActive();
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // A chunk that is being unloaded would be loaded again
        if (!(level instanceof ServerLevel serverLevel) || !serverLevel.isLoaded(worldPosition)) {
            return TickRateModulation.IDLE;
        }
        if (isOnline()) {
            charge();
        }
        return serverTick(serverLevel) ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }

    /**
     * Called every tick while it returns true, and up to once per second otherwise.
     */
    protected abstract boolean serverTick(ServerLevel level);

    private void charge() {
        var room = getInternalMaxPower() - getInternalCurrentPower();
        if (room >= 1) {
            getMainNode().ifPresent(grid -> {
                var power = grid.getEnergyService().extractAEPower(room, Actionable.MODULATE, PowerMultiplier.ONE);
                if (power > 0) {
                    injectAEPower(power, Actionable.MODULATE);
                    saveChanges();
                }
            });
        }
    }
}
