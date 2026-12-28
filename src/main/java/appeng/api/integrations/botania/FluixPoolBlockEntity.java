package appeng.api.integrations.botania;

import java.util.EnumSet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;

import appeng.api.config.Actionable;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.StorageHelper;
import appeng.api.util.AECableType;
import appeng.core.definitions.AEBlocks;
import appeng.me.helpers.BlockEntityNodeListener;
import appeng.me.helpers.IGridConnectedBlockEntity;
import appeng.resourcecells.ResourceType;
import appeng.util.SettingsFrom;

/**
 * Every amount reported here is limited by the power of the network, since Botania checks how much mana a pool has and
 * then expects to get exactly that much out of it.
 * <p>
 * The client has no grid and shows what the server last sent. A server side pool without an active grid is empty and has
 * no room, so that no mana is created or lost.
 */
public class FluixPoolBlockEntity extends ManaPoolBlockEntity implements IGridConnectedBlockEntity, NetworkManaPool {
    private static final int SYNC_INTERVAL = 10;

    private final IManagedGridNode mainNode = GridHelper.createManagedNode(this, BlockEntityNodeListener.INSTANCE)
            .setFlags(GridFlags.REQUIRE_CHANNEL)
            .setInWorldNode(true)
            .setExposedOnSides(EnumSet.complementOf(EnumSet.of(Direction.UP)))
            .setTagName("proxy");
    private final IActionSource actionSource = IActionSource.ofMachine(this);

    private int syncedMana;
    private int syncedCapacity;
    private int ticks;

    public FluixPoolBlockEntity(BlockPos pos, BlockState state) {
        super(BotaniaIntegration.fluixPoolBlockEntity(), pos, state);
        mainNode.setVisualRepresentation(state.getBlock());
    }

    private boolean isClient() {
        return level != null && level.isClientSide;
    }

    private IGrid activeGrid() {
        return mainNode.isActive() ? mainNode.getGrid() : null;
    }

    private int move(int amount, boolean insert, Actionable mode) {
        var grid = activeGrid();
        if (grid == null || amount <= 0) {
            return 0;
        }
        var storage = grid.getStorageService().getInventory();
        var key = ResourceType.MANA.key();
        var moved = insert
                ? StorageHelper.poweredInsert(grid.getEnergyService(), storage, key, amount, actionSource, mode)
                : StorageHelper.poweredExtraction(grid.getEnergyService(), storage, key, amount, actionSource, mode);
        return (int) moved;
    }

    @Override
    public int getCurrentMana() {
        return isClient() ? super.getCurrentMana() : move(Integer.MAX_VALUE, false, Actionable.SIMULATE);
    }

    @Override
    public int getMaxMana() {
        if (isClient()) {
            return super.getMaxMana();
        }
        long capacity = (long) getCurrentMana() + move(Integer.MAX_VALUE, true, Actionable.SIMULATE);
        return (int) Math.min(Integer.MAX_VALUE, capacity);
    }

    @Override
    public boolean isFull() {
        return isClient() ? getCurrentMana() >= getMaxMana() : move(1, true, Actionable.SIMULATE) == 0;
    }

    @Override
    public void receiveMana(int mana) {
        if (isClient()) {
            return;
        }
        var moved = mana > 0 ? move(mana, true, Actionable.MODULATE)
                : move(mana == Integer.MIN_VALUE ? Integer.MAX_VALUE : -mana, false, Actionable.MODULATE);
        if (moved > 0) {
            setChanged();
            markDispatchable();
        }
    }

    static void tickClient(Level level, BlockPos pos, BlockState state, FluixPoolBlockEntity pool) {
        ManaPoolBlockEntity.clientTick(level, pos, state, pool);
    }

    static void tickServer(Level level, BlockPos pos, BlockState state, FluixPoolBlockEntity pool) {
        // Other devices change the stored mana without telling the pool
        if (pool.ticks++ % SYNC_INTERVAL == 0) {
            var mana = pool.getCurrentMana();
            var capacity = pool.getMaxMana();
            if (mana != pool.syncedMana || capacity != pool.syncedCapacity) {
                pool.syncedMana = mana;
                pool.syncedCapacity = capacity;
                pool.markDispatchable();
                level.updateNeighbourForOutputSignal(pos, state.getBlock());
            }
        }
        ManaPoolBlockEntity.serverTick(level, pos, state, pool);
    }

    @Override
    public IManagedGridNode getMainNode() {
        return mainNode;
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.SMART;
    }

    @Override
    public void saveChanges() {
        if (level != null) {
            level.blockEntityChanged(worldPosition);
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        mainNode.saveToNBT(tag);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        mainNode.loadFromNBT(tag);
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        GridHelper.onFirstTick(this, pool -> pool.mainNode.create(pool.getLevel(), pool.getBlockPos()));
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        mainNode.destroy();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        mainNode.destroy();
    }
}
