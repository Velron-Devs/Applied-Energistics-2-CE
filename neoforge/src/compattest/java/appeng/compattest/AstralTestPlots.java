package appeng.compattest;

import java.util.List;
import java.util.function.IntUnaryOperator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.util.FakePlayerFactory;

import hellfirepvp.astralsorcery.common.constellation.BaseConstellation;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ConstellationsAS;
import hellfirepvp.astralsorcery.common.lib.FluidsAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.lib.LumenAS;
import hellfirepvp.astralsorcery.common.lumen.ILumenHandler;
import hellfirepvp.astralsorcery.common.lumen.Lumen;
import hellfirepvp.astralsorcery.common.starlight.transmission.StarlightTransmissionPacket;
import hellfirepvp.astralsorcery.common.tile.TileAltar;
import hellfirepvp.astralsorcery.common.tile.TileLumenArray;
import hellfirepvp.astralsorcery.common.tile.base.TileEntityTick;
import hellfirepvp.observerlib.common.change.ObserverProviderStructure;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.StorageCells;
import appeng.block.astral.MELumenCrystallizerBlock;
import appeng.block.astral.MELumenFilamentBlock;
import appeng.blockentity.astral.AltarAutomationBlockEntity;
import appeng.blockentity.astral.AutoChiselBlockEntity;
import appeng.blockentity.astral.MEChaliceBlockEntity;
import appeng.blockentity.astral.MELumenArrayBlockEntity;
import appeng.blockentity.astral.MELumenCrystallizerBlockEntity;
import appeng.blockentity.astral.MELumenFilamentBlockEntity;
import appeng.blockentity.astral.MEStarlightInfuserBlockEntity;
import appeng.blockentity.astral.StarlightTransmutationBlockEntity;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.astral.AstralContent;
import appeng.integration.modules.astralsorcery.lumen.LumenKey;
import appeng.integration.modules.astralsorcery.starlight.StarlightP2PTransport;
import appeng.items.astral.MEResonatingWandItem;
import appeng.me.helpers.BaseActionSource;
import appeng.parts.astral.StarlightP2PTunnelPart;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * Lumen storage and the ME machines for Astral Sorcery.
 */
@TestPlotClass
public final class AstralTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos MACHINE = CABLE.above();

    private AstralTestPlots() {
    }

    private static void network(PlotBuilder plot) {
        plot.block("[-3,3] -1 [-3,3]", Blocks.STONE);
        plot.cable(CABLE);
        plot.creativeEnergyCell(CABLE.north());
        plot.blockEntity(CABLE.east(), AEBlocks.DRIVE, drive -> {
            var cells = drive.getInternalInventory();
            cells.addItems(AEItems.ITEM_CELL_64K.stack());
            cells.addItems(AEItems.FLUID_CELL_64K.stack());
            cells.addItems(AstralContent.LUMEN_CELL_64K.toStack());
            cells.addItems(AstralContent.LUMEN_CELL_64K.toStack());
        });
    }

    private static long insert(PlotTestHelper helper, AEKey what, long amount) {
        return helper.getGrid(CABLE).getStorageService().getInventory().insert(what, amount, Actionable.MODULATE,
                new BaseActionSource());
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static LumenKey lumen(java.util.function.Supplier<? extends Lumen> lumen) {
        return LumenKey.of(lumen.get());
    }

    private static AEItemKey item(net.minecraft.world.level.ItemLike item) {
        return AEItemKey.of(item);
    }

    private static AEFluidKey liquidStarlight() {
        return AEFluidKey.of(FluidsAS.LIQUID_STARLIGHT.getSource().get());
    }

    private static ServerPlayer player(PlotTestHelper helper, BlockPos pos, GameType mode) {
        var player = FakePlayerFactory.getMinecraft(helper.getLevel());
        player.getInventory().clearContent();
        player.setGameMode(mode);
        player.setPos(helper.absolutePos(pos).getCenter());
        return player;
    }

    /** Builds the whole structure around the block, as the wand does in creative mode. */
    private static void buildStructure(PlotTestHelper helper, BlockPos pos) {
        var player = player(helper, pos.above(4), GameType.CREATIVE);
        var wand = AstralContent.ME_RESONATING_WAND.toStack();
        appeng.integration.modules.astralsorcery.wand.WandStructureBuilder.build(player, wand,
                helper.<TileEntityTick<?>>getBlockEntity(pos), Direction.UP);
    }

    /** All of them load, so none names something that is missing. */
    @TestPlot("astral_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var count = helper.getLevel().getRecipeManager().getRecipes().stream()
                    .filter(recipe -> recipe.id().getNamespace().equals("ae2")
                            && recipe.id().getPath().startsWith("astral/"))
                    .count();
            helper.assertEquals(BlockPos.ZERO, 111L, count);
            helper.succeed();
        });
    }

    /** A cell takes five types and keeps them, and its housing is not made for anything else. */
    @TestPlot("astral_lumen_cells")
    public static void cells(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var source = new BaseActionSource();
            var types = List.of(LumenAS.AEVITAS, LumenAS.ARMARA, LumenAS.DISCIDIA, LumenAS.EVORSIO, LumenAS.VICIO);
            for (var cell : AstralContent.LUMEN_CELLS) {
                var stack = cell.toStack();
                var storage = StorageCells.getCellInventory(stack, null);
                helper.check(storage != null, "no cell: " + cell.getId());
                helper.assertEquals(BlockPos.ZERO, 0L,
                        storage.insert(item(Items.STONE), 1, Actionable.MODULATE, source));
                for (var type : types) {
                    helper.assertEquals(BlockPos.ZERO, 100L,
                            storage.insert(lumen(type), 100, Actionable.MODULATE, source));
                }
                helper.assertEquals(BlockPos.ZERO, 0L,
                        storage.insert(lumen(LumenAS.VIREL), 100, Actionable.MODULATE, source));
                storage.persist();
                var reloaded = StorageCells.getCellInventory(stack, null);
                for (var type : types) {
                    helper.assertEquals(BlockPos.ZERO, 100L,
                            reloaded.extract(lumen(type), Long.MAX_VALUE, Actionable.MODULATE, source));
                }
            }
            helper.succeed();
        });
    }

    /** Buses move it between the network and blocks with lumen, and a storage bus shows it. */
    @TestPlot("astral_lumen_buses")
    public static void buses(PlotBuilder plot) {
        network(plot);
        plot.cable(MACHINE);
        plot.block(MACHINE.above(), BlocksAS.LUMEN_ARRAY.get());
        plot.cable(MACHINE).part(Direction.UP, AEParts.IMPORT_BUS)
                .part(Direction.WEST, AEParts.EXPORT_BUS,
                        bus -> bus.getConfig().setStack(0, new GenericStack(lumen(LumenAS.EVORSIO), 1)));
        plot.block(MACHINE.west(), AstralContent.AUTO_CHISEL.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var array = helper.<TileLumenArray>getBlockEntity(MACHINE.above());
                    var filled = array.getTileData().getLumenHandler().fill(LumenAS.AEVITAS.get().stack(3000),
                            ILumenHandler.Action.EXECUTE);
                    helper.assertEquals(MACHINE.above(), 3000, filled);
                    insert(helper, lumen(LumenAS.EVORSIO), 5000);
                })
                .thenWaitUntil(() -> {
                    // The array keeps what is below 2000
                    helper.check(stored(helper, lumen(LumenAS.AEVITAS)) > 0, "no lumen imported");
                    var chisel = helper.<AutoChiselBlockEntity>getBlockEntity(MACHINE.west());
                    helper.check(chisel.getLumenAmount() > 0, "no lumen exported", MACHINE.west());
                    helper.assertEquals(CABLE, 5000L,
                            stored(helper, lumen(LumenAS.EVORSIO)) + chisel.getLumenAmount());
                })
                .thenSucceed()).maxTicks(600);
    }

    /** It takes the chosen lumen from the filaments around it. */
    @TestPlot("astral_filament")
    public static void filament(PlotBuilder plot) {
        network(plot);
        plot.blockState(MACHINE, AstralContent.ME_LUMEN_FILAMENT.get().defaultBlockState()
                .setValue(MELumenFilamentBlock.BASE_FACE, Direction.DOWN));
        plot.block(new BlockPos(-2, 0, 2), BlocksAS.LUMEN_ARRAY.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(MACHINE))
                .thenExecute(() -> {
                    helper.<TileLumenArray>getBlockEntity(new BlockPos(-2, 0, 2)).getTileData().getLumenHandler()
                            .fill(LumenAS.VICIO.get().stack(3000), ILumenHandler.Action.EXECUTE);
                    helper.<MELumenFilamentBlockEntity>getBlockEntity(MACHINE).setSelectedLumen(LumenAS.VICIO.get());
                })
                .thenWaitUntil(() -> helper.check(stored(helper, lumen(LumenAS.VICIO)) > 0, "no lumen: "
                        + helper.<MELumenFilamentBlockEntity>getBlockEntity(MACHINE).getStatus()))
                .thenSucceed()).maxTicks(1200);
    }

    /** With liquid starlight and flowers from the network it makes lumen, and hands over what is too much. */
    @TestPlot("astral_lumen_array")
    public static void array(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, AstralContent.ME_LUMEN_ARRAY.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insert(helper, liquidStarlight(), 16000);
                    insert(helper, item(BlocksAS.HYACINTH.get()), 64);
                    configure(helper, LumenAS.AEVITAS.get());
                })
                .thenWaitUntil(() -> helper.check(stored(helper, lumen(LumenAS.AEVITAS)) > 0, "no lumen", MACHINE))
                .thenExecute(() -> {
                    helper.check(stored(helper, liquidStarlight()) < 16000, "starlight not used");
                    helper.check(stored(helper, item(BlocksAS.HYACINTH.get())) < 64, "flower not used");
                })
                .thenSucceed()).maxTicks(2400);
    }

    private static void configure(PlotTestHelper helper, Lumen lumen) {
        var array = helper.<MELumenArrayBlockEntity>getBlockEntity(MACHINE);
        array.setSelectedLumen(lumen);
        array.setPullTarget(0);
        array.setSupplyItemsEnabled(true);
        array.setExportEnabled(true);
        array.setRedstoneControlEnabled(false);
    }

    /** It mixes lumen from the network into another type. */
    @TestPlot("astral_lumen_alchemy_array")
    public static void alchemyArray(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, AstralContent.ME_LUMEN_ALCHEMY_ARRAY.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insert(helper, liquidStarlight(), 16000);
                    for (var type : List.of(LumenAS.ARMARA, LumenAS.DISCIDIA, LumenAS.EVORSIO)) {
                        helper.assertEquals(CABLE, 5000L, insert(helper, lumen(type), 5000));
                    }
                    var recipe = helper.getLevel().getRecipeManager()
                            .byKey(hellfirepvp.astralsorcery.AstralSorcery.key("lumen/caldor")).orElseThrow();
                    var catalyst = ((hellfirepvp.astralsorcery.common.recipe.lumen.LumenGenerationRecipe) recipe
                            .value()).getInput().getItems()[0];
                    insert(helper, AEItemKey.of(catalyst), 64);
                    configure(helper, LumenAS.CALDOR.get());
                })
                .thenWaitUntil(() -> helper.check(stored(helper, lumen(LumenAS.CALDOR)) > 0, "no lumen", MACHINE))
                .thenExecute(() -> {
                    for (var type : List.of(LumenAS.ARMARA, LumenAS.DISCIDIA, LumenAS.EVORSIO)) {
                        helper.check(stored(helper, lumen(type)) < 5000, "not used: " + type.getId());
                    }
                })
                .thenSucceed()).maxTicks(2400);
    }

    /** It keeps the chosen amount: refills up to it, returns what is above it, and swaps the fluid. */
    @TestPlot("astral_chalice")
    public static void chalice(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, AstralContent.ME_CHALICE.get());
        var water = AEFluidKey.of(Fluids.WATER);
        var lava = AEFluidKey.of(Fluids.LAVA);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insert(helper, water, 20000);
                    insert(helper, lava, 3000);
                    var chalice = helper.<MEChaliceBlockEntity>getBlockEntity(MACHINE);
                    chalice.setSelectedKey(water);
                    chalice.setPullTarget(5000);
                    chalice.setPullEnabled(true);
                    chalice.setExportEnabled(true);
                })
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 15000L, stored(helper, water)))
                .thenExecute(() -> helper.<MEChaliceBlockEntity>getBlockEntity(MACHINE).setPullTarget(1000))
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 19000L, stored(helper, water)))
                .thenExecute(() -> helper.<MEChaliceBlockEntity>getBlockEntity(MACHINE).setSelectedKey(lava))
                .thenWaitUntil(() -> {
                    helper.assertEquals(CABLE, 20000L, stored(helper, water));
                    helper.assertEquals(CABLE, 2000L, stored(helper, lava));
                })
                .thenSucceed()).maxTicks(800);
    }

    /** What it infuses goes to the network. */
    @TestPlot("astral_infuser")
    public static void infuser(PlotBuilder plot) {
        // The network is above the infuser, as its structure takes the space below
        plot.block("[-4,4] -5 [-4,4]", Blocks.STONE);
        plot.cable(CABLE);
        plot.creativeEnergyCell(CABLE.north());
        plot.blockEntity(CABLE.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(AEItems.FLUID_CELL_64K.stack());
        });
        var infuser = CABLE.below();
        plot.block(infuser, AstralContent.ME_STARLIGHT_INFUSER.get());
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> buildStructure(helper, infuser))
                .thenWaitUntil(() -> {
                    helper.assertGridOnline(CABLE);
                    helper.check(helper.<MEStarlightInfuserBlockEntity>getBlockEntity(infuser).hasStructure(),
                            "no structure", infuser);
                })
                .thenExecute(() -> {
                    var tile = helper.<MEStarlightInfuserBlockEntity>getBlockEntity(infuser);
                    tile.getInventory().insertItem(0, new ItemStack(Items.GLASS_PANE), false);
                })
                .thenWaitUntil(() -> helper.assertEquals(infuser, 1L, stored(helper, item(ItemsAS.GLASS_LENS.get()))))
                .thenSucceed()).maxTicks(1200);
    }

    /** One grows the crystal with lumen and a catalyst, the other harvests it. */
    @TestPlot("astral_crystallizer")
    public static void crystallizer(PlotBuilder plot) {
        network(plot);
        plot.blockState(MACHINE, AstralContent.ME_LUMEN_CRYSTALLIZER.get().defaultBlockState()
                .setValue(MELumenCrystallizerBlock.BASE_FACE, Direction.DOWN));
        plot.cable(CABLE.south());
        plot.cable(CABLE.south().above());
        plot.cable(CABLE.south().above(2)).part(Direction.NORTH, part(AstralContent.ME_LUMEN_CRYSTAL_COLLECTOR_ITEM));
        // Always grows and never breaks the catalyst
        IntUnaryOperator luck = bound -> bound == 1200 || bound == 6000 ? 0 : bound - 1;
        plot.test(helper -> {
            var crystal = AEItemKey.of(hellfirepvp.astralsorcery.common.item.LumenCrystalItem.getCrystal(
                    net.minecraft.core.Holder.direct(LumenAS.AEVITAS.get())));
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        insert(helper, lumen(LumenAS.AEVITAS), 60000);
                        insert(helper, item(Items.OAK_SAPLING), 4);
                        var tile = helper.<MELumenCrystallizerBlockEntity>getBlockEntity(MACHINE);
                        helper.check(tile.markCatalyst(new ItemStack(Items.OAK_SAPLING)) == LumenAS.AEVITAS.get(),
                                "sapling not taken", MACHINE);
                    })
                    .thenWaitUntil(() -> {
                        var tile = helper.<MELumenCrystallizerBlockEntity>getBlockEntity(MACHINE);
                        tile.getWorldCrystallization().tick(helper.getLevel(), tile.getCrystallizationTarget(),
                                helper.getGrid(CABLE).getStorageService().getInventory(), new BaseActionSource(), luck);
                        var found = helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks()
                                .keySet().stream().filter(key -> key instanceof AEItemKey stack
                                        && stack.getItem() == ItemsAS.LUMEN_CRYSTAL.get())
                                .findFirst();
                        helper.check(found.isPresent(), "no crystal", MACHINE.above());
                        helper.assertEquals(MACHINE, crystal.toStack().getHoverName(),
                                ((AEItemKey) found.get()).toStack().getHoverName());
                    })
                    .thenExecute(() -> helper.check(stored(helper, lumen(LumenAS.AEVITAS)) < 60000, "no lumen used"))
                    .thenSucceed();
        }).maxTicks(400);
    }

    /** A pattern provider crafts on the altar through the interface next to it. */
    @TestPlot("astral_altar_automation")
    public static void altarAutomation(PlotBuilder plot) {
        network(plot);
        var altar = new BlockPos(-2, 1, 2);
        plot.block(CABLE.south(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.block(MACHINE, AEBlocks.PATTERN_PROVIDER);
        plot.block(MACHINE.above(), AstralContent.ALTAR_AUTOMATION.get());
        plot.block(altar, BlocksAS.ALTAR_ILLUMINATION.get());
        var wand = item(ItemsAS.ARCHITECT_WAND.get());
        plot.test(helper -> {
            var job = new TestCraftingJob(helper, CABLE, wand, 2);
            helper.startSequence()
                    .thenWaitUntil(() -> {
                        helper.assertGridOnline(CABLE);
                        helper.check(helper.<AltarAutomationBlockEntity>getBlockEntity(MACHINE.above())
                                .findNearestAltar() != null, "no altar");
                    })
                    .thenExecute(() -> {
                        helper.getLevel().setDayTime(18000);
                        var logic = helper.<PatternProviderBlockEntity>getBlockEntity(MACHINE).getLogic();
                        logic.getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                                List.of(stack(ItemsAS.STARDUST.get(), 1), stack(Items.PURPLE_DYE, 2),
                                        stack(BlocksAS.MARBLE_RUNED.get().asItem(), 2)),
                                List.of(new GenericStack(wand, 1))));
                        logic.updatePatterns();
                        insert(helper, item(ItemsAS.STARDUST.get()), 2);
                        insert(helper, item(Items.PURPLE_DYE), 4);
                        insert(helper, item(BlocksAS.MARBLE_RUNED.get()), 4);
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> {
                        helper.getLevel().setDayTime(18000);
                        helper.assertEquals(altar, 2L, stored(helper, wand));
                    })
                    .thenExecute(() -> {
                        helper.assertEquals(CABLE, 0L, stored(helper, item(ItemsAS.STARDUST.get())));
                        helper.check(helper.<TileAltar>getBlockEntity(altar).getTileData().getActiveRecipe().isEmpty(),
                                "altar still busy", altar);
                    })
                    .thenSucceed();
        }).maxTicks(2400);
    }

    private static <T extends appeng.items.parts.PartItem<?>> appeng.core.definitions.ItemDefinition<T> part(
            net.neoforged.neoforge.registries.DeferredItem<T> item) {
        return new appeng.core.definitions.ItemDefinition<>("", item);
    }

    private static GenericStack stack(Item item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    /** Hits starmetal with Evorsio, and gives nothing without it. */
    @TestPlot("astral_auto_chisel")
    public static void chisel(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AstralContent.AUTO_CHISEL.get());
        plot.test(helper -> {
            var pos = BlockPos.ZERO;
            helper.startSequence()
                    .thenExecute(() -> helper.<AutoChiselBlockEntity>getBlockEntity(pos).getItemHandler(null)
                            .insertItem(0, ItemsAS.STARMETAL_INGOT.toStack(4), false))
                    .thenIdle(40)
                    .thenExecute(() -> {
                        var tile = helper.<AutoChiselBlockEntity>getBlockEntity(pos);
                        helper.assertEquals(pos, AutoChiselBlockEntity.Status.NO_LUMEN, tile.getStatus());
                        tile.getLumenHandler().fill(LumenAS.EVORSIO.get().stack(1000), ILumenHandler.Action.EXECUTE);
                    })
                    .thenWaitUntil(() -> {
                        var items = helper.<AutoChiselBlockEntity>getBlockEntity(pos).getInventory();
                        int dust = 0;
                        for (int i = 0; i < items.getSlots(); i++) {
                            if (items.getStackInSlot(i).is(ItemsAS.STARDUST.get()))
                                dust += items.getStackInSlot(i).getCount();
                        }
                        helper.check(dust > 1, "no stardust", pos);
                    })
                    .thenSucceed();
        }).maxTicks(2400);
    }

    private static StarlightTransmissionPacket light(BaseConstellation constellation) {
        return new StarlightTransmissionPacket(constellation, 1);
    }

    /** The tunnel carries a beam to the chamber at its other end, which pulls and returns what it changes. */
    @TestPlot("astral_starlight_tunnel")
    public static void tunnel(PlotBuilder plot) {
        network(plot);
        var chamber = new BlockPos(0, 1, 2);
        plot.block(chamber, AstralContent.STARLIGHT_TRANSMUTATION_CHAMBER.get());
        plot.cable(new BlockPos(0, 0, 1));
        plot.cable(new BlockPos(0, 0, 2));
        plot.cable(new BlockPos(0, 1, 1)).part(Direction.SOUTH, part(AstralContent.STARLIGHT_P2P_TUNNEL));
        plot.cable(CABLE.west()).part(Direction.UP, part(AstralContent.STARLIGHT_P2P_TUNNEL));
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    appeng.server.testplots.P2PPlotHelper.linkTunnels(helper.getGrid(CABLE),
                            StarlightP2PTunnelPart.class, helper.absolutePos(CABLE.west()),
                            helper.absolutePos(new BlockPos(0, 1, 1)));
                    insert(helper, item(BlocksAS.MARBLE_RAW.get()), 64);
                    insert(helper, item(Items.CRAFTING_TABLE), 1);
                    var tile = helper.<StarlightTransmutationBlockEntity>getBlockEntity(chamber);
                    helper.check(tile.setPullMarker(0, new ItemStack(BlocksAS.MARBLE_RAW.get(), 4))
                            && tile.setPullMarker(1, new ItemStack(Items.CRAFTING_TABLE)), "not taken", chamber);
                    if (!tile.isAutoPull())
                        tile.toggleAutoPull();
                })
                .thenWaitUntil(() -> {
                    helper.check(StarlightP2PTransport.receiveAt(helper.getLevel(), helper.absolutePos(CABLE.west()),
                            light(ConstellationsAS.AEVITAS.get())), "no input", CABLE.west());
                    helper.check(helper.<StarlightTransmutationBlockEntity>getBlockEntity(chamber).hasStarlight(),
                            "no starlight", chamber);
                    helper.assertEquals(chamber, 1L, stored(helper, item(BlocksAS.ALTAR_ILLUMINATION.get())));
                })
                .thenExecute(() -> helper.check(stored(helper, item(BlocksAS.MARBLE_RAW.get())) <= 60,
                        "no marble used"))
                .thenSucceed()).maxTicks(2400);
    }

    /** In survival the blocks come from the linked network, and a second use has nothing left to do. */
    @TestPlot("astral_wand")
    public static void wand(PlotBuilder plot) {
        network(plot);
        plot.block("[-10,-4] -1 [-4,4]", Blocks.STONE);
        plot.blockState(MACHINE, AEBlocks.WIRELESS_ACCESS_POINT.block().defaultBlockState()
                .setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING, Direction.UP));
        plot.block("[-10,-3] [0,9] [-4,4]", Blocks.AIR);
        var infuser = new BlockPos(-6, 3, 0);
        plot.block(infuser, BlocksAS.INFUSER.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(MACHINE))
                .thenExecute(() -> {
                    var tile = helper.<TileEntityTick<?>>getBlockEntity(infuser);
                    var structure = ((ObserverProviderStructure) tile.getRequiredObserver().observer().get())
                            .getStructure();
                    for (var block : structure.getContents().values()) {
                        insert(helper, item(block.getDescriptiveState(0).getBlock()), 1);
                    }
                    insert(helper, liquidStarlight(), 64000);
                    var player = player(helper, infuser.above(2), GameType.SURVIVAL);
                    var wand = AstralContent.ME_RESONATING_WAND.toStack();
                    player.setItemInHand(InteractionHand.MAIN_HAND, wand);
                    appeng.integration.modules.astralsorcery.wand.WandStructureBuilder.build(player, wand, tile,
                            Direction.UP);
                    helper.assertEquals(CABLE, 64000L, stored(helper, liquidStarlight()));
                    wand.set(AEComponents.WIRELESS_LINK_TARGET,
                            GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(MACHINE)));
                    appeng.integration.modules.astralsorcery.wand.WandStructureBuilder.build(player, wand, tile,
                            Direction.UP);
                    helper.check(stored(helper, liquidStarlight()) < 64000, "no pools built", infuser);
                    helper.check(wand.getOrDefault(MEResonatingWandItem.RETURN_BUFFER.get(), List.of()).isEmpty(),
                            "blocks left in the wand");
                })
                .thenWaitUntil(() -> helper.check(helper.<TileEntityTick<?>>getBlockEntity(infuser).hasStructure(),
                        "no structure", infuser))
                .thenSucceed()).maxTicks(400);
    }

    /** Breaks what drops something and leaves the rest alone. */
    @TestPlot("astral_non_empty_plane")
    public static void nonEmptyPlane(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.UP, part(AstralContent.NON_EMPTY_ANNIHILATION_PLANE))
                .part(Direction.WEST, part(AstralContent.NON_EMPTY_ANNIHILATION_PLANE));
        plot.block(CABLE.above(), Blocks.GLASS);
        plot.block(CABLE.west(), Blocks.COBBLESTONE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 1L, stored(helper, item(Items.COBBLESTONE))))
                .thenIdle(40)
                .thenExecute(() -> helper.assertBlockPresent(Blocks.GLASS, CABLE.above()))
                .thenSucceed()).maxTicks(400);
    }

    /** Every block gives itself back, and a pickaxe is its tool. */
    @TestPlot("astral_drops")
    public static void drops(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            int checked = 0;
            for (var block : net.minecraft.core.registries.BuiltInRegistries.BLOCK) {
                var id = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block);
                if (!block.getClass().getPackageName().startsWith("appeng.block.astral")
                        || block.asItem() == Items.AIR || block == AstralContent.ASTRAL_FLUIX_CLUSTER.get())
                    continue;
                var tool = new ItemStack(Items.DIAMOND_PICKAXE);
                var state = block.defaultBlockState();
                helper.check(tool.isCorrectToolForDrops(state) || !state.requiresCorrectToolForDrops(),
                        "cannot be mined: " + id);
                var drops = net.minecraft.world.level.block.Block.getDrops(state, helper.getLevel(),
                        helper.absolutePos(BlockPos.ZERO), null, null, tool);
                helper.check(drops.stream().anyMatch(drop -> drop.is(block.asItem())), "no drop: " + id);
                checked++;
            }
            helper.check(checked > 8, "nothing checked");
            helper.succeed();
        });
    }

    /** It turns the trees that grow around it into its own, and what they give goes to the network. */
    @TestPlot("astral_tree_beacon")
    public static void treeBeacon(PlotBuilder plot) {
        network(plot);
        // It needs firm ground, which a cable is not
        var beacon = CABLE.east().above();
        plot.block("[-6,6] -1 [-9,3]", Blocks.DIRT);
        plot.block("[-6,6] [2,14] [-9,3]", Blocks.AIR);
        plot.block(beacon, AstralContent.ME_TREE_BEACON.get());
        var sapling = new BlockPos(0, 0, -5);
        plot.block(sapling, Blocks.OAK_SAPLING);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenIdle(40)
                .thenWaitUntil(() -> {
                    var state = helper.getBlockState(sapling);
                    if (state.getBlock() instanceof net.minecraft.world.level.block.SaplingBlock block) {
                        block.advanceTree(helper.getLevel(), helper.absolutePos(sapling), state,
                                helper.getLevel().random);
                        throw new net.minecraft.gametest.framework.GameTestAssertException("not grown");
                    }
                })
                .thenWaitUntil(() -> {
                    helper.<appeng.blockentity.astral.METreeBeaconBlockEntity>getBlockEntity(beacon)
                            .receiveStarlight(helper.getLevel(), light(ConstellationsAS.AEVITAS.get()));
                    helper.check(stored(helper, item(Items.OAK_LOG)) > 0, "no wood", beacon);
                })
                .thenSucceed()).maxTicks(2400);
    }

    /** With prismatic lumen a relay attunes a crystal without the sky, and the lumen is paid once. */
    @TestPlot("astral_attunement")
    public static void attunement(PlotBuilder plot) {
        var altar = new BlockPos(0, 4, 0);
        plot.block("[-9,9] 0 [-9,9]", Blocks.STONE);
        plot.block("[-9,9] [1,12] [-9,9]", Blocks.AIR);
        plot.block(altar, AstralContent.IRIDESCENT_ATTUNEMENT_ALTAR.get());
        var station = appeng.integration.modules.astralsorcery.attunement.AttunementLayout.STATIONS.getFirst();
        var relay = altar.offset(station.offset());
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> buildStructure(helper, altar))
                .thenExecute(() -> {
                    if (helper.getBlockState(relay).isAir()) {
                        helper.setBlock(relay, AstralContent.CONSTELLATION_RELAY.get());
                    }
                })
                .thenWaitUntil(() -> helper.check(
                        helper.<TileEntityTick<?>>getBlockEntity(altar).hasStructure(), "no structure", altar))
                .thenExecute(() -> {
                    helper.<appeng.blockentity.astral.IridescentAttunementBlockEntity>getBlockEntity(altar)
                            .getLumenHandler()
                            .fill(LumenAS.PRISMATIC.get().stack(500), ILumenHandler.Action.EXECUTE);
                    var left = helper.<appeng.blockentity.astral.ConstellationRelayBlockEntity>getBlockEntity(relay)
                            .getInventory().insertItem(0, ItemsAS.ROCK_CRYSTAL.toStack(), false);
                    helper.check(left.isEmpty(), "crystal not taken", relay);
                })
                // Crystals drop as an entity of their own type
                .thenWaitUntil(() -> helper.check(helper.getLevel()
                        .getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class,
                                new net.minecraft.world.phys.AABB(helper.absolutePos(relay)).inflate(3))
                        .stream().anyMatch(drop -> drop.getItem().is(ItemsAS.ATTUNED_ROCK_CRYSTAL.get())),
                        "no attuned crystal", relay))
                .thenExecute(() -> {
                    int lumen = helper.<appeng.blockentity.astral.IridescentAttunementBlockEntity>getBlockEntity(altar)
                            .getLumenAmount();
                    helper.check(lumen == 450 || lumen == 500, "lumen: " + lumen);
                })
                .thenSucceed()).maxTicks(2400);
    }

    /** It prepares an empty cell by itself, and there is a way back inside. */
    @TestPlot("astral_gateway")
    public static void gateway(PlotBuilder plot) {
        var pos = new BlockPos(0, 4, 0);
        plot.block("[-6,6] 0 [-6,6]", Blocks.STONE);
        plot.block("[-6,6] [1,10] [-6,6]", Blocks.AIR);
        plot.block(pos, AstralContent.ME_CELESTIAL_GATEWAY.get());
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> buildStructure(helper, pos))
                .thenWaitUntil(() -> {
                    var tile = helper.<TileEntityTick<?>>getBlockEntity(pos);
                    helper.check(tile.hasStructure() && tile.doesSeeSky(), "no structure", pos);
                })
                .thenExecute(() -> helper.<appeng.blockentity.astral.MECelestialGatewayBlockEntity>getBlockEntity(pos)
                        .getInventory()
                        .insertItem(0, AEItems.SPATIAL_CELL16.stack(), false))
                .thenWaitUntil(() -> {
                    var cell = helper.<appeng.blockentity.astral.MECelestialGatewayBlockEntity>getBlockEntity(pos)
                            .getInventory().getStackInSlot(0);
                    var info = cell.get(AEComponents.SPATIAL_PLOT_INFO);
                    helper.check(info != null, "no plot", pos);
                    var plotInCell = appeng.spatial.SpatialStoragePlotManager.INSTANCE.getPlot(info.id());
                    var level = appeng.spatial.SpatialStoragePlotManager.INSTANCE.getLevel();
                    var here = GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(pos));
                    helper.check(BlockPos.betweenClosedStream(plotInCell.getOrigin(),
                            plotInCell.getOrigin().offset(plotInCell.getSize()).offset(-1, -1, -1))
                            .anyMatch(at -> level.getBlockState(at).is(AstralContent.SPATIAL_RETURN_PORTAL.get())
                                    && level.getBlockEntity(
                                            at) instanceof appeng.blockentity.astral.SpatialReturnPortalBlockEntity portal
                                    && portal.isBoundTo(here)),
                            "no way back", pos);
                })
                .thenSucceed()).maxTicks(2400);
    }
}
