package appeng.compattest;

import java.util.ArrayList;

import com.buuz135.industrialforegoingsouls.IndustrialForegoingSouls;
import com.buuz135.industrialforegoingsouls.block.SoulSurgeBlock;
import com.buuz135.industrialforegoingsouls.block.tile.SoulLaserBaseBlockEntity;
import com.buuz135.industrialforegoingsouls.block.tile.SoulSurgeBlockEntity;
import com.buuz135.industrialforegoingsouls.capabilities.ISoulHandler;
import com.buuz135.industrialforegoingsouls.capabilities.SoulCapabilities;
import com.hrznstudio.titanium.block.RotatableBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;

import appeng.api.config.Actionable;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.ResourceContent;
import appeng.me.helpers.BaseActionSource;
import appeng.parts.automation.ImportBusPart;
import appeng.parts.crafting.PatternProviderPart;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.soul.SoulBroadcastBlockEntity;
import appeng.resourcecells.compat.soul.SoulBroadcastBlockEntity.LinkResult;
import appeng.resourcecells.compat.soul.SoulClaims;
import appeng.resourcecells.compat.soul.SoulCollectorBlockEntity;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Souls of Industrial Foregoing Souls.
 */
@TestPlotClass
public final class SoulTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos DRIVE = new BlockPos(1, 0, 0);
    private static final BlockPos TARGET = new BlockPos(0, 0, 1);
    private static final BlockPos FURNACE = new BlockPos(0, 0, 2);
    private static final BlockPos OTHER_TARGET = new BlockPos(0, 0, -1);

    private SoulTestPlots() {
    }

    @TestPlotGenerator
    public static void souls(TestPlotCollection plots) {
        plots.add("compat_soul_import", SoulTestPlots::importBus);
        plots.add("compat_soul_export", SoulTestPlots::exportBus);
        plots.add("compat_soul_interface", SoulTestPlots::meInterface);
        plots.add("compat_soul_collector", SoulTestPlots::collector);
        plots.add("compat_soul_broadcast", SoulTestPlots::broadcast);
        plots.add("compat_soul_broadcast_links", SoulTestPlots::broadcastLinks);
        plots.add("compat_soul_surge_skips_claimed", SoulTestPlots::surgeSkipsClaimed);
        plots.add("compat_soul_card_bus", SoulTestPlots::cardInBus);
        plots.add("compat_soul_card_provider", SoulTestPlots::cardInProvider);
        plots.add("compat_soul_card_provider_part", SoulTestPlots::cardInProviderPart);
        plots.add("compat_soul_card_needs_souls", SoulTestPlots::cardNeedsSouls);
        plots.add("compat_soul_recipes", SoulTestPlots::recipes);
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell("1 -1 0");
        plot.blockEntity(DRIVE, AEBlocks.DRIVE, drive -> {
            for (var cell : ResourceCells.CELLS) {
                if (cell.resource() == ResourceType.SOUL) {
                    drive.getInternalInventory().addItems(cell.cell().stack());
                    break;
                }
            }
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_1K.stack());
        });
    }

    private static long stored(PlotTestHelper helper) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks()
                .get(ResourceType.SOUL.key());
    }

    private static void insertSouls(PlotTestHelper helper, long amount) {
        helper.assertEquals(CABLE, amount, helper.getGrid(CABLE).getStorageService().getInventory()
                .insert(ResourceType.SOUL.key(), amount, Actionable.MODULATE, new BaseActionSource()));
    }

    private static void fillLaser(PlotTestHelper helper, BlockPos pos) {
        try {
            var field = SoulLaserBaseBlockEntity.class.getDeclaredField("soulAmount");
            field.setAccessible(true);
            field.setInt(helper.getBlockEntity(pos), 100);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * Smelting an ingot takes 200 ticks on its own.
     */
    private static void startFurnace(PlotTestHelper helper, BlockPos pos) {
        var furnace = (FurnaceBlockEntity) helper.getBlockEntity(pos);
        furnace.setItem(0, new ItemStack(Items.RAW_IRON));
        furnace.setItem(1, new ItemStack(Items.COAL_BLOCK));
    }

    private static void assertSmelted(PlotTestHelper helper, BlockPos pos) {
        var furnace = (FurnaceBlockEntity) helper.getBlockEntity(pos);
        helper.check(furnace.getItem(2).is(Items.IRON_INGOT), "not smelted yet", pos);
    }

    private static boolean isClaimed(PlotTestHelper helper, BlockPos pos) {
        return SoulClaims.isClaimed(helper.getLevel(), helper.absolutePos(pos));
    }

    private static void importBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.DOWN, AEParts.IMPORT_BUS,
                bus -> bus.getConfig().addFilter(ResourceType.SOUL.key()));
        // It only gives souls at its top
        plot.block(CABLE.below(), IndustrialForegoingSouls.SOUL_LASER_BLOCK.getBlock());
        plot.test(helper -> {
            // The collector of another plot may be close enough to take from it too
            helper.onEachTick(() -> fillLaser(helper, CABLE.below()));
            helper.succeedWhen(() -> helper.check(stored(helper) >= 100, "no souls"));
        }).maxTicks(600);
    }

    private static ISoulHandler souls(PlotTestHelper helper, BlockPos pos) {
        return helper.getCapability(pos, SoulCapabilities.BLOCK, Direction.UP);
    }

    private static void exportBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.EXPORT_BUS,
                bus -> bus.getConfig().addFilter(ResourceType.SOUL.key()));
        plot.block(TARGET, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> insertSouls(helper, 300))
                .thenWaitUntil(() -> {
                    helper.assertEquals(TARGET, 300, souls(helper, TARGET).getSoulInTank(0));
                    helper.assertEquals(CABLE, 0L, stored(helper));
                })
                .thenExecute(() -> {
                    var handler = souls(helper, TARGET);
                    helper.assertEquals(TARGET, 100, handler.drain(100, ISoulHandler.Action.SIMULATE));
                    helper.assertEquals(TARGET, 100, handler.drain(100, ISoulHandler.Action.EXECUTE));
                    helper.assertEquals(TARGET, 200, handler.getSoulInTank(0));
                })
                .thenSucceed()).maxTicks(1200);
    }

    private static void meInterface(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(TARGET, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> helper.assertEquals(TARGET, 250,
                        souls(helper, TARGET).fill(250, ISoulHandler.Action.EXECUTE)))
                .thenWaitUntil(() -> helper.assertEquals(CABLE, 250L, stored(helper)))
                .thenSucceed());
    }

    private static void collector(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(TARGET, ResourceContent.SOUL_COLLECTOR);
        // At least one of them is in the same chunk
        var lasers = new BlockPos[] { TARGET.south(), OTHER_TARGET };
        for (var laser : lasers) {
            plot.block(laser, IndustrialForegoingSouls.SOUL_LASER_BLOCK.getBlock());
        }
        plot.test(helper -> {
            helper.onEachTick(() -> {
                for (var laser : lasers) {
                    fillLaser(helper, laser);
                }
            });
            helper.succeedWhen(() -> {
                helper.check(stored(helper) >= 100, "no souls");
                var collector = (SoulCollectorBlockEntity) helper.getBlockEntity(TARGET);
                helper.check(collector.getLasersInRange() >= 1, "no lasers");
                helper.assertEquals(TARGET, 0, collector.getChunkRadius());
                collector.getUpgrades().addItems(ResourceContent.Soul.RANGE_CARD.stack(2));
                helper.assertEquals(TARGET, 2, collector.getChunkRadius());
                collector.getUpgrades().clear();
            });
        });
    }

    private static SoulBroadcastBlockEntity broadcast(PlotTestHelper helper, BlockPos pos) {
        return (SoulBroadcastBlockEntity) helper.getBlockEntity(pos);
    }

    private static void broadcast(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(TARGET, ResourceContent.SOUL_BROADCAST);
        plot.block(FURNACE, Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insertSouls(helper, 100);
                    startFurnace(helper, FURNACE);
                    helper.assertEquals(TARGET, LinkResult.CONNECTED,
                            broadcast(helper, TARGET).toggle(helper.absolutePos(FURNACE)));
                })
                .thenExecuteAfter(100, () -> {
                    assertSmelted(helper, FURNACE);
                    helper.assertEquals(TARGET, 90L, stored(helper));
                })
                .thenSucceed()).maxTicks(300);
    }

    private static void broadcastLinks(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(TARGET, ResourceContent.SOUL_BROADCAST);
        plot.block(OTHER_TARGET, ResourceContent.SOUL_BROADCAST);
        plot.block(FURNACE, Blocks.FURNACE);
        plot.block("0 0 3", Blocks.STONE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var machine = helper.absolutePos(FURNACE);
                    var broadcast = broadcast(helper, TARGET);
                    helper.assertEquals(TARGET, LinkResult.CANNOT_ACCELERATE, broadcast.toggle(machine.south()));
                    helper.assertEquals(TARGET, LinkResult.OUT_OF_RANGE, broadcast.toggle(machine.south(8)));
                    helper.assertEquals(TARGET, LinkResult.CONNECTED, broadcast.toggle(machine));
                    helper.assertEquals(TARGET, LinkResult.TAKEN, broadcast(helper, OTHER_TARGET).toggle(machine));
                    helper.assertEquals(TARGET, LinkResult.DISCONNECTED, broadcast.toggle(machine));
                    helper.check(!isClaimed(helper, FURNACE), "still claimed");
                    helper.assertEquals(TARGET, LinkResult.CONNECTED, broadcast.toggle(machine));

                    var registries = helper.getLevel().registryAccess();
                    var copy = new SoulBroadcastBlockEntity(broadcast.getType(), broadcast.getBlockPos(),
                            broadcast.getBlockState());
                    copy.loadWithComponents(broadcast.saveWithoutMetadata(registries), registries);
                    helper.assertEquals(TARGET, broadcast.getMachines(), copy.getMachines());

                    // The claims are saved too
                    var claims = SoulClaims.get(helper.getLevel()).save(new net.minecraft.nbt.CompoundTag(),
                            registries);
                    helper.check(!claims.getList("claims", net.minecraft.nbt.Tag.TAG_COMPOUND).isEmpty(),
                            "claims not saved");
                    helper.destroyBlock(TARGET);
                    helper.check(!isClaimed(helper, FURNACE), "still claimed by a broken broadcast");
                })
                .thenSucceed());
    }

    private static int surgeTime(PlotTestHelper helper, Integer newTime) {
        try {
            var field = SoulSurgeBlockEntity.class.getDeclaredField("tickingTime");
            field.setAccessible(true);
            var surge = helper.getBlockEntity(TARGET);
            if (newTime != null) {
                field.setInt(surge, newTime);
            }
            return field.getInt(surge);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static void surgeSkipsClaimed(PlotBuilder plot) {
        var surge = IndustrialForegoingSouls.SOUL_SURGE_BLOCK.getBlock();
        plot.block(CABLE, Blocks.STONE);
        plot.blockState(TARGET, surge.defaultBlockState().setValue(RotatableBlock.FACING_ALL, Direction.NORTH)
                .setValue(SoulSurgeBlock.ENABLED, true));
        plot.block(FURNACE, Blocks.FURNACE);
        plot.test(helper -> {
            var machine = GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(FURNACE));
            var owner = GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(CABLE));
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        helper.check(SoulClaims.get(helper.getLevel()).claimTransient(machine, owner), "taken");
                        surgeTime(helper, 1000);
                        startFurnace(helper, FURNACE);
                    })
                    .thenExecuteAfter(10, () -> {
                        helper.assertEquals(TARGET, 1000, surgeTime(helper, null));
                        SoulClaims.get(helper.getLevel()).releaseTransient(machine, owner);
                    })
                    .thenWaitUntil(() -> helper.check(surgeTime(helper, null) < 1000, "does not work anymore"))
                    .thenSucceed();
        });
    }

    private static ItemStack card(int multiplier) {
        var card = ResourceContent.Soul.SOUL_CARD.stack();
        card.set(appeng.api.ids.AEComponents.SOUL_CARD_MULTIPLIER, multiplier);
        return card;
    }

    private static void cardInBus(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.IMPORT_BUS,
                bus -> bus.getConfig().addFilter(Items.STONE));
        plot.block(TARGET, Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insertSouls(helper, 100);
                    startFurnace(helper, TARGET);
                    var upgrades = helper.getPart(CABLE, Direction.SOUTH, ImportBusPart.class).getUpgrades();
                    helper.check(upgrades.addItems(card(6)).isEmpty(), "does not fit");
                    helper.check(!upgrades.addItems(card(6)).isEmpty(), "more than one fits");
                })
                .thenExecuteAfter(100, () -> {
                    assertSmelted(helper, TARGET);
                    helper.assertEquals(CABLE, 94L, stored(helper));
                    helper.check(isClaimed(helper, TARGET), "not claimed");
                    helper.getPart(CABLE, Direction.SOUTH, ImportBusPart.class).getUpgrades().clear();
                })
                .thenExecuteAfter(5, () -> helper.check(!isClaimed(helper, TARGET), "still claimed"))
                .thenSucceed()).maxTicks(300);
    }

    private static void cardInProvider(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE);
        plot.block(TARGET, AEBlocks.PATTERN_PROVIDER);
        plot.block(FURNACE, Blocks.FURNACE);
        plot.block(TARGET.above(), Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insertSouls(helper, 100);
                    startFurnace(helper, FURNACE);
                    startFurnace(helper, TARGET.above());
                    var provider = (PatternProviderBlockEntity) helper.getBlockEntity(TARGET);
                    var upgrades = provider.getLogic().getProviderUpgrades();
                    helper.assertEquals(TARGET, 1, upgrades.size());
                    helper.check(!upgrades.addItems(AEItems.SPEED_CARD.stack()).isEmpty(), "takes other cards");
                    helper.check(upgrades.addItems(card(6)).isEmpty(), "does not fit");

                    var registries = helper.getLevel().registryAccess();
                    var copy = new PatternProviderBlockEntity(provider.getType(), provider.getBlockPos(),
                            provider.getBlockState());
                    copy.loadWithComponents(provider.saveWithoutMetadata(registries), registries);
                    helper.check(copy.getLogic().getProviderUpgrades().getStackInSlot(0)
                            .is(ResourceContent.Soul.SOUL_CARD.asItem()), "not saved");
                    var drops = new ArrayList<ItemStack>();
                    copy.addAdditionalDrops(helper.getLevel(), copy.getBlockPos(), drops);
                    helper.check(drops.stream().filter(s -> s.is(ResourceContent.Soul.SOUL_CARD.asItem())).count() == 1,
                            "not dropped");
                })
                .thenExecuteAfter(100, () -> {
                    assertSmelted(helper, FURNACE);
                    assertSmelted(helper, TARGET.above());
                    helper.check(stored(helper) < 100, "no souls used");
                    helper.destroyBlock(TARGET);
                    helper.check(!isClaimed(helper, FURNACE), "still claimed");
                })
                .thenSucceed()).maxTicks(300);
    }

    private static void cardInProviderPart(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.PATTERN_PROVIDER);
        plot.block(TARGET, Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insertSouls(helper, 100);
                    startFurnace(helper, TARGET);
                    var part = helper.getPart(CABLE, Direction.SOUTH, PatternProviderPart.class);
                    helper.check(part.getLogic().getProviderUpgrades().addItems(card(6)).isEmpty(), "does not fit");
                })
                .thenExecuteAfter(100, () -> {
                    assertSmelted(helper, TARGET);
                    helper.assertEquals(CABLE, 94L, stored(helper));
                })
                .thenSucceed()).maxTicks(300);
    }

    private static void cardNeedsSouls(PlotBuilder plot) {
        network(plot);
        plot.cable(CABLE).part(Direction.SOUTH, AEParts.PATTERN_PROVIDER);
        plot.block(TARGET, Blocks.FURNACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insertSouls(helper, 5);
                    startFurnace(helper, TARGET);
                    helper.getPart(CABLE, Direction.SOUTH, PatternProviderPart.class).getLogic().getProviderUpgrades()
                            .addItems(card(6));
                })
                .thenExecuteAfter(60, () -> {
                    var furnace = (FurnaceBlockEntity) helper.getBlockEntity(TARGET);
                    helper.check(furnace.getItem(2).isEmpty(), "accelerated without souls", TARGET);
                    helper.assertEquals(CABLE, 5L, stored(helper));
                    helper.check(!isClaimed(helper, TARGET), "claimed without souls");
                })
                .thenSucceed()).maxTicks(300);
    }

    private static void recipes(PlotBuilder plot) {
        plot.block(CABLE, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var level = helper.getLevel();
            for (var id : new String[] { "resources/soul_collector", "resources/soul_broadcast",
                    "resources/range_card", "resources/soul_card", "resources/ender_star",
                    "resources/broadcast_connect_tool", "network/cells/soul_cell_housing",
                    "network/cells/soul_storage_cell_1k" }) {
                var recipe = level.getRecipeManager().byKey(AppEng.makeId(id));
                helper.check(recipe.isPresent(), "no recipe " + id);
                helper.check(recipe.get().value().getIngredients().stream()
                        .allMatch(i -> i.isEmpty() || !i.hasNoItems()), "ingredient without items in " + id);
            }
            for (var block : new BlockDefinition<?>[] { ResourceContent.SOUL_COLLECTOR,
                    ResourceContent.SOUL_BROADCAST }) {
                var drops = Block.getDrops(block.block().defaultBlockState(), level, helper.absolutePos(CABLE), null,
                        null, new ItemStack(Items.NETHERITE_PICKAXE));
                helper.check(drops.size() == 1 && drops.getFirst().is(block.asItem()), block.id() + " drops " + drops);
                helper.check(new ItemStack(Items.IRON_PICKAXE)
                        .isCorrectToolForDrops(block.block().defaultBlockState()), block.id() + " needs another tool");
            }
            helper.succeed();
        });
    }
}
