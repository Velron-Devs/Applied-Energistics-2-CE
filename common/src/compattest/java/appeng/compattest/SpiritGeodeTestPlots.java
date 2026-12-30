package appeng.compattest;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import appeng.core.AppEng;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SpiritGeodeBlock;
import appeng.integration.modules.occultism.viewers.ChamberLevel;
import appeng.integration.modules.occultism.viewers.OccultismTooltips;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;

/**
 * The Spirit Geode, and what recipe viewers, tooltips, the Dictionary of Spirits and the advancements show. Both
 * loaders run these.
 */
@TestPlotClass
public final class SpiritGeodeTestPlots {
    private static final List<String> ADVANCEMENTS = List.of("root", "spirit_quartz", "soul_reliquary", "anima_alloy",
            "anima_processor", "summoner", "ascension", "afrit", "summon_anchor", "marid", "mob_soul_cell", "epiphany",
            "solomonic_brass", "ascension_marid", "conclave");
    private static final int BOOK_ENTRIES = 32;

    private SpiritGeodeTestPlots() {
    }

    @TestPlot("occultism_spirit_geode")
    public static void geode(PlotBuilder plot) {
        var geode = BlockPos.ZERO.above();
        var fire = geode.offset(2, 0, 0);
        plot.block("[-2,2] 0 [-2,2]", Blocks.STONE);
        plot.block(geode, OccultismContent.SPIRIT_GEODE);
        // Room to grow
        plot.block("[-2,2] 4 [-2,2]", Blocks.STONE);
        plot.test(helper -> {
            var level = helper.getLevel();
            var absolute = helper.absolutePos(geode);
            helper.check(!SpiritGeodeBlock.isNearFire(level, absolute), "fire where there is none", geode);
            for (var i = 0; i < 200; i++) {
                helper.getBlockState(geode).randomTick(level, absolute, level.random);
            }
            helper.assertBlockPresent(Blocks.AIR, geode.above());

            var spiritFire = BuiltInRegistries.BLOCK
                    .get(ResourceLocation.fromNamespaceAndPath("occultism", "spirit_fire"));
            helper.check(spiritFire != Blocks.AIR, "no spirit fire", fire);
            level.setBlock(helper.absolutePos(fire), spiritFire.defaultBlockState(), Block.UPDATE_CLIENTS);
            helper.check(SpiritGeodeBlock.isNearFire(level, absolute), "no fire found", geode);
            for (var i = 0; i < 1000; i++) {
                helper.getBlockState(geode).randomTick(level, absolute, level.random);
            }
            helper.assertBlockPresent(OccultismContent.SPIRIT_QUARTZ_STAGES.getLast().block(), geode.above());
            helper.assertBlockProperty(geode.above(), AmethystClusterBlock.FACING, Direction.UP);
            // Full, and stone is in the way
            helper.check(!SpiritGeodeBlock.grow(level, absolute, Direction.UP), "grew past the cluster", geode);
            helper.assertBlockPresent(Blocks.STONE, geode.below());

            var drops = Block.getDrops(helper.getBlockState(geode.above()), level, helper.absolutePos(geode.above()),
                    null, null, new ItemStack(Items.IRON_PICKAXE));
            helper.check(drops.stream().anyMatch(OccultismContent.SPIRIT_QUARTZ::is), "no quartz: " + drops, geode);
            helper.succeed();
        });
    }

    @TestPlot("occultism_chamber_levels")
    public static void chamberLevels(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var levels = ChamberLevel.getAll(helper.getLevel());
            helper.check(levels.size() > 5, "levels: " + levels.size());
            var ids = new HashSet<ResourceLocation>();
            for (var level : levels) {
                helper.check(ids.add(level.getId()), "twice: " + level.getId());
                helper.check(level.materials().size() <= ChamberLevel.MAX_MATERIALS, "materials: " + level.getId());
                for (var entry : level.getEntries()) {
                    helper.check(!entry.stack().isEmpty(), "empty: " + level.getId());
                    helper.check(entry.y() + 18 <= ChamberLevel.HEIGHT, "too low: " + level.getId());
                }
            }
            helper.check(levels.stream().anyMatch(level -> !level.rituals().isEmpty()), "no rituals");
            helper.check(levels.stream().anyMatch(level -> !level.summons().isEmpty()), "no summons");
            helper.succeed();
        });
    }

    @TestPlot("occultism_tooltips")
    public static void tooltips(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, OccultismContent.SOUL_ALTAR);
        plot.block(new BlockPos(2, 0, 0), OccultismContent.SUMMONER);
        plot.block(new BlockPos(4, 0, 0), OccultismContent.LAMP_WARDEN);
        plot.test(helper -> {
            var lines = new ArrayList<Component>();
            OccultismTooltips.addAltar(helper.getBlockEntity(BlockPos.ZERO), lines);
            OccultismTooltips.addSummoner(helper.getBlockEntity(new BlockPos(2, 0, 0)), lines);
            OccultismTooltips.addWarden(helper.getBlockEntity(new BlockPos(4, 0, 0)), lines);
            helper.check(lines.size() >= 5, "lines: " + lines);
            helper.succeed();
        });
    }

    /**
     * What the entries and advancements name has to exist.
     */
    @TestPlot("occultism_book_and_advancements")
    public static void book(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var server = helper.getLevel().getServer();
            for (var id : ADVANCEMENTS) {
                helper.check(server.getAdvancements().get(AppEng.makeId("occultism/" + id)) != null,
                        "advancement: " + id);
            }

            var path = "modonomicon/books/dictionary_of_spirits/entries";
            var entries = server.getResourceManager().listResources(path + "/ae2",
                    id -> id.getNamespace().equals("occultism") && id.getPath().endsWith(".json"));
            helper.check(entries.size() == BOOK_ENTRIES, "entries: " + entries.size());
            for (var file : entries.entrySet()) {
                try (var reader = file.getValue().openAsReader()) {
                    var entry = JsonParser.parseReader(reader).getAsJsonObject();
                    for (var page : getArray(entry, "pages")) {
                        for (var field : page.getAsJsonObject().entrySet()) {
                            if (field.getKey().startsWith("recipe_id") && !field.getValue().getAsString().isEmpty()) {
                                var recipe = ResourceLocation.parse(field.getValue().getAsString());
                                helper.check(server.getRecipeManager().byKey(recipe).isPresent(), "recipe: " + recipe);
                            }
                        }
                    }
                    for (var parent : getArray(entry, "parents")) {
                        var id = ResourceLocation.parse(parent.getAsJsonObject().get("entry").getAsString());
                        helper.check(server.getResourceManager().getResource(ResourceLocation.fromNamespaceAndPath(
                                "occultism", path + "/" + id.getPath() + ".json")).isPresent(),
                                file.getKey() + " needs " + id);
                    }
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }
            helper.succeed();
        });
    }

    // Links to a pentacle have no pages, and the first entry no parents
    private static JsonArray getArray(JsonObject entry, String name) {
        return entry.has(name) ? entry.getAsJsonArray(name) : new JsonArray();
    }
}
