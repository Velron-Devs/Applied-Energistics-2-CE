/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.util.MachineAddonController;

import appeng.api.integrations.oritech.OritechConfig;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridMultiblock;
import appeng.api.networking.IGridNode;
import appeng.block.oritech.MEDockBlock;
import appeng.core.definitions.AEOritechBlocks;

/**
 * The only node of a machine which cables can connect to. The addons join its multiblock group, so that all of them
 * together use one channel.
 */
public class MEDockBlockEntity extends OritechAddonBlockEntity implements IGridMultiblock {

    public MEDockBlockEntity(BlockPos pos, BlockState state) {
        super(AEOritechBlocks.ME_DOCK_ENTITY.get(), pos, state);
        getMainNode()
                .setFlags(GridFlags.REQUIRE_CHANNEL, GridFlags.MULTIBLOCK)
                .setIdlePowerUsage(OritechConfig.dockIdlePower())
                .setInWorldNode(true)
                .addService(IGridMultiblock.class, this);
    }

    @Override
    public Iterator<IGridNode> getMultiblockNodes() {
        var nodes = new ArrayList<IGridNode>();
        if (getMainNode().getNode() != null) {
            nodes.add(getMainNode().getNode());
        }
        for (var addon : findGroupAddons()) {
            var node = addon.getMainNode().getNode();
            if (node != null) {
                nodes.add(node);
            }
        }
        return nodes.iterator();
    }

    /** Every provider and interface addon which has picked this dock. */
    public List<MEAddonBlockEntity> findGroupAddons() {
        var machine = getMachine();
        if (machine == null || level == null) {
            return List.of();
        }
        var candidates = new LinkedHashSet<BlockPos>(machine.getConnectedAddons());
        for (var direction : Direction.values()) {
            candidates.add(worldPosition.relative(direction));
        }
        var result = new ArrayList<MEAddonBlockEntity>();
        for (var pos : candidates) {
            if (level.hasChunkAt(pos) && level.getBlockEntity(pos) instanceof MEAddonBlockEntity addon
                    && addon.getDock() == this) {
                result.add(addon);
            }
        }
        return result;
    }

    /**
     * The nearest dock of the machine. Not cached, because the dock and the addon have to agree whenever they are asked.
     */
    @Nullable
    static MEDockBlockEntity chooseDockFor(Level level, @Nullable MachineAddonController machine, BlockPos from) {
        if (machine == null) {
            return null;
        }
        MEDockBlockEntity best = null;
        for (var pos : machine.getConnectedAddons()) {
            if (!level.hasChunkAt(pos) || !(level.getBlockEntity(pos) instanceof MEDockBlockEntity dock)
                    || dock.getMachine() != machine) {
                continue;
            }
            if (best == null) {
                best = dock;
                continue;
            }
            var distance = Double.compare(pos.distSqr(from), best.getBlockPos().distSqr(from));
            if (distance < 0 || distance == 0 && pos.compareTo(best.getBlockPos()) < 0) {
                best = dock;
            }
        }
        return best;
    }

    public boolean isOnline() {
        return getMainNode().isActive();
    }

    @Override
    public void serverTick() {
        var online = getMachine() != null && getMainNode().isOnline();
        BlockState state = getBlockState();
        if (state.getValue(MEDockBlock.ONLINE) != online) {
            level.setBlock(worldPosition, state.setValue(MEDockBlock.ONLINE, online), Block.UPDATE_CLIENTS);
        }
    }
}
