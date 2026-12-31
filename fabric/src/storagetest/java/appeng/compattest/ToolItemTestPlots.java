package appeng.compattest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;

import appeng.core.definitions.AEBlocks;
import appeng.hooks.AEToolItem;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.util.Platform;

/**
 * Mekanism Fabricated gives every item methods with the names of ours. A tool without its own version of one of them
 * would crash the game when used.
 */
@TestPlotClass
public final class ToolItemTestPlots {
    private ToolItemTestPlots() {
    }

    @TestPlot("mekanism_tool_items")
    public static void toolItems(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var pos = helper.absolutePos(BlockPos.ZERO);
            var player = Platform.getFakePlayer(helper.getLevel(), null);
            int tools = 0;
            for (var item : BuiltInRegistries.ITEM) {
                if (item instanceof AEToolItem tool) {
                    var stack = new ItemStack(item);
                    player.setItemInHand(InteractionHand.MAIN_HAND, stack);
                    try {
                        tool.onItemUseFirst(stack, new UseOnContext(helper.getLevel(), player,
                                InteractionHand.MAIN_HAND, stack,
                                new BlockHitResult(pos.getCenter(), Direction.UP, pos, false)));
                        tool.doesSneakBypassUse(stack, helper.getLevel(), pos, player);
                    } catch (IncompatibleClassChangeError e) {
                        helper.fail(BuiltInRegistries.ITEM.getKey(item) + ": " + e.getMessage());
                    }
                    tools++;
                }
            }
            player.getInventory().clearContent();
            helper.check(tools > 10, "no tools");
            helper.succeed();
        });
    }
}
