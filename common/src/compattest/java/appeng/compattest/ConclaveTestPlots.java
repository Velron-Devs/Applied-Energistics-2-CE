package appeng.compattest;

import java.util.List;
import java.util.stream.Stream;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.config.Actionable;
import appeng.api.networking.pathing.ChannelMode;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarBlockEntity;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.cable.EtherealCableBlockEntity;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.conclave.ConclaveAltar;
import appeng.integration.modules.occultism.conclave.ConclaveMenu;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.conclave.Demon;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * The Ascension Seals, the Conclave and the Ethereal ME Cables. Both loaders run these.
 */
@TestPlotClass
public final class ConclaveTestPlots {
    private static final BlockPos THRONE = BlockPos.ZERO;
    private static final BlockPos DRIVE = THRONE.north();
    private static final BlockPos CPU = THRONE.south();

    private ConclaveTestPlots() {
    }

    // Ascension

    @TestPlot("occultism_ascension")
    public static void ascension(PlotBuilder plot) {
        var altar = new BlockPos(0, 0, 0);
        var summoner = new BlockPos(2, 0, 0);
        plot.block(altar, OccultismContent.SOUL_ALTAR);
        plot.block(summoner, OccultismContent.SUMMONER);
        plot.test(helper -> {
            var player = helper.makeMockPlayer(GameType.SURVIVAL);
            SoulAltarBlockEntity altarEntity = helper.getBlockEntity(altar);
            var radius = altarEntity.getRadius();
            var energy = altarEntity.getEnergyCost(EntityType.PIG);

            helper.check(getOnlyDrop(helper, altar).get(DataComponents.BLOCK_STATE) == null, "drop doesn't stack",
                    altar);
            var afrit = OccultismContent.ASCENSION_SEALS.get(ChamberTier.AFRIT).stack(2);
            click(helper, player, altar, afrit, false);
            helper.assertBlockProperty(altar, Ascension.PROPERTY, ChamberTier.FOLIOT);
            click(helper, player, altar, OccultismContent.ASCENSION_SEALS.get(ChamberTier.DJINNI).stack(), true);
            helper.check(player.getMainHandItem().isEmpty(), "seal not used up", altar);
            helper.assertBlockProperty(altar, Ascension.PROPERTY, ChamberTier.DJINNI);
            helper.check(altarEntity == helper.getBlockEntity(altar), "another block entity", altar);
            helper.assertEquals(altar, radius + 2, altarEntity.getRadius());
            helper.assertEquals(altar, energy, altarEntity.getEnergyCost(EntityType.PIG));
            click(helper, player, altar, afrit, false);
            click(helper, player, altar, afrit, false);
            helper.assertEquals(altar, 1, afrit.getCount());
            click(helper, player, altar, OccultismContent.ASCENSION_SEALS.get(ChamberTier.MARID).stack(), false);
            helper.assertEquals(altar, radius + 6, altarEntity.getRadius());
            helper.assertEquals(altar, energy / 2, altarEntity.getEnergyCost(EntityType.PIG));

            var drop = getOnlyDrop(helper, altar);
            helper.assertEquals(altar, ChamberTier.MARID, Ascension.of(drop));

            SummonerBlockEntity summonerEntity = helper.getBlockEntity(summoner);
            helper.assertEquals(summoner, 4, summonerEntity.getLimit());
            helper.check(!summonerEntity.canUseAnchors(), "anchors", summoner);
            helper.setBlock(summoner, helper.getBlockState(summoner).setValue(Ascension.PROPERTY, ChamberTier.MARID));
            helper.assertEquals(summoner, 32, summonerEntity.getLimit());
            helper.check(summonerEntity.canUseAnchors(), "no anchors", summoner);
            helper.succeed();
        });
    }

    private static ItemStack getOnlyDrop(PlotTestHelper helper, BlockPos pos) {
        var drops = Block.getDrops(helper.getBlockState(pos), helper.getLevel(), helper.absolutePos(pos),
                helper.getBlockEntity(pos));
        helper.assertEquals(pos, 1, drops.size());
        return drops.getFirst();
    }

    private static void click(PlotTestHelper helper, Player player, BlockPos pos, ItemStack stack, boolean sneaking) {
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        var absolute = helper.absolutePos(pos);
        var hit = new BlockHitResult(absolute.getCenter(), Direction.UP, absolute, false);
        if (sneaking) {
            stack.useOn(new UseOnContext(player, InteractionHand.MAIN_HAND, hit));
        } else {
            helper.getLevel().getBlockState(absolute).useItemOn(stack, helper.getLevel(), player,
                    InteractionHand.MAIN_HAND, hit);
        }
    }

    // Conclave

    private static void altar(PlotBuilder plot, BlockPos throne, ConclaveAltar altar) {
        plot.block(throne, OccultismContent.CONCLAVE_THRONE);
        for (var pos : BlockPos.betweenClosed(throne.offset(-altar.getRadius(), -1, -altar.getRadius()),
                throne.offset(altar.getRadius(), -1, altar.getRadius()))) {
            plot.block(pos.immutable(), OccultismContent.CONCLAVE_STONE);
        }
        for (var column : altar.getColumns()) {
            for (var y = 0; y < altar.getColumnHeight(); y++) {
                plot.block(throne.offset(column).above(y), OccultismContent.CONCLAVE_PILLAR);
            }
            plot.block(throne.offset(column).above(altar.getColumnHeight()), Blocks.CANDLE);
        }
    }

    /** The altar with a throne, a drive and energy. */
    private static void network(PlotBuilder plot, ConclaveAltar altar) {
        altar(plot, THRONE, altar);
        plot.creativeEnergyCell(THRONE.west());
        plot.blockEntity(DRIVE, AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(OccultismContent.CELLS.get("64k").stack());
        });
    }

    private static ConclaveThroneBlockEntity getThrone(PlotTestHelper helper) {
        return helper.getBlockEntity(THRONE);
    }

    private static void waitForNetwork(PlotTestHelper helper) {
        helper.check(getThrone(helper).getMainNode().isActive(), "offline", THRONE);
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(THRONE).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static long store(PlotTestHelper helper, AEKey what, long amount) {
        return helper.getGrid(THRONE).getStorageService().getInventory().insert(what, amount, Actionable.MODULATE,
                new BaseActionSource());
    }

    private static void prepare(PlotTestHelper helper, Demon demon) {
        var throne = getThrone(helper);
        throne.setSigil(OccultismContent.SIGILS.get(demon).stack());
        for (var stack : demon.getSacrifice()) {
            helper.assertEquals(THRONE, stack.amount(), store(helper, stack.what(), stack.amount()));
        }
    }

    /** One tick later, as the network only then knows what it stores. */
    private static void summon(PlotTestHelper helper, Demon demon) {
        var throne = getThrone(helper);
        var problem = throne.findProblem();
        var before = demon.getSacrifice().stream().map(stack -> stored(helper, stack.what())).toList();
        helper.check(problem == null, "problem: " + (problem == null ? "" : problem.getString()), THRONE);
        helper.check(throne.summon(), "not summoned", THRONE);
        helper.assertEquals(THRONE, demon, throne.getPact());
        for (var i = 0; i < before.size(); i++) {
            var stack = demon.getSacrifice().get(i);
            helper.assertEquals(THRONE, before.get(i) - stack.amount(), stored(helper, stack.what()));
        }
    }

    /**
     * What is needed for a pact, and what ends it.
     */
    @TestPlot("occultism_conclave_pact")
    public static void pact(PlotBuilder plot) {
        network(plot, ConclaveAltar.LESSER);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    var throne = getThrone(helper);
                    helper.check(throne.findProblem() != null && !throne.summon(), "without a sigil", THRONE);
                    // Kings need the other altar
                    prepare(helper, Demon.ZAGAN);
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    helper.check(!getThrone(helper).summon(), "a king", THRONE);
                    getThrone(helper).takeSigil();
                    prepare(helper, Demon.MARBAS);
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    summon(helper, Demon.MARBAS);
                    var throne = getThrone(helper);
                    var menu = new ConclaveMenu(ConclaveMenu.TYPE, 1,
                            helper.makeMockPlayer(GameType.SURVIVAL).getInventory(), throne);
                    menu.broadcastChanges();
                    helper.check(!menu.state.lines().isEmpty() && menu.state.problem().isEmpty(), "menu", THRONE);
                    helper.check(throne.getTicksUntilTribute() > 1000, "tribute too soon", THRONE);

                    // Exactly what it wants, and its time comes
                    store(helper, MobSoulKey.of(throne.getWhim()), 8);
                    letTributeCome(helper);
                })
                .thenWaitUntil(() -> helper.check(getThrone(helper).getTicksUntilTribute() > 1000, "not taken",
                        THRONE))
                .thenExecute(() -> {
                    helper.assertEquals(THRONE, Demon.MARBAS, getThrone(helper).getPact());
                    helper.assertEquals(THRONE, 0L, countSouls(helper));
                    // It takes twice as many of the others
                    var other = Demon.MARBAS.getTheme().stream().filter(type -> type != getThrone(helper).getWhim())
                            .findFirst().orElseThrow();
                    store(helper, MobSoulKey.of(other), 17);
                    letTributeCome(helper);
                })
                .thenWaitUntil(() -> helper.assertEquals(THRONE, 1L, countSouls(helper)))
                .thenExecute(() -> {
                    helper.assertEquals(THRONE, Demon.MARBAS, getThrone(helper).getPact());
                    // One is not enough, and it stays there
                    letTributeCome(helper);
                })
                .thenWaitUntil(() -> helper.check(getThrone(helper).getPact() == null, "still here", THRONE))
                .thenExecute(() -> {
                    helper.assertEquals(THRONE, 1L, countSouls(helper));
                    helper.check(getThrone(helper).getEnding() != null, "no reason", THRONE);
                    prepare(helper, Demon.MARBAS);
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    summon(helper, Demon.MARBAS);
                    helper.setBlock(THRONE.offset(2, 2, 2), Blocks.AIR);
                })
                .thenWaitUntil(() -> helper.check(getThrone(helper).getPact() == null, "without a candle", THRONE))
                .thenSucceed()).maxTicks(500);
    }

    private static long countSouls(PlotTestHelper helper) {
        return Demon.MARBAS.getTheme().stream().mapToLong(type -> stored(helper, MobSoulKey.of(type))).sum();
    }

    private static void letTributeCome(PlotTestHelper helper) {
        var throne = getThrone(helper);
        var registries = helper.getLevel().registryAccess();
        var data = throne.saveWithoutMetadata(registries);
        data.putLong("nextTribute", helper.getLevel().getGameTime() + 5);
        throne.loadTag(data, registries);
    }

    @TestPlot("occultism_conclave_paimon")
    public static void paimon(PlotBuilder plot) {
        network(plot, ConclaveAltar.GREATER);
        plot.block(CPU, AEBlocks.CRAFTING_STORAGE_64K);
        plot.test(helper -> {
            var job = new TestCraftingJob[1];
            var cake = AEItemKey.of(Items.CAKE);
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> {
                        helper.check(!helper.getGrid(THRONE).getCraftingService().isCraftable(cake), "before", THRONE);
                        prepare(helper, Demon.PAIMON);
                        store(helper, AEItemKey.of(Items.MILK_BUCKET), 3);
                        store(helper, AEItemKey.of(Items.WHEAT), 3);
                        store(helper, AEItemKey.of(Items.EGG), 1);
                        store(helper, AEItemKey.of(Items.SUGAR_CANE), 2);
                        store(helper, AEItemKey.of(Items.OAK_LOG), 1);
                    })
                    .thenIdle(3)
                    .thenExecute(() -> summon(helper, Demon.PAIMON))
                    .thenWaitUntil(() -> helper.check(
                            helper.getGrid(THRONE).getCraftingService().isCraftable(cake), "no patterns", THRONE))
                    .thenExecute(() -> job[0] = new TestCraftingJob(helper, THRONE, cake, 1))
                    .thenWaitUntil(() -> job[0].tickUntilStarted())
                    .thenWaitUntil(() -> {
                        helper.assertEquals(THRONE, 1L, stored(helper, cake));
                        helper.assertEquals(THRONE, 3L, stored(helper, AEItemKey.of(Items.BUCKET)));
                    })
                    // Through planks
                    .thenExecute(() -> {
                        job[0] = new TestCraftingJob(helper, THRONE, AEItemKey.of(Items.CRAFTING_TABLE), 1);
                    })
                    .thenWaitUntil(() -> job[0].tickUntilStarted())
                    .thenWaitUntil(() -> helper.assertEquals(THRONE, 1L,
                            stored(helper, AEItemKey.of(Items.CRAFTING_TABLE))))
                    .thenIdle(3)
                    .thenExecute(() -> {
                        helper.check(helper.getGrid(THRONE).getCraftingService().getCpus().stream()
                                .noneMatch(cpu -> cpu.isBusy()), "still waiting", CPU);
                        getThrone(helper).dismiss();
                    })
                    .thenWaitUntil(() -> helper.check(
                            !helper.getGrid(THRONE).getCraftingService().isCraftable(cake), "after", THRONE))
                    .thenSucceed();
        }).maxTicks(600);
    }

    /**
     * More devices than an ad-hoc network can have.
     */
    @TestPlot("occultism_conclave_belial")
    public static void belial(PlotBuilder plot) {
        network(plot, ConclaveAltar.GREATER);
        var devices = Stream.iterate(CPU, BlockPos::above).limit(4)
                .flatMap(pos -> Stream.of(pos, pos.east(), pos.west())).toList();
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> prepare(helper, Demon.BELIAL))
                .thenIdle(3)
                .thenExecute(() -> {
                    summon(helper, Demon.BELIAL);
                    devices.forEach(pos -> helper.setBlock(pos, AEBlocks.INTERFACE.block()));
                })
                .thenWaitUntil(() -> checkDevices(helper, devices, true))
                .thenIdle(100)
                .thenExecute(() -> {
                    checkDevices(helper, devices, true);
                    helper.assertEquals(THRONE, Demon.BELIAL, getThrone(helper).getPact());
                    getThrone(helper).dismiss();
                })
                .thenWaitUntil(() -> checkDevices(helper, devices, false))
                .thenExecute(() -> helper.assertEquals(THRONE, AEConfig.instance().getChannelMode(),
                        helper.getGrid(THRONE).getPathingService().getChannelMode()))
                .thenSucceed()).maxTicks(500);
    }

    private static void checkDevices(PlotTestHelper helper, List<BlockPos> devices, boolean online) {
        helper.check(online == (helper.getGrid(THRONE).getPathingService().getChannelMode() == ChannelMode.INFINITE),
                "channels", THRONE);
        for (var pos : devices) {
            var node = helper.getGridNode(pos);
            helper.check(node != null && node.isActive() == online, "active: " + !online, pos);
        }
    }

    @TestPlot("occultism_conclave_zagan")
    public static void zagan(PlotBuilder plot) {
        network(plot, ConclaveAltar.GREATER);
        plot.test(helper -> {
            var raw = AEItemKey.of(Items.RAW_IRON);
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> prepare(helper, Demon.ZAGAN))
                    .thenIdle(3)
                    .thenExecute(() -> summon(helper, Demon.ZAGAN))
                    .thenIdle(3)
                    .thenExecute(() -> {
                        helper.assertEquals(THRONE, 10L, store(helper, raw, 10));
                        helper.assertEquals(THRONE, 4L, store(helper, AEItemKey.of(Items.DEEPSLATE_GOLD_ORE), 4));
                        helper.assertEquals(THRONE, 5L, store(helper, AEItemKey.of(Items.COBBLESTONE), 5));
                    })
                    .thenWaitUntil(() -> helper.assertEquals(THRONE, 20L,
                            stored(helper, AEItemKey.of(Items.IRON_INGOT))))
                    .thenExecute(() -> {
                        helper.assertEquals(THRONE, 8L, stored(helper, AEItemKey.of(Items.GOLD_INGOT)));
                        helper.assertEquals(THRONE, 5L, stored(helper, AEItemKey.of(Items.COBBLESTONE)));
                        helper.assertEquals(THRONE, 0L, stored(helper, raw));

                        // The rest is stored as it is
                        var capacity = AEConfig.instance().getConclaveZaganCapacity();
                        helper.assertEquals(THRONE, capacity / 2 + 7L, store(helper, raw, capacity / 2 + 7));
                        helper.assertEquals(THRONE, 7L, stored(helper, raw));
                    })
                    .thenSucceed();
        }).maxTicks(300);
    }

    /**
     * A vault without cells, that moves with its throne.
     */
    @TestPlot("occultism_conclave_bune")
    public static void bune(PlotBuilder plot) {
        network(plot, ConclaveAltar.LESSER);
        plot.test(helper -> {
            var diamond = AEItemKey.of(Items.DIAMOND);
            var amount = 5_000_000_000_000L;
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> prepare(helper, Demon.BUNE))
                    .thenIdle(3)
                    .thenExecute(() -> summon(helper, Demon.BUNE))
                    .thenIdle(3)
                    .thenExecute(() -> {
                        helper.setBlock(DRIVE, Blocks.AIR);
                        getThrone(helper).setSigil(OccultismContent.SIGILS.get(Demon.BUNE).stack());
                    })
                    .thenIdle(5)
                    .thenExecute(() -> {
                        helper.assertEquals(THRONE, amount, store(helper, diamond, amount));
                        var throne = getThrone(helper);
                        throne.dismiss();
                        helper.assertEquals(THRONE, 0L, stored(helper, diamond));

                        var drops = Block.getDrops(helper.getBlockState(THRONE), helper.getLevel(),
                                helper.absolutePos(THRONE), throne);
                        var item = drops.stream().filter(OccultismContent.CONCLAVE_THRONE::is).findFirst()
                                .orElseThrow();
                        helper.check(item.has(OccultismContent.BUNE_VAULT), "no vault on the item", THRONE);
                        helper.setBlock(THRONE, Blocks.AIR);
                        helper.setBlock(DRIVE, AEBlocks.DRIVE.block());
                        DriveBlockEntity drive = helper.getBlockEntity(DRIVE);
                        drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
                        drive.getInternalInventory().addItems(OccultismContent.CELLS.get("64k").stack());
                        helper.setBlock(THRONE, OccultismContent.CONCLAVE_THRONE.block());
                        OccultismContent.CONCLAVE_THRONE.block().setPlacedBy(helper.getLevel(),
                                helper.absolutePos(THRONE), helper.getBlockState(THRONE),
                                helper.makeMockPlayer(GameType.SURVIVAL), item);
                    })
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenIdle(5)
                    .thenExecute(() -> prepare(helper, Demon.BUNE))
                    .thenIdle(3)
                    .thenExecute(() -> summon(helper, Demon.BUNE))
                    .thenWaitUntil(() -> helper.assertEquals(THRONE, amount, stored(helper, diamond)))
                    .thenSucceed();
        }).maxTicks(400);
    }

    /**
     * A furnace next to a Pattern Provider, against one that is not.
     */
    @TestPlot("occultism_conclave_marbas")
    public static void marbas(PlotBuilder plot) {
        network(plot, ConclaveAltar.LESSER);
        var provider = CPU.above();
        var fast = provider.above();
        var slow = provider.east(2);
        plot.block(CPU, AEBlocks.INTERFACE);
        plot.block(provider, AEBlocks.PATTERN_PROVIDER);
        plot.block(fast, Blocks.FURNACE);
        plot.block(slow, Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> prepare(helper, Demon.MARBAS))
                .thenIdle(3)
                .thenExecute(() -> summon(helper, Demon.MARBAS))
                .thenIdle(25)
                .thenExecute(() -> {
                    // With the interface on its other side
                    helper.assertEquals(THRONE, 2, getThrone(helper).getSpedUpMachines());
                    for (var pos : List.of(fast, slow)) {
                        AbstractFurnaceBlockEntity furnace = helper.getBlockEntity(pos);
                        furnace.setItem(0, new ItemStack(Items.RAW_IRON, 64));
                        furnace.setItem(1, new ItemStack(Items.COAL, 64));
                    }
                })
                .thenIdle(420)
                .thenExecute(() -> {
                    helper.assertEquals(slow, 2, getResult(helper, slow));
                    helper.assertEquals(fast, 4, getResult(helper, fast));
                })
                .thenSucceed()).maxTicks(700);
    }

    private static int getResult(PlotTestHelper helper, BlockPos pos) {
        AbstractFurnaceBlockEntity furnace = helper.getBlockEntity(pos);
        return furnace.getItem(2).getCount();
    }

    @TestPlot("occultism_conclave_glasya")
    public static void glasya(PlotBuilder plot) {
        network(plot, ConclaveAltar.LESSER);
        plot.block(CPU, OccultismContent.SOUL_ALTAR);
        plot.test(helper -> {
            var radius = new int[1];
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> {
                        SoulAltarBlockEntity altar = helper.getBlockEntity(CPU);
                        radius[0] = altar.getRadius();
                        prepare(helper, Demon.GLASYA_LABOLAS);
                    })
                    .thenIdle(3)
                    .thenExecute(() -> {
                        summon(helper, Demon.GLASYA_LABOLAS);
                    })
                    .thenIdle(25)
                    .thenExecute(() -> {
                        SoulAltarBlockEntity altar = helper.getBlockEntity(CPU);
                        helper.assertEquals(CPU, radius[0] + AEConfig.instance().getConclaveGlasyaRadius(),
                                altar.getRadius());
                        helper.assertEquals(CPU, 0.0, altar.getEnergyCost(EntityType.PIG));
                        LivingEntity pig = helper.spawnWithNoFreeWill(EntityType.PIG, CPU.above(2));
                        pig.kill();
                        pig.discard();
                        helper.assertEquals(CPU, 2L, stored(helper, MobSoulKey.of(EntityType.PIG)));
                    })
                    .thenSucceed();
        }).maxTicks(200);
    }

    // Ethereal cables

    /**
     * It carries a network as other cables do, and only so many channels.
     */
    @TestPlot("occultism_ethereal_cable")
    public static void etherealCable(PlotBuilder plot) {
        var start = BlockPos.ZERO;
        plot.block(start, AEBlocks.CONTROLLER);
        plot.creativeEnergyCell(start.below());
        // With nine devices on each: too many for the normal one
        for (var x = 1; x <= 9; x++) {
            plot.block(start.east(x), OccultismContent.ETHEREAL_CABLE);
            plot.block(start.east(x).above(), AEBlocks.INTERFACE);
            plot.block(start.west(x), OccultismContent.DENSE_ETHEREAL_CABLE);
            plot.block(start.west(x).above(), AEBlocks.INTERFACE);
        }
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> {
                    helper.assertEquals(start.west(), EtherealCableBlockEntity.Status.ONLINE,
                            helper.<EtherealCableBlockEntity>getBlockEntity(start.west()).getStatus());
                    helper.assertEquals(start.east(), EtherealCableBlockEntity.Status.FULL,
                            helper.<EtherealCableBlockEntity>getBlockEntity(start.east()).getStatus());
                })
                .thenExecute(() -> {
                    helper.assertEquals(start.east(), 8L, countActive(helper, start.east(), Direction.EAST));
                    helper.assertEquals(start.west(), 9L, countActive(helper, start.west(), Direction.WEST));
                    var connections = EtherealCableBlockEntity.Connections.find(helper.getLevel(),
                            helper.absolutePos(start.east(2)));
                    helper.check(connections.hasCable(Direction.EAST) && connections.hasCable(Direction.WEST)
                            && connections.hasDevice(Direction.UP) && !connections.hasDevice(Direction.DOWN),
                            "connections: " + connections, start.east(2));
                    var pos = helper.absolutePos(start.east());
                    helper.check(helper.getLevel().getBlockState(pos).getShape(helper.getLevel(), pos).isEmpty(),
                            "can be seen", start.east());
                })
                .thenSucceed()).maxTicks(200);
    }

    private static long countActive(PlotTestHelper helper, BlockPos start, Direction side) {
        return Stream.iterate(start, pos -> pos.relative(side)).limit(9)
                .filter(pos -> helper.getGridNode(pos.above()).isActive()).count();
    }

    @TestPlot("occultism_conclave_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, OccultismContent.CONCLAVE_STONE);
        plot.test(helper -> {
            var ids = Stream.concat(
                    Stream.of("conclave_stone", "conclave_pillar", "craft_conclave_throne", "craft_ethereal_cable",
                            "craft_ethereal_cable_dense", "craft_ascension_seal_djinni", "craft_ascension_seal_afrit",
                            "craft_ascension_seal_marid"),
                    Stream.of(Demon.values()).map(demon -> "craft_sigil_" + demon.getId())).toList();
            for (var id : ids) {
                var recipe = helper.getLevel().getRecipeManager().byKey(AppEng.makeId("occultism/" + id)).orElse(null);
                helper.check(recipe != null, "no recipe " + id);
                helper.check(!recipe.value().getResultItem(helper.getLevel().registryAccess()).isEmpty(),
                        "no result: " + id);
                for (var ingredient : recipe.value().getIngredients()) {
                    helper.check(ingredient.isEmpty() || ingredient.getItems().length > 0
                            && !ingredient.getItems()[0].is(Items.BARRIER), "ingredient in " + id);
                }
            }
            for (var demon : Demon.values()) {
                for (var stack : demon.getSacrifice()) {
                    helper.check(!(stack.what() instanceof AEItemKey item) || item.getItem() != Items.AIR,
                            "sacrifice of " + demon);
                }
            }
            helper.succeed();
        });
    }
}
