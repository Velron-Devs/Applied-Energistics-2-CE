package appeng.server.testplots;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;

import appeng.api.config.Actionable;
import appeng.core.definitions.AEItems;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.wireless.TerminalColor;

@TestPlotClass
public final class TerminalColorTestPlots {
    private TerminalColorTestPlots() {
    }

    /**
     * Wireless terminals, portable cells and the memory card are dyed in the crafting grid and washed in a cauldron.
     */
    @TestPlot("terminal_color")
    public static void terminalColor(PlotBuilder plot) {
        plot.blockState("0 0 0", Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, 3));

        plot.test(helper -> helper.startSequence()
                .thenExecute(() -> {
                    for (var definition : AEItems.getItems()) {
                        if (definition.asItem() instanceof WirelessTerminalItem) {
                            checkDyed(helper, definition.stack());
                        }
                    }
                    checkDyed(helper, AEItems.PORTABLE_ITEM_CELL1K.stack());
                    checkDyed(helper, AEItems.MEMORY_CARD.stack());
                    checkDyed(helper, new ItemStack(Items.LEATHER_BOOTS));
                    checkRainbow(helper);
                })
                .thenSucceed());
    }

    private static void checkDyed(PlotTestHelper helper, ItemStack stack) {
        var dyed = dye(helper, stack, List.of(DyeColor.RED));
        helper.check(dyed.is(stack.getItem()) && dyed.has(DataComponents.DYED_COLOR), stack + " can't be dyed");

        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, dyed);
        helper.setBlock(BlockPos.ZERO,
                Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, 3));
        helper.useBlock(BlockPos.ZERO, player);
        helper.check(!player.getMainHandItem().isEmpty()
                && !player.getMainHandItem().has(DataComponents.DYED_COLOR), stack + " can't be washed");
    }

    private static void checkRainbow(PlotTestHelper helper) {
        var item = AEItems.WIRELESS_TERMINAL.get();
        var terminal = AEItems.WIRELESS_TERMINAL.stack();
        item.injectAEPower(terminal, 1000, Actionable.MODULATE);
        TerminalColor.rename(terminal, " jeb_ ");

        var colors = List.of(DyeColor.values());
        terminal = dye(helper, terminal, colors.subList(0, 8));
        TerminalColor.setRainbow(terminal, true);
        helper.check(!TerminalColor.isRainbow(terminal), "rainbow with 8 dyes");
        terminal = dye(helper, terminal, colors.subList(8, 16));
        helper.check(TerminalColor.isRainbow(terminal), "no rainbow with 16 dyes");
        helper.check(item.getAECurrentPower(terminal) == 1000, "lost power");
        TerminalColor.setRainbow(terminal, false);
        helper.check(!TerminalColor.isRainbow(terminal), "rainbow can't be turned off");

        TerminalColor.rename(terminal, "x".repeat(60));
        helper.check(Component.literal("x".repeat(TerminalColor.MAX_NAME_LENGTH))
                .equals(terminal.get(DataComponents.CUSTOM_NAME)), "wrong name");
        TerminalColor.rename(terminal, "  ");
        helper.check(!terminal.has(DataComponents.CUSTOM_NAME), "name not removed");

        TerminalColor.setRainbow(terminal, true);
        terminal.remove(DataComponents.DYED_COLOR);
        helper.check(!TerminalColor.isRainbow(terminal), "rainbow without a color");
    }

    private static ItemStack dye(PlotTestHelper helper, ItemStack stack, List<DyeColor> colors) {
        var grid = new ArrayList<ItemStack>();
        grid.add(stack.copy());
        for (var color : colors) {
            grid.add(new ItemStack(DyeItem.byColor(color)));
        }
        while (grid.size() < 9) {
            grid.add(ItemStack.EMPTY);
        }
        var input = CraftingInput.of(3, 3, grid);
        return helper.getLevel().getRecipeManager()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
                .map(recipe -> recipe.value().assemble(input, helper.getLevel().registryAccess()))
                .orElse(ItemStack.EMPTY);
    }
}
