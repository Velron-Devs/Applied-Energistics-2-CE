package appeng.compattest;

import java.util.function.BiConsumer;

import com.hollingsworth.arsnouveau.api.event.SpellProjectileHitEvent;
import com.hollingsworth.arsnouveau.api.spell.Spell;
import com.hollingsworth.arsnouveau.api.spell.SpellContext;
import com.hollingsworth.arsnouveau.api.spell.SpellResolver;
import com.hollingsworth.arsnouveau.common.entity.EntityProjectileSpell;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;
import com.hollingsworth.arsnouveau.setup.registry.ItemsRegistry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayerFactory;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.registry.BotaniaBlocks;
import velrondevs.botania.registry.BotaniaItems;

import appeng.api.client.StorageCellModels;
import appeng.api.config.Actionable;
import appeng.api.features.P2PTunnelAttunement;
import appeng.api.storage.StorageCells;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.ResourceContent;
import appeng.items.parts.PartItem;
import appeng.parts.p2p.P2PTunnelPart;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.P2PPlotHelper;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The P2P tunnels and portable cells for the resources of other mods.
 */
@TestPlotClass
public final class ResourceItemTestPlots {
    private static final BlockPos INPUT = new BlockPos(-2, 0, 0);
    private static final BlockPos OUTPUT = new BlockPos(2, 0, 0);

    private ResourceItemTestPlots() {
    }

    @TestPlotGenerator
    public static void resourceItems(TestPlotCollection plots) {
        plots.add("compat_mana_p2p", ResourceItemTestPlots::manaTunnel);
        plots.add("compat_source_p2p", ResourceItemTestPlots::sourceTunnel);
        plots.add("compat_spell_p2p", ResourceItemTestPlots::spellTunnel);
        plots.add("compat_p2p_attunement", ResourceItemTestPlots::attunement);
        plots.add("compat_portable_mana_cells", ResourceItemTestPlots::portableManaCells);
        plots.add("compat_cell_models_exist", ResourceItemTestPlots::cellModels);
    }

    @SuppressWarnings("unchecked")
    private static <T extends P2PTunnelPart<?>> void placeTunnel(PlotBuilder plot, ItemDefinition<?> tunnel) {
        P2PPlotHelper.placeTunnel(plot, (ItemDefinition<PartItem<T>>) tunnel);
    }

    private static ManaReceiver mana(PlotTestHelper helper, BlockPos pos, Direction side) {
        return helper.getCapability(pos, BotaniaCapabilities.MANA_RECEIVER, side);
    }

    /**
     * Drains the pool in front of its input into the one at its output, and takes what is shot at it.
     */
    private static void manaTunnel(PlotBuilder plot) {
        placeTunnel(plot, ResourceContent.MANA_P2P_TUNNEL);
        plot.block(INPUT, BotaniaBlocks.manaPool);
        plot.block(OUTPUT, BotaniaBlocks.manaPool);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(BlockPos.ZERO))
                .thenIdle(10)
                .thenExecute(() -> {
                    mana(helper, INPUT, Direction.UP).receiveMana(20000);
                    helper.onEachTick(() -> {
                        var total = mana(helper, INPUT, Direction.UP).getCurrentMana()
                                + mana(helper, OUTPUT, Direction.UP).getCurrentMana();
                        helper.check(total == 20000 || total == 20500, "mana lost or gained: " + total);
                    });
                })
                .thenWaitUntil(() -> helper.assertEquals(OUTPUT, 20000,
                        mana(helper, OUTPUT, Direction.UP).getCurrentMana()))
                .thenExecute(() -> {
                    var tunnel = mana(helper, INPUT.east(), Direction.WEST);
                    helper.check(tunnel.canReceiveManaFromBursts(), "takes no bursts");
                    tunnel.receiveMana(500);
                    helper.assertEquals(OUTPUT, 20500, mana(helper, OUTPUT, Direction.UP).getCurrentMana());
                    helper.check(helper.getCapability(INPUT.east(), BotaniaCapabilities.SPARK_ATTACHABLE,
                            Direction.WEST) != null, "takes no sparks");
                    helper.check(mana(helper, OUTPUT.west(), Direction.EAST) == null, "the output takes mana");
                })
                .thenSucceed()).maxTicks(400);
    }

    private static void sourceTunnel(PlotBuilder plot) {
        placeTunnel(plot, ResourceContent.SOURCE_P2P_TUNNEL);
        plot.block(INPUT, BlockRegistry.SOURCE_JAR.get());
        plot.block(OUTPUT, BlockRegistry.SOURCE_JAR.get());
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(BlockPos.ZERO))
                .thenIdle(10)
                .thenExecute(() -> {
                    var capability = CapabilityRegistry.SOURCE_CAPABILITY;
                    var in = helper.getCapability(INPUT.east(), capability, Direction.WEST);
                    var out = helper.getCapability(OUTPUT.west(), capability, Direction.EAST);
                    var inJar = helper.getCapability(INPUT, capability, Direction.UP);
                    var outJar = helper.getCapability(OUTPUT, capability, Direction.UP);
                    helper.assertEquals(INPUT, 800, in.receiveSource(800, true));
                    helper.assertEquals(OUTPUT, 0, outJar.getSource());
                    helper.assertEquals(INPUT, 800, in.receiveSource(800, false));
                    helper.assertEquals(OUTPUT, 800, outJar.getSource());
                    helper.assertEquals(INPUT, 0, in.extractSource(100, false));
                    helper.assertEquals(OUTPUT, 0, out.receiveSource(100, false));

                    inJar.receiveSource(600, false);
                    helper.assertEquals(OUTPUT, 600, out.extractSource(1000, true));
                    helper.assertEquals(OUTPUT, 600, out.extractSource(1000, false));
                    helper.assertEquals(INPUT, 0, inJar.getSource());
                })
                .thenSucceed());
    }

    private static void spellTunnel(PlotBuilder plot) {
        placeTunnel(plot, ResourceContent.SPELL_P2P_TUNNEL);
        plot.test(helper -> {
            BiConsumer<BlockPos, Boolean> shootAt = (pos, passes) -> {
                var level = helper.getLevel();
                var side = pos.getX() < 0 ? Direction.WEST : Direction.EAST;
                var player = FakePlayerFactory.getMinecraft(level);
                var spell = new EntityProjectileSpell(level,
                        new SpellResolver(SpellContext.fromEntity(new Spell(), player, ItemStack.EMPTY)));
                var target = helper.absolutePos(pos);
                spell.setPos(Vec3.atCenterOf(target.relative(side)));
                var event = new SpellProjectileHitEvent(spell,
                        new BlockHitResult(Vec3.atCenterOf(target), side, target, false));
                NeoForge.EVENT_BUS.post(event);
                helper.assertEquals(pos, passes, event.isCanceled());
                if (passes) {
                    helper.check(spell.position().distanceTo(Vec3.atCenterOf(helper.absolutePos(OUTPUT.west()))) < 1,
                            "not at the output");
                    helper.check(spell.getDeltaMovement().x > 0, "does not fly out of the output");
                }
            };
            helper.startSequence()
                    .thenWaitUntil(() -> helper.assertGridOnline(BlockPos.ZERO))
                    .thenIdle(10)
                    .thenExecute(() -> shootAt.accept(INPUT.east(), true))
                    .thenExecute(() -> shootAt.accept(OUTPUT.west(), false))
                    .thenSucceed();
        });
    }

    private static void attunement(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            BiConsumer<ItemStack, ItemDefinition<?>> check = (trigger, tunnel) -> helper.check(
                    P2PTunnelAttunement.getTunnelPartByTriggerItem(trigger).is(tunnel.asItem()),
                    trigger + " does not attune to " + tunnel.id());
            check.accept(new ItemStack(BotaniaItems.whitePetal), ResourceContent.MANA_P2P_TUNNEL);
            check.accept(new ItemStack(ItemsRegistry.SOURCE_GEM.get()), ResourceContent.SOURCE_P2P_TUNNEL);
            check.accept(new ItemStack(ItemsRegistry.NOVICE_SPELLBOOK.get()), ResourceContent.SPELL_P2P_TUNNEL);
            helper.succeed();
        });
    }

    /**
     * They work like a mana tablet, but need power.
     */
    private static void portableManaCells(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            for (var portable : ResourceCells.PORTABLES) {
                if (portable.resource() != ResourceType.MANA) {
                    continue;
                }
                var stack = portable.cell().stack();
                var item = stack.getCapability(BotaniaCapabilities.MANA_ITEM);
                item.addMana(1000);
                helper.assertEquals(BlockPos.ZERO, 0, item.getMana());
                portable.cell().get().injectAEPower(stack, 10000, Actionable.MODULATE);
                item.addMana(1000);
                helper.assertEquals(BlockPos.ZERO, 1000, item.getMana());
                helper.check(item.getMaxMana() > 1000, "is full");
                item.addMana(-400);
                helper.assertEquals(BlockPos.ZERO, 600, item.getMana());
                helper.assertEquals(BlockPos.ZERO, 600L, StorageCells.getCellInventory(stack, null)
                        .getAvailableStacks().get(ResourceType.MANA.key()));
            }
            helper.succeed();
        });
    }

    /**
     * Drives show a cell without a model as a purple and black block.
     */
    private static void cellModels(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            StorageCellModels.models().forEach((item, model) -> {
                var file = "/assets/%s/models/%s.json".formatted(model.getNamespace(), model.getPath());
                helper.check(ResourceItemTestPlots.class.getResource(file) != null
                        || AEParts.class.getResource(file) != null, item + " has no " + model);
            });
            helper.succeed();
        });
    }
}
