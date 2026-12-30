package appeng.integration.modules.occultism.conclave;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import appeng.api.networking.IGrid;
import appeng.api.networking.ticking.IGridTickable;
import appeng.core.AppEng;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.me.helpers.IGridConnectedBlockEntity;

/**
 * Lets the machines next to the Pattern Providers of the network work a second time each tick.
 */
final class MarbasWorkshop {
    private static final TagKey<Block> IGNORED = TagKey.create(Registries.BLOCK, AppEng.makeId("marbas_ignores"));
    private static final int SEARCH_INTERVAL = 20;

    // Networks may share a machine, which is only sped up once. Only on the server thread.
    private static final Set<GlobalPos> DONE = new HashSet<>();
    private static int doneTick;

    private final Set<GlobalPos> machines = new LinkedHashSet<>();
    private int ticksUntilSearch;
    private int spedUp;

    int getSpedUp() {
        return spedUp;
    }

    void stop() {
        machines.clear();
        ticksUntilSearch = 0;
        spedUp = 0;
    }

    void tick(IGrid grid, ServerLevel level) {
        var server = level.getServer();
        if (--ticksUntilSearch <= 0) {
            ticksUntilSearch = SEARCH_INTERVAL;
            findMachines(grid);
        }
        if (doneTick != server.getTickCount()) {
            doneTick = server.getTickCount();
            DONE.clear();
        }
        spedUp = 0;
        for (var machine : machines) {
            var machineLevel = server.getLevel(machine.dimension());
            if (machineLevel != null && DONE.add(machine) && work(machineLevel, machine.pos())) {
                spedUp++;
            }
        }
    }

    private void findMachines(IGrid grid) {
        machines.clear();
        for (var node : grid.getNodes()) {
            if (node.getOwner() instanceof PatternProviderLogicHost provider) {
                var blockEntity = provider.getBlockEntity();
                for (var side : provider.getTargets()) {
                    machines.add(GlobalPos.of(node.getLevel().dimension(),
                            blockEntity.getBlockPos().relative(side)));
                }
            }
        }
    }

    private static boolean work(ServerLevel level, BlockPos pos) {
        if (!level.isLoaded(pos) || !level.shouldTickBlocksAt(pos)) {
            return false;
        }
        var machine = level.getBlockEntity(pos);
        return machine != null && !(machine instanceof PatternProviderLogicHost)
                && !(machine instanceof ConclaveThroneBlockEntity) && !machine.getBlockState().is(IGNORED)
                && tickAgain(level, machine);
    }

    @SuppressWarnings("unchecked")
    private static <T extends BlockEntity> boolean tickAgain(ServerLevel level, T machine) {
        // Machines of a network are ticked by it
        var node = machine instanceof IGridConnectedBlockEntity host ? host.getMainNode().getNode() : null;
        var tickable = node == null ? null : node.getService(IGridTickable.class);
        if (tickable != null) {
            if (node.isActive()) {
                tickable.tickingRequest(node, 1);
            }
            return node.isActive();
        }
        var ticker = machine.getBlockState().getTicker(level, (BlockEntityType<T>) machine.getType());
        if (ticker == null) {
            return false;
        }
        ticker.tick(level, machine.getBlockPos(), machine.getBlockState(), machine);
        return true;
    }
}
