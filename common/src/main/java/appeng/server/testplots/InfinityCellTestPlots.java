package appeng.server.testplots;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageCells;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.infinity.InfinityCells;
import appeng.items.storage.infinity.InfinityCellType;
import appeng.server.testworld.PlotBuilder;

@TestPlotClass
public final class InfinityCellTestPlots {
    private InfinityCellTestPlots() {
    }

    /**
     * What a cell supplies never runs out nor piles up, also with two cells of the same kind, and other items go to the
     * other cells.
     */
    @TestPlot("infinity_cells")
    public static void infinityCells(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.blockEntity(BlockPos.ZERO, AEBlocks.DRIVE, drive -> {
            var cells = drive.getInternalInventory();
            cells.addItems(AEItems.ITEM_CELL_1K.stack());
            InfinityCells.cells().forEach((type, cell) -> {
                if (type.name().equals("water") || type.name().equals("lava")) {
                    cells.addItems(cell.stack());
                } else if (type.name().equals("cobblestone")) {
                    cells.addItems(cell.stack());
                    cells.addItems(cell.stack());
                }
            });
        });

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var inventory = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory();
                    var source = IActionSource.empty();
                    var cobblestone = AEItemKey.of(Items.COBBLESTONE);
                    var water = AEFluidKey.of(Fluids.WATER);

                    helper.check(inventory.extract(cobblestone, 1_000_000_000_000L, Actionable.MODULATE,
                            source) == 1_000_000_000_000L, "cobblestone ran out");
                    helper.check(inventory.extract(water, 5000, Actionable.MODULATE, source) == 5000,
                            "water ran out");
                    helper.check(inventory.insert(cobblestone, 100_000, Actionable.MODULATE, source) == 100_000,
                            "cobblestone refused");
                    helper.check(inventory.insert(AEItemKey.of(Items.STICK), 10, Actionable.MODULATE, source) == 10,
                            "sticks refused");

                    var stacks = inventory.getAvailableStacks();
                    helper.check(stacks.get(cobblestone) == 2L * Integer.MAX_VALUE, "wrong cobblestone count");
                    helper.check(stacks.get(water) == Integer.MAX_VALUE, "wrong water count");
                    helper.check(stacks.get(AEItemKey.of(Items.STICK)) == 10, "wrong stick count");

                    var drive = (DriveBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
                    var cell = StorageCells.getCellInventory(drive.getInternalInventory().getStackInSlot(0), null);
                    helper.check(cell.getAvailableStacks().get(cobblestone) == 0, "cobblestone in the normal cell");
                })
                .thenSucceed());
    }

    /**
     * Every cell whose mod is there has a content, and the content is what its id says.
     */
    @TestPlot("infinity_cell_contents")
    public static void contents(PlotBuilder plot) {
        plot.test(helper -> {
            for (var type : InfinityCellType.ALL) {
                var cell = InfinityCells.cells().get(type);
                helper.check(cell != null || type.requiredMod() != null, "no item for " + type.name());
                if (cell != null) {
                    var content = cell.get().content();
                    helper.check(content != null && content.getId().equals(type.content()),
                            "wrong content of " + type.name() + ": " + content);
                    helper.check(StorageCells.getCellInventory(cell.stack(), null) != null,
                            type.name() + " is no cell");
                }
            }
            helper.succeed();
        });
    }

    /**
     * To look at: one drive with every kind of cell.
     */
    @TestPlot("infinity_cell_drives")
    public static void drives(PlotBuilder plot) {
        var cells = InfinityCells.cells().values().stream().toList();
        for (int i = 0; i * 10 < cells.size(); i++) {
            var first = i * 10;
            plot.creativeEnergyCell(new BlockPos(i, -1, 0));
            plot.blockEntity(new BlockPos(i, 0, 0), AEBlocks.DRIVE, drive -> {
                for (var cell : cells.subList(first, Math.min(first + 10, cells.size()))) {
                    drive.getInternalInventory().addItems(cell.stack());
                }
            });
        }
    }
}
