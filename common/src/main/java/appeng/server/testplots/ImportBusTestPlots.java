package appeng.server.testplots;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.server.testworld.PlotBuilder;

@TestPlotClass
public final class ImportBusTestPlots {
    private ImportBusTestPlots() {
    }

    /**
     * An import bus uses all of its operations, even if every slot holds something else.
     */
    @TestPlot("import_bus_different_items")
    public static void differentItems(PlotBuilder plot) {
        var chest = new BlockPos(0, 0, -1);
        plot.creativeEnergyCell("0 -1 0");
        plot.cable("0 0 0").part(Direction.NORTH, AEParts.IMPORT_BUS, bus -> {
            for (int i = 0; i < 4; i++) {
                bus.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
            }
        });
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
        });
        plot.chest("0 0 -1", new ItemStack(Items.STICK), new ItemStack(Items.APPLE), new ItemStack(Items.STONE),
                new ItemStack(Items.DIRT), new ItemStack(Items.COAL), new ItemStack(Items.FLINT));
        plot.test(helper -> {
            var left = new int[1];
            helper.startSequence()
                    // The first time that the bus does something, it has to take everything
                    .thenWaitUntil(() -> {
                        left[0] = 0;
                        var inv = (ChestBlockEntity) helper.getBlockEntity(chest);
                        for (int i = 0; i < inv.getContainerSize(); i++) {
                            left[0] += inv.getItem(i).getCount();
                        }
                        helper.check(left[0] < 6, "nothing was imported yet", chest);
                    })
                    .thenExecute(() -> {
                        helper.check(left[0] == 0, left[0] + " items were left in the chest", chest);
                        helper.assertNetworkContains(BlockPos.ZERO, Items.FLINT);
                    })
                    .thenSucceed();
        });
    }
}
