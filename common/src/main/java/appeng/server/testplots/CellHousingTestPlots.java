package appeng.server.testplots;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageCells;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.items.storage.StorageTier;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.resourcecells.ResourceType;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The housings that are made in the crafting grid, one for each unit.
 */
@TestPlotClass
public final class CellHousingTestPlots {
    private static final BlockPos ORIGIN = BlockPos.ZERO;

    /** Corner, side and processor of each step. */
    private static final List<List<ItemLike>> COSTS = List.of(
            List.of(AEBlocks.SKY_STONE_BLOCK, AEItems.FLUIX_DUST, AEItems.MILLION_PROCESSOR),
            List.of(Items.DIAMOND, AEItems.ENDER_DUST, AEItems.BILLION_PROCESSOR),
            List.of(Items.NETHERITE_INGOT, AEItems.MATTER_BALL, AEItems.TRILLION_PROCESSOR),
            List.of(Items.NETHER_STAR, AEItems.SINGULARITY, AEItems.QUINTILLION_PROCESSOR));

    private CellHousingTestPlots() {
    }

    @TestPlot("cell_housings_crafting")
    public static void crafting(PlotBuilder plot) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            checkCrafting(helper, List.copyOf(AEItems.ITEM_CELL_HOUSINGS.values()), Items.IRON_BLOCK);
            checkCrafting(helper, List.copyOf(AEItems.FLUID_CELL_HOUSINGS.values()), Items.COPPER_BLOCK);
            checkCrafting(helper, List.copyOf(ResourceCells.housings(ResourceType.ENERGY)), Items.REDSTONE_BLOCK);
            checkCrafting(helper, List.copyOf(ResourceCells.housings(ResourceType.XP)), Items.EXPERIENCE_BOTTLE);
            helper.succeed();
        });
    }

    private static void checkCrafting(PlotTestHelper helper, List<? extends ItemLike> housings, Item material) {
        helper.assertEquals(ORIGIN, 5, housings.size());
        for (int i = 0; i < COSTS.size(); i++) {
            var c = COSTS.get(i).get(0);
            var s = COSTS.get(i).get(1);
            var p = COSTS.get(i).get(2);
            var result = craft(helper, 3, c, p, c, s, housings.get(i), s, c, material, c);
            helper.check(result.is(housings.get(i + 1).asItem()), housings.get(i).asItem() + " becomes " + result);
        }
    }

    /**
     * Every size is only made with its own housing, and gives that one back.
     */
    @TestPlot("cell_housings_of_sizes")
    public static void sizes(PlotBuilder plot) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            for (var high : AEItems.HIGH_TIERS) {
                var tier = high.tier();
                for (var unit : AEItems.ITEM_CELL_HOUSINGS.keySet()) {
                    var right = unit.equals(tier.unit());
                    var item = AEItems.ITEM_CELL_HOUSINGS.get(unit);
                    var fluid = AEItems.FLUID_CELL_HOUSINGS.get(unit);
                    checkMade(helper, high.itemCell(), right, item, high.component());
                    checkMade(helper, high.fluidCell(), right, fluid, high.component());
                    checkMade(helper, high.typelessItemCell(), right, item, high.component(),
                            AEItems.ENGINEERING_PROCESSOR);
                    checkMade(helper, high.typelessFluidCell(), right, fluid, high.component(),
                            AEItems.ENGINEERING_PROCESSOR);
                    checkMade(helper, high.portableItemCell(), right, item, high.component(), AEBlocks.ME_CHEST,
                            AEBlocks.ENERGY_CELL);
                    checkMade(helper, high.portableFluidCell(), right, fluid, high.component(), AEBlocks.ME_CHEST,
                            AEBlocks.ENERGY_CELL);
                }
                for (var cell : List.of(high.itemCell(), high.typelessItemCell(), high.portableItemCell())) {
                    checkDisassembly(helper, cell, AEItems.ITEM_CELL_HOUSINGS.get(tier.unit()));
                }
                for (var cell : List.of(high.fluidCell(), high.typelessFluidCell(), high.portableFluidCell())) {
                    checkDisassembly(helper, cell, AEItems.FLUID_CELL_HOUSINGS.get(tier.unit()));
                }
                // The cheap recipe around a component would go around the housings
                for (var bottom : List.of(Items.IRON_INGOT, Items.COPPER_INGOT)) {
                    for (var middle : List.of(Items.COPPER_INGOT, AEItems.ENGINEERING_PROCESSOR.asItem())) {
                        var result = craft(helper, 3, AEBlocks.QUARTZ_GLASS, Items.REDSTONE, AEBlocks.QUARTZ_GLASS,
                                Items.REDSTONE, high.component(), Items.REDSTONE, bottom, middle, bottom);
                        helper.check(result.isEmpty(), result + " needs no housing");
                    }
                }
            }
            helper.succeed();
        });
    }

    private static void checkMade(PlotTestHelper helper, ItemLike cell, boolean expected, ItemLike... parts) {
        var made = craft(helper, 2, parts).is(cell.asItem());
        helper.check(made == expected, cell.asItem() + " with " + parts[0].asItem() + ": " + made);
    }

    private static void checkDisassembly(PlotTestHelper helper, ItemLike cell, ItemLike housing) {
        var parts = StorageCellDisassemblyRecipe.getDisassemblyResult(helper.getLevel(), cell.asItem());
        helper.check(parts.stream().anyMatch(stack -> stack.is(housing.asItem())), cell.asItem() + " gives " + parts);
    }

    /**
     * A full cell keeps its contents, but only reaches the next unit with the housing for it.
     */
    @TestPlot("cell_upgrade_needs_housing")
    public static void upgrade(PlotBuilder plot) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var stone = AEItemKey.of(Items.STONE);
            var water = AEFluidKey.of(Fluids.WATER);
            Function<StorageTier, ItemLike> item = tier -> AEItems.ITEM_CELL_HOUSINGS.get(tier.unit());
            Function<StorageTier, ItemLike> fluid = tier -> AEItems.FLUID_CELL_HOUSINGS.get(tier.unit());
            checkUpgrades(helper, stone, AEItems.ITEM_CELL_256K, item, AEItems.HighTier::itemCell);
            checkUpgrades(helper, water, AEItems.FLUID_CELL_256K, fluid, AEItems.HighTier::fluidCell);
            checkUpgrades(helper, stone, AEItems.PORTABLE_ITEM_CELL256K, item, AEItems.HighTier::portableItemCell);
            checkUpgrades(helper, water, AEItems.PORTABLE_FLUID_CELL256K, fluid, AEItems.HighTier::portableFluidCell);
            helper.succeed();
        });
    }

    private static void checkUpgrades(PlotTestHelper helper, AEKey key, ItemLike first,
            Function<StorageTier, ItemLike> housings, Function<AEItems.HighTier, ItemLike> cells) {
        ItemLike from = first;
        var fromTier = StorageTier.SIZE_256K;
        for (var high : AEItems.HIGH_TIERS) {
            var to = cells.apply(high);
            var component = high.component();
            var oldHousing = housings.apply(fromTier);
            var newHousing = housings.apply(high.tier());
            var changed = oldHousing != newHousing;

            var full = new ItemStack(from);
            StorageCells.getCellInventory(full, null).insert(key, 1000, Actionable.MODULATE, IActionSource.empty());

            if (changed) {
                helper.check(craft(helper, 2, full, new ItemStack(component)).isEmpty(), full + " skips the housing");
                helper.check(craft(helper, 2, full, new ItemStack(component), new ItemStack(oldHousing)).isEmpty(),
                        full + " takes the old housing");
            }
            var inputs = changed ? new ItemStack[] { full, new ItemStack(component), new ItemStack(newHousing) }
                    : new ItemStack[] { full, new ItemStack(component) };
            var result = craft(helper, 2, inputs);
            helper.check(result.is(to.asItem()), full + " becomes " + result);
            helper.assertEquals(ORIGIN, 1000L,
                    StorageCells.getCellInventory(result, null).getAvailableStacks().get(key));

            var expected = new ArrayList<>(List.of(fromTier.componentSupplier().get()));
            if (changed) {
                expected.add(oldHousing.asItem());
            }
            var left = helper.getLevel().getRecipeManager()
                    .getRemainingItemsFor(RecipeType.CRAFTING, input(2, inputs), helper.getLevel()).stream()
                    .filter(stack -> !stack.isEmpty()).map(ItemStack::getItem).toList();
            helper.assertEquals(ORIGIN, expected, left);

            from = to;
            fromTier = high.tier();
        }
    }

    private static CraftingInput input(int size, ItemStack... stacks) {
        return CraftingInput.of(size, size, Stream
                .concat(Stream.of(stacks), Stream.generate(() -> ItemStack.EMPTY)).limit((long) size * size).toList());
    }

    private static ItemStack craft(PlotTestHelper helper, int size, ItemLike... items) {
        return craft(helper, size, Stream.of(items).map(ItemStack::new).toArray(ItemStack[]::new));
    }

    private static ItemStack craft(PlotTestHelper helper, int size, ItemStack... stacks) {
        var input = input(size, stacks);
        var level = helper.getLevel();
        return level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
    }
}
