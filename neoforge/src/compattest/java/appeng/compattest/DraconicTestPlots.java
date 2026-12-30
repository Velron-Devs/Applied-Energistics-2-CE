package appeng.compattest;

import java.util.List;

import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingInjector;
import com.brandon3055.draconicevolution.init.DEContent;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.integration.modules.draconicevolution.DraconicContent;
import appeng.integration.modules.draconicevolution.DraconicPatternProviderBlockEntity;
import appeng.integration.modules.draconicevolution.DraconicPatternProviderPart;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;

/**
 * Fusion crafting of Draconic Evolution through the network.
 */
@TestPlotClass
public final class DraconicTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos PROVIDER = CABLE.above();
    private static final BlockPos CORE = new BlockPos(0, 1, 1);
    /** Six of them, in two rows that face the core. */
    private static final List<BlockPos> INJECTORS = BlockPos.betweenClosedStream(4, 1, 0, 4, 2, 2)
            .map(BlockPos::immutable).toList();

    private DraconicTestPlots() {
    }

    private static Item draconium() {
        return BuiltInRegistries.ITEM.getOptional(
                ResourceLocation.fromNamespaceAndPath("draconicevolution", "draconium_ingot")).orElseThrow();
    }

    private static void network(PlotBuilder plot) {
        plot.block("[-2,5] -1 [-1,3]", Blocks.STONE);
        plot.creativeEnergyCell(CABLE.north());
        plot.block(CABLE.west(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.blockEntity(CABLE.east(), AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
        plot.block(CORE, DEContent.CRAFTING_CORE.get());
        for (var pos : INJECTORS) {
            plot.blockState(pos, DEContent.BASIC_CRAFTING_INJECTOR.get().defaultBlockState()
                    .setValue(BlockStateProperties.FACING, Direction.WEST));
        }
        // Takes the result back from below the core
        plot.cable(CORE.below()).part(Direction.UP, AEParts.IMPORT_BUS);
    }

    private static long insert(PlotTestHelper helper, Item item, long amount) {
        return helper.getGrid(CABLE).getStorageService().getInventory().insert(AEItemKey.of(item), amount,
                Actionable.MODULATE, new BaseActionSource());
    }

    private static long stored(PlotTestHelper helper, Item item) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(AEItemKey.of(item));
    }

    private static void addPattern(PatternProviderLogic logic) {
        logic.getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                List.of(stack(AEBlocks.PATTERN_PROVIDER.asItem(), 1), stack(AEItems.ANNIHILATION_CORE.asItem(), 2),
                        stack(AEItems.FORMATION_CORE.asItem(), 2), stack(draconium(), 2)),
                List.of(stack(DraconicContent.block().asItem(), 1))));
        logic.updatePatterns();
    }

    private static GenericStack stack(Item item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    /** Crafts two providers, one after the other, with a pattern in the given one. */
    private static void craft(PlotTestHelper helper, java.util.function.Supplier<PatternProviderLogic> provider) {
        var result = DraconicContent.block().asItem();
        var job = new TestCraftingJob(helper, CABLE, AEItemKey.of(result), 2);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    addPattern(provider.get());
                    insert(helper, AEBlocks.PATTERN_PROVIDER.asItem(), 2);
                    insert(helper, AEItems.ANNIHILATION_CORE.asItem(), 4);
                    insert(helper, AEItems.FORMATION_CORE.asItem(), 4);
                    insert(helper, draconium(), 4);
                })
                .thenWaitUntil(() -> {
                    charge(helper);
                    job.tickUntilStarted();
                })
                .thenWaitUntil(() -> {
                    charge(helper);
                    helper.assertEquals(CABLE, 2L, stored(helper, result));
                })
                .thenExecute(() -> {
                    var core = helper.<TileFusionCraftingCore>getBlockEntity(CORE);
                    helper.check(core.getCatalystStack().isEmpty() && core.getOutputStack().isEmpty(),
                            "core not empty");
                    helper.assertEquals(CABLE, 0L, stored(helper, draconium()));
                })
                .thenSucceed();
    }

    private static void charge(PlotTestHelper helper) {
        for (var pos : INJECTORS) {
            var injector = helper.<TileFusionCraftingInjector>getBlockEntity(pos);
            injector.setInjectorEnergy(injector.getEnergyRequirement());
        }
    }

    @TestPlot("draconic_provider_block")
    public static void block(PlotBuilder plot) {
        plot.cable(CABLE);
        network(plot);
        plot.block(PROVIDER, DraconicContent.block());
        plot.test(helper -> craft(helper,
                () -> helper.<DraconicPatternProviderBlockEntity>getBlockEntity(PROVIDER).getLogic())).maxTicks(3000);
    }

    /** It does not touch the core, which it finds nearby. */
    @TestPlot("draconic_provider_part")
    public static void part(PlotBuilder plot) {
        plot.cable(CABLE).part(Direction.UP, DraconicContent.part());
        network(plot);
        plot.test(helper -> craft(helper,
                () -> helper.getPart(CABLE, Direction.UP, DraconicPatternProviderPart.class).getLogic()))
                .maxTicks(3000);
    }

    /** What is no fusion recipe stays in the network, and nothing is left in the core. */
    @TestPlot("draconic_wrong_pattern")
    public static void wrongPattern(PlotBuilder plot) {
        plot.cable(CABLE);
        network(plot);
        plot.block(PROVIDER, DraconicContent.block());
        plot.test(helper -> {
            var job = new TestCraftingJob(helper, CABLE, AEItemKey.of(Items.DIAMOND), 1);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        var logic = helper.<DraconicPatternProviderBlockEntity>getBlockEntity(PROVIDER).getLogic();
                        logic.getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                                List.of(stack(Items.COAL, 1), stack(Items.DIRT, 2)), List.of(stack(Items.DIAMOND, 1))));
                        logic.updatePatterns();
                        insert(helper, Items.COAL, 1);
                        insert(helper, Items.DIRT, 2);
                    })
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenIdle(40)
                    .thenExecute(() -> {
                        helper.check(helper.<TileFusionCraftingCore>getBlockEntity(CORE).getCatalystStack().isEmpty(),
                                "core not empty");
                        for (var pos : INJECTORS) {
                            helper.check(helper.<TileFusionCraftingInjector>getBlockEntity(pos).getInjectorStack()
                                    .isEmpty(), "injector not empty", pos);
                        }
                    })
                    .thenSucceed();
        });
    }

    @TestPlot("draconic_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(CABLE, DraconicContent.block());
        plot.test(helper -> {
            for (var id : List.of("draconic_pattern_provider", "cable_draconic_pattern_provider",
                    "draconic_pattern_provider_from_panel")) {
                helper.check(helper.getLevel().getRecipeManager().byKey(AppEng.makeId("draconic_evolution/" + id))
                        .isPresent(), "no recipe: " + id);
            }
            helper.check(helper.getBlockState(CABLE).is(BlockTags.MINEABLE_WITH_PICKAXE), "cannot be mined");
            helper.getLevel().destroyBlock(helper.absolutePos(CABLE), true);
            helper.assertItemEntityPresent(DraconicContent.block().asItem(), CABLE, 2);
            helper.succeed();
        });
    }
}
