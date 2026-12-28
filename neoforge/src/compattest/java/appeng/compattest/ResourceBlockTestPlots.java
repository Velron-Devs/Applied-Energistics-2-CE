package appeng.compattest;

import java.util.HashSet;
import java.util.List;

import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.corporea.CorporeaHelper;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;
import velrondevs.botania.common.entity.CorporeaSparkEntity;
import velrondevs.botania.registry.BotaniaEntities;
import velrondevs.botania.registry.BotaniaItems;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.integrations.igtooltip.CommonRegistration;
import appeng.api.integrations.igtooltip.providers.ServerDataProvider;
import appeng.api.networking.energy.IEnergyService;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.ResourceContent;
import appeng.integration.modules.igtooltip.TooltipProviders;
import appeng.items.parts.PartItem;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.FluixManaPoolBlockEntity;
import appeng.resourcecells.compat.MESourceJarBlockEntity;
import appeng.resourcecells.compat.SourceAcceptorPart;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The blocks that give the machines of other mods access to the network.
 */
@TestPlotClass
public final class ResourceBlockTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos TARGET = new BlockPos(0, 0, 1);
    private static final BlockPos CHEST = new BlockPos(0, 0, 3);

    private ResourceBlockTestPlots() {
    }

    @TestPlotGenerator
    public static void resourceBlocks(TestPlotCollection plots) {
        plots.add("compat_fluix_mana_pool", ResourceBlockTestPlots::fluixManaPool);
        plots.add("compat_fluix_mana_pool_infusion", ResourceBlockTestPlots::infusion);
        plots.add("compat_fluix_mana_pool_on_storage_bus",
                plot -> onOwnStorageBus(plot, ResourceContent.FLUIX_MANA_POOL, ResourceType.MANA));
        plots.add("compat_me_source_jar_on_storage_bus",
                plot -> onOwnStorageBus(plot, ResourceContent.ME_SOURCE_JAR, ResourceType.SOURCE));
        plots.add("compat_fluix_mana_pool_comparator", ResourceBlockTestPlots::poolComparator);
        plots.add("compat_fluix_mana_pool_tooltip", ResourceBlockTestPlots::poolTooltip);
        plots.add("compat_creative_mana_cell", ResourceBlockTestPlots::creativeManaCell);
        plots.add("compat_corporea", ResourceBlockTestPlots::corporea);
        plots.add("compat_me_source_jar", ResourceBlockTestPlots::sourceJar);
        plots.add("compat_source_acceptor", ResourceBlockTestPlots::sourceAcceptor);
        plots.add("compat_cable_source_acceptor", ResourceBlockTestPlots::sourceAcceptorPart);
        plots.add("compat_resource_recipes", ResourceBlockTestPlots::recipes);
    }

    private static void network(PlotBuilder plot, ItemStack... moreCells) {
        plot.creativeEnergyCell("1 -1 0");
        plot.cable(CABLE);
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            var slots = drive.getInternalInventory();
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource().isModLoaded()) {
                    slots.setItemDirect(cell.resource().ordinal(), cell.cell().stack());
                }
            }
            for (var cell : moreCells) {
                slots.addItems(cell);
            }
        });
    }

    private static void insert(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(CABLE, amount, helper.getGrid(CABLE).getStorageService().getInventory()
                .insert(what, amount, Actionable.MODULATE, new BaseActionSource()));
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static ManaReceiver pool(PlotTestHelper helper) {
        return helper.getCapability(TARGET, BotaniaCapabilities.MANA_RECEIVER, Direction.UP);
    }

    private static void fluixManaPool(PlotBuilder plot) {
        network(plot);
        plot.block(TARGET, ResourceContent.FLUIX_MANA_POOL);
        plot.test(helper -> {
            var mana = ResourceType.MANA.key();
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenWaitUntil(() -> helper.check(!pool(helper).isFull(), "takes no mana", TARGET))
                    .thenExecute(() -> {
                        helper.assertEquals(TARGET, 0, pool(helper).getCurrentMana());
                        insert(helper, mana, 5000);
                        helper.assertEquals(TARGET, 5000, pool(helper).getCurrentMana());
                        pool(helper).receiveMana(1000);
                        helper.assertEquals(TARGET, 6000L, stored(helper, mana));
                        pool(helper).receiveMana(-2500);
                        helper.assertEquals(TARGET, 3500L, stored(helper, mana));
                        helper.check(helper.getCapability(TARGET, BotaniaCapabilities.SPARK_ATTACHABLE,
                                Direction.UP) != null, "takes no sparks");

                        // What the client gets to see
                        var registries = helper.getLevel().registryAccess();
                        var blockEntity = helper.getBlockEntity(TARGET);
                        helper.assertEquals(TARGET, 3500,
                                blockEntity.getUpdateTag(registries).getInt("ae2:network_mana"));
                    })
                    .thenSucceed();
        });
    }

    private static void infusion(PlotBuilder plot) {
        network(plot);
        plot.block(TARGET, ResourceContent.FLUIX_MANA_POOL);
        plot.test(helper -> {
            var mana = ResourceType.MANA.key();
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenWaitUntil(() -> helper.check(!pool(helper).isFull(), "takes no mana", TARGET))
                    .thenExecute(() -> {
                        insert(helper, mana, 5000);
                        var ingot = new ItemEntity(helper.getLevel(), 0, 0, 0, new ItemStack(Items.IRON_INGOT));
                        ingot.setPos(Vec3.upFromBottomCenterOf(helper.absolutePos(TARGET), 0.25));
                        ingot.setDeltaMovement(Vec3.ZERO);
                        helper.getLevel().addFreshEntity(ingot);
                    })
                    .thenWaitUntil(() -> helper.assertItemEntityPresent(BotaniaItems.manaSteel, TARGET, 1))
                    .thenExecute(() -> helper.assertEquals(TARGET, 2000L, stored(helper, mana)))
                    .thenExecute(() -> helper.check(
                            helper.getBlockEntity(TARGET) instanceof ManaPoolBlockEntity, "not a pool"))
                    .thenExecute(helper::killAllEntities)
                    .thenSucceed();
        });
    }

    /**
     * What a block shows of its own network must not count as more of it.
     */
    private static void onOwnStorageBus(PlotBuilder plot, BlockDefinition<?> block, ResourceType resource) {
        network(plot);
        plot.part(CABLE, Direction.SOUTH, AEParts.STORAGE_BUS);
        // The bus takes the side of the cable, so the block is connected from below
        plot.cable("0 -1 0");
        plot.cable("0 -1 1");
        plot.block(TARGET, block);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenWaitUntil(() -> helper.check(
                        helper.getGrid(TARGET.below()) == helper.getGrid(CABLE), "not connected", TARGET))
                .thenIdle(20)
                .thenExecute(() -> insert(helper, resource.key(), 5000))
                .thenExecuteFor(60, () -> helper.assertEquals(CABLE, 5000L, stored(helper, resource.key())))
                .thenExecute(() -> helper.assertEquals(CABLE, 5000L,
                        helper.getGrid(CABLE).getStorageService().getInventory().extract(resource.key(), 20000,
                                Actionable.MODULATE, new BaseActionSource())))
                .thenExecuteFor(20, () -> helper.assertEquals(CABLE, 0L, stored(helper, resource.key())))
                .thenSucceed());
    }

    /**
     * Comparators follow what others put into the network.
     */
    private static void poolComparator(PlotBuilder plot) {
        network(plot);
        plot.block(TARGET, ResourceContent.FLUIX_MANA_POOL);
        var comparator = TARGET.south();
        plot.block("0 -1 2", Blocks.STONE);
        plot.blockState(comparator, Blocks.COMPARATOR.defaultBlockState()
                .setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH));
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenWaitUntil(() -> helper.check(!pool(helper).isFull(), "takes no mana", TARGET))
                .thenIdle(30)
                .thenExecute(() -> {
                    helper.assertBlockProperty(comparator, BlockStateProperties.POWERED, false);
                    insert(helper, ResourceType.MANA.key(), 5000);
                })
                .thenWaitUntil(() -> helper.assertBlockProperty(comparator, BlockStateProperties.POWERED, true))
                .thenExecute(() -> helper.getGrid(CABLE).getStorageService().getInventory()
                        .extract(ResourceType.MANA.key(), 5000, Actionable.MODULATE, new BaseActionSource()))
                .thenWaitUntil(() -> helper.assertBlockProperty(comparator, BlockStateProperties.POWERED, false))
                .thenSucceed());
    }

    /**
     * Jade and the like show the state of its network. They keep only one provider for each id.
     */
    private static void poolTooltip(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var ids = new HashSet<ResourceLocation>();
            var shown = new HashSet<Class<?>>();
            TooltipProviders.loadCommon(new CommonRegistration() {
                @Override
                public <T extends BlockEntity> void addBlockEntityData(ResourceLocation id, Class<T> blockEntityClass,
                        ServerDataProvider<? super T> provider) {
                    helper.check(ids.add(id), "registered twice: " + id);
                    shown.add(blockEntityClass);
                }
            });
            helper.check(shown.contains(FluixManaPoolBlockEntity.class), "shows nothing");
            helper.succeed();
        });
    }

    private static void creativeManaCell(PlotBuilder plot) {
        plot.creativeEnergyCell("1 -1 0");
        plot.cable(CABLE);
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(ResourceContent.CREATIVE_MANA_CELL.stack());
            drive.getInternalInventory().addItems(ResourceContent.CREATIVE_MANA_CELL.stack());
        });
        plot.block(TARGET, ResourceContent.FLUIX_MANA_POOL);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenWaitUntil(() -> helper.assertEquals(TARGET, Integer.MAX_VALUE, pool(helper).getCurrentMana()))
                .thenExecute(() -> {
                    helper.check(stored(helper, ResourceType.MANA.key()) == Long.MAX_VALUE, "not enough mana");
                    helper.assertEquals(TARGET, 0L, stored(helper, ResourceType.SOURCE.key()));
                })
                .thenSucceed());
    }

    private static void corporea(PlotBuilder plot) {
        network(plot, AEItems.ITEM_CELL_1K.stack());
        plot.block(TARGET, AEBlocks.INTERFACE);
        plot.block(CHEST, Blocks.CHEST);
        plot.test(helper -> {
            var diamond = AEItemKey.of(Items.DIAMOND);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenExecute(() -> {
                        insert(helper, diamond, 200);
                        insert(helper, AEItemKey.of(Items.STICK), 10);
                        // A master is only connected to other sparks
                        for (var pos : List.of(TARGET, CHEST)) {
                            var spark = new CorporeaSparkEntity(BotaniaEntities.CORPOREA_SPARK, helper.getLevel());
                            spark.setPos(helper.absolutePos(pos).above().getBottomCenter());
                            spark.setMaster(pos.equals(CHEST));
                            helper.getLevel().addFreshEntity(spark);
                        }
                    })
                    .thenIdle(10)
                    .thenExecute(() -> {
                        var corporea = CorporeaHelper.instance();
                        var spark = corporea.getSparkForBlock(helper.getLevel(), helper.absolutePos(TARGET));
                        helper.check(spark != null, "no spark", TARGET);
                        helper.check(spark.getSparkNode().getClass().getSimpleName().equals("NetworkCorporeaNode"),
                                "wrong node: " + spark.getSparkNode() + " at " + spark.getAttachPos(), TARGET);
                        var request = corporea.createMatcher(new ItemStack(Items.DIAMOND), false);
                        var counted = corporea.requestItem(request, -1, spark, null, false);
                        helper.assertEquals(TARGET, 200, counted.matchedCount());
                        helper.assertEquals(TARGET, 200L, stored(helper, diamond));
                        var taken = corporea.requestItem(request, 70, spark, null, true);
                        helper.assertEquals(TARGET, 70, taken.extractedCount());
                        helper.assertEquals(TARGET, 70,
                                taken.stacks().stream().mapToInt(ItemStack::getCount).sum());
                        helper.assertEquals(TARGET, 130L, stored(helper, diamond));
                    })
                    .thenExecute(helper::killAllEntities)
                    .thenSucceed();
        });
    }

    private static void sourceJar(PlotBuilder plot) {
        network(plot);
        // It has no connection in the front
        plot.block("0 1 0", ResourceContent.ME_SOURCE_JAR);
        plot.test(helper -> {
            var pos = new BlockPos(0, 1, 0);
            var source = ResourceType.SOURCE.key();
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                    .thenWaitUntil(() -> helper.check(helper.getCapability(pos, CapabilityRegistry.SOURCE_CAPABILITY,
                            Direction.NORTH).canAcceptSource(1), "takes no source", pos))
                    .thenExecute(() -> {
                        var jar = helper.getCapability(pos, CapabilityRegistry.SOURCE_CAPABILITY, Direction.NORTH);
                        helper.assertEquals(pos, 6000, jar.receiveSource(6000, false));
                        helper.assertEquals(pos, 6000L, stored(helper, source));
                        helper.assertEquals(pos, 1000, jar.extractSource(1000, false));
                        helper.assertEquals(pos, 5000L, stored(helper, source));
                        helper.assertEquals(pos, 5000, jar.getSource());
                        helper.check(jar.getSourceCapacity() > 5000, "is full");
                    })
                    .thenWaitUntil(() -> helper.assertEquals(pos, 5000,
                            ((MESourceJarBlockEntity) helper.getBlockEntity(pos)).getVisibleFill()))
                    .thenExecute(() -> {
                        var state = helper.getBlockState(pos);
                        helper.assertEquals(pos, 7,
                                state.getAnalogOutputSignal(helper.getLevel(), helper.absolutePos(pos)));
                    })
                    .thenSucceed();
        });
    }

    private static double power(IEnergyService energy) {
        return energy.extractAEPower(Integer.MAX_VALUE, Actionable.SIMULATE, PowerMultiplier.ONE);
    }

    private static void testPower(PlotBuilder plot, BlockPos acceptor, Direction side) {
        plot.test(helper -> helper.startSequence()
                .thenIdle(20)
                .thenExecute(() -> {
                    var energy = helper.getGrid(CABLE).getEnergyService();
                    var cap = helper.getCapability(acceptor, CapabilityRegistry.SOURCE_CAPABILITY, side);
                    var before = power(energy);
                    helper.assertEquals(acceptor, 100, cap.receiveSource(100, true));
                    helper.check(power(energy) == before, "simulating gave power");
                    helper.assertEquals(acceptor, 100, cap.receiveSource(100, false));
                    helper.check(Math.abs(power(energy) - before - 1600) < 1, "wrong amount of power");
                    helper.assertEquals(acceptor, 0, cap.extractSource(100, false));
                    var room = cap.receiveSource(Integer.MAX_VALUE, false);
                    helper.check(room > 0 && room < 1_000_000, "took " + room);
                    helper.assertEquals(acceptor, 0, cap.receiveSource(100, false));
                })
                .thenSucceed());
    }

    private static void sourceAcceptor(PlotBuilder plot) {
        plot.cable(CABLE);
        plot.block("1 0 0", AEBlocks.ENERGY_CELL);
        plot.block(TARGET, ResourceContent.SOURCE_ACCEPTOR);
        testPower(plot, TARGET, Direction.UP);
    }

    @SuppressWarnings("unchecked")
    private static void sourceAcceptorPart(PlotBuilder plot) {
        plot.cable(CABLE).part(Direction.SOUTH,
                (ItemDefinition<PartItem<SourceAcceptorPart>>) ResourceContent.CABLE_SOURCE_ACCEPTOR);
        plot.block("1 0 0", AEBlocks.ENERGY_CELL);
        testPower(plot, CABLE, Direction.SOUTH);
    }

    private static void recipes(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var level = helper.getLevel();
            for (var id : new String[] { "resources/fluix_mana_pool", "resources/me_source_jar",
                    "resources/source_acceptor", "resources/cable_source_acceptor",
                    "resources/source_acceptor_from_part", "tools/portable_mana_cell_1k",
                    "upgrade/source_storage_cell_1k_to_4k" }) {
                helper.check(level.getRecipeManager().byKey(appeng.core.AppEng.makeId(id)).isPresent(),
                        "no recipe " + id);
            }
            for (var block : new appeng.core.definitions.BlockDefinition<?>[] { ResourceContent.FLUIX_MANA_POOL,
                    ResourceContent.ME_SOURCE_JAR, ResourceContent.SOURCE_ACCEPTOR }) {
                var drops = net.minecraft.world.level.block.Block.getDrops(block.block().defaultBlockState(), level,
                        helper.absolutePos(CABLE), null, null, new ItemStack(Items.NETHERITE_PICKAXE));
                helper.check(drops.size() == 1 && drops.getFirst().is(block.asItem()), block.id() + " drops " + drops);
                helper.check(new ItemStack(Items.IRON_PICKAXE)
                        .isCorrectToolForDrops(block.block().defaultBlockState()), block.id() + " needs another tool");
            }
            helper.succeed();
        });
    }
}
