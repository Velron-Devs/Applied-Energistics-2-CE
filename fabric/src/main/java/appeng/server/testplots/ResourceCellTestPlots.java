package appeng.server.testplots;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import team.reborn.energy.api.EnergyStorage;
import team.reborn.energy.api.base.SimpleEnergyStorage;

import appeng.api.config.Actionable;
import appeng.api.inventories.InternalInventory;
import appeng.blockentity.networking.WirelessAccessPointBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ResourceCells;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.server.services.ChunkLoadingService;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * FABRIC: Tests for the resources that are connected to other mods in a different way than on NeoForge.
 */
@TestPlotClass
public final class ResourceCellTestPlots {
    private static final long CAPACITY = 100_000;
    private static final BlockPos INPUT = new BlockPos(0, 0, -1);
    private static final BlockPos OUTPUT = new BlockPos(0, 0, 1);

    private ResourceCellTestPlots() {
    }

    /**
     * Makes emerald blocks hold energy, since AE2 has no block that can be both filled and emptied. This is only
     * initialized when a plot with batteries is created, before the buses look for the energy.
     */
    private static final class Batteries {
        private static final Map<GlobalPos, SimpleEnergyStorage> STORAGES = new ConcurrentHashMap<>();

        static {
            EnergyStorage.SIDED.registerForBlocks((level, pos, state, be, side) -> get(level, pos),
                    Blocks.EMERALD_BLOCK);
        }

        static void place(PlotBuilder plot, BlockPos pos) {
            plot.block(pos, Blocks.EMERALD_BLOCK);
        }

        static SimpleEnergyStorage get(Level level, BlockPos pos) {
            return STORAGES.computeIfAbsent(GlobalPos.of(level.dimension(), pos.immutable()),
                    p -> new SimpleEnergyStorage(CAPACITY, CAPACITY, CAPACITY));
        }
    }

    private static SimpleEnergyStorage battery(PlotTestHelper helper, BlockPos pos) {
        return Batteries.get(helper.getLevel(), helper.absolutePos(pos));
    }

    private static void drive(PlotBuilder plot, ResourceType resource) {
        plot.creativeEnergyCell("1 -1 0");
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource() == resource) {
                    drive.getInternalInventory().addItems(cell.cell().stack());
                    break;
                }
            }
        });
    }

    @TestPlot("energy_import_and_export")
    public static void energyImportAndExport(PlotBuilder plot) {
        drive(plot, ResourceType.ENERGY);
        plot.cable("0 0 0")
                .part(Direction.NORTH, AEParts.IMPORT_BUS)
                .part(Direction.SOUTH, AEParts.EXPORT_BUS, bus -> {
                    bus.getConfig().addFilter(ResourceType.ENERGY.key());
                });
        Batteries.place(plot, INPUT);
        Batteries.place(plot, OUTPUT);
        plot.test(helper -> {
            battery(helper, INPUT).amount = 5000;
            battery(helper, OUTPUT).amount = 0;
            helper.succeedWhen(() -> {
                helper.assertEquals(INPUT, 0L, battery(helper, INPUT).amount);
                helper.assertEquals(OUTPUT, 5000L, battery(helper, OUTPUT).amount);
            });
        });
    }

    @TestPlot("energy_storage_bus")
    public static void energyStorageBus(PlotBuilder plot) {
        plot.creativeEnergyCell("1 0 0");
        plot.cable("0 0 0").part(Direction.NORTH, AEParts.STORAGE_BUS);
        Batteries.place(plot, INPUT);
        plot.test(helper -> {
            battery(helper, INPUT).amount = 5000;
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertNetworkContains(BlockPos.ZERO, ResourceType.ENERGY.key()))
                    .thenExecute(() -> {
                        var storage = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory();
                        var key = ResourceType.ENERGY.key();
                        var source = new BaseActionSource();
                        helper.assertEquals(INPUT, 5000L, storage.getAvailableStacks().get(key));
                        helper.assertEquals(INPUT, 2000L, storage.extract(key, 2000, Actionable.SIMULATE, source));
                        helper.assertEquals(INPUT, 5000L, battery(helper, INPUT).amount);
                        helper.assertEquals(INPUT, 2000L, storage.extract(key, 2000, Actionable.MODULATE, source));
                        helper.assertEquals(INPUT, 500L, storage.insert(key, 500, Actionable.MODULATE, source));
                        helper.assertEquals(INPUT, 3500L, battery(helper, INPUT).amount);
                    })
                    .thenSucceed();
        });
    }

    /**
     * An access point with an infinite range card keeps its network loaded, until the card is taken out.
     */
    @TestPlot("wireless_chunk_loading")
    public static void wirelessChunkLoading(PlotBuilder plot) {
        plot.creativeEnergyCell("0 0 0");
// Its back is towards the energy cell
        plot.blockState("0 1 0", AEBlocks.WIRELESS_ACCESS_POINT.block().defaultBlockState()
                .setValue(BlockStateProperties.FACING, Direction.UP));
        plot.test(helper -> {
            var pos = new BlockPos(0, 1, 0);
            helper.startSequence()
                    .thenWaitUntil(helper::checkAllInitialized)
                    .thenExecute(() -> {
                        helper.check(!isChunkLoaded(helper, pos), "should not load its chunk without a card", pos);
                        cards(helper, pos).setItemDirect(WirelessAccessPointBlockEntity.CARD_SLOT,
                                AEItems.INFINITE_RANGE_CARD.stack());
                    })
                    .thenWaitUntil(() -> helper.check(isChunkLoaded(helper, pos), "should load its chunk", pos))
                    .thenExecute(() -> {
                        // As after a restart
                        ChunkLoadingService.getInstance().validateTickets(helper.getLevel());
                        helper.check(isChunkLoaded(helper, pos), "should keep its chunk loaded", pos);
                        cards(helper, pos).setItemDirect(WirelessAccessPointBlockEntity.CARD_SLOT, ItemStack.EMPTY);
                    })
                    .thenWaitUntil(() -> helper.check(!isChunkLoaded(helper, pos), "should release its chunk", pos))
                    .thenSucceed();
        });
    }

    private static InternalInventory cards(PlotTestHelper helper, BlockPos pos) {
        return ((WirelessAccessPointBlockEntity) helper.getBlockEntity(pos)).getInternalInventory();
    }

    private static boolean isChunkLoaded(PlotTestHelper helper, BlockPos pos) {
        var chunk = new ChunkPos(helper.absolutePos(pos));
        return ChunkLoadingService.getInstance().isChunkForced(helper.getLevel(), chunk.x, chunk.z);
    }
}
