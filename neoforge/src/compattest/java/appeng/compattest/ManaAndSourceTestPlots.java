package appeng.compattest;

import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.SparkUpgradeType;
import velrondevs.botania.common.block.block_entity.RunicAltarBlockEntity;
import velrondevs.botania.common.entity.ManaSparkEntity;
import velrondevs.botania.common.item.ManaMirrorItem;
import velrondevs.botania.registry.BotaniaBlocks;
import velrondevs.botania.registry.BotaniaItems;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ResourceCells;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * What the network does with mana and source besides moving it between pools or jars.
 */
@TestPlotClass
public final class ManaAndSourceTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos TARGET = new BlockPos(0, 0, 1);
    private static final BlockPos INTERFACE = new BlockPos(0, 0, -1);
    private static final BlockPos POOL = new BlockPos(0, 0, -4);
    private static final int AMOUNT = 20000;

    private ManaAndSourceTestPlots() {
    }

    @TestPlotGenerator
    public static void manaAndSource(TestPlotCollection plots) {
        plots.add("compat_mana_export_to_spreader", ManaAndSourceTestPlots::exportToSpreader);
        plots.add("compat_mana_export_to_altar", ManaAndSourceTestPlots::exportToAltar);
        plots.add("compat_mana_interface_receives", ManaAndSourceTestPlots::interfaceReceivesMana);
        plots.add("compat_source_interface_receives", ManaAndSourceTestPlots::interfaceReceivesSource);
        plots.add("compat_mana_sparks_into_interface", plot -> sparks(plot, true));
        plots.add("compat_mana_sparks_out_of_interface", plot -> sparks(plot, false));
        plots.add("compat_mana_tablet", plot -> item(plot, ResourceType.MANA, new ItemStack(BotaniaItems.manaTablet)));
        plots.add("compat_source_jar_item",
                plot -> item(plot, ResourceType.SOURCE, new ItemStack(BlockRegistry.SOURCE_JAR.get())));
        plots.add("compat_blood_tank_item", plot -> {
            var tank = new ItemStack(NVBlocks.BLOOD_TANK.block().get());
            tank.set(NVDataComponents.CONTAINER_TIER, 16);
            item(plot, ResourceType.BLOOD, tank);
        });
        plots.add("compat_empty_containers_in_filters", ManaAndSourceTestPlots::emptyContainersInFilters);
        plots.add("compat_mana_stays_in_terra_shatterer", ManaAndSourceTestPlots::terraShatterer);
        plots.add("compat_mana_mirror_gives_nothing", ManaAndSourceTestPlots::manaMirror);
    }

    /**
     * Right-clicking a filter with an empty container sets it to what the container is for.
     */
    private static void emptyContainersInFilters(PlotBuilder plot) {
        plot.test(helper -> {
            assertFilter(helper, ResourceType.BLOOD, new ItemStack(NVBlocks.BLOOD_TANK.block().get()));
            assertFilter(helper, ResourceType.MANA, new ItemStack(BotaniaItems.manaTablet));
            assertFilter(helper, ResourceType.SOURCE, new ItemStack(BlockRegistry.SOURCE_JAR.get()));

            var waterTank = new ItemStack(NVBlocks.BLOOD_TANK.block().get());
            waterTank.set(NVDataComponents.FLUID_CONTENT,
                    SimpleFluidContent.copyOf(new FluidStack(Fluids.WATER, 1000)));
            assertFilter(helper, null, waterTank);
            assertFilter(helper, null, new ItemStack(BotaniaItems.terraPick));
            assertFilter(helper, null, new ItemStack(Items.GLASS_BOTTLE));
            helper.succeed();
        });
    }

    private static void assertFilter(PlotTestHelper helper, @Nullable ResourceType resource, ItemStack container) {
        var action = ContainerItemStrategies.getFilterAction(container);
        helper.assertEquals(CABLE, resource == null ? null : resource.key(), action == null ? null : action.what());
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell("1 -1 0");
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource().isModLoaded()) {
                    drive.getInternalInventory().setItemDirect(cell.resource().ordinal(), cell.cell().stack());
                }
            }
        });
    }

    private static void insert(PlotTestHelper helper, ResourceType resource) {
        helper.assertEquals(CABLE, (long) AMOUNT, helper.getGrid(CABLE).getStorageService().getInventory()
                .insert(resource.key(), AMOUNT, Actionable.MODULATE, new BaseActionSource()));
    }

    private static long stored(PlotTestHelper helper, ResourceType resource) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(resource.key());
    }

    private static ManaReceiver receiver(PlotTestHelper helper, BlockPos pos) {
        return helper.getCapability(pos, BotaniaCapabilities.MANA_RECEIVER, Direction.UP);
    }

    private static void exporting(PlotBuilder plot, Block target) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.EXPORT_BUS,
                bus -> bus.getConfig().addFilter(ResourceType.MANA.key()));
        plot.block(TARGET, target);
    }

    /**
     * It only keeps what fits, and the rest has to stay in the network.
     */
    private static void exportToSpreader(PlotBuilder plot) {
        exporting(plot, BotaniaBlocks.manaSpreader);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> insert(helper, ResourceType.MANA))
                .thenWaitUntil(() -> helper.check(receiver(helper, TARGET).isFull(), "not full", TARGET))
                .thenIdle(20)
                .thenExecute(() -> helper.assertEquals(TARGET, (long) AMOUNT,
                        receiver(helper, TARGET).getCurrentMana() + stored(helper, ResourceType.MANA)))
                .thenSucceed());
    }

    /**
     * It takes none without a recipe, and then as much as that needs.
     */
    private static void exportToAltar(PlotBuilder plot) {
        exporting(plot, BotaniaBlocks.runeAltar);
        plot.test(helper -> {
            var altar = (RunicAltarBlockEntity) helper.getLevel().getBlockEntity(helper.absolutePos(TARGET));
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> insert(helper, ResourceType.MANA))
                    .thenIdle(20)
                    .thenExecute(() -> helper.assertEquals(TARGET, (long) AMOUNT, stored(helper, ResourceType.MANA)))
                    .thenExecute(() -> {
                        for (var item : new Item[] { BotaniaItems.manaPowder,
                                BotaniaItems.manaSteel, Items.BONE_MEAL, Items.SUGAR_CANE, Items.FISHING_ROD }) {
                            altar.addItem(null, new ItemStack(item), InteractionHand.MAIN_HAND);
                        }
                    })
                    .thenWaitUntil(() -> helper.check(altar.manaToGet > 0 && altar.isFull(), "no mana yet", TARGET))
                    .thenExecute(() -> helper.assertEquals(TARGET, (long) AMOUNT,
                            altar.getCurrentMana() + stored(helper, ResourceType.MANA)))
                    .thenSucceed();
        }).maxTicks(600);
    }

    private static void interfaceReceivesMana(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(INTERFACE, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> receiver(helper, INTERFACE).receiveMana(1000))
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 1000L, stored(helper, ResourceType.MANA)))
                .thenExecute(() -> helper.assertEquals(CABLE, 0L, stored(helper, ResourceType.SOURCE)))
                .thenSucceed());
    }

    private static void interfaceReceivesSource(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(INTERFACE, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> helper.assertEquals(INTERFACE, 1000,
                        helper.getCapability(INTERFACE, CapabilityRegistry.SOURCE_CAPABILITY, Direction.UP)
                                .receiveSource(1000, false)))
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 1000L, stored(helper, ResourceType.SOURCE)))
                .thenExecute(() -> helper.assertEquals(CABLE, 0L, stored(helper, ResourceType.MANA)))
                .thenSucceed());
    }

    private static void spark(PlotTestHelper helper, BlockPos pos, SparkUpgradeType upgrade) {
        var spark = new ManaSparkEntity(helper.getLevel());
        spark.setPos(helper.absolutePos(pos).above().getBottomCenter());
        spark.setUpgrade(upgrade);
        helper.getLevel().addFreshEntity(spark);
    }

    /**
     * Sparks on a pool and on an interface move the mana from one to the other, and on no tick there is more or less.
     */
    private static void sparks(PlotBuilder plot, boolean in) {
        network(plot);
        plot.cable(CABLE);
        plot.blockEntity(INTERFACE, AEBlocks.INTERFACE, be -> {
            if (!in) {
                be.getInterfaceLogic().getConfig().setStack(0, new GenericStack(ResourceType.MANA.key(), 10000));
            }
        });
        plot.block(POOL, BotaniaBlocks.manaPool);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    if (in) {
                        receiver(helper, POOL).receiveMana(AMOUNT);
                    } else {
                        insert(helper, ResourceType.MANA);
                    }
                    helper.onEachTick(() -> {
                        var slots = ((InterfaceBlockEntity) helper.getBlockEntity(INTERFACE)).getInterfaceLogic()
                                .getStorage();
                        long buffered = 0;
                        for (int i = 0; i < slots.size(); i++) {
                            buffered += slots.getAmount(i);
                        }
                        helper.assertEquals(INTERFACE, (long) AMOUNT, receiver(helper, POOL).getCurrentMana()
                                + buffered + stored(helper, ResourceType.MANA));
                    });
                    spark(helper, POOL, in ? SparkUpgradeType.RECESSIVE : SparkUpgradeType.DOMINANT);
                    spark(helper, INTERFACE, SparkUpgradeType.NONE);
                })
                .thenWaitUntil(() -> helper.assertEquals(POOL, in ? 0 : AMOUNT,
                        receiver(helper, POOL).getCurrentMana()))
                .thenSucceed()).maxTicks(400);
    }

    /**
     * Fills one of three held items and empties it again, as terminals do.
     */
    private static void item(PlotBuilder plot, ResourceType resource, ItemStack empty) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var player = FakePlayerFactory.getMinecraft(helper.getLevel());
            var menu = player.inventoryMenu;
            var key = resource.key();
            player.getInventory().clearContent();
            menu.setCarried(empty.copyWithCount(3));
            var context = ContainerItemStrategies.findCarriedContext(resource.keyType(), player, menu);
            helper.check(context != null, "not recognized");
            long fits = context.insert(key, Long.MAX_VALUE, Actionable.SIMULATE);
            helper.check(fits > 0, "takes nothing");
            helper.assertEquals(CABLE, 3, menu.getCarried().getCount());
            helper.assertEquals(CABLE, fits, context.insert(key, Long.MAX_VALUE, Actionable.MODULATE));
            helper.assertEquals(CABLE, 2, menu.getCarried().getCount());
            var filled = player.getInventory().items.stream().filter(stack -> !stack.isEmpty()).toList();
            helper.assertEquals(CABLE, 1, filled.size());
            helper.assertEquals(CABLE, 1, filled.getFirst().getCount());
            var content = ContainerItemStrategies.getContainedStack(filled.getFirst(), resource.keyType());
            helper.assertEquals(CABLE, new GenericStack(key, fits), content);

            menu.setCarried(filled.getFirst().copy());
            player.getInventory().clearContent();
            context = ContainerItemStrategies.findCarriedContext(resource.keyType(), player, menu);
            helper.assertEquals(CABLE, 0L, context.insert(key, 1, Actionable.MODULATE));
            helper.assertEquals(CABLE, 100L, context.extract(key, 100, Actionable.MODULATE));
            helper.assertEquals(CABLE, fits - 100, context.extract(key, Long.MAX_VALUE, Actionable.MODULATE));
            helper.assertEquals(CABLE, 0L, context.extract(key, 1, Actionable.MODULATE));
            helper.assertEquals(CABLE, 1, menu.getCarried().getCount());
            menu.setCarried(ItemStack.EMPTY);
            helper.succeed();
        });
    }

    /**
     * It only shows a copy of the mana in its pool, so taking that with two of them would double it.
     */
    private static void manaMirror(PlotBuilder plot) {
        plot.block(CABLE, BotaniaBlocks.manaPool);
        plot.test(helper -> {
            var pool = (ManaPool) receiver(helper, CABLE);
            pool.receiveMana(AMOUNT);
            var player = FakePlayerFactory.getMinecraft(helper.getLevel());
            var menu = player.inventoryMenu;
            var mirror = new ItemStack(BotaniaItems.manaMirror);
            var item = (ManaMirrorItem) mirror.getItem();
            item.bindPool(mirror, pool);
            item.inventoryTick(mirror, helper.getLevel(), player, 0, false);
            helper.assertEquals(CABLE, AMOUNT, mirror.getCapability(BotaniaCapabilities.MANA_ITEM).getMana());

            menu.setCarried(mirror);
            var context = ContainerItemStrategies.findCarriedContext(ResourceType.MANA.keyType(), player, menu);
            helper.check(context == null || context.extract(ResourceType.MANA.key(), 100, Actionable.MODULATE) == 0,
                    "the mirror gave mana");
            helper.check(ContainerItemStrategies.getContainedStack(mirror, ResourceType.MANA.keyType()) == null,
                    "the mirror counts as filled");
            assertFilter(helper, null, mirror);
            menu.setCarried(ItemStack.EMPTY);
            helper.succeed();
        });
    }

    /**
     * It levels up with the mana it is given, so that can't be taken back.
     */
    private static void terraShatterer(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var player = FakePlayerFactory.getMinecraft(helper.getLevel());
            var menu = player.inventoryMenu;
            menu.setCarried(new ItemStack(BotaniaItems.terraPick));
            var context = ContainerItemStrategies.findCarriedContext(ResourceType.MANA.keyType(), player, menu);
            helper.assertEquals(CABLE, 100L, context.insert(ResourceType.MANA.key(), 100, Actionable.MODULATE));
            helper.assertEquals(CABLE, 0L, context.extract(ResourceType.MANA.key(), 100, Actionable.MODULATE));
            menu.setCarried(ItemStack.EMPTY);
            helper.succeed();
        });
    }
}
