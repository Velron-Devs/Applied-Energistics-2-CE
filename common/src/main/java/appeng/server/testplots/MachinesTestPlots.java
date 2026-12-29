package appeng.server.testplots;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.blockentity.machines.BrewingMachineBlockEntity;
import appeng.blockentity.machines.ContainerProtectionBlockEntity;
import appeng.blockentity.machines.EnchantingMachineBlockEntity;
import appeng.blockentity.machines.FishingMachineBlockEntity;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.core.MachinesConfig;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.machines.MachinesModule;
import appeng.helpers.machines.ContainerProtection;
import appeng.helpers.machines.FishingLoot;
import appeng.platform.LoaderHooks;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * Tests for the extra machines, which only exist if they are enabled.
 */
@TestPlotClass
public final class MachinesTestPlots {
    private static final BlockPos MACHINE = BlockPos.ZERO;
    private static final BlockPos DRIVE = MACHINE.east();
    private static final BlockPos CHEST = MACHINE.above();

    private MachinesTestPlots() {
    }

    @TestPlotGenerator
    public static void generate(TestPlotCollection tests) {
        if (!MachinesConfig.enabled()) {
            return;
        }
        tests.add("ae_enchanting_table", MachinesTestPlots::enchanting);
        tests.add("ae_fish", MachinesTestPlots::fishing);
        tests.add("ae_brewing", MachinesTestPlots::brewing);
        tests.add("ae_container_protection", MachinesTestPlots::protection);
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell(MACHINE.below());
        plot.blockEntity(DRIVE, AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
    }

    /**
     * Levels up to more energy than fits into the buffer, on an item that is enchanted already, and a book.
     */
    private static void enchanting(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, MachinesModule.ENCHANTING_TABLE);
        plot.test(helper -> {
            var registries = helper.getLevel().registryAccess();
            var enchantments = registries.registryOrThrow(Registries.ENCHANTMENT);
            var sharpness = enchantments.getHolderOrThrow(Enchantments.SHARPNESS);
            var smite = enchantments.getHolderOrThrow(Enchantments.SMITE);
            var looting = enchantments.getHolderOrThrow(Enchantments.LOOTING);
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        var table = helper.<EnchantingMachineBlockEntity>getBlockEntity(MACHINE);
                        helper.check(!table.getInput().isItemValid(0, new ItemStack(Items.ENCHANTED_BOOK)),
                                "accepts enchanted books");
                        var sword = new ItemStack(Items.IRON_SWORD);
                        sword.enchant(looting, 2);
                        table.getInput().setItemDirect(0, sword);
                        table.setTarget(Enchantments.SHARPNESS.location(), 99);
                        table.setTarget(Enchantments.SMITE.location(), 1);
                        table.setTarget(Enchantments.PROTECTION.location(), 1);
                        table.setTarget(Enchantments.LOOTING.location(), 3);
                        helper.assertEquals(MACHINE, 2, table.getTargets().size());
                        helper.assertEquals(MACHINE, 6 * 8000L, table.getCost());
                        table.start();
                        helper.check(table.getInput().extractItem(0, 1, true).isEmpty(), "can be taken out");
                    })
                    .thenWaitUntil(() -> {
                        var stack = helper.<EnchantingMachineBlockEntity>getBlockEntity(MACHINE).getInput()
                                .getStackInSlot(0);
                        helper.assertEquals(MACHINE, 5, EnchantmentHelper.getItemEnchantmentLevel(sharpness, stack));
                        helper.assertEquals(MACHINE, 3, EnchantmentHelper.getItemEnchantmentLevel(looting, stack));
                        helper.assertEquals(MACHINE, 0, EnchantmentHelper.getItemEnchantmentLevel(smite, stack));
                    })
                    .thenExecute(() -> {
                        var table = helper.<EnchantingMachineBlockEntity>getBlockEntity(MACHINE);
                        helper.check(!table.isWorking() && table.getTargets().isEmpty(), "still busy");
                        table.getInput().setItemDirect(0, new ItemStack(Items.BOOK));
                        // Every one that fits together, which costs more than the buffer holds
                        for (var id : enchantments.keySet()) {
                            table.setTarget(id, 99);
                        }
                        helper.check(table.getCost() > table.getInternalMaxPower(), "cost: " + table.getCost());
                        table.start();
                    })
                    .thenWaitUntil(() -> {
                        var stack = helper.<EnchantingMachineBlockEntity>getBlockEntity(MACHINE).getInput()
                                .getStackInSlot(0);
                        helper.check(stack.is(Items.ENCHANTED_BOOK), "no book");
                        helper.check(EnchantmentHelper.getEnchantmentsForCrafting(stack).size() > 5, "too few");
                    })
                    .thenSucceed();
        });
    }

    /**
     * Catches of each filter, into the machine and into a chest. The rod stays whole.
     */
    private static void fishing(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, MachinesModule.FISHING_MACHINE);
        plot.block(CHEST, Blocks.CHEST);
        plot.test(helper -> {
            var fish = (Consumer<FishingMachineBlockEntity>) machine -> {
                helper.check(!machine.getOutput().isEmpty(), "nothing caught");
                for (var stack : machine.getOutput()) {
                    helper.check(stack.isEmpty() || stack.is(ItemTags.FISHES), "not a fish: " + stack);
                }
            };
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        var level = helper.getLevel();
                        var pos = helper.absolutePos(MACHINE);
                        var rod = new ItemStack(Items.FISHING_ROD);
                        for (var i = 0; i < 200; i++) {
                            var treasure = FishingLoot.roll(level, pos, rod, FishingLoot.Mode.TREASURE, true);
                            helper.check(!treasure.isEmpty(), "no treasure");
                            for (var stack : treasure) {
                                helper.check(stack.isStackable() && !stack.is(ItemTags.FISHES), "caught " + stack);
                            }
                            for (var stack : FishingLoot.roll(level, pos, rod, FishingLoot.Mode.MODDED, false)) {
                                helper.check(!BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace()
                                        .equals("minecraft"), "not from a mod: " + stack);
                            }
                        }

                        var machine = helper.<FishingMachineBlockEntity>getBlockEntity(MACHINE);
                        machine.setMode(FishingLoot.Mode.FISH);
                        for (var i = 0; i < 4; i++) {
                            machine.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
                        }
                        helper.assertEquals(MACHINE, 80, machine.getDuration());
                        helper.check(!machine.getRod().insertItem(0, new ItemStack(Items.STICK), true).isEmpty(),
                                "accepts sticks");
                        machine.getRod().setItemDirect(0, rod);
                    })
                    .thenWaitUntil(() -> fish.accept(helper.getBlockEntity(MACHINE)))
                    .thenExecute(() -> {
                        var machine = helper.<FishingMachineBlockEntity>getBlockEntity(MACHINE);
                        helper.assertEquals(MACHINE, 0, machine.getRod().getStackInSlot(0).getDamageValue());
                        machine.setAutoExport(true);
                    })
                    .thenWaitUntil(() -> {
                        helper.check(helper.<FishingMachineBlockEntity>getBlockEntity(MACHINE).getOutput().isEmpty(),
                                "not exported");
                        helper.check(!((Container) helper.getBlockEntity(CHEST)).isEmpty(), "chest is empty");
                    })
                    .thenSucceed();
        }).maxTicks(300);
    }

    /**
     * Fills bottles, brews them, and returns the bottle of the dragon breath to the network.
     */
    private static void brewing(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, MachinesModule.BREWING_MACHINE);
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    var machine = brewer(helper);
                    for (var i = 0; i < 4; i++) {
                        machine.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
                    }
                    helper.check(!machine.getInput().isItemValid(0, new ItemStack(Items.NETHER_WART)),
                            "ingredient as a bottle");
                    helper.check(!machine.getInput().isItemValid(3, new ItemStack(Items.DIRT)), "accepts dirt");
                    put(machine, new ItemStack(Items.GLASS_BOTTLE), ItemStack.EMPTY);
                })
                .thenWaitUntil(() -> assertOutput(helper,
                        PotionContents.createItemStack(Items.POTION, Potions.WATER)))
                .thenExecute(() -> {
                    var machine = brewer(helper);
                    helper.check(machine.getInput().isEmpty(), "bottles left");
                    machine.getOutput().clear();
                    put(machine, PotionContents.createItemStack(Items.POTION, Potions.WATER),
                            new ItemStack(Items.NETHER_WART));
                })
                .thenWaitUntil(() -> assertOutput(helper,
                        PotionContents.createItemStack(Items.POTION, Potions.AWKWARD)))
                .thenExecute(() -> {
                    var machine = brewer(helper);
                    machine.getOutput().clear();
                    put(machine, PotionContents.createItemStack(Items.SPLASH_POTION, Potions.STRONG_HEALING),
                            new ItemStack(Items.DRAGON_BREATH));
                })
                .thenWaitUntil(() -> {
                    assertOutput(helper,
                            PotionContents.createItemStack(Items.LINGERING_POTION, Potions.STRONG_HEALING));
                    helper.assertNetworkContains(MACHINE, Items.GLASS_BOTTLE);
                })
                .thenSucceed()).maxTicks(900);
    }

    private static BrewingMachineBlockEntity brewer(PlotTestHelper helper) {
        return helper.getBlockEntity(MACHINE);
    }

    private static void put(BrewingMachineBlockEntity machine, ItemStack bottle, ItemStack ingredient) {
        for (var i = 0; i < 3; i++) {
            machine.getInput().setItemDirect(i, bottle.copy());
        }
        machine.getInput().setItemDirect(3, ingredient);
    }

    private static void assertOutput(PlotTestHelper helper, ItemStack expected) {
        for (var i = 0; i < 3; i++) {
            var stack = brewer(helper).getOutput().getStackInSlot(i);
            helper.check(ItemStack.matches(expected, stack), "expected " + expected.get(DataComponents.POTION_CONTENTS)
                    + " but got " + stack);
        }
    }

    /**
     * Refuses to break a full chest, only for the owner. Then collects it, but only if everything fits.
     */
    private static void protection(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, MachinesModule.CONTAINER_PROTECTION);
        plot.block(CHEST, Blocks.CHEST);
        plot.test(helper -> {
            var owner = LoaderHooks.createFakePlayer(helper.getLevel(),
                    new GameProfile(UUID.fromString("0f5e9ed8-8e0c-4b5b-a3f5-0a59de1f6cb1"), "ae2_owner"));
            var other = LoaderHooks.createFakePlayer(helper.getLevel(),
                    new GameProfile(UUID.fromString("5a8efcb5-19e1-4a13-9d32-0cc9ba5df6b5"), "ae2_other"));
            helper.startSequence()
                    .thenExecute(() -> {
                        helper.assertEquals(MACHINE, 1500L, ContainerProtection.parse("1.5k"));
                        helper.assertEquals(MACHINE, 2_000_000_000L, ContainerProtection.parse(" 2 G"));
                        helper.assertEquals(MACHINE, Long.MAX_VALUE, ContainerProtection.parse("99e"));
                        helper.assertEquals(MACHINE, -1L, ContainerProtection.parse("k"));
                        helper.assertEquals(MACHINE, -1L, ContainerProtection.parse("-1"));
                        protection(helper).setOwner(owner);
                        fill(helper);
                    })
                    .thenWaitUntil(() -> helper.check(protection(helper).isPowered(), "not powered"))
                    .thenExecute(() -> {
                        protection(helper).setThreshold(10);
                        helper.check(!destroy(helper, owner), "broke a protected chest");
                        helper.assertBlockPresent(Blocks.CHEST, CHEST);
                        // Exactly the threshold is allowed
                        protection(helper).setThreshold(27 * 64);
                        helper.check(!ContainerProtection.refuse(owner, helper.absolutePos(CHEST)), "refused");
                        protection(helper).setThreshold(10);
                        helper.check(destroy(helper, other), "protected from others");
                        helper.check(!items(helper).isEmpty(), "nothing dropped");
                        items(helper).forEach(ItemEntity::discard);

                        // Without room in the network
                        fill(helper);
                        protection(helper).setProtecting(false);
                        protection(helper).setCollecting(true);
                        var cells = helper.<DriveBlockEntity>getBlockEntity(DRIVE)
                                .getInternalInventory();
                        var cell = cells.extractItem(0, 1, false);
                        helper.check(!destroy(helper, owner), "broke a chest that does not fit");
                        cells.addItems(cell);
                    })
                    .thenExecuteAfter(5, () -> {
                        helper.check(destroy(helper, owner), "refused to collect");
                        helper.check(items(helper).isEmpty(), "items dropped");
                        helper.check(!protection(helper).hasPending(), "items left over");
                        var storage = helper.getGrid(MACHINE).getStorageService().getInventory();
                        helper.assertEquals(MACHINE, 27 * 64L, storage.extract(AEItemKey.of(Items.STONE), 9999,
                                Actionable.SIMULATE, IActionSource.empty()));
                        helper.assertEquals(MACHINE, 1L, storage.extract(AEItemKey.of(Items.CHEST), 9999,
                                Actionable.SIMULATE, IActionSource.empty()));
                    })
                    .thenSucceed();
        });
    }

    private static ContainerProtectionBlockEntity protection(PlotTestHelper helper) {
        return helper.getBlockEntity(MACHINE);
    }

    private static void fill(PlotTestHelper helper) {
        helper.setBlock(CHEST, Blocks.CHEST);
        var chest = (Container) helper.getBlockEntity(CHEST);
        for (var i = 0; i < chest.getContainerSize(); i++) {
            chest.setItem(i, new ItemStack(Items.STONE, 64));
        }
    }

    private static boolean destroy(PlotTestHelper helper, ServerPlayer player) {
        player.setGameMode(GameType.SURVIVAL);
        return player.gameMode.destroyBlock(helper.absolutePos(CHEST));
    }

    private static List<ItemEntity> items(PlotTestHelper helper) {
        return helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                new AABB(helper.absolutePos(CHEST)).inflate(2));
    }
}
