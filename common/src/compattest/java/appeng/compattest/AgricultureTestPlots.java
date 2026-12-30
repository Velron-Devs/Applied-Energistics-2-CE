package appeng.compattest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.block.agriculture.ChamberBlock;
import appeng.blockentity.agriculture.ChamberBlockEntity;
import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.helpers.agriculture.Templates;
import appeng.helpers.patternprovider.PatternProviderTarget;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The chambers that come with Mystical Agriculture.
 */
@TestPlotClass
public final class AgricultureTestPlots {
    private static final BlockPos CHAMBER = BlockPos.ZERO;

    private AgricultureTestPlots() {
    }

    private static Item mystical(String path) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("mysticalagriculture", path));
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell(CHAMBER.below());
        plot.blockEntity(CHAMBER.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(AEItems.FLUID_CELL_64K.stack());
        });
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(CHAMBER).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    /** Two cards make it work each second. */
    private static void start(PlotTestHelper helper, ItemStack template) {
        var chamber = helper.<ChamberBlockEntity>getBlockEntity(CHAMBER);
        chamber.getUpgrades().addItems(AEItems.SPEED_CARD.stack(2));
        chamber.template().setItemDirect(0, template);
    }

    /** One bucket of water each time; it stops when there is none, and three times the essence with a card. */
    @TestPlot("agriculture_crop_chamber")
    public static void crops(PlotBuilder plot) {
        network(plot);
        plot.block(CHAMBER, AgricultureModule.cropChamber());
        plot.test(helper -> {
            var water = AEFluidKey.of(Fluids.WATER);
            var essence = AEItemKey.of(mystical("inferium_essence"));
            helper.startSequence()
                    .thenExecuteAfter(20, () -> {
                        var chamber = helper.<ChamberBlockEntity>getBlockEntity(CHAMBER);
                        chamber.getUpgrades().addItems(AgricultureModule.amplificationCard().stack());
                        start(helper, new ItemStack(mystical("inferium_seeds")));
                        helper.assertEquals(CHAMBER, ChamberBlockEntity.STATUS_MISSING, chamber.status());
                        helper.assertBlockProperty(CHAMBER, ChamberBlock.POWERED, true);
                        helper.getGrid(CHAMBER).getStorageService().getInventory().insert(water,
                                2 * AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE, new BaseActionSource());
                        helper.assertEquals(CHAMBER, ChamberBlockEntity.STATUS_WORKING, chamber.status());
                    })
                    .thenExecuteAfter(120, () -> {
                        helper.assertEquals(CHAMBER, 0L, stored(helper, water));
                        long amount = stored(helper, essence);
                        helper.check(amount >= 6 && amount % 3 == 0, "essence: " + amount);
                        helper.check(!helper.<ChamberBlockEntity>getBlockEntity(CHAMBER).template().isEmpty(),
                                "the seed was used up");
                    })
                    .thenSucceed();
        }).maxTicks(300);
    }

    /** All the seeds of the mod can go in. */
    @TestPlot("agriculture_all_seeds")
    public static void seeds(PlotBuilder plot) {
        plot.block(CHAMBER, Blocks.STONE);
        plot.test(helper -> {
            int seeds = 0;
            for (var entry : BuiltInRegistries.ITEM.entrySet()) {
                var id = entry.getKey().location();
                if (id.getNamespace().equals("mysticalagriculture") && id.getPath().endsWith("_seeds")) {
                    seeds++;
                    helper.check(Templates.isSeedLike(new ItemStack(entry.getValue())), "refused: " + id);
                }
            }
            helper.check(seeds > 50, "seeds: " + seeds);
            helper.succeed();
        });
    }

    /** Without power from outside, into a chest: only the chosen way out is used. */
    @TestPlot("agriculture_biomaterial_chamber")
    public static void biomaterials(PlotBuilder plot) {
        network(plot);
        plot.block(CHAMBER, AgricultureModule.biomaterialChamber());
        plot.chest(CHAMBER.above());
        plot.test(helper -> {
            var protein = AEItemKey.of(AgricultureModule.milkProtein());
            helper.startSequence()
                    .thenExecuteAfter(20, () -> start(helper, new ItemStack(Items.MOOSHROOM_SPAWN_EGG)))
                    .thenExecuteAfter(60, () -> {
                        helper.check(stored(helper, protein) > 0, "no milk protein");
                        helper.assertNetworkContains(CHAMBER, AgricultureModule.fungusMixture());
                        helper.check(helper.countContainerContentAt(CHAMBER.above()).isEmpty(), "used the chest");
                        helper.<ChamberBlockEntity>getBlockEntity(CHAMBER).setPushesToSides(true);
                        helper.clearStorage(helper.getGrid(CHAMBER));
                    })
                    .thenExecuteAfter(60, () -> {
                        helper.check(helper.countContainerContentAt(CHAMBER.above()).get(protein) > 0,
                                "nothing in the chest");
                        helper.assertEquals(CHAMBER, 0L, stored(helper, protein));
                    })
                    .thenSucceed();
        }).maxTicks(300);
    }

    /** Pipes fill the tank and cannot empty it, and worlds of 21.1.0 keep their water. */
    @TestPlot("agriculture_water_tank")
    public static void tank(PlotBuilder plot) {
        plot.creativeEnergyCell(CHAMBER.below());
        plot.block(CHAMBER, AgricultureModule.cropChamber());
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var chamber = helper.<CropChamberBlockEntity>getBlockEntity(CHAMBER);
                    var water = AEFluidKey.of(Fluids.WATER);
                    var source = new BaseActionSource();
                    var outside = PatternProviderTarget.get(helper.getLevel(), chamber.getBlockPos(), chamber,
                            Direction.UP, source);
                    helper.check(outside != null, "no way in for pipes");
                    outside.insert(water, 3 * AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE);
                    helper.assertEquals(CHAMBER, 3 * AEFluidKey.AMOUNT_BUCKET, chamber.storedWater());
                    helper.assertEquals(CHAMBER, 0L, outside.insert(AEFluidKey.of(Fluids.LAVA),
                            AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE));
                    helper.assertEquals(CHAMBER, 0L, chamber.waterTank().extract(0, water,
                            AEFluidKey.AMOUNT_BUCKET, Actionable.MODULATE));

                    var registries = helper.getLevel().registryAccess();
                    var saved = chamber.saveWithoutMetadata(registries);
                    chamber.waterTank().clear();
                    chamber.loadTag(saved, registries);
                    helper.assertEquals(CHAMBER, 3 * AEFluidKey.AMOUNT_BUCKET, chamber.storedWater());

                    var fluid = new CompoundTag();
                    fluid.putString("id", "minecraft:water");
                    fluid.putInt("amount", 5000);
                    saved.remove("water");
                    saved.put("Fluid", fluid);
                    chamber.loadTag(saved, registries);
                    helper.assertEquals(CHAMBER, 5 * AEFluidKey.AMOUNT_BUCKET, chamber.storedWater());
                })
                .thenSucceed());
    }
}
