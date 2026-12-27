package appeng.server.testplots;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.properties.RedstoneSide;

import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * How vanilla blocks treat AE2's blocks, for which every mod loader has its own hooks.
 */
@TestPlotClass
public final class VanillaInteractionTestPlots {
    private VanillaInteractionTestPlots() {
    }

    @TestPlot("piston_breaks_budding_quartz")
    public static void pistonBreaksBuddingQuartz(PlotBuilder plot) {
        plot.blockState("0 0 0", Blocks.PISTON.defaultBlockState().setValue(DirectionalBlock.FACING, Direction.EAST));
        plot.block("1 0 0", AEBlocks.FLAWLESS_BUDDING_QUARTZ);
        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> helper.setBlock(BlockPos.ZERO.above(), Blocks.REDSTONE_BLOCK))
                .thenWaitUntil(() -> helper.assertBlockPresent(Blocks.PISTON_HEAD, new BlockPos(1, 0, 0)))
                .thenExecute(() -> helper.assertBlockNotPresent(AEBlocks.FLAWLESS_BUDDING_QUARTZ.block(),
                        new BlockPos(2, 0, 0)))
                .thenSucceed());
    }

    @TestPlot("redstone_connects_to_parts")
    public static void redstoneConnectsToParts(PlotBuilder plot) {
        plot.block("[-1,1] -1 0", Blocks.STONE);
        plot.cable("0 0 0").part(Direction.EAST, AEParts.LEVEL_EMITTER).part(Direction.WEST, AEParts.TERMINAL);
        plot.test(helper -> {
            var east = new BlockPos(1, 0, 0);
            var west = new BlockPos(-1, 0, 0);
            helper.startSequence()
                    .thenIdle(5)
                    .thenExecute(() -> {
                        helper.check(connects(helper, east), "should connect to the level emitter", east);
                        helper.check(!connects(helper, west), "should not connect to the terminal", west);
                    })
                    .thenSucceed();
        });
    }

    /**
     * With a connection, the dust is a line. Without any, it is a cross.
     */
    private static boolean connects(PlotTestHelper helper, BlockPos pos) {
        var cross = Blocks.REDSTONE_WIRE.defaultBlockState()
                .setValue(RedStoneWireBlock.NORTH, RedstoneSide.SIDE)
                .setValue(RedStoneWireBlock.EAST, RedstoneSide.SIDE)
                .setValue(RedStoneWireBlock.SOUTH, RedstoneSide.SIDE)
                .setValue(RedStoneWireBlock.WEST, RedstoneSide.SIDE);
        var state = Block.updateFromNeighbourShapes(cross, helper.getLevel(), helper.absolutePos(pos));
        return !state.getValue(RedStoneWireBlock.NORTH).isConnected();
    }
}
