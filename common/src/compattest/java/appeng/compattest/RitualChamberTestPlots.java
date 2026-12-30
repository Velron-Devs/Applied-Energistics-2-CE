package appeng.compattest;

import java.util.HashSet;
import java.util.List;

import com.klikli_dev.occultism.util.ItemNBTUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberRituals;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.chamber.RitualChamberMenu;
import appeng.integration.modules.occultism.summoner.SummonPattern;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;
import appeng.util.SettingsFrom;

/**
 * The Ritual Chamber. Both loaders run these, each with its version of Occultism.
 */
@TestPlotClass
public final class RitualChamberTestPlots {
    private static final BlockPos CHAMBER = BlockPos.ZERO;

    private RitualChamberTestPlots() {
    }

    private static void network(PlotBuilder plot, ChamberTier tier) {
        plot.block(CHAMBER, OccultismContent.RITUAL_CHAMBERS.get(tier));
        plot.creativeEnergyCell(CHAMBER.below());
        plot.blockEntity(CHAMBER.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(OccultismContent.CELLS.get("1k").stack());
        });
        plot.block(CHAMBER.west(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.block(CHAMBER.west(2), AEBlocks.CRAFTING_ACCELERATOR);
    }

    private static RitualChamberBlockEntity getChamber(PlotTestHelper helper) {
        return helper.getBlockEntity(CHAMBER);
    }

    private static void waitForNetwork(PlotTestHelper helper) {
        var chamber = getChamber(helper);
        helper.check(chamber.getMainNode().isActive(), "offline", CHAMBER);
        helper.check(chamber.getCoProcessors() == 1, "co-processors: " + chamber.getCoProcessors(), CHAMBER);
    }

    private static AEItemKey item(String id) {
        var item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
        return AEItemKey.of(item);
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CHAMBER).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static void store(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(CHAMBER, amount, helper.getGrid(CHAMBER).getStorageService().getInventory().insert(what,
                amount, Actionable.MODULATE, new BaseActionSource()));
    }

    /**
     * Pipes in what the next level of the line needs.
     */
    private static void giveMaterials(PlotTestHelper helper, ChamberLine line) {
        var chamber = getChamber(helper);
        var pipe = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(CHAMBER),
                net.minecraft.core.Direction.UP);
        for (var part : chamber.getProgress(line)) {
            var icon = part.material().icon().toStack();
            var each = part.material().chalk() ? icon.getMaxDamage() : 1;
            for (var left = part.missing(); left > 0; left -= each) {
                helper.check(pipe.addItems(icon.copy()).isEmpty(), "not accepted: " + icon, CHAMBER);
            }
        }
    }

    @TestPlot("occultism_ritual_chamber")
    public static void evolve(PlotBuilder plot) {
        network(plot, ChamberTier.EMPTY);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    var chamber = getChamber(helper);
                    helper.assertEquals(CHAMBER, 0, chamber.getCapacity());
                    helper.check(chamber.getAvailablePatterns().isEmpty(), "patterns without a spirit", CHAMBER);
                    helper.check(!chamber.canAdvance(ChamberLine.CRAFT), "free", CHAMBER);
                    helper.check(!chamber.getProgress(ChamberLine.CRAFT).isEmpty(), "no materials", CHAMBER);

                    giveMaterials(helper, ChamberLine.CRAFT);
                    var pipe = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(CHAMBER),
                            net.minecraft.core.Direction.UP);
                    helper.check(pipe.addItems(new ItemStack(Items.DIRT)).getCount() == 1, "dirt", CHAMBER);
                    helper.check(pipe.removeItems(1, ItemStack.EMPTY, null).isEmpty(), "extracted", CHAMBER);

                    chamber.getUpgrades().addItems(OccultismContent.CELERITY_CARD.stack());
                    helper.assertEquals(CHAMBER, 300, chamber.getRitualTicks(60));
                    var menu = new RitualChamberMenu(RitualChamberMenu.TYPE, 1,
                            helper.makeMockPlayer(GameType.SURVIVAL).getInventory(), chamber);
                    menu.advance();
                    helper.check(chamber.isEvolving() && !chamber.canAdvance(ChamberLine.CRAFT), "evolving", CHAMBER);
                })
                .thenWaitUntil(() -> helper.assertBlockPresent(
                        OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.FOLIOT).block(), CHAMBER))
                .thenExecute(() -> {
                    var chamber = getChamber(helper);
                    helper.assertEquals(CHAMBER, 1, chamber.getLevel(ChamberLine.CRAFT));
                    helper.assertEquals(CHAMBER, 1, chamber.getCapacity());
                    helper.check(chamber.getUpgrades().isInstalled(OccultismContent.CELERITY_CARD), "card", CHAMBER);

                    // It can't learn what is for a stronger spirit
                    giveMaterials(helper, ChamberLine.POSSESS);
                    helper.check(chamber.advance(ChamberLine.POSSESS), "possession", CHAMBER);
                    helper.check(!chamber.canAdvance(ChamberLine.CONTACT), "contact", CHAMBER);

                    // Broken and placed again
                    var drops = Block.getDrops(chamber.getBlockState(), helper.getLevel(), chamber.getBlockPos(),
                            chamber);
                    helper.check(drops.size() == 1 && drops.getFirst().has(OccultismContent.CHAMBER_MATERIALS),
                            "drops: " + drops, CHAMBER);
                    var other = new RitualChamberBlockEntity(chamber.getType(), chamber.getBlockPos(),
                            chamber.getBlockState());
                    other.setLevel(helper.getLevel());
                    other.importSettings(SettingsFrom.DISMANTLE_ITEM, drops.getFirst().getComponents(), null);
                    helper.assertEquals(CHAMBER, 1, other.getLevel(ChamberLine.POSSESS));
                    helper.assertEquals(CHAMBER, 0, other.getLevel(ChamberLine.ANIMA));
                })
                .thenWaitUntil(() -> helper.check(!getChamber(helper).getAvailablePatterns().isEmpty(), "no patterns",
                        CHAMBER))
                .thenSucceed()).maxTicks(300);
    }

    /**
     * Every pentacle has materials that fit the screen, rituals, and patterns that survive being saved.
     */
    @TestPlot("occultism_chamber_lines")
    public static void lines(PlotBuilder plot) {
        network(plot, ChamberTier.MARID);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    var chamber = getChamber(helper);
                    var level = helper.getLevel();
                    var rituals = ChamberRituals.get(level);
                    helper.check(rituals == ChamberRituals.get(level), "not kept", CHAMBER);
                    var definitions = new HashSet<AEItemKey>();
                    for (var line : ChamberLine.values()) {
                        for (var step : line.getLevels()) {
                            var materials = rituals.getMaterials(step.pentacle(), level);
                            helper.check(!materials.isEmpty() && materials.size() <= 28,
                                    step.pentacle() + " needs " + materials.size(), CHAMBER);
                            for (var material : materials) {
                                helper.check(material.accepts().test(material.icon().toStack()),
                                        step.pentacle() + " doesn't take " + material.icon(), CHAMBER);
                            }
                            var summons = rituals.getSummons(step.pentacle());
                            // Only infusions, which are not for a chamber
                            helper.check(step.text() == OccultismText.GreaterAnimaCircle
                                    || line == ChamberLine.POSSESS || !summons.isEmpty()
                                    || !rituals.getRituals(step.pentacle()).isEmpty(),
                                    "no rituals: "
                                            + step.pentacle(),
                                    CHAMBER);
                            for (var summon : summons) {
                                var pattern = SummonPattern.of(SummonTarget.ofRitual(summon.id()), level);
                                helper.check(pattern != null, "no summon: " + summon.id(), CHAMBER);
                                checkPattern(helper, pattern, summon.id(), definitions);
                            }
                            for (var pattern : rituals.getRituals(step.pentacle())) {
                                checkPattern(helper, pattern, pattern.getRecipeId(), definitions);
                            }
                        }
                        while (chamber.getNext(line) != null) {
                            giveMaterials(helper, line);
                            helper.check(chamber.advance(line), "can't learn " + chamber.getNext(line), CHAMBER);
                            helper.check(chamber.getInternalInventory().isEmpty()
                                    || isOnlyWornChalk(chamber.getInternalInventory()), "left over", CHAMBER);
                        }
                        helper.assertEquals(CHAMBER, line.getLevels().size(), chamber.getLevel(line));
                    }
                    helper.check(rituals.getSpiritFire().size() > 10, "spirit fire", CHAMBER);
                    rituals.getSpiritFire()
                            .forEach(pattern -> checkPattern(helper, pattern, pattern.getRecipeId(), definitions));
                })
                .thenSucceed());
    }

    private static boolean isOnlyWornChalk(InternalInventory inventory) {
        for (var stack : inventory) {
            if (!stack.isDamageableItem()) {
                return false;
            }
        }
        return true;
    }

    private static void checkPattern(PlotTestHelper helper, IPatternDetails pattern, ResourceLocation id,
            HashSet<AEItemKey> definitions) {
        helper.check(definitions.add(pattern.getDefinition()), "twice: " + id, CHAMBER);
        helper.assertEquals(CHAMBER, pattern,
                PatternDetailsHelper.decodePattern(pattern.getDefinition(), helper.getLevel()));
        for (var input : pattern.getInputs()) {
            helper.check(input.getPossibleInputs().length > 0, "no input: " + id, CHAMBER);
            for (var possible : input.getPossibleInputs()) {
                helper.check(input.isValid(possible.what(), helper.getLevel()), id + " doesn't take "
                        + possible.what(), CHAMBER);
            }
        }
    }

    /**
     * Real crafting jobs of each kind of ritual.
     */
    @TestPlot("occultism_chamber_crafting")
    public static void crafting(PlotBuilder plot) {
        network(plot, ChamberTier.MARID);
        plot.test(helper -> {
            var cow = MobSoulKey.of(EntityType.COW);
            var alloy = OccultismContent.ANIMA_ALLOY;
            var quartz = AEItemKey.of(OccultismContent.SPIRIT_QUARTZ);
            var minerStack = item("occultism:miner_foliot_unspecialized").toStack();
            var worn = new ItemStack[1];
            var jobs = new TestCraftingJob[4];
            var sequence = helper.startSequence()
                    .thenWaitUntil(() -> waitForNetwork(helper))
                    .thenExecute(() -> {
                        var chamber = getChamber(helper);
                        chamber.getUpgrades().addItems(OccultismContent.EPIPHANY_CARD.stack());
                        for (var line : List.of(ChamberLine.POSSESS, ChamberLine.POSSESS, ChamberLine.ANIMA)) {
                            giveMaterials(helper, line);
                            helper.check(chamber.advance(line), "can't learn " + line, CHAMBER);
                        }
                        // The quartz comes from the spirit fire
                        store(helper, AEItemKey.of(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED), 2);
                        store(helper, AEItemKey.of(Items.IRON_INGOT), 10);
                        var book = item("occultism:book_of_binding_bound_djinni").toStack();
                        ItemNBTUtil.setBoundSpiritName(book, "Somebody");
                        store(helper, AEItemKey.of(book), 1);
                        store(helper, cow, 1);
                    });
            sequence.thenIdle(30)
                    .thenExecute(() -> jobs[0] = new TestCraftingJob(helper, CHAMBER, AEItemKey.of(alloy), 2))
                    .thenWaitUntil(() -> jobs[0].tickUntilStarted())
                    .thenWaitUntil(() -> helper.assertEquals(CHAMBER, 2L, stored(helper, AEItemKey.of(alloy))))
                    .thenExecute(() -> {
                        helper.assertEquals(CHAMBER, 0L, stored(helper, cow));
                        helper.assertEquals(CHAMBER, 0L, stored(helper, quartz));

                        for (var id : List.of("book_of_binding_bound_foliot", "magic_lamp_empty", "iesnium_pickaxe")) {
                            store(helper, item("occultism:" + id), 1);
                        }
                        store(helper, AEItemKey.of(Items.GRAVEL), 1);
                        var output = getOutput(helper, minerStack);
                        helper.assertEquals(CHAMBER, "Aziel", ItemNBTUtil.getBoundSpiritName(output.toStack()));
                        jobs[1] = new TestCraftingJob(helper, CHAMBER, output, 1);
                    })
                    // The network looks at its storage once per tick
                    .thenIdle(3)
                    .thenWaitUntil(() -> jobs[1].tickUntilStarted())
                    .thenWaitUntil(() -> helper.assertEquals(CHAMBER, 1L,
                            stored(helper, getOutput(helper, minerStack))))
                    .thenExecute(() -> {
                        // A worn lamp keeps its name
                        var lamp = getOutput(helper, minerStack).toStack();
                        lamp.set(DataComponents.CUSTOM_NAME, Component.literal("Old lamp"));
                        worn[0] = lamp;
                        var damaged = lamp.copy();
                        damaged.setDamageValue(7);
                        store(helper, AEItemKey.of(damaged), 1);
                        for (var pattern : ChamberRituals.get(helper.getLevel())
                                .getRituals(ResourceLocation.parse("occultism:possess_djinni"))) {
                            for (var input : pattern.getInputs()) {
                                store(helper, input.getPossibleInputs()[0].what(), 1);
                            }
                        }
                    })
                    .thenWaitUntil(() -> helper.check(getChamber(helper).getAvailablePatterns().stream()
                            .anyMatch(pattern -> pattern.getPrimaryOutput().what().equals(AEItemKey.of(worn[0]))),
                            "no repair", CHAMBER))
                    .thenExecute(() -> {
                        var repair = getChamber(helper).getAvailablePatterns().stream()
                                .filter(pattern -> pattern.getPrimaryOutput().what().equals(AEItemKey.of(worn[0])))
                                .findFirst().orElseThrow();
                        helper.assertEquals(CHAMBER, repair,
                                PatternDetailsHelper.decodePattern(repair.getDefinition(), helper.getLevel()));
                        var inputs = repair.getInputs();
                        for (var i = 1; i < inputs.length; i++) {
                            store(helper, inputs[i].getPossibleInputs()[0].what(), 1);
                        }
                        jobs[2] = new TestCraftingJob(helper, CHAMBER, AEItemKey.of(worn[0]), 1);
                    })
                    .thenIdle(3)
                    .thenWaitUntil(() -> jobs[2].tickUntilStarted())
                    .thenWaitUntil(() -> helper.assertEquals(CHAMBER, 1L, stored(helper, AEItemKey.of(worn[0]))))
                    .thenExecute(() -> jobs[3] = new TestCraftingJob(helper, CHAMBER, getLoot(helper), 1))
                    .thenWaitUntil(() -> jobs[3].tickUntilStarted())
                    .thenWaitUntil(() -> helper.check(stored(helper, getLoot(helper)) > 0, "no loot", CHAMBER))
                    .thenSucceed();
        }).maxTicks(900);
    }

    private static AEItemKey getOutput(PlotTestHelper helper, ItemStack like) {
        return ChamberRituals.get(helper.getLevel()).getRituals(ResourceLocation.parse("occultism:craft_foliot"))
                .stream().map(pattern -> (AEItemKey) pattern.getPrimaryOutput().what())
                .filter(output -> output.is(like.getItem())).findFirst().orElseThrow();
    }

    private static AEItemKey getLoot(PlotTestHelper helper) {
        return (AEItemKey) ChamberRituals.get(helper.getLevel())
                .getRituals(ResourceLocation.parse("occultism:possess_djinni")).stream()
                .filter(pattern -> pattern.getRecipeId().getPath().endsWith("possess_bee")).findFirst()
                .orElseThrow().getPrimaryOutput().what();
    }

    @TestPlot("occultism_chamber_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(CHAMBER, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            for (var id : List.of("ritual_chamber", "thaumaturgic_card_celerity", "thaumaturgic_card_epiphany",
                    "summoner", "summon_anchor", "soul_emitter", "ritual_terminal")) {
                var recipe = helper.getLevel().getRecipeManager().byKey(AppEng.makeId("occultism/" + id)).orElse(null);
                helper.check(recipe != null, "no recipe " + id);
                for (var ingredient : recipe.value().getIngredients()) {
                    helper.check(ingredient.isEmpty() || ingredient.getItems().length > 0, "ingredient in " + id);
                }
            }
            helper.succeed();
        });
    }
}
