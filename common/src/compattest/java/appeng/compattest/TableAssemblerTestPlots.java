package appeng.compattest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.blakebr0.extendedcrafting.api.crafting.ICombinationRecipe;
import com.blakebr0.extendedcrafting.api.crafting.ICompressorRecipe;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.CraftingAssemblers;
import appeng.integration.modules.itemlists.ExtraPatternInputs;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * The molecular assemblers for the tables and compressors of Extended Crafting and, on NeoForge, Re:Avaritia.
 */
@TestPlotClass
public final class TableAssemblerTestPlots {
    private static final Logger LOG = LoggerFactory.getLogger(TableAssemblerTestPlots.class);
    private static final BlockPos ORIGIN = BlockPos.ZERO;

    private TableAssemblerTestPlots() {
    }

    /** The recipe type of each machine. */
    private static String recipeType(CraftingAssemblerType machine) {
        return switch (machine) {
            case NEUTRON_COMPRESSOR -> "avaritia:compressor_recipe";
            case ENDER_CRAFTER -> "extendedcrafting:ender_crafter";
            case FLUX_CRAFTER -> "extendedcrafting:flux_crafter";
            case COMPRESSOR -> "extendedcrafting:compressor";
            case COMBINATION -> "extendedcrafting:combination";
            case BASIC_TABLE, ADVANCED_TABLE, ELITE_TABLE, ULTIMATE_TABLE -> "extendedcrafting:table";
            default -> "avaritia:crafting_table_recipe";
        };
    }

    private static List<GenericStack> shown(Recipe<?> recipe) {
        var ingredients = new ArrayList<Ingredient>();
        if (recipe instanceof ICombinationRecipe combination) {
            ingredients.add(combination.getInput());
        }
        ingredients.addAll(recipe.getIngredients());
        var shown = new ArrayList<List<GenericStack>>();
        for (var ingredient : ingredients) {
            if (ingredient.isEmpty()) {
                continue;
            }
            if (ingredient.getItems().length == 0) {
                return List.of();
            }
            shown.add(List.of(new GenericStack(AEItemKey.of(ingredient.getItems()[0]), 1)));
        }
        return ExtraPatternInputs.addTo(recipe, shown).stream().map(List::getFirst).toList();
    }

    private static IPatternDetails pattern(PlotTestHelper helper, List<GenericStack> inputs, ItemStack output) {
        return PatternDetailsHelper.decodePattern(PatternDetailsHelper.encodeProcessingPattern(inputs,
                List.of(GenericStack.fromItemStack(output))), helper.getLevel());
    }

    private static boolean push(CraftingAssemblerBlockEntity machine, IPatternDetails pattern) {
        var table = new ArrayList<KeyCounter>();
        for (var input : pattern.getInputs()) {
            var counter = new KeyCounter();
            counter.add(input.getPossibleInputs()[0].what(),
                    input.getPossibleInputs()[0].amount() * input.getMultiplier());
            table.add(counter);
        }
        return machine.pushPattern(pattern, table.toArray(KeyCounter[]::new), Direction.UP);
    }

    /**
     * Every recipe is taken by one of its machines, with what the recipe viewer gives.
     */
    @TestPlot("table_assemblers_all_recipes")
    public static void allRecipes(PlotBuilder plot) {
        var machines = new TreeMap<CraftingAssemblerType, BlockPos>();
        for (var type : CraftingAssemblers.blocks().keySet()) {
            var pos = new BlockPos(machines.size() % 4 * 2, 0, machines.size() / 4 * 2);
            machines.put(type, pos);
            plot.block(pos, CraftingAssemblers.blocks().get(type));
        }
        plot.test(helper -> helper.startSequence().thenExecuteAfter(5, () -> {
            var accepted = new TreeMap<CraftingAssemblerType, Integer>();
            var refused = new ArrayList<String>();
            for (var holder : helper.getLevel().getRecipeManager().getRecipes()) {
                var recipe = holder.value();
                var typeId = String.valueOf(BuiltInRegistries.RECIPE_TYPE.getKey(recipe.getType()));
                var family = machines.keySet().stream().filter(m -> recipeType(m).equals(typeId)).toList();
                var output = recipe.getResultItem(helper.getLevel().registryAccess());
                if (family.isEmpty()) {
                    continue;
                }
                var inputs = shown(recipe);
                if (inputs.isEmpty() || output.isEmpty()) {
                    continue;
                }
                var pattern = pattern(helper, inputs, output);
                boolean taken = false;
                for (var type : family) {
                    var machine = helper.<CraftingAssemblerBlockEntity>getBlockEntity(machines.get(type));
                    if (recipe instanceof ICompressorRecipe compressor) {
                        helper.check(!push(machine, pattern), "taken without its catalyst: " + holder.id());
                        machine.catalyst().setItemDirect(0, compressor.getCatalyst().getItems()[0].copy());
                    }
                    if (push(machine, pattern)) {
                        taken = true;
                        accepted.merge(type, 1, Integer::sum);
                        helper.check(!push(machine, pattern), "taken while busy: " + holder.id());
                    }
                    machine.clearContent();
                    // One more of an ingredient is not this recipe
                    var more = new ArrayList<>(inputs);
                    more.set(0, new GenericStack(more.get(0).what(), more.get(0).amount() + 1));
                    if (recipe instanceof ICompressorRecipe compressor) {
                        machine.catalyst().setItemDirect(0, compressor.getCatalyst().getItems()[0].copy());
                    }
                    helper.check(!push(machine, pattern(helper, more, output)), "taken with too much: " + holder.id());
                    machine.clearContent();
                }
                // What this one gives depends on what is inside the items
                if (!taken && !holder.id().toString().equals("avaritia:full_matter_cluster")) {
                    refused.add(holder.id() + " (" + recipe.getClass().getSimpleName() + ")");
                }
            }
            helper.check(refused.isEmpty(), "refused: " + refused);
            LOG.info("Recipes taken: {}", accepted);
            for (var type : List.of(CraftingAssemblerType.EXTREME_TABLE, CraftingAssemblerType.NEUTRON_COMPRESSOR,
                    CraftingAssemblerType.ULTIMATE_TABLE, CraftingAssemblerType.ENDER_CRAFTER,
                    CraftingAssemblerType.FLUX_CRAFTER, CraftingAssemblerType.COMPRESSOR,
                    CraftingAssemblerType.COMBINATION)) {
                helper.check(!machines.containsKey(type) || accepted.containsKey(type),
                        "no recipe tried in " + type);
            }
        }).thenSucceed());
    }

    /**
     * A whole job, by a pattern provider: the energy comes from the network, and the bucket is given back.
     */
    @TestPlot("table_assembler_job")
    public static void job(PlotBuilder plot) {
        var output = AEItemKey.of(Items.EMERALD);
        plot.creativeEnergyCell("0 -1 0");
        plot.blockEntity("-1 0 0", AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
        });
        plot.block("0 1 0", AEBlocks.CRAFTING_STORAGE_64K);
        plot.block("1 0 0", CraftingAssemblers.blocks().get(CraftingAssemblerType.COMBINATION));
        var inputs = Map.of(Items.DIAMOND, 1L, Items.GOLD_INGOT, 2L, Items.WATER_BUCKET, 1L);
        plot.blockEntity(ORIGIN, AEBlocks.PATTERN_PROVIDER, provider -> provider.getLogic().getPatternInv()
                .addItems(PatternDetailsHelper.encodeProcessingPattern(
                        inputs.entrySet().stream().map(e -> new GenericStack(AEItemKey.of(e.getKey()), e.getValue()))
                                .toList(),
                        List.of(new GenericStack(output, 2)))));
        plot.test(helper -> {
            var job = new TestCraftingJob(helper, ORIGIN, output, 4);
            helper.startSequence()
                    .thenExecuteAfter(20, () -> {
                        var storage = helper.getGrid(ORIGIN).getStorageService().getInventory();
                        inputs.forEach((item, amount) -> storage.insert(AEItemKey.of(item), amount * 2,
                                Actionable.MODULATE, new BaseActionSource()));
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> helper.assertNetworkContains(ORIGIN, Items.EMERALD))
                    .thenWaitUntil(() -> {
                        var stored = helper.getGrid(ORIGIN).getStorageService().getInventory().getAvailableStacks();
                        helper.assertEquals(ORIGIN, 4L, stored.get(output));
                        helper.assertEquals(ORIGIN, 2L, stored.get(AEItemKey.of(Items.BUCKET)));
                        helper.assertEquals(ORIGIN, 0L, stored.get(AEItemKey.of(Items.GOLD_INGOT)));
                    })
                    .thenSucceed();
        }).maxTicks(400);
    }
}
