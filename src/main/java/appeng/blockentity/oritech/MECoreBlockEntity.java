/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.block.blocks.processing.MachineCoreBlock;
import rearth.oritech.block.entity.MachineCoreEntity;
import rearth.oritech.util.MachineAddonController;

import appeng.api.integrations.oritech.MachinePushSource;
import appeng.api.integrations.oritech.OritechConfig;
import appeng.api.integrations.oritech.OritechMachineLink;
import appeng.api.integrations.oritech.TransferTimer;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.util.AECableType;
import appeng.block.oritech.MECoreBlock;
import appeng.me.helpers.BlockEntityNodeListener;
import appeng.me.helpers.IGridConnectedBlockEntity;

/**
 * An Oritech machine core with a grid node, which is exposed on all sides while the machine is formed.
 * <p>
 * Oritech's core entity hard-codes its block entity type, so subclasses have to override {@code getType}.
 */
public abstract class MECoreBlockEntity extends MachineCoreEntity
        implements IGridConnectedBlockEntity, MachinePushSource {

    private static final String NODE_TAG = "oritech_node";

    private final IManagedGridNode mainNode;
    private final TransferTimer timer = new TransferTimer();

    protected MECoreBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
        BlockEntityNodeListener<MECoreBlockEntity> listener = new BlockEntityNodeListener<>() {
            @Override
            public void onGridChanged(MECoreBlockEntity owner, IGridNode node) {
                owner.onGridChanged();
            }
        };
        this.mainNode = GridHelper.createManagedNode(this, listener)
                .setVisualRepresentation(state.getBlock())
                .setInWorldNode(true)
                .setTagName(NODE_TAG);
        this.mainNode.setExposedOnSides(exposedSides());
    }

    /** The AE2 logic of the subclass replaces the flags, so this has to be called after creating it. */
    protected final void applyNodeSettings() {
        mainNode.setFlags(GridFlags.REQUIRE_CHANNEL).setIdlePowerUsage(OritechConfig.addonIdlePower());
    }

    protected void onGridChanged() {
    }

    /** Called once the node exists. */
    protected void onReady() {
    }

    public abstract void open(Player player);

    protected abstract TickRateModulation transfer();

    protected abstract void addAdditionalDrops(List<ItemStack> drops);

    protected abstract void clearLogicContent();

    public void serverTick() {
        timer.tick(this::transfer);

        var state = getBlockState();
        var online = isFormed() && machine() != null && mainNode.isOnline();
        if (state.getValue(MECoreBlock.ONLINE) != online) {
            level.setBlock(worldPosition, state.setValue(MECoreBlock.ONLINE, online), Block.UPDATE_CLIENTS);
        }
    }

    protected final void wakeTransfer() {
        timer.wake();
    }

    public void dropLogicContents(BlockPos pos) {
        if (level != null && !level.isClientSide()) {
            var drops = new ArrayList<ItemStack>();
            addAdditionalDrops(drops);
            for (var drop : drops) {
                Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, drop);
            }
            clearLogicContent();
        }
    }

    public boolean isFormed() {
        return isFormed(getBlockState());
    }

    private static boolean isFormed(BlockState state) {
        return state.hasProperty(MachineCoreBlock.USED) && state.getValue(MachineCoreBlock.USED);
    }

    protected final Set<Direction> exposedSides() {
        return isFormed() ? EnumSet.allOf(Direction.class) : EnumSet.noneOf(Direction.class);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void setBlockState(BlockState state) {
        var formed = isFormed();
        super.setBlockState(state);
        if (level != null && !level.isClientSide() && !isRemoved() && formed != isFormed(state)) {
            resetCaches();
            mainNode.setExposedOnSides(exposedSides());
            setChanged();
            wakeTransfer();
        }
    }

    @Override
    public IManagedGridNode getMainNode() {
        return mainNode;
    }

    @Override
    public void saveChanges() {
        setChanged();
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
    }

    @Override
    @Nullable
    public IGridNode getGridNode(Direction dir) {
        return isFormed() ? mainNode.getNode() : null;
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return isFormed() ? AECableType.SMART : AECableType.NONE;
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        GridHelper.onFirstTick(this, be -> {
            be.mainNode.create(be.getLevel(), be.getBlockPos());
            be.onReady();
        });
        mainNode.setExposedOnSides(exposedSides());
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

    @Override
    protected void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        mainNode.saveToNBT(data);
    }

    @Override
    protected void loadAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.loadAdditional(data, registries);
        mainNode.loadFromNBT(data);
    }

    @Nullable
    public BlockPos controllerPos() {
        return isFormed() ? getControllerPos() : null;
    }

    @Nullable
    private MachineAddonController machine() {
        var pos = controllerPos();
        if (isRemoved() || pos == null || level == null || !level.hasChunkAt(pos)) {
            return null;
        }
        return level.getBlockEntity(pos) instanceof MachineAddonController machine ? machine : null;
    }

    @Override
    @Nullable
    public OritechMachineLink getMachineLink() {
        var pos = controllerPos();
        return pos == null ? null : OritechMachineLink.resolve(level, pos);
    }

    @Override
    public boolean spendMachineEnergy(long cost) {
        if (cost <= 0) {
            return true;
        }
        var machine = machine();
        var storage = machine == null ? null : machine.getStorageForAddon();
        if (storage == null || storage.amount < cost) {
            return false;
        }
        storage.amount -= cost;
        if (machine instanceof BlockEntity entity) {
            entity.setChanged();
        }
        return true;
    }

    @Override
    public boolean hasMachineEnergy(long cost) {
        var machine = machine();
        if (machine == null) {
            return false;
        }
        var storage = machine.getStorageForAddon();
        return cost <= 0 || storage != null && storage.amount >= cost;
    }

    @Override
    public boolean isNetworkOnline() {
        return mainNode.isOnline();
    }
}
