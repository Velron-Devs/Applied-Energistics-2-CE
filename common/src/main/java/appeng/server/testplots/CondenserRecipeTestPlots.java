package appeng.server.testplots;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.GameType;

import appeng.api.config.CondenserOutput;
import appeng.api.config.Settings;
import appeng.api.inventories.InternalInventory;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.menu.implementations.CondenserMenu;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.SettingsFrom;

@TestPlotClass
public final class CondenserRecipeTestPlots {
    private static final ResourceLocation PEARLS = AppEng.makeId("test/condenser_pearls");
    private static final ResourceLocation STAR = AppEng.makeId("test/condenser_star");
    private static final BlockPos OTHER = new BlockPos(2, 0, 0);

    private CondenserRecipeTestPlots() {
    }

    /**
     * Recipes other than matter balls and singularities, with and without a catalyst.
     */
    @TestPlot("condenser_recipes")
    public static void condenserRecipes(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.CONDENSER);
        plot.block(OTHER, AEBlocks.CONDENSER);

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    // Within one tick, so that no other test sees these recipes
                    var recipeManager = helper.getLevel().getRecipeManager();
                    var before = List.copyOf(recipeManager.getRecipes());
                    try {
                        var recipes = new ArrayList<>(before);
                        // More than one per result, and not a divisor of the stack size
                        recipes.add(new RecipeHolder<>(PEARLS, new CondenserRecipe(new ItemStack(Items.ENDER_PEARL, 5),
                                Optional.of(100), List.of())));
                        recipes.add(new RecipeHolder<>(STAR, new CondenserRecipe(new ItemStack(Items.NETHER_STAR),
                                Optional.of(20000), List.of(Ingredient.of(Items.DIAMOND)))));
                        recipeManager.replaceRecipes(recipes);
                        checkSelection(helper);
                        checkCounts(helper);
                        checkCatalyst(helper);
                        checkMemoryCard(helper);
                    } finally {
                        recipeManager.replaceRecipes(before);
                    }
                    checkRemovedRecipe(helper);
                })
                .thenSucceed());
    }

    private static void checkSelection(PlotTestHelper helper) {
        var selection = condenser(helper, BlockPos.ZERO).getSelection();
        var ids = CondenserRecipes.list(helper.getLevel().getRecipeManager()).stream().map(RecipeHolder::id).toList();
        helper.check(ids.subList(0, 2).equals(List.of(CondenserRecipes.MATTER_BALL, CondenserRecipes.SINGULARITY)),
                "order: " + ids);
        helper.check(selection.getId() == null, "does not start with trash");
        for (var id : ids) {
            selection.cycle(false);
            helper.check(id.equals(selection.getId()), selection.getId() + " instead of " + id);
        }
        selection.cycle(false);
        helper.check(selection.getId() == null, "trash does not come after the last recipe");
        selection.cycle(true);
        helper.check(ids.getLast().equals(selection.getId()), "wrong recipe before trash");

        // Other mods only know the setting
        var config = selection.getConfigManager();
        config.putSetting(Settings.CONDENSER_OUTPUT, CondenserOutput.SINGULARITY);
        helper.check(CondenserRecipes.SINGULARITY.equals(selection.getId()), "setting ignored");
        selection.select(PEARLS);
        helper.check(config.getSetting(Settings.CONDENSER_OUTPUT) == CondenserOutput.TRASH, "setting not reset");
    }

    private static void checkCounts(PlotTestHelper helper) {
        var condenser = condenser(helper, BlockPos.ZERO);
        condenser.getInternalInventory().setItemDirect(2, AEItems.CELL_COMPONENT_1K.stack());
        condenser.getSelection().select(PEARLS);
        // Three pearls are taken by the next result
        condenser.getInternalInventory().setItemDirect(1, new ItemStack(Items.ENDER_PEARL, 3));
        condenser.addPower(250);
        checkOutput(helper, condenser, Items.ENDER_PEARL.getDefaultInstance(), 13);
        helper.check(condenser.getStoredPower() == 50, "power: " + condenser.getStoredPower());

        condenser.getInternalInventory().setItemDirect(1, new ItemStack(Items.ENDER_PEARL, 10));
        condenser.addPower(1000);
        checkOutput(helper, condenser, Items.ENDER_PEARL.getDefaultInstance(), 15);
        helper.check(condenser.getStoredPower() == 1000 + 50 - 100, "power: " + condenser.getStoredPower());
        helper.check(!insert(helper, BlockPos.ZERO), "accepts items without room for a result");
    }

    private static void checkCatalyst(PlotTestHelper helper) {
        var condenser = condenser(helper, OTHER);
        condenser.getSelection().select(STAR);
        condenser.addPower(20000);
        checkOutput(helper, condenser, ItemStack.EMPTY, 0);

        // Shift-clicking diamonds fills the catalyst slot, and does not destroy the others
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.getInventory().setItem(0, new ItemStack(Items.DIAMOND, 3));
        var menu = new CondenserMenu(1, player.getInventory(), condenser);
        for (var slot : menu.slots) {
            if (slot.container instanceof Inventory && slot.getItem().is(Items.DIAMOND)) {
                menu.quickMoveStack(player, slot.index);
                break;
            }
        }
        var catalyst = condenser.getInternalInventory().getStackInSlot(2);
        helper.check(catalyst.is(Items.DIAMOND) && catalyst.getCount() == 1, "catalyst: " + catalyst);
        helper.check(player.getInventory().getItem(0).getCount() == 2,
                "diamonds left: " + player.getInventory().getItem(0));

        condenser.addPower(20000);
        checkOutput(helper, condenser, Items.NETHER_STAR.getDefaultInstance(), 1);
        helper.check(!condenser.getInternalInventory().getStackInSlot(2).isEmpty(), "catalyst used up");
    }

    private static void checkMemoryCard(PlotTestHelper helper) {
        var from = condenser(helper, BlockPos.ZERO);
        var to = condenser(helper, OTHER);
        from.getSelection().select(PEARLS);
        to.importSettings(SettingsFrom.MEMORY_CARD, from.exportSettings(SettingsFrom.MEMORY_CARD, null), null);
        helper.check(PEARLS.equals(to.getSelection().getId()), "recipe not copied");
        from.getSelection().select(null);
        to.importSettings(SettingsFrom.MEMORY_CARD, from.exportSettings(SettingsFrom.MEMORY_CARD, null), null);
        helper.check(to.getSelection().getId() == null, "trash not copied");
        from.getSelection().select(PEARLS);
    }

    private static void checkRemovedRecipe(PlotTestHelper helper) {
        var condenser = condenser(helper, BlockPos.ZERO);
        condenser.getInternalInventory().setItemDirect(1, ItemStack.EMPTY);
        helper.check(condenser.getSelection().isMissing(), "recipe still there");

        // It is remembered in the world
        var registries = helper.getLevel().registryAccess();
        condenser.loadTag(condenser.saveWithoutMetadata(registries), registries);
        helper.check(PEARLS.equals(condenser.getSelection().getId()), "recipe not saved");

        helper.check(!insert(helper, BlockPos.ZERO), "destroys items for a missing recipe");
        condenser.getSelection().select(null);
        helper.check(insert(helper, BlockPos.ZERO), "trash refuses items");
    }

    private static boolean insert(PlotTestHelper helper, BlockPos pos) {
        var inv = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(pos), Direction.UP);
        return inv != null && inv.addItems(new ItemStack(Items.COBBLESTONE)).isEmpty();
    }

    private static void checkOutput(PlotTestHelper helper, CondenserBlockEntity condenser, ItemStack item, int count) {
        var output = condenser.getInternalInventory().getStackInSlot(1);
        helper.check(ItemStack.isSameItem(item, output) && output.getCount() == count,
                "output: " + output + " instead of " + count + " " + item);
    }

    private static CondenserBlockEntity condenser(PlotTestHelper helper, BlockPos pos) {
        return (CondenserBlockEntity) helper.getBlockEntity(pos);
    }
}
