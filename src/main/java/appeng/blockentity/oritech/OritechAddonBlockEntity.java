/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.block.blocks.addons.MachineAddonBlock;
import rearth.oritech.block.entity.addons.AddonBlockEntity;
import rearth.oritech.util.MachineAddonController;

import appeng.api.integrations.oritech.MachinePushSource;
import appeng.api.integrations.oritech.OritechMachineLink;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IManagedGridNode;
import appeng.api.util.AECableType;
import appeng.me.helpers.BlockEntityNodeListener;
import appeng.me.helpers.IGridConnectedBlockEntity;

/**
 * An Oritech machine addon with a grid node. It cannot extend AE2's networked block entity, so it manages the node
 * itself.
 */
public abstract class OritechAddonBlockEntity extends AddonBlockEntity
        implements IGridConnectedBlockEntity, MachinePushSource {

    private static final String NODE_TAG = "oritech_node";

    private final IManagedGridNode mainNode;

    protected OritechAddonBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        BlockEntityNodeListener<OritechAddonBlockEntity> listener = new BlockEntityNodeListener<>() {
            @Override
            public void onGridChanged(OritechAddonBlockEntity owner, IGridNode node) {
                owner.onGridChanged();
            }
        };
        this.mainNode = GridHelper.createManagedNode(this, listener)
                .setVisualRepresentation(state.getBlock())
                .setTagName(NODE_TAG);
    }

    protected void onGridChanged() {
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
    }

    public abstract void serverTick();

    @Override
    public final IManagedGridNode getMainNode() {
        return mainNode;
    }

    @Override
    public void saveChanges() {
        setChanged();
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.SMART;
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        GridHelper.onFirstTick(this, be -> be.mainNode.create(be.getLevel(), be.getBlockPos()));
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

    /** The machine which claimed this block as its addon. */
    @Nullable
    public MachineAddonController getAddonMachine() {
        if (isRemoved() || level == null || !getBlockState().getValue(MachineAddonBlock.ADDON_USED)
                || !level.hasChunkAt(getControllerPos())) {
            return null;
        }
        return level.getBlockEntity(getControllerPos()) instanceof MachineAddonController machine
                && machine.getConnectedAddons().contains(worldPosition) ? machine : null;
    }

    /** The machine this block works for. */
    @Nullable
    public MachineAddonController getMachine() {
        return getAddonMachine();
    }

    public boolean isAttachedToMachine() {
        return getMachine() != null;
    }

    @Override
    @Nullable
    public OritechMachineLink getMachineLink() {
        var machine = getMachine();
        return machine == null ? null : OritechMachineLink.resolve(level, machine.getPosForAddon());
    }

    @Override
    public boolean spendMachineEnergy(long cost) {
        if (cost <= 0) {
            return true;
        }
        var machine = getMachine();
        var storage = machine == null ? null : machine.getStorageForAddon();
        if (storage == null || storage.amount < cost) {
            return false;
        }
        // extract() is limited by the output rate, which is zero for most machines
        storage.amount -= cost;
        if (machine instanceof BlockEntity entity) {
            entity.setChanged();
        }
        return true;
    }

    @Override
    public boolean hasMachineEnergy(long cost) {
        var machine = getMachine();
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
