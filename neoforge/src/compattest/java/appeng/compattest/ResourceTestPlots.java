package appeng.compattest;

import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;

import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.registry.BotaniaBlocks;

import appeng.api.config.Actionable;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ResourceCells;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Moves the resources of other mods between their blocks and the network.
 */
@TestPlotClass
public final class ResourceTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos INPUT = new BlockPos(0, 0, -1);
    private static final BlockPos OUTPUT = new BlockPos(0, 0, 1);
    private static final BlockPos DRIVE = new BlockPos(1, 0, 0);
    private static final int AMOUNT = 5000;

    private ResourceTestPlots() {
    }

    /**
     * A block that holds the resource of another mod.
     */
    private interface Container {
        Block block();

        long get(PlotTestHelper helper, BlockPos pos);

        void set(PlotTestHelper helper, BlockPos pos, int amount);
    }

    private static final class SourceJar implements Container {
        @Override
        public Block block() {
            return BlockRegistry.SOURCE_JAR.get();
        }

        @Override
        public long get(PlotTestHelper helper, BlockPos pos) {
            return helper.getCapability(pos, CapabilityRegistry.SOURCE_CAPABILITY, null).getSource();
        }

        @Override
        public void set(PlotTestHelper helper, BlockPos pos, int amount) {
            helper.getCapability(pos, CapabilityRegistry.SOURCE_CAPABILITY, null).setSource(amount);
        }
    }

    private static final class Pool implements Container {
        @Override
        public Block block() {
            return BotaniaBlocks.manaPool;
        }

        private static ManaPool pool(PlotTestHelper helper, BlockPos pos) {
            return (ManaPool) helper.getLevel().getBlockEntity(helper.absolutePos(pos));
        }

        @Override
        public long get(PlotTestHelper helper, BlockPos pos) {
            return pool(helper, pos).getCurrentMana();
        }

        @Override
        public void set(PlotTestHelper helper, BlockPos pos, int amount) {
            var pool = pool(helper, pos);
            pool.receiveMana(amount - pool.getCurrentMana());
        }
    }

    /**
     * Blood is a fluid in the world, so any tank will do.
     */
    private static final class BloodTank implements Container {
        @Override
        public Block block() {
            return AEBlocks.SKY_STONE_TANK.block();
        }

        @Override
        public long get(PlotTestHelper helper, BlockPos pos) {
            return helper.getCapability(pos, Capabilities.FluidHandler.BLOCK, null).getFluidInTank(0).getAmount();
        }

        @Override
        public void set(PlotTestHelper helper, BlockPos pos, int amount) {
            var tank = helper.getCapability(pos, Capabilities.FluidHandler.BLOCK, null);
            tank.drain(Integer.MAX_VALUE, FluidAction.EXECUTE);
            if (amount > 0) {
                var blood = BuiltInRegistries.FLUID
                        .get(ResourceLocation.fromNamespaceAndPath("neovitae", "essentia_vitae_source"));
                helper.assertEquals(pos, amount, tank.fill(new FluidStack(blood, amount), FluidAction.EXECUTE));
            }
        }
    }

    @TestPlotGenerator
    public static void resources(TestPlotCollection plots) {
        add(plots, ResourceType.SOURCE, new SourceJar(), true);
        add(plots, ResourceType.MANA, new Pool(), true);
        plots.add("compat_soul_cell_keeps_contents", plot -> cellKeepsContents(plot, ResourceType.SOUL));
        // They hold a fixed amount, however much is taken
        plots.add("compat_source_import_creative",
                plot -> importCreative(plot, ResourceType.SOURCE, BlockRegistry.CREATIVE_SOURCE_JAR.get()));
        plots.add("compat_mana_import_creative",
                plot -> importCreative(plot, ResourceType.MANA, BotaniaBlocks.creativePool));
        // Neo Vitae is not always there. Fluids have a storage bus of their own.
        if (ResourceType.BLOOD.isModLoaded()) {
            add(plots, ResourceType.BLOOD, new BloodTank(), false);
        }
    }

    private static void add(TestPlotCollection plots, ResourceType resource, Container container,
            boolean storageBus) {
        plots.add("compat_" + resource.id() + "_import_and_export",
                plot -> importAndExport(plot, resource, container));
        plots.add("compat_" + resource.id() + "_cell_keeps_contents", plot -> cellKeepsContents(plot, resource));
        if (storageBus) {
            plots.add("compat_" + resource.id() + "_storage_bus", plot -> storageBus(plot, resource, container));
        }
    }

    private static void drive(PlotBuilder plot, ResourceType resource) {
        plot.creativeEnergyCell("1 -1 0");
        plot.blockEntity(DRIVE, AEBlocks.DRIVE, drive -> {
            // All of them, since blocks can pass as holding the resource of another mod
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource() == resource || cell.resource().isModLoaded()) {
                    var slot = cell.resource() == resource ? 0 : 1 + cell.resource().ordinal();
                    drive.getInternalInventory().setItemDirect(slot, cell.cell().stack());
                }
            }
        });
    }

    private static void onlyHas(PlotTestHelper helper, ResourceType resource) {
        for (var entry : helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks()) {
            helper.assertEquals(CABLE, resource.key(), entry.getKey());
        }
    }

    private static long stored(PlotTestHelper helper, ResourceType resource) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(resource.key());
    }

    /**
     * Everything ends up on the other side, and on no tick there is more or less of it than at the start.
     */
    private static void importAndExport(PlotBuilder plot, ResourceType resource, Container container) {
        drive(plot, resource);
        plot.cable(CABLE)
                .part(Direction.NORTH, AEParts.IMPORT_BUS)
                .part(Direction.SOUTH, AEParts.EXPORT_BUS, bus -> bus.getConfig().addFilter(resource.key()));
        plot.block(INPUT, container.block());
        plot.block(OUTPUT, container.block());
        plot.test(helper -> {
            container.set(helper, INPUT, AMOUNT);
            helper.onEachTick(() -> helper.assertEquals(CABLE, (long) AMOUNT, container.get(helper, INPUT)
                    + container.get(helper, OUTPUT) + stored(helper, resource)));
            helper.succeedWhen(() -> {
                helper.assertEquals(INPUT, 0L, container.get(helper, INPUT));
                helper.assertEquals(OUTPUT, (long) AMOUNT, container.get(helper, OUTPUT));
            });
        }).maxTicks(1000);
    }

    private static void importCreative(PlotBuilder plot, ResourceType resource, Block block) {
        drive(plot, resource);
        plot.cable(CABLE).part(Direction.NORTH, AEParts.IMPORT_BUS);
        plot.block(INPUT, block);
        plot.test(helper -> {
            helper.onEachTick(() -> onlyHas(helper, resource));
            helper.succeedWhen(() -> helper.assertNetworkContains(CABLE, resource.key()));
        });
    }

    private static void storageBus(PlotBuilder plot, ResourceType resource, Container container) {
        plot.creativeEnergyCell("1 0 0");
        plot.cable(CABLE).part(Direction.NORTH, AEParts.STORAGE_BUS);
        plot.block(INPUT, container.block());
        plot.test(helper -> {
            container.set(helper, INPUT, AMOUNT);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertNetworkContains(CABLE, resource.key()))
                    .thenExecute(() -> onlyHas(helper, resource))
                    .thenExecute(() -> {
                        var storage = helper.getGrid(CABLE).getStorageService().getInventory();
                        var key = resource.key();
                        var source = new BaseActionSource();
                        helper.assertEquals(INPUT, 1000L, storage.extract(key, 1000, Actionable.SIMULATE, source));
                        helper.assertEquals(INPUT, (long) AMOUNT, container.get(helper, INPUT));
                        long taken = storage.extract(key, 1000, Actionable.MODULATE, source);
                        helper.assertEquals(INPUT, 1000L, taken);
                        long put = storage.insert(key, 500, Actionable.MODULATE, source);
                        helper.assertEquals(INPUT, 500L, put);
                        helper.assertEquals(INPUT, AMOUNT - 500L, container.get(helper, INPUT));
                    })
                    .thenSucceed();
        });
    }

    /**
     * Takes the cell out, saves and loads it as the world does, and puts it back.
     */
    private static void cellKeepsContents(PlotBuilder plot, ResourceType resource) {
        drive(plot, resource);
        plot.cable(CABLE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    helper.assertEquals(DRIVE, (long) AMOUNT, helper.getGrid(CABLE).getStorageService().getInventory()
                            .insert(resource.key(), AMOUNT, Actionable.MODULATE, new BaseActionSource()));
                    var cells = ((DriveBlockEntity) helper.getBlockEntity(DRIVE)).getInternalInventory();
                    var cell = cells.extractItem(0, 1, false);
                    helper.assertEquals(DRIVE, 0L, stored(helper, resource));
                    var registries = helper.getLevel().registryAccess();
                    cells.setItemDirect(0, ItemStack.parse(registries, cell.save(registries)).orElseThrow());
                })
                .thenWaitUntil(() -> helper.assertEquals(DRIVE, (long) AMOUNT, stored(helper, resource)))
                .thenSucceed());
    }
}
