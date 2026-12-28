package appeng.server.testplots;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.StorageCells;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.helpers.StorageCapacityScanner;
import appeng.helpers.StorageCapacityScanner.Warning;
import appeng.server.testworld.PlotBuilder;

@TestPlotClass
public final class StorageWarningTestPlots {
    private static final int PERCENT = 10;

    private StorageWarningTestPlots() {
    }

    /**
     * A single cell, like the one of a portable cell.
     */
    @TestPlot("storage_warning_cells")
    public static void cells(PlotBuilder plot) {
        plot.test(helper -> {
            var items = AEKeyType.items();
            var stick = AEItemKey.of(Items.STICK);

            helper.check(scan(AEItems.ITEM_CELL_1K.stack()).isEmpty(), "empty cell");
            helper.check(scan(new ItemStack(Items.STICK)).isEmpty(), "no cell at all");

            // One type takes 8 of the 1024 bytes, the rest holds 8 sticks per byte
            helper.check(scan(filled(AEItems.ITEM_CELL_1K.stack(), stick, 900 * 8)).isEmpty(), "11% free");
            var bytes = scan(filled(AEItems.ITEM_CELL_1K.stack(), stick, 1000 * 8));
            helper.check(bytes.equals(List.of(new Warning(items, false, 1))), "bytes: " + bytes);
            var full = scan(filled(AEItems.ITEM_CELL_1K.stack(), stick, Integer.MAX_VALUE));
            helper.check(full.equals(List.of(new Warning(items, false, 0))), "full: " + full);

            var types = scan(manyTypes(AEItems.ITEM_CELL_1K.stack(), 60));
            helper.check(types.equals(List.of(new Warning(items, true, 4))), "types: " + types);

            // Typeless cells never run out of types
            var typeless = AEItems.TYPELESS_ITEM_CELL_1K.stack();
            helper.check(scan(manyTypes(typeless, 60)).isEmpty(), "types of a typeless cell");

            // Cells with a void card are meant to be full
            var voiding = AEItems.ITEM_CELL_1K.stack();
            AEItems.ITEM_CELL_1K.get().getUpgrades(voiding).addItems(AEItems.VOID_CARD.stack());
            helper.check(scan(filled(voiding, stick, Integer.MAX_VALUE)).isEmpty(), "voiding cell");
            helper.succeed();
        });
    }

    /**
     * The cells of the whole network count together, each kind of resource on its own. Also to look at: the terminal
     * warns when it is opened.
     */
    @TestPlot("storage_warning_network")
    public static void network(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.blockEntity(BlockPos.ZERO, AEBlocks.DRIVE, drive -> {
            var cells = drive.getInternalInventory();
            cells.addItems(filled(AEItems.ITEM_CELL_1K.stack(), AEItemKey.of(Items.STICK), Integer.MAX_VALUE));
            cells.addItems(filled(AEItems.FLUID_CELL_1K.stack(), AEFluidKey.of(Fluids.WATER), Integer.MAX_VALUE));
            cells.addItems(AEItems.FLUID_CELL_1K.stack());
        });
        plot.cable("1 0 0").part(Direction.NORTH, AEParts.TERMINAL);

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var warnings = StorageCapacityScanner.scan(helper.getGrid(BlockPos.ZERO), ItemStack.EMPTY, PERCENT);
                    helper.check(warnings.equals(List.of(new Warning(AEKeyType.items(), false, 0))),
                            "wrong warnings: " + warnings);
                })
                .thenSucceed());
    }

    private static List<Warning> scan(ItemStack cell) {
        return StorageCapacityScanner.scan(null, cell, PERCENT);
    }

    private static ItemStack filled(ItemStack cell, AEKey what, long amount) {
        StorageCells.getCellInventory(cell, null).insert(what, amount, Actionable.MODULATE, IActionSource.empty());
        return cell;
    }

    private static ItemStack manyTypes(ItemStack cell, int types) {
        BuiltInRegistries.ITEM.stream().filter(item -> item != Items.AIR).limit(types)
                .forEach(item -> filled(cell, AEItemKey.of(item), 1));
        return cell;
    }
}
