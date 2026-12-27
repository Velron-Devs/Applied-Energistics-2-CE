package appeng.compattest;

import java.util.List;

import com.hollingsworth.arsnouveau.api.item.inv.InteractType;
import com.hollingsworth.arsnouveau.api.item.inv.InventoryManager;
import com.hollingsworth.arsnouveau.api.spell.AbstractEffect;
import com.hollingsworth.arsnouveau.api.spell.Spell;
import com.hollingsworth.arsnouveau.api.spell.SpellContext;
import com.hollingsworth.arsnouveau.api.spell.SpellResolver;
import com.hollingsworth.arsnouveau.api.spell.SpellStats;
import com.hollingsworth.arsnouveau.api.spell.wrapped_caster.TileCaster;
import com.hollingsworth.arsnouveau.common.block.tile.ScribesTile;
import com.hollingsworth.arsnouveau.common.block.tile.WixieCauldronTile;
import com.hollingsworth.arsnouveau.common.datagen.BlockTagProvider;
import com.hollingsworth.arsnouveau.common.datagen.ItemTagProvider;
import com.hollingsworth.arsnouveau.common.spell.effect.EffectName;
import com.hollingsworth.arsnouveau.common.spell.effect.EffectWololo;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import com.hollingsworth.arsnouveau.setup.registry.RecipeRegistry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.Nameable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.util.FakePlayerFactory;

import appeng.api.config.Actionable;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.parts.IPartHost;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.util.AEColor;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Spells, machines and creatures of Ars Nouveau that use the network and its blocks.
 */
@TestPlotClass
public final class ArsNouveauNetworkTestPlots {
    private static final BlockPos CABLE = BlockPos.ZERO;
    private static final BlockPos TARGET = new BlockPos(0, 0, 1);
    private static final BlockPos USER = new BlockPos(0, 0, 2);
    private static final BlockPos CHEST = new BlockPos(0, 0, 3);

    private ArsNouveauNetworkTestPlots() {
    }

    @TestPlotGenerator
    public static void arsNouveauNetwork(TestPlotCollection plots) {
        plots.add("compat_ars_interface", plot -> adjacentInventory(plot, false));
        plots.add("compat_ars_cable_interface", plot -> adjacentInventory(plot, true));
        plots.add("compat_ars_stocking_interface", ArsNouveauNetworkTestPlots::stockingInterface);
        plots.add("compat_ars_scribes_table", ArsNouveauNetworkTestPlots::scribesTable);
        plots.add("compat_ars_wixie_cauldron", ArsNouveauNetworkTestPlots::wixieCauldron);
        plots.add("compat_ars_name", ArsNouveauNetworkTestPlots::name);
        plots.add("compat_ars_wololo", ArsNouveauNetworkTestPlots::wololo);
        plots.add("compat_ars_golem_tags", ArsNouveauNetworkTestPlots::golemTags);
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.cable(CABLE).part(Direction.WEST, AEParts.TERMINAL);
        plot.blockEntity("1 0 0", AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
        plot.block(USER, Blocks.BARREL);
    }

    private static void insert(PlotTestHelper helper, ItemStack stack) {
        helper.assertEquals(CABLE, (long) stack.getCount(),
                helper.getGrid(CABLE).getStorageService().getInventory().insert(AEItemKey.of(stack),
                        stack.getCount(), Actionable.MODULATE, new BaseActionSource()));
    }

    private static long stored(PlotTestHelper helper, ItemStack stack) {
        return helper.getGrid(CABLE).getStorageService().getInventory().getAvailableStacks().get(AEItemKey.of(stack));
    }

    private static InventoryManager inventories(PlotTestHelper helper) {
        return InventoryManager.fromTile(helper.getBlockEntity(USER));
    }

    private static void adjacentInventory(PlotBuilder plot, boolean part) {
        network(plot);
        if (part) {
            plot.cable(TARGET).part(Direction.SOUTH, AEParts.INTERFACE);
        } else {
            plot.block(TARGET, AEBlocks.INTERFACE);
        }
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    // An empty network has to take items too
                    helper.check(inventories(helper).insertStack(new ItemStack(Items.DIRT, 40)).isEmpty(), "not empty");
                    helper.assertEquals(TARGET, 40L, stored(helper, new ItemStack(Items.DIRT)));
                    helper.check(inventories(helper).insertStack(new ItemStack(Items.DIAMOND_SWORD)).isEmpty(),
                            "sword was not taken");
                    helper.assertEquals(TARGET, 1L, stored(helper, new ItemStack(Items.DIAMOND_SWORD)));

                    insert(helper, new ItemStack(Items.DIAMOND, 5));
                })
                .thenIdle(5)
                .thenExecute(() -> {
                    var diamond = new ItemStack(Items.DIAMOND);
                    helper.check(!inventories(helper).findItem(s -> s.is(Items.DIAMOND), InteractType.EXTRACT)
                            .isEmpty(), "diamond not found");
                    var simulated = inventories(helper).insertStackWithReference(new ItemStack(Items.DIAMOND, 3), true);
                    helper.check(simulated.getRemainder().isEmpty(), "simulation refused");
                    helper.assertEquals(TARGET, 5L, stored(helper, diamond));

                    var taken = inventories(helper).extractItem(s -> s.is(Items.DIAMOND), 3);
                    helper.assertEquals(TARGET, 3, taken.getStack().getCount());
                    helper.assertEquals(TARGET, 2L, stored(helper, diamond));
                    // Spells give back what they did not use
                    taken.returnOrDrop(helper.getLevel(), helper.absolutePos(USER));
                    helper.assertEquals(TARGET, 5L, stored(helper, diamond));

                    // One look at the network can't give more than there was
                    var all = inventories(helper);
                    helper.assertEquals(TARGET, 5, all.extractItem(s -> s.is(Items.DIAMOND), 64).getStack().getCount());
                    helper.check(all.extractItem(s -> s.is(Items.DIAMOND), 64).isEmpty(), "duplicated");
                    helper.assertEquals(TARGET, 0L, stored(helper, diamond));
                })
                .thenSucceed());
    }

    /**
     * As for other mods, only what it is set to stock is shown.
     */
    private static void stockingInterface(PlotBuilder plot) {
        network(plot);
        plot.blockEntity(TARGET, AEBlocks.INTERFACE, be -> be.getConfig().setStack(0,
                new GenericStack(AEItemKey.of(Items.DIAMOND), 2)));
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    insert(helper, new ItemStack(Items.DIAMOND, 5));
                    insert(helper, new ItemStack(Items.EMERALD, 5));
                })
                .thenWaitUntil(() -> helper.assertEquals(TARGET, 2L,
                        ((InterfaceBlockEntity) helper.getBlockEntity(TARGET)).getStorage().getAmount(0)))
                .thenExecute(() -> {
                    helper.check(inventories(helper).findItem(s -> s.is(Items.EMERALD), InteractType.EXTRACT)
                            .isEmpty(), "shows the network");
                    helper.assertEquals(TARGET, 2,
                            inventories(helper).extractItem(s -> s.is(Items.DIAMOND), 64).getStack().getCount());
                })
                .thenSucceed());
    }

    private static void scribesTable(PlotBuilder plot) {
        network(plot);
        plot.cable(TARGET).part(Direction.EAST, AEParts.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var level = helper.getLevel();
                    var pos = helper.absolutePos(USER.above(2));
                    level.setBlock(pos, BlockRegistry.SCRIBES_BLOCK.get().defaultBlockState(), 2);
                    var table = (ScribesTile) level.getBlockEntity(pos);
                    table.recipe = level.getRecipeManager().getAllRecipesFor(RecipeRegistry.GLYPH_TYPE.get()).stream()
                            .filter(r -> r.value().inputs.size() > 1).findFirst().orElseThrow();
                    var inputs = List.copyOf(table.recipe.value().inputs);

                    insert(helper, new ItemStack(Items.BEDROCK));
                    helper.getGrid(CABLE).getStorageService().invalidateCache();
                    table.takeNearby();
                    helper.check(table.consumedStacks.isEmpty(), "took something else");

                    for (var input : inputs) {
                        insert(helper, input.getItems()[0].copyWithCount(1));
                    }
                    for (int i = 1; i <= inputs.size(); i++) {
                        helper.getGrid(CABLE).getStorageService().invalidateCache();
                        table.takeNearby();
                        helper.assertEquals(TARGET, i, table.consumedStacks.size());
                    }
                    helper.check(table.getRemainingRequired().isEmpty(), "something is missing");
                    for (var input : inputs) {
                        helper.assertEquals(TARGET, 0L, stored(helper, input.getItems()[0]));
                    }
                    level.removeBlock(pos, false);
                    helper.killAllEntities();
                })
                .thenSucceed());
    }

    private static void wixieCauldron(PlotBuilder plot) {
        network(plot);
        plot.blockEntity(TARGET, AEBlocks.PATTERN_PROVIDER,
                provider -> provider.getLogic().getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                        List.of(new GenericStack(AEItemKey.of(Items.OAK_LOG), 1)),
                        List.of(new GenericStack(AEItemKey.of(Items.OAK_PLANKS), 4)))));
        plot.block(CHEST, Blocks.CHEST);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenWaitUntil(() -> helper.check(!((PatternProviderBlockEntity) helper.getBlockEntity(TARGET))
                        .getLogic().getAvailablePatterns().isEmpty(), "no patterns", TARGET))
                .thenExecute(() -> {
                    var level = helper.getLevel();
                    var pos = helper.absolutePos(USER);
                    level.setBlock(pos, BlockRegistry.WIXIE_CAULDRON.get().defaultBlockState(), 2);
                    var cauldron = (WixieCauldronTile) level.getBlockEntity(pos);
                    cauldron.boundedInvs.add(helper.absolutePos(CHEST));

                    cauldron.rotateCraft();
                    helper.check(cauldron.craftManager.isCraftCompleted(), "crafts without a log");

                    ((Container) helper.getBlockEntity(CHEST)).setItem(0, new ItemStack(Items.OAK_LOG));
                    cauldron.rotateCraft();
                    helper.check(cauldron.craftManager.outputStack.is(Items.OAK_PLANKS),
                            "crafts " + cauldron.craftManager.outputStack);
                    level.removeBlock(pos, false);
                })
                .thenSucceed());
    }

    /**
     * Casts from a block next to an interface, so that the name tag or dye has to come from the network.
     */
    private static void cast(PlotTestHelper helper, AbstractEffect effect, BlockPos pos, Vec3 offset, Direction side) {
        var level = helper.getLevel();
        var player = FakePlayerFactory.getMinecraft(level);
        var context = new SpellContext(level, new Spell(effect), player,
                new TileCaster(helper.getBlockEntity(USER), SpellContext.CasterType.TURRET));
        var target = helper.absolutePos(pos);
        var hit = new BlockHitResult(Vec3.atCenterOf(target).add(offset), side, target, false);
        effect.onResolveBlock(hit, level, player, new SpellStats.Builder().build(), context,
                new SpellResolver(context));
    }

    private static void name(PlotBuilder plot) {
        network(plot);
        plot.block(TARGET, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> {
                    var tag = new ItemStack(Items.NAME_TAG);
                    tag.set(DataComponents.CUSTOM_NAME, Component.literal("Main storage"));
                    insert(helper, tag);
                })
                .thenIdle(5)
                .thenExecute(() -> {
                    cast(helper, EffectName.INSTANCE, TARGET, Vec3.ZERO, Direction.UP);
                    var block = (AEBaseBlockEntity) helper.getBlockEntity(TARGET);
                    helper.check(block.hasCustomName() && block.getName().getString().contains("Main storage"),
                            "block is named " + block.getName().getString());

                    cast(helper, EffectName.INSTANCE, CABLE, new Vec3(-0.45, 0, 0), Direction.WEST);
                    var cable = (IPartHost) helper.getBlockEntity(CABLE);
                    var terminal = (Nameable) cable.getPart(Direction.WEST);
                    helper.check(terminal.getName().getString().contains("Main storage"),
                            "part is named " + terminal.getName().getString());
                    helper.check(!((Nameable) cable.getPart(null)).hasCustomName(),
                            "cable was named too");
                })
                .thenSucceed());
    }

    private static void wololo(PlotBuilder plot) {
        network(plot);
        plot.block(TARGET, AEBlocks.INTERFACE);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.assertGridOnline(CABLE))
                .thenExecute(() -> insert(helper, new ItemStack(Items.RED_DYE)))
                .thenIdle(5)
                .thenExecute(() -> {
                    cast(helper, EffectWololo.INSTANCE, CABLE, Vec3.ZERO, Direction.UP);
                    helper.assertEquals(CABLE, AEColor.RED,
                            ((IPartHost) helper.getBlockEntity(CABLE)).getColor());
                })
                .thenSucceed());
    }

    private static void golemTags(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            for (var budding : List.of(AEBlocks.FLAWLESS_BUDDING_QUARTZ, AEBlocks.FLAWED_BUDDING_QUARTZ,
                    AEBlocks.CHIPPED_BUDDING_QUARTZ, AEBlocks.DAMAGED_BUDDING_QUARTZ)) {
                helper.check(budding.block().defaultBlockState().is(BlockTagProvider.BUDDING_BLOCKS),
                        budding.id() + " does not grow");
            }
            helper.check(AEBlocks.QUARTZ_CLUSTER.block().defaultBlockState().is(BlockTagProvider.CLUSTER_BLOCKS),
                    "cluster is not harvested");
            helper.check(AEItems.CERTUS_QUARTZ_CRYSTAL.stack().is(ItemTagProvider.SHARD_TAG),
                    "certus quartz is not picked up");
            helper.succeed();
        });
    }
}
