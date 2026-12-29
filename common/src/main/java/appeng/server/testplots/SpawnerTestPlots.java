package appeng.server.testplots;

import java.util.List;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.spawner.ExperienceFluids;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.helpers.patternprovider.PatternProviderTarget;
import appeng.items.spawner.MonsterDiskItem;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.recipes.spawner.DiskEggRecipe;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

@TestPlotClass
public final class SpawnerTestPlots {
    private static final BlockPos MACHINE = BlockPos.ZERO;
    private static final BlockPos DRIVE = MACHINE.east();
    private static final BlockPos CONTROLLER = MACHINE.west();
    private static final BlockPos CHEST = MACHINE.above();

    private SpawnerTestPlots() {
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell(MACHINE.below());
        plot.blockEntity(DRIVE, AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack());
            drive.getInternalInventory().addItems(AEItems.FLUID_CELL_64K.stack());
        });
    }

    private static void install(IUpgradeInventory upgrades, ItemDefinition<?> card, int count) {
        for (var i = 0; i < count; i++) {
            upgrades.addItems(card.stack());
        }
    }

    /**
     * The drops go into the network. With the probability card, all of them, also those that need a player.
     */
    @TestPlot("me_spawner")
    public static void spawner(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, SpawnerModule.ME_SPAWNER);
        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(5, () -> {
                    var spawner = helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE);
                    install(spawner.getUpgrades(), AEItems.SPEED_CARD, 4);
                    install(spawner.getUpgrades(), SpawnerModule.PROBABILITY_CARD, 1);
                    spawner.getEggSlot().setItemDirect(0, disk(EntityType.WITHER_SKELETON, EntityType.SHEEP,
                            EntityType.WITHER, EntityType.STRAY));
                })
                .thenWaitUntil(() -> {
                    for (var item : List.of(Items.COAL, Items.BONE, Items.WITHER_SKELETON_SKULL, Items.MUTTON,
                            Items.WHITE_WOOL, Items.NETHER_STAR)) {
                        helper.assertNetworkContains(MACHINE, item);
                    }
                    // With its effect
                    var arrows = stored(helper).stream().anyMatch(
                            key -> key instanceof AEItemKey item && item.getItem() == Items.TIPPED_ARROW
                                    && item.hasComponents());
                    helper.check(arrows, "no tipped arrows with an effect: " + stored(helper));
                })
                // What needs a player only drops with a weapon
                .thenExecute(() -> {
                    clear(helper);
                    var spawner = helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE);
                    spawner.getUpgrades().clear();
                    install(spawner.getUpgrades(), AEItems.SPEED_CARD, 4);
                    install(spawner.getUpgrades(), SpawnerModule.ULTIMATE_LOOTING_CARD, 3);
                    install(spawner.getUpgrades(), SpawnerModule.LOOTING_CARD, 1);
                    spawner.getEggSlot().setItemDirect(0, new ItemStack(Items.BLAZE_SPAWN_EGG));
                })
                .thenExecuteAfter(100, () -> checkNone(helper, Items.BLAZE_ROD))
                .thenExecute(() -> {
                    var sword = new ItemStack(Items.IRON_SWORD);
                    sword.enchant(helper.getLevel().registryAccess().registryOrThrow(Registries.ENCHANTMENT)
                            .getHolderOrThrow(Enchantments.LOOTING), 3);
                    var spawner = helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE);
                    helper.check(spawner.getWeaponSlot().isItemValid(0, sword), "sword refused");
                    spawner.getWeaponSlot().setItemDirect(0, sword);
                })
                .thenWaitUntil(() -> {
                    helper.assertNetworkContains(MACHINE, Items.BLAZE_ROD);
                    // Only the three best cards count: 9 * 9 * 9
                    var rods = amount(helper, AEItemKey.of(Items.BLAZE_ROD));
                    helper.check(rods % 729 == 0, "rods: " + rods);
                })
                // Without the network, into the containers next to it
                .thenExecute(() -> {
                    helper.setBlock(CHEST, Blocks.CHEST);
                    helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE).toggleExportToNetwork();
                    clear(helper);
                })
                .thenWaitUntil(() -> {
                    helper.check(helper.countContainerContentAt(CHEST).get(AEItemKey.of(Items.BLAZE_ROD)) > 0,
                            "no blaze rods in the chest");
                    checkNone(helper, Items.BLAZE_ROD);
                })
                .thenSucceed()).maxTicks(600);
    }

    /**
     * Marked items pass, the others become experience crystals. A second controller does nothing.
     */
    @TestPlot("spawner_controller")
    public static void controller(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, SpawnerModule.ME_SPAWNER);
        plot.block(CONTROLLER, SpawnerModule.SPAWNER_CONTROLLER);
        plot.block(CONTROLLER.west(), SpawnerModule.SPAWNER_CONTROLLER);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> {
                    var first = helper.<SpawnerControllerBlockEntity>getBlockEntity(CONTROLLER);
                    var second = helper.<SpawnerControllerBlockEntity>getBlockEntity(CONTROLLER.west());
                    helper.check(helper.getGrid(CONTROLLER) == helper.getGrid(MACHINE), "no grid");
                    helper.check(first.isActiveController() != second.isActiveController(), "not exactly one works");
                })
                .thenExecute(() -> {
                    for (var pos : List.of(CONTROLLER, CONTROLLER.west())) {
                        var controller = helper.<SpawnerControllerBlockEntity>getBlockEntity(pos);
                        controller.getConfig().insert(0, AEItemKey.of(Items.WITHER_SKELETON_SKULL), 1,
                                Actionable.MODULATE);
                        install(controller.getUpgrades(), SpawnerModule.EXPERIENCE_CONVERSION_CARD, 1);
                        install(controller.getUpgrades(), SpawnerModule.COMPRESSED_LOOTING_CARD, 1);
                    }
                    var spawner = helper.<MESpawnerBlockEntity>getBlockEntity(MACHINE);
                    install(spawner.getUpgrades(), AEItems.SPEED_CARD, 4);
                    install(spawner.getUpgrades(), SpawnerModule.PROBABILITY_CARD, 1);
                    spawner.getEggSlot().setItemDirect(0, new ItemStack(Items.WITHER_SKELETON_SPAWN_EGG));
                })
                .thenWaitUntil(() -> {
                    helper.assertNetworkContains(MACHINE, SpawnerModule.EXPERIENCE_CRYSTAL);
                    checkNone(helper, Items.BONE);
                    var skulls = amount(helper, AEItemKey.of(Items.WITHER_SKELETON_SKULL));
                    helper.check(skulls > 0 && skulls % 6 == 0, "skulls: " + skulls);
                })
                .thenSucceed());
    }

    /**
     * Pipes push crystals in, and the fluid goes into the network or into a tank next to it.
     */
    @TestPlot("experience_liquefier")
    public static void liquefier(PlotBuilder plot) {
        network(plot);
        plot.block(MACHINE, SpawnerModule.EXPERIENCE_LIQUEFIER);
        plot.block(CHEST, Blocks.HOPPER);
        plot.block(MACHINE.south(), AEBlocks.SKY_STONE_TANK);
        plot.test(helper -> {
            var fluid = AEFluidKey.of(ExperienceFluids.SOURCE.get());
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        var liquefier = liquefier(helper);
                        install(liquefier.getUpgrades(), AEItems.SPEED_CARD, 4);
                        helper.check(liquefier.getStorage().insert(0, AEItemKey.of(Items.DIAMOND), 1,
                                Actionable.SIMULATE) == 0, "accepts diamonds");
                        helper.check(liquefier.getStorage().insert(1, fluid, 1, Actionable.SIMULATE) == 0,
                                "tank can be filled from outside");
                        var hopper = (Container) helper.getBlockEntity(CHEST);
                        hopper.setItem(0, SpawnerModule.EXPERIENCE_CRYSTAL.stack(20));
                    })
                    .thenWaitUntil(() -> {
                        var crystals = liquefier(helper).getStorage().getAmount(0);
                        helper.check(amount(helper, fluid) == 2L * AEFluidKey.AMOUNT_BUCKET && crystals == 2,
                                amount(helper, fluid) + " in the network, crystals left: " + crystals);
                    })
                    .thenExecute(() -> {
                        var liquefier = liquefier(helper);
                        // More than a stack in the slot, also in the menu, and still there after reloading
                        liquefier.getUpgrades().clear();
                        liquefier.getInputInventory().setItemDirect(0,
                                SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.stack(1000));
                        var registries = helper.getLevel().registryAccess();
                        liquefier.loadTag(liquefier.saveWithoutMetadata(registries), registries);
                        var player = helper.makeMockPlayer(GameType.SURVIVAL);
                        var menu = new ExperienceLiquefierMenu(1, player.getInventory(), liquefier);
                        var slot = menu.getSlots(ExperienceLiquefierMenu.INPUT).getFirst();
                        helper.check(slot.getItem().getCount() == 1000, "in the menu: " + slot.getItem());
                        menu.quickMoveStack(player, slot.index);
                        var taken = player.getInventory().countItem(SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.asItem());
                        var left = liquefier.getStorage().getAmount(0);
                        helper.check(taken > 64 && taken + left == 1000, "taken: " + taken + ", left: " + left);

                        liquefier.getInputInventory().setItemDirect(0,
                                SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.stack(5));
                        install(liquefier.getUpgrades(), AEItems.SPEED_CARD, 4);
                        liquefier.toggleExportToNetwork();
                    })
                    .thenWaitUntil(() -> {
                        // It holds 16 buckets
                        var tankPos = helper.absolutePos(MACHINE.south());
                        var tank = PatternProviderTarget.get(helper.getLevel(), tankPos,
                                helper.getLevel().getBlockEntity(tankPos), Direction.NORTH, IActionSource.empty());
                        var free = tank.insert(fluid, 16L * AEFluidKey.AMOUNT_BUCKET, Actionable.SIMULATE);
                        helper.check(free == 11L * AEFluidKey.AMOUNT_BUCKET, "free in the tank next to it: " + free);
                        helper.check(amount(helper, fluid) == 2L * AEFluidKey.AMOUNT_BUCKET, "still into the network");
                    })
                    .thenSucceed();
        }).maxTicks(600);
    }

    @TestPlot("monster_disk")
    public static void monsterDisk(PlotBuilder plot) {
        plot.test(helper -> {
            var level = helper.getLevel();
            var stack = SpawnerModule.MONSTER_DISKS.get(0).stack();
            var disk = (MonsterDiskItem) stack.getItem();
            var player = helper.makeMockPlayer(GameType.SURVIVAL);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            var cow = EntityType.COW.create(level);

            MonsterDiskItem.onEntityInteract(player, InteractionHand.MAIN_HAND, cow);
            helper.check(disk.getEntries(stack).isEmpty(), "stored without sneaking");
            player.setShiftKeyDown(true);
            MonsterDiskItem.onEntityInteract(player, InteractionHand.MAIN_HAND, EntityType.ARMOR_STAND.create(level));
            helper.check(disk.getEntries(stack).isEmpty(), "armor stand stored");
            MonsterDiskItem.onEntityInteract(player, InteractionHand.MAIN_HAND, cow);
            helper.check(disk.getEntries(stack).size() == 1, "cow not stored");
            helper.check(disk.tryStoreEntity(stack, EntityType.PIG) == MonsterDiskItem.StoreResult.FULL, "not full");

            // 10 health: more than 100 kills
            disk.writeEntry(stack, EntityType.COW, 100);
            helper.check(disk.getFormedEntityTypes(stack, level).isEmpty(), "formed too early");
            disk.writeEntry(stack, EntityType.COW, 101);
            helper.check(disk.getFormedEntityTypes(stack, level).equals(List.of(EntityType.COW)), "not formed");

            var recipe = new DiskEggRecipe(CraftingBookCategory.MISC);
            var egg = new ItemStack(Items.PIG_SPAWN_EGG);
            helper.check(!recipe.matches(CraftingInput.of(2, 1, List.of(stack, egg)), level), "fits into a full disk");
            var empty = SpawnerModule.MONSTER_DISKS.get(0).stack();
            var input = CraftingInput.of(2, 1, List.of(empty, egg));
            helper.check(recipe.matches(input, level), "no recipe");
            var result = recipe.assemble(input, level.registryAccess());
            helper.check(disk.getFormedEntityTypes(result, level).equals(List.of(EntityType.PIG)), "egg not formed");
            helper.succeed();
        });
    }

    private static ItemStack disk(EntityType<?>... types) {
        var stack = SpawnerModule.MONSTER_DISKS.get(1).stack();
        for (var type : types) {
            ((MonsterDiskItem) stack.getItem()).writeEntry(stack, type, 1_000_000);
        }
        return stack;
    }

    private static ExperienceLiquefierBlockEntity liquefier(PlotTestHelper helper) {
        return helper.getBlockEntity(MACHINE);
    }

    private static Set<AEKey> stored(PlotTestHelper helper) {
        return helper.getGrid(MACHINE).getStorageService().getInventory().getAvailableStacks().keySet();
    }

    private static long amount(PlotTestHelper helper, AEKey key) {
        return helper.getGrid(MACHINE).getStorageService().getInventory().getAvailableStacks().get(key);
    }

    private static void checkNone(PlotTestHelper helper, Item item) {
        var amount = amount(helper, AEItemKey.of(item));
        helper.check(amount == 0, amount + " of " + item + " in the network");
    }

    private static void clear(PlotTestHelper helper) {
        var storage = helper.getGrid(MACHINE).getStorageService().getInventory();
        for (var stack : storage.getAvailableStacks()) {
            storage.extract(stack.getKey(), stack.getLongValue(), Actionable.MODULATE, IActionSource.empty());
        }
    }
}
