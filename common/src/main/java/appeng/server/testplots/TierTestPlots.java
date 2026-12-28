package appeng.server.testplots;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import appeng.api.config.Actionable;
import appeng.api.config.CondenserOutput;
import appeng.api.config.Settings;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.blockentity.tiers.TieredAssemblerBlockEntity;
import appeng.blockentity.tiers.TieredProviderBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.tiers.CondenserTier;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.items.tiers.PatternPackageItem;
import appeng.items.tools.MemoryCardItem;
import appeng.parts.tiers.TieredProviderPart;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.SettingsFrom;

/**
 * The tiers of assemblers, pattern providers and condensers.
 */
@TestPlotClass
public final class TierTestPlots {
    private TierTestPlots() {
    }

    private static IPatternDetails stickPattern(PlotTestHelper helper) {
        var recipe = helper.getLevel().getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING).stream()
                .filter(r -> r.id().equals(ResourceLocation.withDefaultNamespace("stick")))
                .findFirst().orElseThrow();
        var grid = new ItemStack[9];
        Arrays.fill(grid, ItemStack.EMPTY);
        grid[0] = new ItemStack(Items.OAK_PLANKS);
        grid[3] = new ItemStack(Items.OAK_PLANKS);
        return PatternDetailsHelper.decodePattern(PatternDetailsHelper.encodeCraftingPattern(recipe, grid,
                new ItemStack(Items.STICK, 4), false, false), helper.getLevel());
    }

    private static boolean push(TieredAssemblerBlockEntity assembler, IPatternDetails pattern) {
        var inputs = new KeyCounter[pattern.getInputs().length];
        for (int i = 0; i < inputs.length; i++) {
            var input = pattern.getInputs()[i];
            var stack = input.getPossibleInputs()[0];
            inputs[i] = new KeyCounter();
            inputs[i].add(stack.what(), stack.amount() * input.getMultiplier());
        }
        return assembler.pushPattern(pattern, inputs, Direction.UP);
    }

    private static ItemStack processingPattern(int number) {
        return PatternDetailsHelper.encodeProcessingPattern(
                List.of(new GenericStack(AEItemKey.of(Items.OAK_PLANKS), number)),
                List.of(new GenericStack(AEItemKey.of(Items.BOWL), number)));
    }

    /**
     * Every tier takes as many jobs as it says and not one more, and gives the result of all of them. The jobs survive
     * being saved and loaded.
     */
    @TestPlot("tiered_molecular_assemblers")
    public static void assemblers(PlotBuilder plot) {
        for (var tier : CraftingTier.values()) {
            var x = tier.ordinal();
            plot.creativeEnergyCell(x + " -1 0");
            plot.block(x + " 0 0", ExtraTiers.ASSEMBLERS.get(tier));
            plot.block(x + " 1 0", Blocks.BARREL);
        }

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    var pattern = stickPattern(helper);
                    for (var tier : CraftingTier.values()) {
                        var pos = new BlockPos(tier.ordinal(), 0, 0);
                        var assembler = (TieredAssemblerBlockEntity) helper.getBlockEntity(pos);
                        for (int job = 0; job < tier.jobs(); job++) {
                            helper.check(assembler.acceptsPlans() && push(assembler, pattern), "refused job " + job,
                                    pos);
                        }
                        helper.check(!assembler.acceptsPlans() && !push(assembler, pattern), "too many jobs", pos);

                        var registries = helper.getLevel().registryAccess();
                        var saved = assembler.saveWithoutMetadata(registries);
                        assembler.loadWithComponents(saved, registries);
                        helper.check(assembler.busyJobs() == tier.jobs(), "jobs lost", pos);

                        var drops = new ArrayList<ItemStack>();
                        assembler.addAdditionalDrops(helper.getLevel(), helper.absolutePos(pos), drops);
                        var planks = drops.stream().filter(s -> s.is(Items.OAK_PLANKS))
                                .mapToInt(ItemStack::getCount).sum();
                        helper.check(planks == 2 * tier.jobs(), "drops " + planks + " planks", pos);
                    }
                })
                .thenWaitUntil(() -> {
                    for (var tier : CraftingTier.values()) {
                        var chest = new BlockPos(tier.ordinal(), 1, 0);
                        var sticks = helper.countContainerContentAt(chest).get(AEItemKey.of(Items.STICK));
                        helper.check(sticks == 4 * tier.jobs(), "sticks: " + sticks, chest);
                    }
                })
                .thenSucceed());
    }

    /**
     * They offer the pattern in their last slot, stock items like an interface, and copy both with a memory card from
     * block to part.
     */
    @TestPlot("tiered_pattern_providers")
    public static void providers(PlotBuilder plot) {
        var tier = CraftingTier.DENSE;
        var block = new BlockPos(1, 0, 0);
        plot.cable(BlockPos.ZERO).part(Direction.WEST, ExtraTiers.PROVIDER_PARTS.get(tier));
        plot.creativeEnergyCell("0 -1 0");
        plot.block(block, ExtraTiers.PROVIDERS.get(tier));
        plot.blockEntity("0 1 0", AEBlocks.DRIVE, drive -> drive.getInternalInventory().addItems(
                AEItems.ITEM_CELL_1K.stack()));

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var stick = AEItemKey.of(Items.STICK);
                    helper.getGrid(BlockPos.ZERO).getStorageService().getInventory().insert(stick, 64,
                            Actionable.MODULATE, IActionSource.empty());

                    var from = (TieredProviderBlockEntity) helper.getBlockEntity(block);
                    var patterns = from.getLogic().getPatternInv();
                    helper.check(patterns.size() == tier.patterns(), "slots: " + patterns.size(), block);
                    patterns.setItemDirect(patterns.size() - 1, processingPattern(1));
                    from.getInterfaceLogic().getConfig().setStack(8, new GenericStack(stick, 5));
                    from.getInterfaceLogic().getUpgrades().addItems(AEItems.FUZZY_CARD.stack());

                    var to = helper.getPart(BlockPos.ZERO, Direction.WEST, TieredProviderPart.class);
                    var settings = DataComponentMap.builder();
                    from.exportSettings(SettingsFrom.MEMORY_CARD, settings, null);
                    var player = helper.makeMockPlayer(GameType.SURVIVAL);
                    player.getInventory().add(AEItems.BLANK_PATTERN.stack(4));
                    to.importSettings(SettingsFrom.MEMORY_CARD, settings.build(), player);
                })
                .thenWaitUntil(() -> {
                    helper.check(helper.getGrid(BlockPos.ZERO).getCraftingService()
                            .isCraftable(AEItemKey.of(Items.BOWL)), "pattern missing", block);
                    var from = (TieredProviderBlockEntity) helper.getBlockEntity(block);
                    var to = helper.getPart(BlockPos.ZERO, Direction.WEST, TieredProviderPart.class);
                    helper.check(from.getInterfaceLogic().getStorage().getAmount(8) == 5, "block not stocked", block);
                    helper.check(to.getInterfaceLogic().getStorage().getAmount(8) == 5, "part not stocked",
                            BlockPos.ZERO);
                    helper.check(!to.getLogic().getPatternInv().isEmpty(), "pattern not copied", BlockPos.ZERO);
                })
                .thenExecute(() -> {
                    // What is copied from a part is for its block too
                    var player = helper.makeMockPlayer(GameType.SURVIVAL);
                    player.setShiftKeyDown(true);
                    var card = AEItems.MEMORY_CARD.stack();
                    var part = helper.getPart(BlockPos.ZERO, Direction.WEST, TieredProviderPart.class);
                    part.onUseItemOn(card, player, InteractionHand.MAIN_HAND, Vec3.ZERO);
                    helper.check(MemoryCardItem.getSettingsSourceName(ExtraTiers.PROVIDERS.get(tier).asItem())
                            .equals(card.get(AEComponents.EXPORTED_SETTINGS_SOURCE)), "wrong source on the card");

                    // What is stocked can be taken by the neighbors, and results can be put in
                    var inv = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(block),
                            Direction.EAST);
                    helper.check(inv != null, "no inventory", block);
                    helper.check(inv.simulateRemove(5, new ItemStack(Items.STICK), null).getCount() == 5,
                            "stock not offered", block);
                    helper.check(inv.addItems(new ItemStack(Items.BOWL, 3)).isEmpty(), "result refused", block);

                    var from = (TieredProviderBlockEntity) helper.getBlockEntity(block);
                    var registries = helper.getLevel().registryAccess();
                    var saved = from.saveWithoutMetadata(registries);
                    from.clearContent();
                    from.loadWithComponents(saved, registries);
                    helper.check(!from.getLogic().getPatternInv().getStackInSlot(tier.patterns() - 1).isEmpty(),
                            "pattern lost", block);
                    helper.check(from.getInterfaceLogic().getUpgrades().isInstalled(AEItems.FUZZY_CARD), "card lost",
                            block);
                })
                .thenWaitUntil(() -> {
                    var inventory = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory();
                    helper.check(inventory.getAvailableStacks().get(AEItemKey.of(Items.BOWL)) == 3,
                            "result not in the network", block);
                })
                .thenSucceed());
    }

    /**
     * Many patterns come out in packages, and few of them loose.
     */
    @TestPlot("pattern_packages")
    public static void packages(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, ExtraTiers.PROVIDERS.get(CraftingTier.DENSE));

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    var logic = ((TieredProviderBlockEntity) helper.getBlockEntity(BlockPos.ZERO)).getLogic();
                    for (int i = 0; i < 100; i++) {
                        logic.getPatternInv().setItemDirect(i * 9, processingPattern(i + 1));
                    }
                    var drops = new ArrayList<ItemStack>();
                    logic.addDrops(drops);
                    helper.check(drops.size() == 2, "packages: " + drops.size());
                    var patterns = drops.stream()
                            .mapToLong(stack -> PatternPackageItem.contents(stack).nonEmptyStream().count()).sum();
                    helper.check(patterns == 100, "patterns: " + patterns);

                    var few = List.of(processingPattern(1), processingPattern(2));
                    helper.check(PatternPackageItem.packIfMany(few).equals(few), "two patterns were packed");
                })
                .thenSucceed());
    }

    /**
     * A matter ball takes 256 items in the normal condenser, and less the higher the tier is.
     */
    @TestPlot("tiered_condensers")
    public static void condensers(PlotBuilder plot) {
        for (var tier : CondenserTier.values()) {
            plot.block(new BlockPos(tier.ordinal(), 0, 0), ExtraTiers.CONDENSERS.get(tier));
        }

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    for (var tier : CondenserTier.values()) {
                        var pos = new BlockPos(tier.ordinal(), 0, 0);
                        var condenser = (CondenserBlockEntity) helper.getBlockEntity(pos);
                        // The void slot, the output and the storage component
                        condenser.getInternalInventory().setItemDirect(2, AEItems.CELL_COMPONENT_1K.stack());
                        condenser.getConfigManager().putSetting(Settings.CONDENSER_OUTPUT,
                                CondenserOutput.MATTER_BALLS);

                        var inv = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(pos),
                                Direction.UP);
                        helper.check(inv != null, "no inventory", pos);
                        for (int left = 3 * 256 / tier.multiplier(); left > 0; left -= 64) {
                            var stack = new ItemStack(Items.COBBLESTONE, Math.min(left, 64));
                            helper.check(inv.addItems(stack).isEmpty(), "refused items", pos);
                        }
                        var output = condenser.getInternalInventory().getStackInSlot(1);
                        helper.check(AEItems.MATTER_BALL.is(output) && output.getCount() == 3, "output: " + output,
                                pos);
                    }
                    // More at once than the component holds
                    var pos = new BlockPos(7, 0, 0);
                    var inv = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(pos), Direction.UP);
                    inv.addItems(new ItemStack(Items.COBBLESTONE, 50));
                    var output = ((CondenserBlockEntity) helper.getBlockEntity(pos)).getInternalInventory()
                            .getStackInSlot(1);
                    helper.check(output.getCount() == 53, "output: " + output, pos);
                })
                .thenSucceed());
    }
}
