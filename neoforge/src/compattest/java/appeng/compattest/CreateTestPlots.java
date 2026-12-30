package appeng.compattest;

import com.simibubi.create.content.schematics.SchematicPrinter;
import com.simibubi.create.content.schematics.cannon.MaterialChecklist;
import com.simibubi.create.content.schematics.cannon.SchematicannonBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEItemKey;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The recipes for the machines of Create, and the schematicannon that writes patterns.
 */
@TestPlotClass
public final class CreateTestPlots {
    private static final BlockPos CANNON = BlockPos.ZERO;

    private CreateTestPlots() {
    }

    /** Every recipe file loads, except the one that also needs Create Crafts & Additions. */
    @TestPlot("create_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var server = helper.getLevel().getServer();
            ResourceManager resources = server.getResourceManager();
            int files = 0;
            for (var file : resources.listResources("recipe/create", id -> id.getNamespace().equals(AppEng.MOD_ID))
                    .keySet()) {
                var path = file.getPath();
                if (path.contains("/charging/")) {
                    continue;
                }
                files++;
                var id = AppEng.makeId(path.substring("recipe/".length(), path.length() - ".json".length()));
                var recipe = server.getRecipeManager().byKey(id);
                helper.check(recipe.isPresent(), "not loaded: " + id);
                helper.check(
                        recipe.get().value().getIngredients().stream().noneMatch(i -> !i.isEmpty() && i.hasNoItems()),
                        "ingredient without items: " + id);
            }
            helper.check(files == 81, "files: " + files);
            for (var item : BuiltInRegistries.ITEM.keySet()) {
                if (item.getNamespace().equals(AppEng.MOD_ID) && item.getPath().startsWith("incomplete_")) {
                    var id = AppEng.makeId(
                            "create/sequenced_assembly/" + item.getPath().substring("incomplete_".length()));
                    helper.check(server.getRecipeManager().byKey(id).isPresent(), "unused: " + item);
                }
            }
            helper.succeed();
        });
    }

    /** The cannon only prints lists while it has a schematic. */
    private static final class LoadedPrinter extends SchematicPrinter {
        @Override
        public boolean isLoaded() {
            return true;
        }

        @Override
        public BlockPos getCurrentTarget() {
            return BlockPos.ZERO;
        }
    }

    private static Block schematicannon() {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "schematicannon"));
    }

    private static SchematicannonBlockEntity cannon(PlotTestHelper helper, MaterialChecklist checklist,
            ItemStack paper) {
        var cannon = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON);
        cannon.checklist = checklist;
        cannon.printer = new LoadedPrinter();
        // The list is not read from the schematic
        cannon.dontUpdateChecklist = true;
        helper.check(cannon.inventory.isItemValid(2, paper), "refused: " + paper);
        cannon.inventory.setStackInSlot(2, paper);
        return cannon;
    }

    private static void require(MaterialChecklist checklist, Item item, int amount) {
        checklist.required.put(item, amount);
    }

    /** Only what is missing goes into the pattern, and the cannon still writes books. */
    @TestPlot("create_schematicannon")
    public static void schematicannon(PlotBuilder plot) {
        plot.block(CANNON, schematicannon());
        plot.test(helper -> {
            var checklist = new MaterialChecklist();
            require(checklist, Items.STONE, 100);
            checklist.gathered.put(Items.STONE, 30);
            require(checklist, Items.OAK_PLANKS, 5);
            require(checklist, Items.DIRT, 4);
            checklist.gathered.put(Items.DIRT, 4);
            helper.startSequence()
                    .thenExecuteAfter(5, () -> cannon(helper, checklist, AEItems.BLANK_PATTERN.stack(2)))
                    .thenWaitUntil(() -> {
                        var cannon = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON);
                        helper.check(cannon.inventory.getStackInSlot(3).getCount() == 1, "not printed");
                    })
                    .thenExecute(() -> {
                        var cannon = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON);
                        // Patterns do not stack, so the second one waits
                        helper.assertEquals(CANNON, 1, cannon.inventory.getStackInSlot(2).getCount());
                        var details = PatternDetailsHelper.decodePattern(cannon.inventory.getStackInSlot(3),
                                helper.getLevel());
                        helper.check(details instanceof AEProcessingPattern, "no processing pattern");
                        long stone = 0;
                        long planks = 0;
                        for (var input : details.getInputs()) {
                            var what = input.getPossibleInputs()[0].what();
                            if (what.equals(AEItemKey.of(Items.STONE))) {
                                stone += input.getMultiplier();
                            } else if (what.equals(AEItemKey.of(Items.OAK_PLANKS))) {
                                planks += input.getMultiplier();
                            } else {
                                helper.fail("unexpected input: " + what);
                            }
                        }
                        helper.assertEquals(CANNON, 70L, stone);
                        helper.assertEquals(CANNON, 5L, planks);

                        // A book does not overwrite the patterns
                        cannon.inventory.setStackInSlot(2, new ItemStack(Items.BOOK));
                    })
                    .thenExecuteAfter(100, () -> {
                        var cannon = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON);
                        helper.check(AEItems.PROCESSING_PATTERN.is(cannon.inventory.getStackInSlot(3)),
                                "the patterns were overwritten");
                        cannon.dontUpdateChecklist = true;
                        cannon.inventory.setStackInSlot(3, ItemStack.EMPTY);
                    })
                    .thenWaitUntil(() -> {
                        var cannon = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON);
                        helper.check(cannon.inventory.getStackInSlot(3).is(Items.WRITTEN_BOOK), "no book");
                    })
                    .thenSucceed();
        }).maxTicks(600);
    }

    /** More materials than a pattern has room for: an empty pattern that says so. */
    @TestPlot("create_schematicannon_too_many")
    public static void tooMany(PlotBuilder plot) {
        plot.block(CANNON, schematicannon());
        plot.test(helper -> {
            var checklist = new MaterialChecklist();
            BuiltInRegistries.ITEM.stream().filter(item -> item != Items.AIR)
                    .limit(AEProcessingPattern.MAX_INPUT_SLOTS + 1)
                    .forEach(item -> require(checklist, item, 1));
            helper.startSequence()
                    .thenExecuteAfter(5, () -> cannon(helper, checklist, AEItems.BLANK_PATTERN.stack()))
                    .thenWaitUntil(() -> {
                        var output = helper.<SchematicannonBlockEntity>getBlockEntity(CANNON).inventory
                                .getStackInSlot(3);
                        helper.check(AEItems.PROCESSING_PATTERN.is(output), "not printed");
                        helper.check(!output.getOrDefault(DataComponents.LORE,
                                net.minecraft.world.item.component.ItemLore.EMPTY).lines().isEmpty(), "no note");
                    })
                    .thenSucceed();
        }).maxTicks(400);
    }
}
