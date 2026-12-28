package appeng.resourcecells.compat;

import java.util.EnumSet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;

import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IManagedGridNode;
import appeng.api.util.AECableType;
import appeng.core.definitions.ResourceContent;
import appeng.me.helpers.BlockEntityNodeListener;
import appeng.me.helpers.IGridConnectedBlockEntity;
import appeng.resourcecells.NetworkMirror;
import appeng.resourcecells.ResourceType;

/**
 * Everything that works with a pool works with it: spreaders, sparks, mana items and infusion. It connects to the
 * network on every side but the top.
 * <p>
 * Botania writes the mana and capacity of a pool to disk and to the client. These are the last ones read from the
 * network, so that saving does not reach into it.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
public class FluixManaPoolBlockEntity extends ManaPoolBlockEntity
        implements IGridConnectedBlockEntity, ExactManaReceiver, NetworkMirror {
    private static final String TAG_MANA = "ae2:network_mana";
    private static final String TAG_CAPACITY = "ae2:network_capacity";

    private final IManagedGridNode mainNode = GridHelper
            .createManagedNode(this, BlockEntityNodeListener.INSTANCE)
            .setFlags(GridFlags.REQUIRE_CHANNEL)
            .setVisualRepresentation(ResourceContent.FLUIX_MANA_POOL)
            .setInWorldNode(true)
            .setExposedOnSides(EnumSet.complementOf(EnumSet.of(Direction.UP)))
            .setTagName("proxy");
    private final NetworkResource network = new NetworkResource(mainNode, ResourceType.MANA.key());

    private int cachedMana;
    private int cachedCapacity;
    private boolean writing;

    public FluixManaPoolBlockEntity(BlockPos pos, BlockState state) {
        super(ResourceContent.Mana.FLUIX_MANA_POOL_ENTITY.get(), pos, state);
    }

    static void serverTick(Level level, BlockPos pos, BlockState state, FluixManaPoolBlockEntity pool) {
        ManaPoolBlockEntity.serverTick(level, pos, state, pool);
        if (level.getGameTime() % 20 == 0) {
            pool.refreshCache();
        }
    }

    private boolean useCache() {
        return writing || level == null || level.isClientSide();
    }

    private void refreshCache() {
        var mana = network.stored();
        var capacity = network.capacity();
        if (mana != cachedMana || capacity != cachedCapacity) {
            cachedMana = mana;
            cachedCapacity = capacity;
            markDispatchable();
            // Nothing else tells comparators about changes in the network
            level.updateNeighbourForOutputSignal(worldPosition, getBlockState().getBlock());
        }
    }

    @Override
    public int insert(int amount, boolean simulate) {
        return network.insert(amount, simulate);
    }

    @Override
    public int extract(int amount, boolean simulate) {
        return network.extract(amount, simulate);
    }

    @Override
    public void receiveMana(int mana) {
        if (useCache()) {
            return;
        }
        if (mana > 0) {
            insert(mana, false);
        } else if (mana < 0) {
            extract(-mana, false);
        }
        refreshCache();
    }

    @Override
    public boolean isFull() {
        return useCache() ? cachedMana >= cachedCapacity : insert(1, true) == 0;
    }

    @Override
    public int getCurrentMana() {
        return useCache() ? cachedMana : network.stored();
    }

    @Override
    public int getMaxMana() {
        return useCache() ? cachedCapacity : network.capacity();
    }

    @Override
    public int getAvailableSpaceForMana() {
        return insert(Integer.MAX_VALUE, true);
    }

    @Override
    public void writePacketNBT(CompoundTag tag, HolderLookup.Provider registries) {
        writing = true;
        try {
            super.writePacketNBT(tag, registries);
        } finally {
            writing = false;
        }
        tag.putInt(TAG_MANA, cachedMana);
        tag.putInt(TAG_CAPACITY, cachedCapacity);
    }

    @Override
    public void readPacketNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.readPacketNBT(tag, registries);
        cachedMana = tag.getInt(TAG_MANA);
        cachedCapacity = tag.getInt(TAG_CAPACITY);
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
    public IGrid getMirroredGrid() {
        return mainNode.getGrid();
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
    public void setOwner(Player owner) {
        mainNode.setOwningPlayer(owner);
    }

    @Override
    public void saveChanges() {
        setChanged();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        mainNode.destroy();
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        mainNode.destroy();
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        GridHelper.onFirstTick(this, pool -> pool.mainNode.create(pool.getLevel(), pool.getBlockPos()));
    }
}
