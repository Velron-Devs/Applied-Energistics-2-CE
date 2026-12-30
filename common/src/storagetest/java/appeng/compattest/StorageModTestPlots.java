package appeng.compattest;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.jaquadro.minecraft.storagedrawers.block.tile.BlockEntityDrawers;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackBlockEntity;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.BackpackWrapper;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.block.connector.ConnectorType;
import appeng.blockentity.connector.ConnectorBlockEntity;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.connector.ConnectorModule;
import appeng.crafting.compacting.PoolCollector;
import appeng.me.helpers.BaseActionSource;
import appeng.me.helpers.MachineSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The ME connectors for storage mods, and compacting drawers in autocrafting. Both loaders run these.
 */
@TestPlotClass
public final class StorageModTestPlots {
    private static final BlockPos POWER = BlockPos.ZERO;
    private static final BlockPos CONNECTOR = new BlockPos(1, 0, 0);
    private static final BlockPos FIRST = new BlockPos(2, 0, 0);
    private static final BlockPos SECOND = new BlockPos(3, 0, 0);
    private static final BlockPos THIRD = new BlockPos(4, 0, 0);
    private static final BlockPos PROVIDER = new BlockPos(0, 0, 1);

    private StorageModTestPlots() {
    }

    private static Block block(String id) {
        var key = ResourceLocation.parse(id);
        if (!BuiltInRegistries.BLOCK.containsKey(key)) {
            throw new IllegalStateException("No block " + id);
        }
        return BuiltInRegistries.BLOCK.get(key);
    }

    private static void connector(PlotBuilder plot, ConnectorType type, String... blocks) {
        plot.creativeEnergyCell(POWER);
        plot.block(CONNECTOR, ConnectorModule.blocks().get(type));
        for (var i = 0; i < blocks.length; i++) {
            plot.block(FIRST.east(i), block(blocks[i]));
        }
    }

    private static MEStorage network(PlotTestHelper helper) {
        return helper.getGrid(POWER).getStorageService().getInventory();
    }

    private static long stored(PlotTestHelper helper, Item item) {
        return network(helper).getAvailableStacks().get(AEItemKey.of(item));
    }

    private static long insert(PlotTestHelper helper, Item item, long amount, Actionable mode) {
        return network(helper).insert(AEItemKey.of(item), amount, mode, new BaseActionSource());
    }

    private static long extract(PlotTestHelper helper, Item item, long amount, Actionable mode) {
        return network(helper).extract(AEItemKey.of(item), amount, mode, new BaseActionSource());
    }

    private static void connected(PlotTestHelper helper, BlockPos connector, int inventories, int duplicates) {
        var usage = ((ConnectorBlockEntity) helper.getBlockEntity(connector)).usage();
        helper.check(usage.inventories() == inventories && usage.duplicates() == duplicates, "wrong: " + usage,
                connector);
    }

    /**
     * Puts items in through the network and takes them out, without any getting lost or appearing.
     */
    private static void roundTrip(PlotTestHelper helper, Item item, long amount) {
        helper.assertEquals(CONNECTOR, amount, insert(helper, item, amount, Actionable.SIMULATE));
        helper.assertEquals(CONNECTOR, 0L, stored(helper, item));
        helper.assertEquals(CONNECTOR, amount, insert(helper, item, amount, Actionable.MODULATE));
        helper.assertEquals(CONNECTOR, amount, stored(helper, item));
        helper.assertEquals(CONNECTOR, amount, extract(helper, item, amount + 5, Actionable.SIMULATE));
        helper.assertEquals(CONNECTOR, amount - 1, extract(helper, item, amount - 1, Actionable.MODULATE));
        helper.assertEquals(CONNECTOR, 1L, stored(helper, item));
        helper.assertEquals(CONNECTOR, 1L, extract(helper, item, 5, Actionable.MODULATE));
        helper.assertEquals(CONNECTOR, 0L, stored(helper, item));
    }

    @TestPlot("connector_toms_storage")
    public static void toms(PlotBuilder plot) {
        // Through a barrel and a trim to a chest
        connector(plot, ConnectorType.TOMS_STORAGE, "minecraft:barrel", "toms_storage:trim", "minecraft:chest");
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 2, 0);
                    roundTrip(helper, Items.DIAMOND, 64 * 30);
                    // Changed by someone else
                    ((Container) helper.getBlockEntity(THIRD)).setItem(3, new ItemStack(Items.EMERALD, 7));
                    helper.assertEquals(CONNECTOR, 7L, stored(helper, Items.EMERALD));
                    ((Container) helper.getBlockEntity(THIRD)).setItem(3, ItemStack.EMPTY);
                    helper.assertEquals(CONNECTOR, 0L, stored(helper, Items.EMERALD));
                    ((Container) helper.getBlockEntity(THIRD)).setItem(3, new ItemStack(Items.EMERALD, 7));
                    // Cut off
                    helper.setBlock(SECOND, Blocks.AIR);
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 1, 0);
                    helper.assertEquals(CONNECTOR, 0L, stored(helper, Items.EMERALD));
                    helper.setBlock(SECOND, Blocks.BARREL);
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 3, 0);
                    helper.assertEquals(CONNECTOR, 7L, stored(helper, Items.EMERALD));
                    helper.setBlock(THIRD, Blocks.AIR);
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 2, 0);
                    helper.assertEquals(CONNECTOR, 0L, stored(helper, Items.EMERALD));
                })
                .thenSucceed());
    }

    /**
     * Two connectors in the same network reach the same barrel.
     */
    @TestPlot("connector_no_duplicates")
    public static void noDuplicates(PlotBuilder plot) {
        connector(plot, ConnectorType.TOMS_STORAGE, "minecraft:barrel");
        var other = FIRST.south();
        plot.cable("[0,1] 0 1");
        plot.block(other, ConnectorModule.blocks().get(ConnectorType.TOMS_STORAGE));
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenWaitUntil(() -> helper.assertGridOnline(other))
                .thenIdle(2)
                .thenExecute(() -> {
                    helper.assertEquals(CONNECTOR, 10L, insert(helper, Items.DIAMOND, 10, Actionable.MODULATE));
                    helper.assertEquals(CONNECTOR, 10L, stored(helper, Items.DIAMOND));
                    var first = ((ConnectorBlockEntity) helper.getBlockEntity(CONNECTOR)).usage();
                    var second = ((ConnectorBlockEntity) helper.getBlockEntity(other)).usage();
                    helper.assertEquals(other, 1, first.inventories() + second.inventories());
                    helper.assertEquals(other, 1, first.duplicates() + second.duplicates());
                    // The other one takes over
                    helper.setBlock(first.inventories() == 1 ? CONNECTOR : other, Blocks.AIR);
                })
                .thenIdle(3)
                .thenExecute(() -> helper.assertEquals(FIRST, 10L, stored(helper, Items.DIAMOND)))
                .thenSucceed());
    }

    @TestPlot("connector_sophisticated_storage")
    public static void sophisticatedStorage(PlotBuilder plot) {
        // The vanilla barrel is not of the mod
        connector(plot, ConnectorType.SOPHISTICATED_STORAGE, "sophisticatedstorage:barrel",
                "sophisticatedstorage:iron_barrel", "minecraft:barrel");
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 2, 0);
                    roundTrip(helper, Items.DIAMOND, 64 * 30);
                })
                .thenSucceed());
    }

    @TestPlot("connector_sophisticated_controller")
    public static void sophisticatedController(PlotBuilder plot) {
        connector(plot, ConnectorType.SOPHISTICATED_STORAGE, "sophisticatedstorage:barrel",
                "sophisticatedstorage:controller", "sophisticatedstorage:iron_barrel");
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenExecute(() -> {
                    var controller = (ControllerBlockEntityBase) helper.getBlockEntity(SECOND);
                    for (var pos : List.of(FIRST, THIRD)) {
                        if (!controller.getStoragePositions().contains(helper.absolutePos(pos))) {
                            controller.addStorage(helper.absolutePos(pos));
                        }
                    }
                    helper.assertEquals(SECOND, 2, controller.getStoragePositions().size());
                    ((ConnectorBlockEntity) helper.getBlockEntity(CONNECTOR)).describeUsage();
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    // Only the controller, and not also what is behind it
                    connected(helper, CONNECTOR, 1, 2);
                    roundTrip(helper, Items.DIAMOND, 64 * 30);
                })
                .thenSucceed());
    }

    @TestPlot("connector_sophisticated_backpack")
    public static void sophisticatedBackpack(PlotBuilder plot) {
        connector(plot, ConnectorType.SOPHISTICATED_BACKPACKS, "sophisticatedbackpacks:backpack");
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenExecute(() -> {
                    var backpack = new ItemStack(BuiltInRegistries.ITEM
                            .get(ResourceLocation.parse("sophisticatedbackpacks:backpack")));
                    // As when it is placed by hand
                    BackpackWrapper.fromStack(backpack).setContentsUuid(UUID.randomUUID());
                    ((BackpackBlockEntity) helper.getBlockEntity(FIRST)).setBackpack(backpack);
                    ((ConnectorBlockEntity) helper.getBlockEntity(CONNECTOR)).describeUsage();
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 1, 0);
                    roundTrip(helper, Items.DIAMOND, 100);
                })
                .thenSucceed());
    }

    @TestPlot("connector_functional_storage")
    public static void functionalStorage(PlotBuilder plot) {
        connector(plot, ConnectorType.FUNCTIONAL_STORAGE, FunctionalStorageAccess.DRAWER,
                FunctionalStorageAccess.DRAWER);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 2, 0);
                    roundTrip(helper, Items.DIAMOND, 1000);
                })
                .thenSucceed());
    }

    @TestPlot("connector_functional_controller")
    public static void functionalController(PlotBuilder plot) {
        connector(plot, ConnectorType.FUNCTIONAL_STORAGE, "functionalstorage:storage_controller",
                FunctionalStorageAccess.DRAWER);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenExecute(() -> {
                    FunctionalStorageAccess.link(helper.getBlockEntity(FIRST), helper.absolutePos(SECOND));
                    ((ConnectorBlockEntity) helper.getBlockEntity(CONNECTOR)).describeUsage();
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    connected(helper, CONNECTOR, 1, 1);
                    roundTrip(helper, Items.DIAMOND, 1000);
                })
                .thenSucceed());
    }

    @TestPlot("connector_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, Blocks.STONE);
        plot.test(helper -> {
            var server = helper.getLevel().getServer();
            helper.assertEquals(BlockPos.ZERO, Set.of(ConnectorType.values()), ConnectorModule.blocks().keySet());
            for (var type : ConnectorType.values()) {
                var recipe = server.getRecipeManager()
                        .byKey(AppEng.makeId("inventory_connectors/" + type.id()));
                helper.check(recipe.isPresent(), "no recipe: " + type);
                helper.check(ConnectorModule.blocks().get(type)
                        .is(recipe.get().value().getResultItem(server.registryAccess())), "wrong result: " + type);
                var key = ResourceKey.create(Registries.LOOT_TABLE, AppEng.makeId("blocks/" + type.id()));
                helper.check(server.reloadableRegistries().getLootTable(key) != LootTable.EMPTY, "no loot: " + type);
            }
            helper.succeed();
        });
    }

    @TestPlot("compacting_storage_drawers")
    public static void storageDrawers(PlotBuilder plot) {
        compacting(plot, "storagedrawers:compacting_drawers_3", helper -> {
            var drawers = (BlockEntityDrawers) helper.getBlockEntity(FIRST);
            helper.assertEquals(FIRST, 9, drawers.putItemsIntoSlot(0, new ItemStack(Items.IRON_INGOT, 9), 9));
        });
    }

    @TestPlot("compacting_functional_storage")
    public static void functionalCompacting(PlotBuilder plot) {
        compacting(plot, "functionalstorage:compacting_drawer", helper -> {
            FunctionalStorageAccess.setup(helper.getBlockEntity(FIRST), new ItemStack(Items.IRON_INGOT));
            helper.assertEquals(FIRST, 9L, insert(helper, Items.IRON_INGOT, 9, Actionable.MODULATE));
        });
    }

    /**
     * Something made of 9 ingots and a block needs 18 ingots, and not the 9 that the drawer shows as both.
     */
    private static void compacting(PlotBuilder plot, String drawer, Consumer<PlotTestHelper> fill) {
        plot.creativeEnergyCell(POWER);
        plot.cable(CONNECTOR).part(Direction.EAST, AEParts.STORAGE_BUS);
        plot.block(FIRST, block(drawer));
        plot.block(PROVIDER, AEBlocks.PATTERN_PROVIDER);
        var plans = new Object() {
            Future<ICraftingPlan> plan;
        };
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CONNECTOR))
                .thenWaitUntil(() -> helper.assertGridOnline(PROVIDER))
                .thenIdle(5)
                .thenExecute(() -> {
                    fill.accept(helper);
                    var provider = (PatternProviderBlockEntity) helper.getBlockEntity(PROVIDER);
                    provider.getLogic().getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                            List.of(stack(Items.IRON_INGOT, 9), stack(Items.IRON_BLOCK, 1)),
                            List.of(stack(Items.DIAMOND, 1))));
                })
                .thenIdle(25)
                .thenExecute(() -> {
                    helper.assertEquals(FIRST, 81L, stored(helper, Items.IRON_NUGGET));
                    helper.assertEquals(FIRST, 9L, stored(helper, Items.IRON_INGOT));
                    helper.assertEquals(FIRST, 1L, stored(helper, Items.IRON_BLOCK));
                    var pools = PoolCollector.collect(network(helper));
                    helper.check(pools.contains(AEItemKey.of(Items.IRON_NUGGET)), "drawer not found", FIRST);
                    // With 5 ingots taken, 4 are left, which are 36 nuggets
                    var ingot = AEItemKey.of(Items.IRON_INGOT);
                    helper.assertEquals(FIRST, 36L, pools.limit(AEItemKey.of(Items.IRON_NUGGET), 1000,
                            (AEKey key) -> key.equals(ingot) ? 5 : 0));
                    plans.plan = plan(helper);
                })
                .thenWaitUntil(() -> done(plans.plan))
                .thenExecute(() -> {
                    var plan = result(plans.plan);
                    helper.check(plan.simulation(), "planned with the same iron twice", FIRST);
                    helper.check(plan.missingItems().get(AEItemKey.of(Items.DIAMOND)) == 0, "no pattern", PROVIDER);
                    helper.assertEquals(FIRST, 9L, insert(helper, Items.IRON_INGOT, 9, Actionable.MODULATE));
                })
                .thenIdle(25)
                .thenExecute(() -> plans.plan = plan(helper))
                .thenWaitUntil(() -> done(plans.plan))
                .thenExecute(() -> {
                    var plan = result(plans.plan);
                    helper.check(!plan.simulation(), "missing: " + plan.missingItems().keySet().stream()
                            .map(Object::toString).collect(Collectors.joining(", ")), FIRST);
                    // Only asking for all of it leaves it there
                    helper.assertEquals(FIRST, 18L, extract(helper, Items.IRON_INGOT, 100, Actionable.SIMULATE));
                    helper.assertEquals(FIRST, 18L, extract(helper, Items.IRON_INGOT, 100, Actionable.MODULATE));
                    helper.assertEquals(FIRST, 0L, extract(helper, Items.IRON_NUGGET, 1, Actionable.MODULATE));
                })
                .thenSucceed());
    }

    private static GenericStack stack(Item item, long amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    private static Future<ICraftingPlan> plan(PlotTestHelper helper) {
        var grid = helper.getGrid(POWER);
        var source = new MachineSource(grid::getPivot);
        return grid.getCraftingService().beginCraftingCalculation(helper.getLevel(), () -> source,
                AEItemKey.of(Items.DIAMOND), 1, CalculationStrategy.REPORT_MISSING_ITEMS);
    }

    private static void done(Future<ICraftingPlan> plan) {
        if (plan == null || !plan.isDone()) {
            throw new GameTestAssertException("still planning");
        }
    }

    private static ICraftingPlan result(Future<ICraftingPlan> plan) {
        try {
            return plan.get();
        } catch (Exception e) {
            throw new GameTestAssertException("planning failed: " + e);
        }
    }
}
