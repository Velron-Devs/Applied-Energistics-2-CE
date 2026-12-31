package appeng.compattest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import mekanism.api.Action;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.security.SecurityMode;
import mekanism.common.content.qio.QIOFrequency;
import mekanism.common.lib.frequency.Frequency.FrequencyIdentity;
import mekanism.common.lib.frequency.FrequencyType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tile.TileEntityChemicalTank;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.qio.TileEntityQIODashboard;
import mekanism.common.tile.qio.TileEntityQIODriveArray;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.StorageCells;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.crafting.pattern.PatternFaces;
import appeng.integration.modules.mekanism.ChemicalCells;
import appeng.integration.modules.mekanism.ChemicalKey;
import appeng.integration.modules.mekanism.ChemicalKeyType;
import appeng.integration.modules.mekanism.MekanismCapabilities;
import appeng.integration.modules.mekanism.MekanismContent;
import appeng.integration.modules.mekanism.MekanisticPatternProviderBlockEntity;
import appeng.integration.modules.mekanism.MekanisticPatternProviderPart;
import appeng.integration.modules.mekanism.multiplier.CrystalCraftingBlockEntity;
import appeng.integration.modules.mekanism.multiplier.CrystalMultiplierBlockEntity;
import appeng.integration.modules.mekanism.multiplier.CrystalProcessingBlockEntity;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;
import appeng.integration.modules.mekanism.multiplier.MultiplierTier;
import appeng.me.helpers.BaseActionSource;
import appeng.parts.p2p.P2PTunnelPart;
import appeng.platform.Lookups;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;
import appeng.util.Platform;

/**
 * Chemicals in the network, the Mekanistic Pattern Provider, the QIO and the crystal machines.
 */
@TestPlotClass
public final class MekanismTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos TARGET = new BlockPos(0, 0, 1);
    private static final BlockPos INTERFACE = new BlockPos(0, 0, -1);

    private MekanismTestPlots() {
    }

    private static ChemicalKey hydrogen() {
        return key(MekanismChemicals.HYDROGEN);
    }

    private static ChemicalKey key(Holder<Chemical> chemical) {
        return ChemicalKey.of(new ChemicalStack(chemical, 1));
    }

    private static void network(PlotBuilder plot) {
        plot.block("[-2,3] -1 [-2,3]", Blocks.STONE);
        plot.cable(CABLE);
        plot.block(CABLE.west().north(), AEBlocks.FLUIX_BLOCK);
        plot.creativeEnergyCell(CABLE.below());
        plot.block(CABLE.west(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.blockEntity(CABLE.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(AEItems.FLUID_CELL_64K.stack());
            drive.getInternalInventory().addItems(cell("chemical_storage_cell_64k"));
        });
    }

    private static ItemStack cell(String name) {
        return new ItemStack(BuiltInRegistries.ITEM.getOptional(AppEng.makeId(name)).orElseThrow());
    }

    private static long insert(PlotTestHelper helper, AEKey what, long amount) {
        return helper.getGrid(CABLE).getStorageService().getInventory().insert(what, amount, Actionable.MODULATE,
                new BaseActionSource());
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    /** All of its sides take and give chemicals. */
    private static TileEntityChemicalTank tank(PlotTestHelper helper, BlockPos pos) {
        var tank = helper.<TileEntityChemicalTank>getBlockEntity(pos);
        var config = tank.getConfig().getConfig(TransmissionType.CHEMICAL);
        for (var side : RelativeSide.values()) {
            config.setDataType(DataType.INPUT_OUTPUT, side);
        }
        config.setEjecting(false);
        tank.invalidateCapabilitiesFull();
        return tank;
    }

    private static void fill(TileEntityChemicalTank tank, long amount) {
        tank.getChemicalTank().setStack(hydrogen().withAmount(amount));
    }

    private static long content(PlotTestHelper helper, BlockPos pos) {
        return helper.<TileEntityChemicalTank>getBlockEntity(pos).getChemicalTank().getStored();
    }

    private static GenericStack stack(Item item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    @TestPlot("mekanism_cells")
    public static void cells(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    helper.assertEquals(CABLE, 5000L, insert(helper, hydrogen(), 5000));
                    helper.assertEquals(CABLE, 5000L, stored(helper, hydrogen()));
                    var registries = helper.getLevel().registryAccess();
                    helper.assertEquals(CABLE, hydrogen(),
                            ChemicalKey.fromTag(registries, hydrogen().toTag(registries)));
                    // Radioactive chemicals stay out of cells
                    helper.assertEquals(CABLE, 0L, insert(helper, key(MekanismChemicals.NUCLEAR_WASTE), 1000));

                    helper.assertEquals(CABLE, 25, ChemicalCells.cells().size());
                    for (var entry : ChemicalCells.cells()) {
                        for (var item : List.of(entry.cell(), entry.typelessCell(), entry.portableCell())) {
                            var inventory = StorageCells.getCellInventory(item.stack(), null);
                            helper.check(inventory != null, "no cell: " + item.id());
                            helper.assertEquals(CABLE, 1000L, inventory.insert(hydrogen(), 1000, Actionable.MODULATE,
                                    new BaseActionSource()));
                        }
                    }
                })
                .thenSucceed());
    }

    @TestPlot("mekanism_storage_bus")
    public static void storageBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.STORAGE_BUS, bus -> bus.setPriority(5));
        plot.block(TARGET, MekanismBlocks.BASIC_CHEMICAL_TANK.get());
        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> fill(tank(helper, TARGET), 3000))
                .thenWaitUntil(() -> {
                    helper.assertGridOnline(CABLE);
                    helper.assertEquals(CABLE, 3000L, stored(helper, hydrogen()));
                })
                .thenExecute(() -> {
                    helper.assertEquals(CABLE, 500L, insert(helper, hydrogen(), 500));
                    helper.assertEquals(TARGET, 3500L, content(helper, TARGET));
                    helper.assertEquals(CABLE, 1500L, helper.getGrid(CABLE).getStorageService().getInventory()
                            .extract(hydrogen(), 1500, Actionable.MODULATE, new BaseActionSource()));
                    helper.assertEquals(TARGET, 2000L, content(helper, TARGET));
                })
                .thenSucceed());
    }

    @TestPlot("mekanism_import_bus")
    public static void importBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.IMPORT_BUS);
        plot.block(TARGET, MekanismBlocks.BASIC_CHEMICAL_TANK.get());
        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> fill(tank(helper, TARGET), 3000))
                .thenWaitUntil(() -> {
                    helper.assertEquals(CABLE, 3000L, stored(helper, hydrogen()));
                    helper.assertEquals(TARGET, 0L, content(helper, TARGET));
                })
                .thenSucceed()).maxTicks(600);
    }

    @TestPlot("mekanism_export_bus")
    public static void exportBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.EXPORT_BUS,
                bus -> bus.getConfig().addFilter(hydrogen()));
        plot.block(TARGET, MekanismBlocks.BASIC_CHEMICAL_TANK.get());
        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> tank(helper, TARGET))
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> insert(helper, hydrogen(), 3000))
                .thenWaitUntil(() -> {
                    helper.assertEquals(TARGET, 3000L, content(helper, TARGET));
                    helper.assertEquals(CABLE, 0L, stored(helper, hydrogen()));
                })
                .thenSucceed()).maxTicks(600);
    }

    /** Takes chemicals from pipes, and offers those it is set to hold. */
    @TestPlot("mekanism_interface")
    public static void interfaces(PlotBuilder plot) {
        network(plot);
        plot.block(INTERFACE, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var handler = Lookups.find(MekanismCapabilities.CHEMICAL_BLOCK, helper.getLevel(),
                            helper.absolutePos(INTERFACE), Direction.NORTH);
                    helper.check(handler != null, "no handler", INTERFACE);
                    var rest = handler.insertChemical(hydrogen().withAmount(1000),
                            Action.EXECUTE);
                    helper.assertEquals(INTERFACE, 0L, rest.getAmount());
                })
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 1000L, stored(helper, hydrogen())))
                .thenExecute(() -> helper.<InterfaceBlockEntity>getBlockEntity(INTERFACE).getConfig().setStack(0,
                        new GenericStack(hydrogen(), 400)))
                .thenWaitUntil(() -> {
                    helper.assertEquals(CABLE, 600L, stored(helper, hydrogen()));
                    var handler = Lookups.find(MekanismCapabilities.CHEMICAL_BLOCK, helper.getLevel(),
                            helper.absolutePos(INTERFACE), Direction.NORTH);
                    helper.assertEquals(INTERFACE, 400L, handler.extractChemical(1000, Action.SIMULATE).getAmount());
                })
                .thenSucceed());
    }

    @TestPlot("mekanism_p2p")
    public static void p2p(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, MekanismContent.p2pTunnel());
        plot.cable(CABLE.above()).part(Direction.SOUTH, MekanismContent.p2pTunnel());
        plot.block(TARGET.above(), MekanismBlocks.BASIC_CHEMICAL_TANK.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    tank(helper, TARGET.above());
                    var player = Platform.getFakePlayer(helper.getLevel(), null);
                    var card = AEItems.MEMORY_CARD.stack();
                    var input = (P2PTunnelPart<?>) helper.getPart(CABLE, Direction.SOUTH, P2PTunnelPart.class);
                    var output = (P2PTunnelPart<?>) helper.getPart(CABLE.above(), Direction.SOUTH,
                            P2PTunnelPart.class);
                    link(player, card, input, output);
                })
                .thenIdle(20)
                .thenExecute(() -> {
                    var handler = Lookups.find(MekanismCapabilities.CHEMICAL_BLOCK, helper.getLevel(),
                            helper.absolutePos(CABLE), Direction.SOUTH);
                    helper.check(handler != null, "no handler", CABLE);
                    var rest = handler.insertChemical(hydrogen().withAmount(1000),
                            Action.EXECUTE);
                    helper.assertEquals(CABLE, 0L, rest.getAmount());
                    helper.assertEquals(TARGET, 1000L, content(helper, TARGET.above()));
                })
                .thenSucceed());
    }

    private static void link(Player player, ItemStack card, P2PTunnelPart<?> input,
            P2PTunnelPart<?> output) {
        player.setShiftKeyDown(true);
        player.setItemInHand(InteractionHand.MAIN_HAND, card);
        input.onUseItemOn(card, player, InteractionHand.MAIN_HAND,
                Vec3.ZERO);
        player.setShiftKeyDown(false);
        output.onUseItemOn(card, player, InteractionHand.MAIN_HAND,
                Vec3.ZERO);
        player.getInventory().clearContent();
    }

    /** A tank in the hand can be emptied and filled, as in terminals. */
    @TestPlot("mekanism_tank_item")
    public static void tankItem(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var player = Platform.getFakePlayer(helper.getLevel(), null);
            var menu = player.inventoryMenu;
            player.getInventory().clearContent();
            menu.setCarried(new ItemStack(MekanismBlocks.BASIC_CHEMICAL_TANK.asItem()));
            var context = ContainerItemStrategies.findCarriedContext(ChemicalKeyType.TYPE, player, menu);
            helper.check(context != null, "not recognized");
            helper.assertEquals(CABLE, 1000L, context.insert(hydrogen(), 1000, Actionable.MODULATE));
            helper.assertEquals(CABLE, new GenericStack(hydrogen(), 1000),
                    ContainerItemStrategies.getContainedStack(menu.getCarried(), ChemicalKeyType.TYPE));
            helper.assertEquals(CABLE, 600L, context.extract(hydrogen(), 600, Actionable.MODULATE));
            helper.assertEquals(CABLE, new GenericStack(hydrogen(), 400),
                    ContainerItemStrategies.getContainedStack(menu.getCarried(), ChemicalKeyType.TYPE));
            menu.setCarried(ItemStack.EMPTY);
            helper.succeed();
        });
    }

    private static ItemStack smeltingPattern(int ironFace, int coalFace) {
        var pattern = PatternDetailsHelper.encodeProcessingPattern(
                List.of(stack(Items.RAW_IRON, 1), stack(Items.COAL, 1)), List.of(stack(Items.IRON_INGOT, 1)));
        pattern.set(AEComponents.PATTERN_FACES, new PatternFaces(List.of(ironFace, coalFace)));
        return pattern;
    }

    /** A furnace takes its fuel from the side and what it smelts from the top. */
    private static void smelt(PlotTestHelper helper, Runnable addPattern) {
        var ingot = AEItemKey.of(Items.IRON_INGOT);
        var job = new TestCraftingJob(helper, CABLE, ingot, 1);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    addPattern.run();
                    insert(helper, AEItemKey.of(Items.RAW_IRON), 1);
                    insert(helper, AEItemKey.of(Items.COAL), 1);
                })
                .thenWaitUntil(job::tickUntilStarted)
                .thenWaitUntil(() -> {
                    var furnace = helper.<FurnaceBlockEntity>getBlockEntity(TARGET);
                    helper.check(furnace.getItem(0).is(Items.RAW_IRON), "iron is not in its slot", TARGET);
                    helper.check(furnace.getItem(1).is(Items.COAL) || furnace.getBlockState().getValue(
                            BlockStateProperties.LIT), "coal is not in its slot", TARGET);
                })
                .thenSucceed();
    }

    @TestPlot("mekanism_provider_part")
    public static void providerPart(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, MekanismContent.providerPart());
        plot.block(TARGET, Blocks.FURNACE);
        plot.test(helper -> smelt(helper, () -> {
            var logic = helper.getPart(CABLE, Direction.SOUTH, MekanisticPatternProviderPart.class).getLogic();
            logic.getPatternInv().addItems(
                    smeltingPattern(Direction.UP.get3DDataValue(), Direction.EAST.get3DDataValue()));
            logic.updatePatterns();
        })).maxTicks(600);
    }

    /** The fuel has no face of its own and goes in from the provider. */
    @TestPlot("mekanism_provider_block")
    public static void providerBlock(PlotBuilder plot) {
        network(plot);
        plot.block(CABLE.above(), MekanismContent.providerBlock());
        plot.block(TARGET.above(), Blocks.FURNACE);
        plot.test(helper -> {
            var ingot = AEItemKey.of(Items.IRON_INGOT);
            var job = new TestCraftingJob(helper, CABLE, ingot, 1);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        var logic = helper.<MekanisticPatternProviderBlockEntity>getBlockEntity(CABLE.above())
                                .getLogic();
                        logic.getPatternInv().addItems(
                                smeltingPattern(Direction.UP.get3DDataValue(), PatternFaces.NONE));
                        logic.updatePatterns();
                        insert(helper, AEItemKey.of(Items.RAW_IRON), 1);
                        insert(helper, AEItemKey.of(Items.COAL), 1);
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> {
                        var furnace = helper.<FurnaceBlockEntity>getBlockEntity(TARGET.above());
                        helper.check(furnace.getItem(2).is(Items.IRON_INGOT), "not smelted", TARGET);
                    })
                    .thenExecute(() -> {
                        helper.getLevel().destroyBlock(helper.absolutePos(CABLE.above()), true);
                        helper.assertItemEntityPresent(MekanismContent.providerBlock().asItem(), CABLE.above(), 2);
                        helper.assertItemEntityPresent(AEItems.PROCESSING_PATTERN.asItem(), CABLE.above(), 2);
                    })
                    .thenSucceed();
        }).maxTicks(800);
    }

    /**
     * Only the fluid tank of Modern Mekanism turns items into others: concrete powder and water, each through its own
     * face.
     */
    @TestPlot("mekanism_modern_tank_conversion")
    public static void tankConversion(PlotBuilder plot) {
        network(plot);
        plot.block(CABLE.above(), MekanismContent.providerBlock());
        plot.block(TARGET.above(), MekanismBlocks.BASIC_FLUID_TANK.get());
        plot.test(helper -> {
            var powder = AEItemKey.of(Items.RED_CONCRETE_POWDER);
            var concrete = AEItemKey.of(Items.RED_CONCRETE);
            if (!BuiltInRegistries.RECIPE_TYPE.containsKey(
                    ResourceLocation.fromNamespaceAndPath("mekanism", "tank_converting"))) {
                helper.succeed();
                return;
            }
            var job = new TestCraftingJob(helper, CABLE, concrete, 4);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        var pattern = PatternDetailsHelper.encodeProcessingPattern(
                                List.of(stack(Items.RED_CONCRETE_POWDER, 1),
                                        new GenericStack(AEFluidKey.of(Fluids.WATER), AEFluidKey.AMOUNT_BUCKET / 8)),
                                List.of(stack(Items.RED_CONCRETE, 1)));
                        pattern.set(AEComponents.PATTERN_FACES,
                                new PatternFaces(List.of(Direction.UP.get3DDataValue(), PatternFaces.NONE)));
                        var logic = helper.<MekanisticPatternProviderBlockEntity>getBlockEntity(CABLE.above())
                                .getLogic();
                        logic.getPatternInv().addItems(pattern);
                        logic.updatePatterns();
                        insert(helper, powder, 4);
                        long water = AEFluidKey.AMOUNT_BUCKET / 2;
                        helper.assertEquals(CABLE, water, insert(helper, AEFluidKey.of(Fluids.WATER), water));
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> {
                        var pipe = InternalInventory.wrapExternal(helper.getLevel(),
                                helper.absolutePos(TARGET.above()), Direction.DOWN);
                        int made = pipe.simulateRemove(64, new ItemStack(Items.RED_CONCRETE), null).getCount();
                        helper.assertEquals(TARGET, 4, made);
                        helper.assertEquals(CABLE, 0L, stored(helper, powder));
                        helper.assertEquals(CABLE, 0L, stored(helper, AEFluidKey.of(Fluids.WATER)));
                    })
                    .thenSucceed();
        }).maxTicks(800);
    }

    /** Mekanism looks up the name of an owner, which the test server only finds in this cache. */
    private static UUID knownPlayer() {
        var id = UUID.fromString("41c82c87-7afb-4024-ba57-13d2c99cae77");
        try {
            var method = Class.forName("net.neoforged.neoforge.common.UsernameCache").getDeclaredMethod("setUsername",
                    UUID.class, String.class);
            method.setAccessible(true);
            method.invoke(null, id, "ae2");
        } catch (ClassNotFoundException e) {
            // UsernameCacheMixin does this on Fabric
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
        return id;
    }

    /** A storage bus on the front of the dashboard shows the items of its frequency. */
    @TestPlot("mekanism_qio")
    public static void qio(PlotBuilder plot) {
        var drives = TARGET.south();
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.STORAGE_BUS, bus -> bus.setPriority(5));
        plot.blockState(TARGET, MekanismBlocks.QIO_DASHBOARD.get().defaultBlockState()
                .setValue(BlockStateProperties.FACING, Direction.SOUTH));
        plot.block(drives, MekanismBlocks.QIO_DRIVE_ARRAY.get());
        plot.test(helper -> {
            var owner = knownPlayer();
            var iron = AEItemKey.of(Items.IRON_INGOT);
            var gold = AEItemKey.of(Items.GOLD_INGOT);
            helper.startSequence()
                    .thenExecute(() -> {
                        var identity = new FrequencyIdentity("ae2 test", SecurityMode.PUBLIC, owner);
                        var array = helper.<TileEntityQIODriveArray>getBlockEntity(drives);
                        array.getDriveSlots().getFirst().setStack(new ItemStack(MekanismItems.BASE_QIO_DRIVE.asItem()));
                        array.setOwnerUUID(owner);
                        array.setFrequency(FrequencyType.QIO, identity, owner);
                        var dashboard = helper.<TileEntityQIODashboard>getBlockEntity(TARGET);
                        dashboard.setOwnerUUID(owner);
                        dashboard.setFrequency(FrequencyType.QIO, identity, owner);
                    })
                    .thenIdle(20)
                    .thenExecute(() -> {
                        QIOFrequency frequency = helper.<TileEntityQIODashboard>getBlockEntity(TARGET)
                                .getQIOFrequency();
                        helper.check(frequency != null, "no frequency", TARGET);
                        frequency.massInsert(new ItemStack(Items.IRON_INGOT), 100, Action.EXECUTE);
                    })
                    .thenWaitUntil(() -> helper.assertEquals(CABLE, 100L, stored(helper, iron)))
                    .thenExecute(() -> {
                        helper.assertEquals(CABLE, 30L, insert(helper, gold, 30));
                        var frequency = helper.<TileEntityQIODashboard>getBlockEntity(TARGET).getQIOFrequency();
                        helper.assertEquals(TARGET, 30L, frequency.getStored(new ItemStack(Items.GOLD_INGOT)));
                        helper.assertEquals(CABLE, 40L, helper.getGrid(CABLE).getStorageService().getInventory()
                                .extract(iron, 40, Actionable.MODULATE, new BaseActionSource()));
                        helper.assertEquals(TARGET, 60L, frequency.getStored(new ItemStack(Items.IRON_INGOT)));
                    })
                    .thenSucceed();
        });
    }

    @TestPlot("mekanism_crystal_multiplier")
    public static void multiplier(PlotBuilder plot) {
        network(plot);
        plot.block(INTERFACE, MultiplierModule.multipliers().getFirst());
        plot.test(helper -> {
            var fluix = AEItems.FLUIX_CRYSTAL.asItem();
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        var machine = helper.<CrystalMultiplierBlockEntity>getBlockEntity(INTERFACE);
                        helper.assertEquals(INTERFACE, MultiplierTier.BASIC, machine.tier());
                        machine.getInternalInventory().setItemDirect(0, new ItemStack(fluix, 32));
                    })
                    .thenWaitUntil(() -> helper.check(stored(helper, AEItemKey.of(fluix)) >= 8, "no crystals"))
                    .thenExecute(() -> {
                        var machine = helper.<CrystalMultiplierBlockEntity>getBlockEntity(INTERFACE);
                        helper.assertEquals(INTERFACE, 2, machine.lanes());
                        helper.assertEquals(INTERFACE, 32, machine.getInternalInventory().getStackInSlot(0).getCount());
                        helper.assertEquals(CABLE, 0L, stored(helper, AEItemKey.of(fluix)) % 4);
                    })
                    .thenSucceed();
        }).maxTicks(1000);
    }

    /** The installer of Mekanism raises the tier, and nothing is lost. */
    @TestPlot("mekanism_tier_installer")
    public static void tierInstaller(PlotBuilder plot) {
        plot.block(CABLE, MultiplierModule.multipliers().getFirst());
        plot.test(helper -> {
            var pos = helper.absolutePos(CABLE);
            var seeds = new ItemStack(AEItems.FLUIX_CRYSTAL.asItem(), 40);
            helper.<CrystalMultiplierBlockEntity>getBlockEntity(CABLE).getInternalInventory().setItemDirect(0,
                    seeds.copy());
            var player = Platform.getFakePlayer(helper.getLevel(), null);
            var installer = new ItemStack(MekanismItems.ADVANCED_TIER_INSTALLER.asItem());
            helper.getBlockState(CABLE).useItemOn(installer, helper.getLevel(), player, InteractionHand.MAIN_HAND,
                    new BlockHitResult(pos.getCenter(), Direction.UP, pos, false));
            var machine = helper.<CrystalMultiplierBlockEntity>getBlockEntity(CABLE);
            helper.assertEquals(CABLE, MultiplierTier.ADVANCED, machine.tier());
            helper.check(ItemStack.matches(seeds, machine.getInternalInventory().getStackInSlot(0)), "lost its seeds");
            helper.check(installer.isEmpty(), "installer was not used");
            helper.succeed();
        });
    }

    /** Makes prints without presses, which it takes from the inscriber's recipes. */
    @TestPlot("mekanism_crystal_processing")
    public static void processing(PlotBuilder plot) {
        network(plot);
        plot.block(INTERFACE, MultiplierModule.processors().getLast());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var inputs = helper.<CrystalProcessingBlockEntity>getBlockEntity(INTERFACE).getInternalInventory();
                    inputs.setItemDirect(0, new ItemStack(Items.GOLD_INGOT, 4));
                    inputs.setItemDirect(1, new ItemStack(Items.DIAMOND, 4));
                })
                .thenWaitUntil(() -> {
                    helper.assertEquals(CABLE, 4L, stored(helper, AEItemKey.of(AEItems.LOGIC_PROCESSOR_PRINT)));
                    helper.assertEquals(CABLE, 4L, stored(helper, AEItemKey.of(AEItems.ENGINEERING_PROCESSOR_PRINT)));
                })
                .thenSucceed()).maxTicks(1000);
    }

    /** Refills the locked recipe from one chest and puts the results into the other. */
    @TestPlot("mekanism_crystal_crafting")
    public static void crafting(PlotBuilder plot) {
        plot.block("[-1,1] -1 [-1,1]", Blocks.STONE);
        plot.block(CABLE, MultiplierModule.crafter());
        plot.block(CABLE.above(), Blocks.CHEST);
        plot.test(helper -> {
            helper.startSequence()
                    .thenExecute(() -> {
                        for (var side : Direction.Plane.HORIZONTAL) {
                            helper.setBlock(CABLE.relative(side), Blocks.BARREL);
                        }
                        var machine = helper.<CrystalCraftingBlockEntity>getBlockEntity(CABLE);
                        machine.grid().setItemDirect(4, new ItemStack(Items.OAK_LOG));
                        machine.toggleLocked();
                        helper.<ChestBlockEntity>getBlockEntity(CABLE.above()).setItem(0,
                                new ItemStack(Items.OAK_LOG, 7));
                    })
                    .thenWaitUntil(() -> {
                        int planks = 0;
                        for (var side : Direction.Plane.HORIZONTAL) {
                            var barrel = helper.<BarrelBlockEntity>getBlockEntity(
                                    CABLE.relative(side));
                            planks += barrel.countItem(Items.OAK_PLANKS);
                        }
                        helper.assertEquals(CABLE, 32, planks);
                    })
                    .thenSucceed();
        }).maxTicks(600);
    }

    /** Every recipe that this integration adds is accepted by Mekanism, and its blocks can be mined. */
    @TestPlot("mekanism_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var manager = helper.getLevel().getRecipeManager();
            var ids = new ArrayList<String>(List.of("network/cells/chemical_cell_housing",
                    "resources/chemical_cell_housing_m", "resources/chemical_cell_housing_b",
                    "resources/chemical_cell_housing_t", "resources/chemical_cell_housing_q",
                    "mekanism/mekanistic_pattern_provider", "mekanism/cable_mekanistic_pattern_provider",
                    "mekanism/mekanistic_pattern_provider_from_panel", "mekanism/mekanistic_pattern_provider_to_panel",
                    "crystal_multiplication/fluix_crystal",
                    "crystal_multiplier/crystal_crafting_machine"));
            for (var tier : MultiplierTier.values()) {
                ids.add("crystal_multiplier/crystal_multiplier" + tier.idSuffix);
                ids.add("crystal_multiplier/crystal_processing_machine" + tier.idSuffix);
            }
            for (var id : ids) {
                helper.check(manager.byKey(AppEng.makeId(id)).isPresent(), "no recipe: " + id);
            }
            for (var entry : ChemicalCells.cells()) {
                for (var item : Arrays.asList(entry.cell(), entry.typelessCell(), entry.portableCell())) {
                    helper.check(manager.getRecipes().stream().anyMatch(recipe -> recipe.value()
                            .getResultItem(helper.getLevel().registryAccess()).is(item.asItem())),
                            "no way to make " + item.id());
                }
            }
            for (var block : List.of(MekanismContent.providerBlock(), MultiplierModule.crafter(),
                    MultiplierModule.multipliers().getLast(), MultiplierModule.processors().getLast())) {
                helper.check(block.block().defaultBlockState().is(BlockTags.MINEABLE_WITH_PICKAXE),
                        "cannot be mined: " + block.id());
            }
            helper.succeed();
        });
    }
}
