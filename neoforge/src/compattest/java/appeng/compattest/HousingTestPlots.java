package appeng.compattest;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import com.breakinblocks.neovitae.api.recipe.AraVitaeInput;
import com.breakinblocks.neovitae.api.recipe.AraVitaeRecipe;
import com.buuz135.industrial.recipe.DissolutionChamberRecipe;
import com.hollingsworth.arsnouveau.common.block.tile.EnchantingApparatusTile;
import com.hollingsworth.arsnouveau.common.crafting.recipes.EnchantingApparatusRecipe;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;
import com.hrznstudio.titanium.block.tile.PoweredTile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import appeng.api.config.Actionable;
import appeng.api.storage.StorageCells;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.ResourceCells;
import appeng.items.storage.StorageTier;
import appeng.me.helpers.BaseActionSource;
import appeng.recipes.game.StorageCellDisassemblyRecipe;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The resource cells have a housing for each unit. The plate that makes those of mana is in
 * {@link ManaCraftingTestPlots}.
 */
@TestPlotClass
public final class HousingTestPlots {
    private static final BlockPos ORIGIN = BlockPos.ZERO;

    private HousingTestPlots() {
    }

    @TestPlotGenerator
    public static void housings(TestPlotCollection plots) {
        for (var resource : ResourceType.values()) {
            if (resource.isModLoaded()) {
                plots.add("compat_" + resource.id() + "_housings", plot -> recipes(plot, resource));
                plots.add("compat_" + resource.id() + "_cell_upgrade_needs_housing", plot -> upgrade(plot, resource));
            }
        }
        if (ResourceType.BLOOD.isModLoaded()) {
            plots.add("compat_blood_housings_altar", HousingTestPlots::altar);
        }
    }

    @TestPlotGenerator
    public static void machines(TestPlotCollection plots) {
        for (var unit : List.of("m", "b", "t", "q")) {
            plots.add("compat_source_cell_housing_" + unit, plot -> apparatus(plot, unit));
            plots.add("compat_soul_cell_housing_" + unit, plot -> dissolutionChamber(plot, unit));
        }
    }

    /**
     * Makes the housing in an Enchanting Apparatus, with a single full source jar.
     */
    private static void apparatus(PlotBuilder plot, String unit) {
        var pedestals = List.of(new BlockPos(2, 0, 0), new BlockPos(-2, 0, 0), new BlockPos(0, 0, 2),
                new BlockPos(0, 0, -2), new BlockPos(2, 0, 2), new BlockPos(-2, 0, 2), new BlockPos(2, 0, -2),
                new BlockPos(-2, 0, -2));
        var jar = new BlockPos(3, 0, 0);
        plot.block(ORIGIN, BlockRegistry.ARCANE_CORE_BLOCK.get());
        plot.block(ORIGIN.above(), BlockRegistry.ENCHANTING_APP_BLOCK.get());
        plot.block(jar, BlockRegistry.SOURCE_JAR.get());
        for (var pos : pedestals) {
            plot.block(pos, BlockRegistry.ARCANE_PEDESTAL.get());
        }
        plot.test(helper -> {
            var level = helper.getLevel();
            var recipe = (EnchantingApparatusRecipe) recipe(helper, "source_cell_housing_" + unit);
            helper.startSequence()
                    .thenExecute(() -> {
                        helper.check(recipe.pedestalItems().size() <= pedestals.size(), "too many items");
                        for (int i = 0; i < recipe.pedestalItems().size(); i++) {
                            var pedestal = (Container) helper.getBlockEntity(pedestals.get(i));
                            pedestal.setItem(0, recipe.pedestalItems().get(i).getItems()[0].copyWithCount(1));
                        }
                        var source = helper.getCapability(jar, CapabilityRegistry.SOURCE_CAPABILITY, null);
                        source.setSource(10_000);
                        var apparatus = (EnchantingApparatusTile) helper.getBlockEntity(ORIGIN.above());
                        // This also starts it
                        apparatus.setItem(0, recipe.reagent().getItems()[0].copyWithCount(1));
                        helper.check(apparatus.isCrafting, "does not start");
                        helper.assertEquals(jar, 10_000 - recipe.sourceCost(), source.getSource());
                    })
                    .thenWaitUntil(() -> helper.check(((Container) helper.getBlockEntity(ORIGIN.above())).getItem(0)
                            .is(recipe.getResultItem(level.registryAccess()).getItem()), "not finished"))
                    .thenExecute(() -> helper.assertEquals(ORIGIN, AppEng.makeId("source_cell_housing_" + unit),
                            BuiltInRegistries.ITEM.getKey(((Container) helper.getBlockEntity(ORIGIN.above())).getItem(0)
                                    .getItem())))
                    .thenSucceed();
        }).maxTicks(600);
    }

    /**
     * Makes the housing in a Dissolution Chamber.
     */
    private static void dissolutionChamber(PlotBuilder plot, String unit) {
        plot.block(ORIGIN, BuiltInRegistries.BLOCK
                .get(ResourceLocation.fromNamespaceAndPath("industrialforegoing", "dissolution_chamber")));
        plot.test(helper -> {
            var recipe = (DissolutionChamberRecipe) recipe(helper, "soul_cell_housing_" + unit);
            var result = BuiltInRegistries.ITEM.get(AppEng.makeId("soul_cell_housing_" + unit));
            helper.startSequence()
                    .thenExecute(() -> {
                        var chamber = (PoweredTile<?>) helper.getBlockEntity(ORIGIN);
                        var items = slots(chamber, "input");
                        for (var ingredient : recipe.input) {
                            var stack = ingredient.getItems()[0].copyWithCount(1);
                            helper.check(ItemHandlerHelper.insertItem(items, stack, false).isEmpty(),
                                    "does not take " + stack);
                        }
                        var fluid = recipe.inputFluid.getFluids()[0];
                        var tank = chamber.getMultiTankComponent().getTanks().stream()
                                .filter(t -> t.getName().equals("input_fluid")).findFirst().orElseThrow();
                        helper.assertEquals(ORIGIN, fluid.getAmount(),
                                tank.fill(fluid, IFluidHandler.FluidAction.EXECUTE));
                    })
                    .thenWaitUntil(() -> {
                        var chamber = (PoweredTile<?>) helper.getBlockEntity(ORIGIN);
                        chamber.getEnergyStorage().receiveEnergy(Integer.MAX_VALUE, false);
                        var items = slots(chamber, "output");
                        var found = false;
                        for (int i = 0; i < items.getSlots(); i++) {
                            found |= items.getStackInSlot(i).is(result);
                        }
                        helper.check(found, "not finished");
                    })
                    .thenSucceed();
        }).maxTicks(1500);
    }

    /** The sides of the chamber are closed until a player opens them. */
    private static IItemHandler slots(PoweredTile<?> chamber, String name) {
        return chamber.getMultiInventoryComponent().getInventoryHandlers().stream()
                .filter(slots -> slots.getName().equals(name)).findFirst().orElseThrow();
    }

    private static Recipe<?> recipe(PlotTestHelper helper, String id) {
        return helper.getLevel().getRecipeManager().byKey(AppEng.makeId("resources/" + id)).orElseThrow().value();
    }

    /**
     * Every size is only crafted with its own housing, and gives that one back.
     */
    private static void recipes(PlotBuilder plot, ResourceType resource) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            helper.assertEquals(ORIGIN, 5, ResourceCells.housings(resource).size());
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource() != resource) {
                    continue;
                }
                for (var housing : ResourceCells.housings(resource)) {
                    var right = housing == ResourceCells.housing(resource, cell.tier());
                    var result = craft(helper, new ItemStack(housing), component(cell.tier()));
                    helper.assertEquals(ORIGIN, right, result.is(cell.cell().asItem()));
                }
                var parts = StorageCellDisassemblyRecipe.getDisassemblyResult(helper.getLevel(), cell.cell().asItem());
                helper.check(parts.stream().anyMatch(ResourceCells.housing(resource, cell.tier())::is),
                        cell.cell().id() + " gives " + parts);
            }
            helper.succeed();
        });
    }

    /**
     * A full cell keeps its contents, but only reaches the next unit with the housing for it.
     */
    private static void upgrade(PlotBuilder plot, ResourceType resource) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var cells = ResourceCells.CELLS.stream().filter(cell -> cell.resource() == resource).toList();
            for (int i = 0; i + 1 < cells.size(); i++) {
                var from = cells.get(i);
                var to = cells.get(i + 1);
                var full = from.cell().stack();
                StorageCells.getCellInventory(full, null).insert(resource.key(), 1234, Actionable.MODULATE,
                        new BaseActionSource());
                var oldHousing = ResourceCells.housing(resource, from.tier());
                var newHousing = ResourceCells.housing(resource, to.tier());

                var without = craft(helper, full, component(to.tier()));
                if (oldHousing != newHousing) {
                    helper.check(without.isEmpty(), from.cell().id() + " skips the housing");
                    helper.check(craft(helper, full, component(to.tier()), oldHousing.stack()).isEmpty(),
                            from.cell().id() + " takes the old housing");
                }
                var inputs = oldHousing == newHousing ? new ItemStack[] { full, component(to.tier()) }
                        : new ItemStack[] { full, component(to.tier()), newHousing.stack() };
                var result = craft(helper, inputs);
                helper.check(result.is(to.cell().asItem()), from.cell().id() + " becomes " + result);
                helper.assertEquals(ORIGIN, 1234L,
                        StorageCells.getCellInventory(result, null).getAvailableStacks().get(resource.key()));

                var input = input(inputs);
                var left = helper.getLevel().getRecipeManager()
                        .getRemainingItemsFor(RecipeType.CRAFTING, input, helper.getLevel()).stream()
                        .filter(stack -> !stack.isEmpty()).map(ItemStack::getItem).toList();
                var expected = new ArrayList<Item>(List.of(component(from.tier()).getItem()));
                if (oldHousing != newHousing) {
                    expected.add(oldHousing.asItem());
                }
                helper.assertEquals(ORIGIN, expected, left);
            }
            helper.succeed();
        });
    }

    /**
     * Each housing needs a better altar than the one before it.
     */
    private static void altar(PlotBuilder plot) {
        plot.block(ORIGIN, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var level = helper.getLevel();
            var housings = List.copyOf(ResourceCells.housings(ResourceType.BLOOD));
            var first = level.getRecipeManager().byKey(AppEng.makeId("network/cells/blood_cell_housing")).orElseThrow()
                    .value();
            var tabula = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse("neovitae:tabula_rasa")));
            helper.check(first.getIngredients().stream().filter(i -> i.test(tabula)).count() == 3,
                    "the first housing does not take three Tabula Rasa");
            for (int i = 1; i < housings.size(); i++) {
                var id = AppEng.makeId("resources/" + housings.get(i).id().getPath());
                var recipe = (AraVitaeRecipe) level.getRecipeManager().byKey(id).orElseThrow().value();
                var previous = housings.get(i - 1).stack();
                helper.check(recipe.matches(new AraVitaeInput(previous, i), level), id + " does not match");
                helper.check(!recipe.matches(new AraVitaeInput(previous, i - 1), level), id + " needs no better altar");
                helper.check(!recipe.matches(new AraVitaeInput(housings.get(i).stack(), i), level), id + " repeats");
                helper.check(recipe.getResultItem(level.registryAccess()).is(housings.get(i).asItem()),
                        id + " makes something else");
            }
            helper.succeed();
        });
    }

    private static ItemStack component(StorageTier tier) {
        return new ItemStack(tier.componentSupplier().get());
    }

    private static CraftingInput input(ItemStack... stacks) {
        return CraftingInput.of(2, 2,
                Stream.concat(Stream.of(stacks), Stream.generate(() -> ItemStack.EMPTY)).limit(4).toList());
    }

    private static ItemStack craft(PlotTestHelper helper, ItemStack... stacks) {
        var input = input(stacks);
        var level = helper.getLevel();
        return level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
    }
}
