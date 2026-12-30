package appeng.compattest;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;

import rearth.oritech.block.base.entity.MachineBlockEntity;
import rearth.oritech.block.entity.processing.CentrifugeBlockEntity;
import rearth.oritech.util.Geometry;
import rearth.oritech.util.MachineAddonController;
import rearth.oritech.util.MultiblockMachineController;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.OritechBlockType;
import appeng.integration.modules.oritech.MEAddonBlock;
import appeng.integration.modules.oritech.MEDockBlockEntity;
import appeng.integration.modules.oritech.MEInterfaceAddonBlockEntity;
import appeng.integration.modules.oritech.MEInterfaceCoreBlockEntity;
import appeng.integration.modules.oritech.MEPatternCoreBlockEntity;
import appeng.integration.modules.oritech.MEPatternProviderAddonBlockEntity;
import appeng.integration.modules.oritech.OritechContent;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * The ME dock, addons and cores, on real machines of Oritech.
 */
@TestPlotClass
public final class OritechTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos DOCK = new BlockPos(0, 0, 1);
    private static final BlockPos ADDON = DOCK.above();
    private static final BlockPos MACHINE = new BlockPos(0, 0, 2);
    private static final BlockPos CORE = MACHINE.above();

    private OritechTestPlots() {
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("oritech", path);
    }

    private static Block block(String path) {
        return BuiltInRegistries.BLOCK.getOptional(id(path)).orElseThrow();
    }

    private static Item item(String path) {
        return BuiltInRegistries.ITEM.getOptional(id(path)).orElseThrow();
    }

    private static void network(PlotBuilder plot) {
        plot.block("[-3,3] -1 [-1,6]", Blocks.STONE);
        plot.cable(CABLE);
        plot.creativeEnergyCell(CABLE.north());
        plot.block(CABLE.west(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.blockEntity(CABLE.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(AEItems.FLUID_CELL_64K.stack());
        });
    }

    /** Full of energy, and turned so that its first place for addons is where the dock is. */
    private static MachineBlockEntity placeMachine(PlotTestHelper helper, String name) {
        for (var facing : Direction.Plane.HORIZONTAL) {
            helper.setBlock(MACHINE, block(name).defaultBlockState()
                    .setValue(BlockStateProperties.HORIZONTAL_FACING, facing));
            var machine = helper.<MachineBlockEntity>getBlockEntity(MACHINE);
            var slot = ((MachineAddonController) machine).getAddonSlots().getFirst();
            if (worldPos(helper, machine, slot).equals(helper.absolutePos(DOCK))) {
                machine.setEnergyStored(machine.getDefaultCapacity());
                return machine;
            }
        }
        helper.fail("no place for the dock");
        throw new AssertionError();
    }

    private static BlockPos worldPos(PlotTestHelper helper, MachineBlockEntity machine, Vec3i offset) {
        return new BlockPos(Geometry.offsetToWorldPosition(
                ((MachineAddonController) machine).getFacingForAddon(), offset, helper.absolutePos(MACHINE)));
    }

    private static void placeAddon(PlotTestHelper helper, Block addon) {
        helper.setBlock(DOCK, OritechContent.ME_DOCK.block());
        helper.setBlock(ADDON, addon.defaultBlockState().setValue(MEAddonBlock.ORIENTATION, Direction.UP));
        helper.<MEDockBlockEntity>getBlockEntity(DOCK);
        ((MachineAddonController) helper.<MachineBlockEntity>getBlockEntity(MACHINE)).initAddons();
    }

    /** With the given core above the machine, where a cable reaches it. */
    private static void placeMultiblock(PlotTestHelper helper, String name, Block core) {
        var machine = placeMachine(helper, name);
        var multiblock = (MultiblockMachineController) machine;
        for (var offset : multiblock.getCorePositions()) {
            var pos = worldPos(helper, machine, offset).subtract(helper.absolutePos(BlockPos.ZERO));
            helper.setBlock(pos, pos.equals(CORE) ? core : block("machine_core_5"));
        }
        helper.check(multiblock.initMultiblock(helper.getBlockState(MACHINE)), "not formed");
    }

    private static void insert(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(CABLE, amount, helper.getGrid(CABLE).getStorageService().getInventory().insert(what, amount,
                Actionable.MODULATE, new BaseActionSource()));
    }

    private static void assertDropped(PlotTestHelper helper, Item item) {
        helper.check(
                helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(helper.absolutePos(ADDON)).inflate(3),
                        entity -> entity.getItem().is(item)).size() == 1,
                "not dropped: " + item);
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static GenericStack stack(Item item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    /** The provider pushes through the dock, and both use one channel. */
    @TestPlot("oritech_pattern_provider_addon")
    public static void patternAddon(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            var sand = AEItemKey.of(Items.SAND);
            var job = new TestCraftingJob(helper, CABLE, sand, 4);
            helper.startSequence()
                    .thenExecute(() -> {
                        placeMachine(helper, "pulverizer_block");
                        placeAddon(helper, OritechContent.ME_PATTERN_PROVIDER_ADDON.block());
                    })
                    .thenWaitUntil(() -> {
                        helper.assertGridOnline(CABLE);
                        helper.check(helper.<MEPatternProviderAddonBlockEntity>getBlockEntity(ADDON).isNetworkOnline(),
                                "addon offline");
                    })
                    .thenExecute(() -> {
                        // The drive, the crafting storage, and the dock with its addon
                        helper.assertEquals(DOCK, 3, helper.getGrid(CABLE).getPathingService().getUsedChannels());
                        var provider = helper.<MEPatternProviderAddonBlockEntity>getBlockEntity(ADDON);
                        provider.getLogic().getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                                List.of(stack(Items.GRAVEL, 1)), List.of(stack(Items.SAND, 1))));
                        provider.getLogic().updatePatterns();
                        insert(helper, AEItemKey.of(Items.GRAVEL), 4);
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> {
                        helper.check(stored(helper, sand) >= 4, "sand: " + stored(helper, sand));
                        helper.assertEquals(CABLE, 0L, stored(helper, AEItemKey.of(Items.GRAVEL)));
                    })
                    .thenExecute(() -> {
                        // The pattern comes out of a broken provider
                        helper.getLevel().destroyBlock(helper.absolutePos(ADDON), true);
                        assertDropped(helper, AEItems.PROCESSING_PATTERN.asItem());
                        assertDropped(helper, OritechContent.ME_PATTERN_PROVIDER_ADDON.asItem());
                        helper.assertEquals(DOCK, 1, ((MachineAddonController) helper
                                .<MachineBlockEntity>getBlockEntity(MACHINE)).getConnectedAddons().size());
                    })
                    .thenSucceed();
        }).maxTicks(1500);
    }

    /** Keeps the machine supplied, and leaves the results there when told to. */
    @TestPlot("oritech_interface_addon")
    public static void interfaceAddon(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            var gravel = AEItemKey.of(Items.GRAVEL);
            var sand = AEItemKey.of(Items.SAND);
            helper.startSequence()
                    .thenExecute(() -> {
                        placeMachine(helper, "pulverizer_block");
                        placeAddon(helper, OritechContent.ME_INTERFACE_ADDON.block());
                    })
                    .thenWaitUntil(() -> {
                        helper.assertGridOnline(CABLE);
                        helper.check(helper.<MEInterfaceAddonBlockEntity>getBlockEntity(ADDON).isNetworkOnline(),
                                "addon offline");
                    })
                    .thenExecute(() -> {
                        insert(helper, gravel, 3);
                        var addon = helper.<MEInterfaceAddonBlockEntity>getBlockEntity(ADDON);
                        helper.check(addon.isAutoReturn(), "results stay by default");
                        addon.getInterfaceLogic().getConfig().setStack(0, stack(Items.GRAVEL, 1));
                    })
                    .thenWaitUntil(() -> helper.check(stored(helper, sand) >= 3, "sand: " + stored(helper, sand)))
                    .thenExecute(() -> {
                        helper.<MEInterfaceAddonBlockEntity>getBlockEntity(ADDON).toggleAutoReturn();
                        insert(helper, gravel, 1);
                    })
                    .thenWaitUntil(() -> helper.check(
                            helper.<MachineBlockEntity>getBlockEntity(MACHINE).inventory.getItem(1).is(Items.SAND),
                            "no result in the machine"))
                    .thenIdle(60)
                    .thenExecute(() -> {
                        helper.check(
                                helper.<MachineBlockEntity>getBlockEntity(MACHINE).inventory.getItem(1).is(Items.SAND),
                                "the result was taken");
                        helper.assertEquals(CABLE, 0L, stored(helper, gravel));
                    })
                    .thenSucceed();
        }).maxTicks(1500);
    }

    /** A pattern provider inside a machine of several blocks, with two different inputs. */
    @TestPlot("oritech_pattern_core")
    public static void patternCore(PlotBuilder plot) {
        network(plot);
        plot.cable("0 1 [0,1]");
        plot.test(helper -> {
            var electrum = AEItemKey.of(item("electrum_ingot"));
            var job = new TestCraftingJob(helper, CABLE, electrum, 3);
            helper.startSequence()
                    .thenExecute(() -> placeMultiblock(helper, "foundry_block", OritechContent.ME_PATTERN_CORE.block()))
                    .thenWaitUntil(() -> {
                        helper.assertGridOnline(CABLE);
                        var core = helper.<MEPatternCoreBlockEntity>getBlockEntity(CORE);
                        helper.check(core.isNetworkOnline(), "core offline");
                        helper.check(core.getMainNode().getGrid() == helper.getGrid(CABLE), "core has its own network");
                    })
                    .thenExecute(() -> {
                        var core = helper.<MEPatternCoreBlockEntity>getBlockEntity(CORE);
                        core.getLogic().getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                                List.of(stack(Items.GOLD_INGOT, 1), stack(Items.REDSTONE, 1)),
                                List.of(new GenericStack(electrum, 1))));
                        core.getLogic().updatePatterns();
                        insert(helper, AEItemKey.of(Items.GOLD_INGOT), 3);
                        insert(helper, AEItemKey.of(Items.REDSTONE), 3);
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> helper.assertEquals(CABLE, 3L, stored(helper, electrum)))
                    .thenExecute(() -> helper.assertEquals(CABLE, 0L, stored(helper, AEItemKey.of(Items.GOLD_INGOT))))
                    .thenSucceed();
        }).maxTicks(1500);
    }

    /** Fluids go in and out as well, in the units of the loader. */
    @TestPlot("oritech_interface_core_fluids")
    public static void interfaceCore(PlotBuilder plot) {
        network(plot);
        plot.cable("0 1 [0,1]");
        plot.test(helper -> {
            var water = AEFluidKey.of(Fluids.WATER);
            var biofuel = AEFluidKey.of(BuiltInRegistries.FLUID.get(id("still_biofuel")));
            var biomass = AEItemKey.of(item("biomass"));
            helper.startSequence()
                    .thenExecute(() -> {
                        placeMultiblock(helper, "centrifuge_block", OritechContent.ME_INTERFACE_CORE.block());
                        helper.setBlock(DOCK, block("machine_fluid_addon"));
                        var machine = helper.<CentrifugeBlockEntity>getBlockEntity(MACHINE);
                        machine.initAddons();
                        helper.check(machine.hasFluidAddon, "no tank");
                    })
                    .thenWaitUntil(() -> {
                        helper.assertGridOnline(CABLE);
                        helper.check(helper.<MEInterfaceCoreBlockEntity>getBlockEntity(CORE).isNetworkOnline(),
                                "core offline");
                    })
                    .thenExecute(() -> {
                        insert(helper, water, AEFluidKey.AMOUNT_BUCKET);
                        insert(helper, biomass, 4);
                        var config = helper.<MEInterfaceCoreBlockEntity>getBlockEntity(CORE).getInterfaceLogic()
                                .getConfig();
                        config.setStack(0, new GenericStack(water, AEFluidKey.AMOUNT_BUCKET));
                        config.setStack(1, new GenericStack(biomass, 4));
                    })
                    // A quarter of a bucket of water makes a tenth of biofuel
                    .thenWaitUntil(() -> helper.assertEquals(CABLE, 4L * AEFluidKey.AMOUNT_BUCKET / 10,
                            stored(helper, biofuel)))
                    .thenExecute(() -> {
                        helper.assertEquals(CABLE, 0L, stored(helper, water));
                        helper.assertEquals(CABLE, 0L, stored(helper, biomass));
                    })
                    .thenSucceed();
        }).maxTicks(1500);
    }

    /** A combined addon stops Oritech from looking for more addons, but ours stay connected. */
    @TestPlot("oritech_combined_addon")
    public static void combinedAddon(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            helper.startSequence()
                    .thenExecute(() -> {
                        placeMachine(helper, "pulverizer_block");
                        helper.setBlock(DOCK.east(), block("machine_combi_addon"));
                        placeAddon(helper, OritechContent.ME_INTERFACE_ADDON.block());
                        var connected = ((MachineAddonController) helper.<MachineBlockEntity>getBlockEntity(MACHINE))
                                .getConnectedAddons();
                        for (var pos : List.of(DOCK, ADDON, DOCK.east())) {
                            helper.check(connected.contains(helper.absolutePos(pos)), "not connected", pos);
                        }
                    })
                    .thenWaitUntil(() -> helper.check(
                            helper.<MEInterfaceAddonBlockEntity>getBlockEntity(ADDON).isNetworkOnline(),
                            "addon offline"))
                    .thenSucceed();
        }).maxTicks(300);
    }

    @TestPlot("oritech_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(CABLE, Blocks.STONE);
        plot.test(helper -> {
            for (var type : OritechBlockType.values()) {
                var recipe = helper.getLevel().getRecipeManager().byKey(AppEng.makeId("oritech/" + type.id()));
                helper.check(recipe.isPresent(), "no recipe: " + type);
                helper.check(recipe.get().value().getIngredients().stream()
                        .noneMatch(i -> !i.isEmpty() && i.getItems().length == 0), "ingredient without items: " + type);
                var block = BuiltInRegistries.BLOCK.get(AppEng.makeId(type.id()));
                helper.setBlock(CABLE.above(), block);
                var drops = Block.getDrops(helper.getBlockState(CABLE.above()), helper.getLevel(),
                        helper.absolutePos(CABLE.above()), null);
                helper.check(drops.size() == 1 && drops.getFirst().is(block.asItem()), "drops: " + drops);
            }
            helper.succeed();
        });
    }
}
