package appeng.server.testplots;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;

import appeng.api.util.AEColor;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ColoredItemDefinition;
import appeng.items.parts.ColoredPartItem;
import appeng.parts.networking.CablePart;
import appeng.parts.networking.CableTier;
import appeng.parts.networking.IUsedChannelProvider;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Super, hyper and ultra cables.
 */
@TestPlotClass
public final class TieredCableTestPlots {
    private static final List<CableTier> TIERS = Arrays.stream(CableTier.values())
            .filter(tier -> tier != CableTier.NONE).toList();

    private TieredCableTestPlots() {
    }

    @TestPlotGenerator
    public static void channels(TestPlotCollection plots) {
        for (var tier : TIERS) {
            plots.add(tier.id() + "_dense_cable_channels",
                    plot -> channels(plot, AEParts.getTieredDenseCable(tier), tier.denseChannels()));
            plots.add(tier.id() + "_smart_cable_channels",
                    plot -> channels(plot, AEParts.getTieredSmartCable(tier), tier.smartChannels()));
        }
    }

    /**
     * 448 terminals behind three of the cables, which is more than any of them can carry.
     */
    private static <T extends CablePart> void channels(PlotBuilder plot,
            ColoredItemDefinition<ColoredPartItem<T>> cable, int capacity) {
        plot.creativeEnergyCell("0 -1 0");
        plot.block("0 0 0", AEBlocks.CONTROLLER);
        plot.cable("0 0 [1,3]", cable);
        plot.cable("[-6,6] 0 4", AEParts.ULTRA_DENSE_CABLE);
        for (int x = -6; x <= 6; x += 2) {
            var row = plot.cable(x + " 0 [5,20]", AEParts.ULTRA_SMART_CABLE);
            for (var side : List.of(Direction.UP, Direction.DOWN, Direction.EAST, Direction.WEST)) {
                row.part(side, AEParts.TERMINAL);
            }
        }
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(
                        !helper.getGrid(BlockPos.ZERO).getPathingService().isNetworkBooting(), "still booting"))
                .thenExecute(() -> {
                    for (int z = 1; z <= 3; z++) {
                        var pos = new BlockPos(0, 0, z);
                        helper.assertEquals(pos, capacity, helper.getGridNode(pos).getUsedChannels());
                        var info = (IUsedChannelProvider) helper.getPart(pos, null, CablePart.class);
                        helper.assertEquals(pos, capacity, info.getUsedChannelsInfo());
                        helper.assertEquals(pos, capacity, info.getMaxChannelsInfo());
                    }
                    var working = 0;
                    for (int x = -6; x <= 6; x += 2) {
                        for (int z = 5; z <= 20; z++) {
                            for (var side : List.of(Direction.UP, Direction.DOWN, Direction.EAST, Direction.WEST)) {
                                var terminal = helper.getPart(new BlockPos(x, 0, z), side,
                                        appeng.parts.reporting.ItemTerminalPart.class);
                                if (terminal.getGridNode().meetsChannelRequirements()) {
                                    working++;
                                }
                            }
                        }
                    }
                    helper.assertEquals(BlockPos.ZERO, capacity, working);
                })
                .thenSucceed());
    }

    /**
     * All six cables next to each other, each carrying a few channels.
     */
    @TestPlot("tiered_cables")
    public static void showcase(PlotBuilder plot) {
        int x = 0;
        for (var tier : TIERS) {
            showcaseLine(plot, x, AEParts.getTieredDenseCable(tier));
            showcaseLine(plot, x + 2, AEParts.getTieredSmartCable(tier));
            x += 4;
        }
    }

    private static <T extends CablePart> void showcaseLine(PlotBuilder plot, int x,
            ColoredItemDefinition<ColoredPartItem<T>> cable) {
        plot.creativeEnergyCell(x + " -1 5");
        plot.block(x + " 0 5", AEBlocks.CONTROLLER);
        plot.cable(x + " 0 [2,4]", cable);
        var row = plot.cable(x + " 0 [0,1]", AEParts.ULTRA_SMART_CABLE);
        for (var side : List.of(Direction.UP, Direction.DOWN, Direction.EAST, Direction.WEST)) {
            row.part(side, AEParts.TERMINAL);
        }
    }

    /**
     * Dyeing a placed cable changes its color, but not its tier.
     */
    @TestPlot("tiered_cable_recolor")
    public static void recolor(PlotBuilder plot) {
        for (var tier : TIERS) {
            plot.cable(tier.ordinal() * 2 + " 0 0", AEParts.getTieredDenseCable(tier));
            plot.cable(tier.ordinal() * 2 + " 0 2", AEParts.getTieredSmartCable(tier));
        }
        plot.test(helper -> helper.startSequence()
                .thenIdle(5)
                .thenExecute(() -> {
                    for (var tier : TIERS) {
                        checkRecolor(helper, new BlockPos(tier.ordinal() * 2, 0, 0), AEParts.getTieredDenseCable(tier),
                                tier);
                        checkRecolor(helper, new BlockPos(tier.ordinal() * 2, 0, 2), AEParts.getTieredSmartCable(tier),
                                tier);
                    }
                })
                .thenSucceed());
    }

    private static void checkRecolor(PlotTestHelper helper, BlockPos pos, ColoredItemDefinition<?> cable,
            CableTier tier) {
        var part = helper.getPart(pos, null, CablePart.class);
        helper.check(part.changeColor(AEColor.RED, helper.makeMockPlayer(net.minecraft.world.level.GameType.SURVIVAL)),
                "was not dyed", pos);
        part = helper.getPart(pos, null, CablePart.class);
        helper.check(part.getPartItem().asItem() == cable.item(AEColor.RED), "became " + part.getPartItem(), pos);
        helper.assertEquals(pos, tier, part.getCableTier());
        helper.assertEquals(pos, AEColor.RED, part.getCableColor());
    }

    @TestPlot("tiered_cable_crafting")
    public static void crafting(PlotBuilder plot) {
        plot.block("0 0 0", AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            checkCrafting(helper, 4, AEParts.SMART_DENSE_CABLE, AEParts.SUPER_DENSE_CABLE);
            checkCrafting(helper, 2, AEParts.SUPER_DENSE_CABLE, AEParts.HYPER_DENSE_CABLE);
            checkCrafting(helper, 2, AEParts.HYPER_DENSE_CABLE, AEParts.ULTRA_DENSE_CABLE);
            checkCrafting(helper, 2, AEParts.SMART_CABLE, AEParts.SUPER_SMART_CABLE);
            checkCrafting(helper, 2, AEParts.SUPER_SMART_CABLE, AEParts.HYPER_SMART_CABLE);
            checkCrafting(helper, 2, AEParts.HYPER_SMART_CABLE, AEParts.ULTRA_SMART_CABLE);
            // Four of them are a dense cable
            checkCrafting(helper, 4, AEParts.SMART_CABLE, AEParts.SMART_DENSE_CABLE);
            helper.succeed();
        });
    }

    private static void checkCrafting(PlotTestHelper helper, int count, ColoredItemDefinition<?> from,
            ColoredItemDefinition<?> to) {
        var made = craft(helper, Collections.nCopies(count, new ItemStack(from.item(AEColor.TRANSPARENT))));
        helper.check(made.is(to.item(AEColor.TRANSPARENT)), count + " cables make " + made);

        var fluix = new ItemStack(to.item(AEColor.TRANSPARENT));
        var dye = new ItemStack((Item) net.minecraft.world.item.DyeItem.byColor(AEColor.BLUE.dye));
        var dyed = craft(helper, IntStream.range(0, 9).mapToObj(i -> i == 4 ? dye : fluix).toList());
        helper.check(dyed.is(to.item(AEColor.BLUE)) && dyed.getCount() == 8, "dyeing makes " + dyed);
        var clean = craft(helper,
                List.of(dyed.copyWithCount(1), new ItemStack(net.minecraft.world.item.Items.WATER_BUCKET)));
        helper.check(clean.is(to.item(AEColor.TRANSPARENT)), "cleaning makes " + clean);
    }

    private static ItemStack craft(PlotTestHelper helper, List<ItemStack> stacks) {
        var size = stacks.size() > 4 ? 3 : 2;
        var input = CraftingInput.of(size, size, IntStream.range(0, size * size)
                .mapToObj(i -> i < stacks.size() ? stacks.get(i) : ItemStack.EMPTY).toList());
        var level = helper.getLevel();
        return level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
    }
}
