package appeng.compattest;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.registry.BotaniaBlocks;
import velrondevs.botania.registry.BotaniaItems;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.integration.modules.itemlists.ExtraPatternInputs;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * Crafts with the blocks of Botania from a pattern provider next to them.
 */
@TestPlotClass
public final class ManaCraftingTestPlots {
    private static final BlockPos ORIGIN = BlockPos.ZERO;
    private static final BlockPos TARGET = new BlockPos(0, 1, 3);
    private static final int CRAFTS = 3;

    private ManaCraftingTestPlots() {
    }

    private record Craft(Block block, int mana, List<Item> inputs, Item output, int outputCount) {
    }

    @TestPlotGenerator
    public static void crafting(TestPlotCollection plots) {
        var infusion = List.of(Items.IRON_INGOT);
        plots.add("compat_mana_craft_pool", plot -> craft(plot,
                new Craft(BotaniaBlocks.manaPool, 3000, infusion, BotaniaItems.manaSteel, 1)));
        plots.add("compat_mana_craft_creative_pool", plot -> craft(plot,
                new Craft(BotaniaBlocks.creativePool, 3000, infusion, BotaniaItems.manaSteel, 1)));
        plots.add("compat_mana_craft_altar", plot -> craft(plot,
                new Craft(BotaniaBlocks.runeAltar, 5200,
                        List.of(BotaniaItems.manaPowder, BotaniaItems.manaSteel, Items.BONE_MEAL, Items.SUGAR_CANE,
                                Items.FISHING_ROD, BotaniaBlocks.livingrock.asItem()),
                        BotaniaItems.runeWater, 2)));
        plots.add("compat_mana_craft_plate", plot -> craftOnPlate(plot, 500000,
                List.of(BotaniaItems.manaSteel, BotaniaItems.manaPearl, BotaniaItems.manaDiamond),
                BotaniaItems.terrasteel));
        // Each housing for larger cells is made from the one before it
        var housings = List.copyOf(ResourceCells.housings(ResourceType.MANA));
        var materials = List.of(List.of(BotaniaItems.terrasteel),
                List.of(BotaniaItems.elementium, BotaniaItems.dragonstone), List.of(BotaniaItems.gaiaIngot),
                List.of(BotaniaItems.gaiaIngot, BotaniaItems.lifeEssence));
        for (int i = 1; i < housings.size(); i++) {
            var inputs = new ArrayList<Item>(materials.get(i - 1));
            inputs.addAll(List.of(housings.get(i - 1).asItem(), AEItems.SKY_DUST.asItem(),
                    AEBlocks.QUARTZ_VIBRANT_GLASS.asItem()));
            var mana = 500000 << i;
            var housing = housings.get(i);
            plots.add("compat_" + housing.id().getPath(), plot -> craftOnPlate(plot, mana, inputs, housing.asItem()));
        }
        plots.add("compat_mana_pattern_inputs", ManaCraftingTestPlots::patternInputs);
    }

    private static void craftOnPlate(PlotBuilder plot, int mana, List<Item> inputs, Item output) {
        plot.block("[-1,1] 0 [2,4]", BotaniaBlocks.livingrock);
        for (var pos : new String[] { "-1 0 3", "1 0 3", "0 0 2", "0 0 4" }) {
            plot.block(pos, Blocks.LAPIS_BLOCK);
        }
        craft(plot, new Craft(BotaniaBlocks.terraPlate, mana, inputs, output, 1));
    }

    /**
     * Uses exactly the items and mana in the pattern, and leaves nothing behind.
     */
    private static void craft(PlotBuilder plot, Craft craft) {
        plot.creativeEnergyCell("1 1 0");
        plot.cable("0 1 [0,1]");
        plot.block("-1 1 0", AEBlocks.CRAFTING_STORAGE_64K);
        plot.block("0 2 0", AEBlocks.CRAFTING_ACCELERATOR);
        plot.cable(ORIGIN);
        plot.blockEntity("0 1 -1", AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().setItemDirect(0, AEItems.ITEM_CELL_64K.stack());
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource() == ResourceType.MANA) {
                    drive.getInternalInventory().setItemDirect(1, cell.cell().stack());
                }
            }
        });
        plot.blockEntity("0 1 2", AEBlocks.PATTERN_PROVIDER, provider -> {
            var inputs = new ArrayList<GenericStack>();
            craft.inputs().forEach(item -> inputs.add(new GenericStack(AEItemKey.of(item), 1)));
            inputs.add(new GenericStack(ResourceType.MANA.key(), craft.mana()));
            provider.getLogic().getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(inputs,
                    List.of(new GenericStack(AEItemKey.of(craft.output()), craft.outputCount()))));
        });
        plot.block(TARGET, craft.block());
        plot.test(helper -> {
            var job = new TestCraftingJob(helper, ORIGIN, AEItemKey.of(craft.output()),
                    (long) CRAFTS * craft.outputCount());
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(ORIGIN))
                    .thenExecute(() -> {
                        // One more of each than needed
                        for (var item : craft.inputs()) {
                            insert(helper, new GenericStack(AEItemKey.of(item), CRAFTS + 1));
                        }
                        insert(helper, new GenericStack(ResourceType.MANA.key(), craft.mana() * (CRAFTS + 1L)));
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> helper.assertEquals(ORIGIN, (long) CRAFTS * craft.outputCount(),
                            stored(helper, AEItemKey.of(craft.output()))))
                    .thenIdle(20)
                    .thenExecute(() -> {
                        helper.assertEquals(ORIGIN, (long) CRAFTS * craft.outputCount(),
                                stored(helper, AEItemKey.of(craft.output())));
                        for (var item : craft.inputs()) {
                            helper.assertEquals(ORIGIN, 1L, stored(helper, AEItemKey.of(item)));
                        }
                        helper.assertEquals(ORIGIN, (long) craft.mana(), stored(helper, ResourceType.MANA.key()));
                        if (craft.block() != BotaniaBlocks.creativePool) {
                            helper.assertEquals(TARGET, 0, helper
                                    .getCapability(TARGET, BotaniaCapabilities.MANA_RECEIVER, Direction.UP)
                                    .getCurrentMana());
                        }
                        helper.assertEntityNotPresent(EntityType.ITEM);
                        helper.check(helper.getGrid(ORIGIN).getCraftingService().getCpus().stream()
                                .noneMatch(cpu -> cpu.isBusy()), "still crafting", ORIGIN);
                    })
                    .thenSucceed();
        }).maxTicks(800);
    }

    private static void insert(PlotTestHelper helper, GenericStack stack) {
        helper.assertEquals(ORIGIN, stack.amount(), helper.getGrid(ORIGIN).getStorageService().getInventory()
                .insert(stack.what(), stack.amount(), Actionable.MODULATE, new BaseActionSource()));
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(ORIGIN).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    /**
     * What recipe viewers don't show is added to the pattern, and only once.
     */
    private static void patternInputs(PlotBuilder plot) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var livingrock = List.of(new GenericStack(AEItemKey.of(BotaniaBlocks.livingrock), 1));
            helper.assertEquals(ORIGIN, List.of(livingrock, mana(5200)),
                    inputs(helper, "botania:runic_altar", List.of()));
            helper.assertEquals(ORIGIN, List.of(livingrock, mana(5200)),
                    inputs(helper, "botania:runic_altar", List.of(livingrock)));
            helper.assertEquals(ORIGIN, List.of(mana(500000)), inputs(helper, "botania:terra_plate", List.of()));
            helper.assertEquals(ORIGIN, List.of(mana(3000)), inputs(helper, "botania:mana_infusion", List.of()));
            helper.assertEquals(ORIGIN, List.of(), inputs(helper, "minecraft:smelting", List.of()));
            helper.succeed();
        });
    }

    private static List<GenericStack> mana(long amount) {
        return List.of(new GenericStack(ResourceType.MANA.key(), amount));
    }

    private static List<List<GenericStack>> inputs(PlotTestHelper helper, String type,
            List<List<GenericStack>> shown) {
        var output = switch (type) {
            case "botania:runic_altar" -> BotaniaItems.runeWater;
            case "botania:terra_plate" -> BotaniaItems.terrasteel;
            case "botania:mana_infusion" -> BotaniaItems.manaSteel;
            default -> Items.IRON_INGOT;
        };
        var level = helper.getLevel();
        for (var holder : level.getRecipeManager().getRecipes()) {
            var recipe = holder.value();
            if (ResourceLocation.parse(type)
                    .equals(BuiltInRegistries.RECIPE_TYPE.getKey(recipe.getType()))
                    && recipe.getResultItem(level.registryAccess()).is(output)) {
                return ExtraPatternInputs.addTo(recipe, shown);
            }
        }
        throw new IllegalStateException("No recipe of type " + type);
    }
}
