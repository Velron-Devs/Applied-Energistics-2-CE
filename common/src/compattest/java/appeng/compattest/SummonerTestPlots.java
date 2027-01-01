package appeng.compattest;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

import appeng.api.config.Actionable;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulMobs;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberRituals;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.summoner.RitualTerminalMenu;
import appeng.integration.modules.occultism.summoner.SoulEmitterBlock;
import appeng.integration.modules.occultism.summoner.SoulEmitterBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonKey;
import appeng.integration.modules.occultism.summoner.SummonPattern;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonerMenu;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;
import appeng.util.SettingsFrom;

/**
 * The Summoner, its anchors, the Soul Emitter and the Ritual Terminal. Both loaders run these.
 */
@TestPlotClass
public final class SummonerTestPlots {
    private static final BlockPos SUMMONER = BlockPos.ZERO;
    private static final BlockPos CHAMBER = SUMMONER.north();
    private static final BlockPos EMITTER = SUMMONER.south();
    private static final BlockPos TERMINAL = new BlockPos(1, 0, -1);
    private static final BlockPos ANCHOR = new BlockPos(-1, 0, 2);
    private static final MobSoulKey COW = MobSoulKey.of(EntityType.COW);
    private static final SummonTarget COW_TARGET = SummonTarget.ofSoul(EntityType.COW);

    private SummonerTestPlots() {
    }

    private static void network(PlotBuilder plot) {
        plot.blockState(SUMMONER, OccultismContent.SUMMONER.block().defaultBlockState().setValue(Ascension.PROPERTY,
                ChamberTier.MARID));
        plot.creativeEnergyCell(SUMMONER.below());
        plot.block(CHAMBER, OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID));
        plot.block(EMITTER, OccultismContent.SOUL_EMITTER);
        plot.block(ANCHOR, OccultismContent.SUMMON_ANCHOR);
        plot.blockEntity(SUMMONER.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(OccultismContent.CELLS.get("1k").stack());
        });
        plot.block(TERMINAL, OccultismContent.RITUAL_TERMINAL);
        plot.block(SUMMONER.west(), AEBlocks.CRAFTING_STORAGE_64K);
        // Keeps the mobs in
        for (var x = -2; x <= 2; x++) {
            for (var z = -2; z <= 3; z++) {
                plot.block(new BlockPos(x, 5, z), Blocks.GLASS);
                if (x == -2 || x == 2 || z == -2 || z == 3) {
                    for (var y = 0; y < 5; y++) {
                        plot.block(new BlockPos(x, y, z), Blocks.GLASS);
                    }
                }
            }
        }
    }

    private static SummonerBlockEntity getSummoner(PlotTestHelper helper) {
        return helper.getBlockEntity(SUMMONER);
    }

    private static void waitForNetwork(PlotTestHelper helper) {
        helper.check(getSummoner(helper).getMainNode().isActive(), "offline", SUMMONER);
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(SUMMONER).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static void store(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(SUMMONER, amount, helper.getGrid(SUMMONER).getStorageService().getInventory().insert(what,
                amount, Actionable.MODULATE, new BaseActionSource()));
    }

    private static List<Entity> getEntities(PlotTestHelper helper, Predicate<Entity> filter) {
        return helper.getLevel().getEntities((Entity) null, helper.getBounds(), filter);
    }

    private static List<Entity> getMobs(PlotTestHelper helper) {
        return getEntities(helper, entity -> entity instanceof LivingEntity && entity.isAlive()
                && !(entity instanceof Player));
    }

    private static void checkMobs(PlotTestHelper helper, int amount) {
        var mobs = getMobs(helper);
        helper.check(mobs.size() == amount, amount + " expected: " + mobs + ", problem: "
                + getSummoner(helper).getProblem(), SUMMONER);
    }

    private static void learn(PlotTestHelper helper, ChamberLine line) {
        RitualChamberBlockEntity chamber = helper.getBlockEntity(CHAMBER);
        var pipe = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(CHAMBER),
                net.minecraft.core.Direction.UP);
        for (var part : chamber.getProgress(line)) {
            var icon = part.material().icon().toStack();
            var each = part.material().chalk() ? icon.getMaxDamage() : 1;
            for (var left = part.missing(); left > 0; left -= each) {
                helper.check(pipe.addItems(icon.copy()).isEmpty(), "not accepted: " + icon, CHAMBER);
            }
        }
        helper.check(chamber.advance(line), "can't learn " + line, CHAMBER);
    }

    /**
     * Nor what other mods drop by chance, such as the essence of Mystical Agriculture.
     */
    @TestPlot("occultism_soul_mobs_drop_nothing")
    public static void soulMobsDropNothing(PlotBuilder plot) {
        plot.block("[-2,2] -1 [-2,2]", Blocks.STONE);
        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> {
                    for (int i = 0; i < 60; i++) {
                        var cow = helper.spawn(EntityType.COW, BlockPos.ZERO);
                        cow.addTag(SoulMobs.FROM_SOUL);
                        cow.hurt(cow.damageSources().playerAttack(helper.makeMockPlayer(GameType.SURVIVAL)), 1000);
                    }
                })
                .thenIdle(25)
                .thenExecute(() -> {
                    var drops = getEntities(helper, entity -> !(entity instanceof LivingEntity));
                    helper.check(drops.isEmpty(), "dropped " + drops);
                })
                .thenSucceed());
    }

    /**
     * Mobs from souls: once, kept, by redstone, at an anchor, and without room.
     */
    @TestPlot("occultism_summoner_souls")
    public static void souls(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    var summoner = getSummoner(helper);
                    summoner.getUpgrades().addItems(OccultismContent.EPIPHANY_CARD.stack());
                    store(helper, COW, 10);
                    store(helper, MobSoulKey.of(EntityType.SLIME), 1);
                    helper.check(!summoner.request(SummonTarget.ofSoul(EntityType.ENDER_DRAGON), 1, null), "a boss",
                            SUMMONER);
                    helper.check(!summoner.request(SummonTarget.ofRitual(ResourceLocation.parse("a:b")), 1, null),
                            "no such ritual", SUMMONER);
                    helper.check(summoner.request(COW_TARGET, 2, null), "not accepted", SUMMONER);
                })
                .thenWaitUntil(() -> checkMobs(helper, 2))
                .thenExecute(() -> {
                    helper.assertEquals(SUMMONER, 8L, stored(helper, COW));
                    for (var mob : getMobs(helper)) {
                        helper.check(SoulMobs.isFromSoul(mob), "not marked", SUMMONER);
                        mob.hurt(mob.damageSources().playerAttack(helper.makeMockPlayer(GameType.SURVIVAL)), 1000);
                    }
                })
                .thenIdle(25)
                .thenExecute(() -> {
                    helper.check(getEntities(helper, entity -> !(entity instanceof LivingEntity)).isEmpty(),
                            "it dropped something", SUMMONER);
                    // A redstone pulse asks for the same again
                    helper.setBlock(SUMMONER.above(), Blocks.REDSTONE_BLOCK);
                    helper.setBlock(SUMMONER.above(), Blocks.AIR);
                })
                .thenWaitUntil(() -> checkMobs(helper, 2))
                .thenExecute(() -> {
                    getMobs(helper).forEach(Entity::discard);
                    getSummoner(helper).keep(COW_TARGET, 1, null);
                })
                .thenWaitUntil(() -> checkMobs(helper, 1))
                .thenIdle(90)
                .thenExecute(() -> {
                    checkMobs(helper, 1);
                    helper.assertEquals(SUMMONER, 5L, stored(helper, COW));
                    getMobs(helper).forEach(Entity::discard);
                })
                .thenWaitUntil(() -> checkMobs(helper, 1))
                .thenExecute(() -> {
                    var summoner = getSummoner(helper);
                    helper.assertEquals(SUMMONER, 4L, stored(helper, COW));
                    summoner.stop();
                    getMobs(helper).forEach(Entity::discard);

                    // Linked with the designator
                    helper.assertEquals(SUMMONER, true, summoner.toggleAnchor(helper.absolutePos(ANCHOR)));
                    helper.assertEquals(SUMMONER, List.of(helper.absolutePos(ANCHOR)), summoner.getAnchors());
                    summoner.request(SummonTarget.ofSoul(EntityType.SLIME), 1, null);
                })
                .thenWaitUntil(() -> checkMobs(helper, 1))
                .thenExecute(() -> {
                    var slime = getMobs(helper).getFirst();
                    helper.check(slime instanceof Slime s && s.getSize() == 1, "large", ANCHOR);
                    helper.check(slime.distanceToSqr(helper.absolutePos(ANCHOR).getCenter()) < 6, "far away", ANCHOR);
                    slime.discard();
                    helper.setBlock(ANCHOR.above(), Blocks.STONE);
                    getSummoner(helper).request(COW_TARGET, 1, null);
                })
                .thenIdle(10)
                .thenExecute(() -> {
                    var summoner = getSummoner(helper);
                    helper.check(summoner.getProblem() != null && summoner.getCurrent() == null, "no room", SUMMONER);
                    helper.assertEquals(SUMMONER, 4L, stored(helper, COW));
                    helper.setBlock(ANCHOR, Blocks.AIR);
                    summoner.request(COW_TARGET, 1, null);
                })
                .thenIdle(10)
                .thenExecute(() -> {
                    var summoner = getSummoner(helper);
                    helper.check(summoner.getProblem() != null, "no anchor", SUMMONER);
                    summoner.useNextAnchor();
                    helper.check(summoner.getAnchor() == null && summoner.getAnchors().isEmpty(), "still there",
                            SUMMONER);
                    helper.check(getMobs(helper).isEmpty(), "summoned anyway", SUMMONER);
                })
                .thenSucceed()).maxTicks(700);
    }

    /**
     * A summon that is stopped or saved, and those ordered from a terminal.
     */
    @TestPlot("occultism_summoner_crafting")
    public static void crafting(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            var job = new TestCraftingJob[1];
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> {
                        store(helper, COW, 3);
                        getSummoner(helper).request(COW_TARGET, 1, null);
                    })
                    .thenWaitUntil(() -> helper.check(getSummoner(helper).getCurrent() != null, "idle", SUMMONER))
                    .thenExecute(() -> {
                        var summoner = getSummoner(helper);
                        helper.assertEquals(SUMMONER, 2L, stored(helper, COW));
                        var registries = helper.getLevel().registryAccess();
                        var other = new SummonerBlockEntity(summoner.getType(), summoner.getBlockPos(),
                                summoner.getBlockState());
                        other.loadTag(summoner.saveWithoutMetadata(registries), registries);
                        helper.assertEquals(SUMMONER, COW_TARGET, other.getCurrent());
                        summoner.stop();
                    })
                    .thenIdle(25)
                    .thenExecute(() -> {
                        helper.assertEquals(SUMMONER, 3L, stored(helper, COW));
                        helper.check(getMobs(helper).isEmpty(), "summoned anyway", SUMMONER);
                    })
                    .thenWaitUntil(() -> helper.check(
                            !getSummoner(helper).getAvailablePatterns().isEmpty(), "no patterns", SUMMONER))
                    .thenIdle(3)
                    .thenExecute(() -> job[0] = new TestCraftingJob(helper, SUMMONER, new SummonKey(COW_TARGET), 2))
                    .thenWaitUntil(() -> job[0].tickUntilStarted())
                    .thenWaitUntil(() -> checkMobs(helper, 2))
                    .thenIdle(10)
                    .thenExecute(() -> {
                        helper.assertEquals(SUMMONER, 1L, stored(helper, COW));
                        helper.assertEquals(SUMMONER, 0L, stored(helper, new SummonKey(COW_TARGET)));
                        helper.check(helper.getGrid(SUMMONER).getCraftingService().getCpus().stream()
                                .noneMatch(cpu -> cpu.isBusy()), "still waiting", SUMMONER);
                        getMobs(helper).forEach(Entity::discard);
                    })
                    .thenSucceed();
        }).maxTicks(500);
    }

    /**
     * Every ritual that the chamber teaches, one after the other.
     */
    @TestPlot("occultism_summoner_rituals")
    public static void rituals(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            var left = new ArrayList<SummonPattern>();
            helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> {
                        getSummoner(helper).getUpgrades().addItems(OccultismContent.EPIPHANY_CARD.stack());
                        var foliot = ChamberLine.SUMMON.getLevels().getFirst().pentacle();
                        for (var summon : ChamberRituals.get(helper.getLevel()).getSummons(foliot)) {
                            var pattern = SummonPattern.of(SummonTarget.ofRitual(summon.id()), helper.getLevel());
                            // Those need whoever asked for them
                            if (!pattern.needsPlayer()) {
                                left.add(pattern);
                            }
                        }
                        helper.check(!left.isEmpty(), "no rituals", CHAMBER);
                        helper.check(!getSummoner(helper).request(left.getFirst().getTarget(), 1, null),
                                "not learnt", SUMMONER);
                        learn(helper, ChamberLine.SUMMON);
                        // Without its ingredients
                        helper.check(getSummoner(helper).request(left.getFirst().getTarget(), 1, null), "learnt",
                                SUMMONER);
                    })
                    .thenIdle(25)
                    .thenExecute(() -> {
                        helper.check(getMobs(helper).isEmpty() && getSummoner(helper).getProblem() != null,
                                "for free", SUMMONER);
                        next(helper, left);
                    })
                    .thenWaitUntil(() -> {
                        var mobs = getMobs(helper);
                        helper.check(!mobs.isEmpty(), "no mob of " + left.getFirst().getTarget() + ": "
                                + getSummoner(helper).getProblem(), SUMMONER);
                        helper.check(mobs.stream().noneMatch(SoulMobs::isFromSoul), "from a soul", SUMMONER);
                        helper.check(getEntities(helper, entity -> entity instanceof ItemEntity).isEmpty(),
                                "left on the floor", SUMMONER);
                        mobs.forEach(Entity::discard);
                        left.removeFirst();
                        next(helper, left);
                        helper.check(left.isEmpty(), "more to come", SUMMONER);
                    })
                    .thenSucceed();
        }).maxTicks(900);
    }

    private static void next(PlotTestHelper helper, List<SummonPattern> left) {
        if (left.isEmpty()) {
            return;
        }
        var pattern = left.getFirst();
        RitualRecipe ritual = pattern.getRitual();
        helper.check(ritual != null, "not a ritual", SUMMONER);
        for (var input : pattern.getInputs()) {
            store(helper, input.getPossibleInputs()[0].what(), 1);
        }
        helper.check(getSummoner(helper).request(pattern.getTarget(), 1, null), "not accepted: " + pattern.getTarget(),
                SUMMONER);
    }

    @TestPlot("occultism_soul_emitter")
    public static void emitter(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    SoulEmitterBlockEntity emitter = helper.getBlockEntity(EMITTER);
                    helper.assertBlockProperty(EMITTER, SoulEmitterBlock.POWERED, false);
                    emitter.getConfig().setStack(0, new GenericStack(COW, 1));
                    emitter.setThreshold(3);
                    store(helper, COW, 2);
                })
                .thenIdle(25)
                .thenExecute(() -> {
                    helper.assertBlockProperty(EMITTER, SoulEmitterBlock.POWERED, false);
                    store(helper, COW, 1);
                })
                .thenWaitUntil(() -> helper.assertBlockProperty(EMITTER, SoulEmitterBlock.POWERED, true))
                .thenExecute(() -> {
                    SoulEmitterBlockEntity emitter = helper.getBlockEntity(EMITTER);
                    helper.assertEquals(EMITTER, 15, helper.getLevel()
                            .getBestNeighborSignal(helper.absolutePos(EMITTER.above())));
                    emitter.getConfigManager().putSetting(Settings.REDSTONE_EMITTER, RedstoneMode.LOW_SIGNAL);
                    helper.assertBlockProperty(EMITTER, SoulEmitterBlock.POWERED, false);

                    // Copied with the memory card
                    var settings = DataComponentMap.builder();
                    emitter.exportSettings(SettingsFrom.MEMORY_CARD, settings, null);
                    var other = new SoulEmitterBlockEntity(emitter.getType(), emitter.getBlockPos(),
                            emitter.getBlockState());
                    other.importSettings(SettingsFrom.MEMORY_CARD, settings.build(), null);
                    helper.assertEquals(EMITTER, 3L, other.getThreshold());
                    helper.assertEquals(EMITTER, COW, other.getConfig().getKey(0));
                    helper.assertEquals(EMITTER, RedstoneMode.LOW_SIGNAL,
                            other.getConfigManager().getSetting(Settings.REDSTONE_EMITTER));
                })
                .thenSucceed()).maxTicks(300);
    }

    @TestPlot("occultism_ritual_terminal")
    public static void terminal(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenIdle(5)
                .thenExecute(() -> {
                    store(helper, COW, 1);
                    getSummoner(helper).keep(COW_TARGET, 1, null);
                    var player = helper.makeMockPlayer(GameType.SURVIVAL);
                    var menu = new RitualTerminalMenu(RitualTerminalMenu.TYPE, 1, player.getInventory(),
                            helper.getBlockEntity(TERMINAL));
                    menu.broadcastChanges();
                    helper.assertEquals(TERMINAL, 2, menu.machines.list().size());
                    helper.assertEquals(TERMINAL, 1L,
                            menu.machines.list().stream().filter(RitualTerminalMenu.Machine::busy).count());

                    var summonerMenu = new SummonerMenu(SummonerMenu.TYPE, 2, player.getInventory(),
                            getSummoner(helper));
                    summonerMenu.broadcastChanges();
                    var entry = summonerMenu.getEntry(COW_TARGET);
                    helper.check(entry != null && entry.stored() == 1 && entry.missing() == 0, "entry: " + entry,
                            SUMMONER);

                    var designator = OccultismContent.SOUL_DESIGNATOR.stack();
                    designator.set(OccultismContent.LINKED_SUMMONER,
                            GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(SUMMONER)));
                    helper.check(AEItemKey.of(designator) != null && !designator.is(Items.AIR), "designator");
                })
                .thenSucceed()).maxTicks(200);
    }
}
