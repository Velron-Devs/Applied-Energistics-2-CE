/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.util.MachineAddonController;

import appeng.api.integrations.oritech.OritechConfig;
import appeng.api.integrations.oritech.TransferTimer;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridMultiblock;
import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.TickRateModulation;

/**
 * A provider or interface addon. Cables cannot see its node, it is connected to the node of a dock and joins the channel
 * group of that dock.
 */
public abstract class MEAddonBlockEntity extends OritechAddonBlockEntity implements IGridMultiblock {

    private final TransferTimer timer = new TransferTimer();
    private long dockCacheTick = Long.MIN_VALUE;
    @Nullable
    private MEDockBlockEntity cachedDock;

    protected MEAddonBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setInWorldNode(false).addService(IGridMultiblock.class, this);
    }

    /** The AE2 logic of the subclass replaces the flags, so this has to be called after creating it. */
    protected final void applyGroupFlags() {
        getMainNode()
                .setFlags(GridFlags.REQUIRE_CHANNEL, GridFlags.MULTIBLOCK)
                .setIdlePowerUsage(OritechConfig.addonIdlePower());
    }

    @Nullable
    public MEDockBlockEntity getDock() {
        if (level == null || isRemoved()) {
            return null;
        }
        var now = level.getGameTime();
        if (dockCacheTick != now || cachedDock != null && cachedDock.isRemoved()) {
            cachedDock = findDock();
            dockCacheTick = now;
        }
        return cachedDock;
    }

    @Nullable
    private MEDockBlockEntity findDock() {
        var ownMachine = getAddonMachine();
        MEDockBlockEntity adjacent = null;
        for (var direction : Direction.values()) {
            var pos = worldPosition.relative(direction);
            if (!level.hasChunkAt(pos) || !(level.getBlockEntity(pos) instanceof MEDockBlockEntity dock)) {
                continue;
            }
            var machine = dock.getMachine();
            if (machine == null || ownMachine != null && machine != ownMachine) {
                continue;
            }
            if (adjacent == null || pos.compareTo(adjacent.getBlockPos()) < 0) {
                adjacent = dock;
            }
        }
        return adjacent != null ? adjacent : MEDockBlockEntity.chooseDockFor(level, ownMachine, worldPosition);
    }

    @Override
    @Nullable
    public MachineAddonController getMachine() {
        var dock = getDock();
        return dock == null ? getAddonMachine() : dock.getMachine();
    }

    @Override
    public Iterator<IGridNode> getMultiblockNodes() {
        var dock = getDock();
        if (dock != null) {
            return dock.getMultiblockNodes();
        }
        var own = getMainNode().getNode();
        return own == null ? Collections.emptyIterator() : List.of(own).iterator();
    }

    /** Connects to the node of the chosen dock and drops every other connection. */
    private void syncDockConnection() {
        var node = getMainNode().getNode();
        if (node == null) {
            return;
        }
        var dock = getDock();
        var dockNode = dock == null ? null : dock.getMainNode().getNode();
        var linked = false;
        for (var connection : List.copyOf(node.getConnections())) {
            if (dockNode != null && connection.getOtherSide(node) == dockNode) {
                linked = true;
            } else {
                connection.destroy();
            }
        }
        if (dockNode != null && !linked) {
            GridHelper.createConnection(node, dockNode);
        }
    }

    @Override
    public boolean isNetworkOnline() {
        var node = getMainNode().getNode();
        var dock = getDock();
        return node != null && node.isActive() && dock != null && dock.isOnline()
                && node.getGrid() == dock.getMainNode().getGrid();
    }

    @Override
    public void serverTick() {
        syncDockConnection();
        timer.tick(this::transfer);
    }

    protected final void wakeTransfer() {
        timer.wake();
    }

    protected abstract TickRateModulation transfer();

    /** Opens the menu of the provider or interface. */
    public abstract void open(Player player);

    public abstract void addAdditionalDrops(List<ItemStack> drops);

    public abstract void clearLogicContent();

    @Override
    public void setControllerPos(BlockPos pos) {
        super.setControllerPos(pos);
        dockCacheTick = Long.MIN_VALUE;
        if (level != null && !level.isClientSide()) {
            syncDockConnection();
            wakeTransfer();
        }
    }
}
