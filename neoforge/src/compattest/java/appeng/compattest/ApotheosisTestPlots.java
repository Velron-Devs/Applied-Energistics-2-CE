package appeng.compattest;

import java.util.ArrayList;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.loot.RarityRegistry;
import dev.shadowsoffire.apotheosis.socket.gem.GemItem;
import dev.shadowsoffire.apotheosis.socket.gem.Purity;

import appeng.api.stacks.AEItemKey;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.integration.modules.apotheosis.ApotheosisCompat;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * What a weapon with an Apotheosis rarity adds in the ME Spawner.
 */
@TestPlotClass
public final class ApotheosisTestPlots {
    private static final BlockPos MACHINE = BlockPos.ZERO;

    private ApotheosisTestPlots() {
    }

    private static ItemStack sword(int rarity) {
        var sword = new ItemStack(Items.IRON_SWORD);
        AffixHelper.setRarity(sword, RarityRegistry.getSortedRarities().get(rarity));
        return sword;
    }

    private static long gems(PlotTestHelper helper) {
        long gems = 0;
        for (var entry : helper.getGrid(MACHINE).getStorageService().getInventory().getAvailableStacks()) {
            if (entry.getKey() instanceof AEItemKey item && item.getItem() instanceof GemItem) {
                gems += entry.getLongValue();
            }
        }
        return gems;
    }

    /**
     * One gem and one material each time, of the level of the weapon or up to two above.
     */
    @TestPlot("apotheosis_weapon_drops")
    public static void weaponDrops(PlotBuilder plot) {
        plot.test(helper -> {
            var level = helper.getLevel();
            var rarities = RarityRegistry.getSortedRarities();
            helper.check(rarities.size() > 2, "rarities: " + rarities.size());

            ApotheosisCompat.addWeaponDrops(level, new ItemStack(Items.IRON_SWORD),
                    stack -> helper.fail("a weapon without a rarity gives " + stack));

            for (int rarity = 0; rarity < rarities.size(); rarity++) {
                for (int i = 0; i < 200; i++) {
                    var drops = new ArrayList<ItemStack>();
                    ApotheosisCompat.addWeaponDrops(level, sword(rarity), drops::add);
                    helper.check(drops.size() == 2, "drops: " + drops);

                    var gem = drops.get(0);
                    helper.check(gem.getItem() instanceof GemItem && GemItem.getGem(gem).isBound(), "no gem: " + gem);
                    var purity = GemItem.getPurity(gem).ordinal();
                    var top = Purity.values().length - 1;
                    helper.check(purity >= Math.min(rarity, top) && purity <= rarity + 2, "purity: " + purity);
                    helper.check(gem.getCount() == 1 || gem.getCount() == 2 && purity == top, "gems: " + gem);

                    var material = drops.get(1);
                    var found = RarityRegistry.getMaterialRarity(material.getItem());
                    helper.check(found.isBound(), "no material: " + material);
                    var index = rarities.indexOf(found.get());
                    helper.check(index >= rarity && index <= rarity + 2, "material: " + index + " from " + rarity);
                    helper.check(material.getCount() == 1
                            || material.getCount() == 2 && index == rarities.size() - 1, "materials: " + material);
                }
            }
            helper.succeed();
        });
    }

    /**
     * The machine puts them into the network. The Probability Card lists no gems by itself.
     */
    @TestPlot("apotheosis_me_spawner")
    public static void spawner(PlotBuilder plot) {
        plot.creativeEnergyCell(MACHINE.below());
        plot.blockEntity(MACHINE.east(), AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
        plot.block(MACHINE, SpawnerModule.ME_SPAWNER);
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    var spawner = helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE);
                    for (int i = 0; i < 4; i++) {
                        spawner.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
                    }
                    spawner.getUpgrades().addItems(SpawnerModule.PROBABILITY_CARD.stack());
                    spawner.getWeaponSlot().setItemDirect(0, new ItemStack(Items.IRON_SWORD));
                    spawner.getEggSlot().setItemDirect(0, new ItemStack(Items.ZOMBIE_SPAWN_EGG));
                })
                .thenExecuteAfter(120, () -> {
                    helper.assertNetworkContains(MACHINE, Items.ROTTEN_FLESH);
                    helper.check(gems(helper) == 0, "gems without a rarity: " + gems(helper));
                    helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE).getWeaponSlot().setItemDirect(0, sword(0));
                })
                .thenWaitUntil(() -> helper.check(gems(helper) > 0, "no gems"))
                .thenSucceed()).maxTicks(400);
    }
}
