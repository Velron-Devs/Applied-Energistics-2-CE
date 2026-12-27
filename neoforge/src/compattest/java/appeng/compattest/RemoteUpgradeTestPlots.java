package appeng.compattest;

import java.util.OptionalInt;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.BackpackWrapper;
import net.p3pp3rf1y.sophisticatedbackpacks.common.gui.BackpackContainer;
import net.p3pp3rf1y.sophisticatedbackpacks.common.gui.BackpackContext;
import net.p3pp3rf1y.sophisticatedbackpacks.init.ModItems;
import net.p3pp3rf1y.sophisticatedbackpacks.util.PlayerInventoryProvider;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.common.gui.StorageContainerMenuBase;
import net.p3pp3rf1y.sophisticatedcore.util.XpHelper;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.common.gui.StorageContainerMenu;
import net.p3pp3rf1y.sophisticatedstorage.init.ModBlocks;

import appeng.api.config.Actionable;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ResourceCells;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteKind;
import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;
import appeng.integration.modules.sophisticated.RemoteUpgradeWrapper;
import appeng.integration.modules.sophisticated.SophisticatedCompat;
import appeng.me.helpers.BaseActionSource;
import appeng.menu.me.common.MEStorageMenu;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testplots.TestPlotCollection;
import appeng.server.testplots.TestPlotGenerator;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;

/**
 * The remote upgrades in a chest of Sophisticated Storage and in a carried backpack.
 */
@TestPlotClass
public final class RemoteUpgradeTestPlots {
    private static final BlockPos POWER = BlockPos.ZERO;
    private static final BlockPos ACCESS_POINT = new BlockPos(0, 1, 0);
    private static final BlockPos CHEST = new BlockPos(3, 0, 0);
    private static final BlockPos PLAYER = new BlockPos(3, 0, 3);

    private RemoteUpgradeTestPlots() {
    }

    /**
     * A storage with one linked upgrade, and the network it is linked to.
     */
    private record Setup(PlotTestHelper helper, IStorageWrapper storage, RemoteUpgradeWrapper upgrade,
            ServerPlayer player) {
        MEStorage network() {
            return helper.getGrid(POWER).getStorageService().getInventory();
        }

        void put(AEKey what, long amount) {
            helper.assertEquals(POWER, amount,
                    network().insert(what, amount, Actionable.MODULATE, new BaseActionSource()));
        }

        void put(Item item, long amount) {
            put(AEItemKey.of(item), amount);
        }

        long stored(AEKey what) {
            return network().getAvailableStacks().get(what);
        }

        long stored(Item item) {
            return stored(AEItemKey.of(item));
        }

        void store(Item item, int amount) {
            var rest = ItemHandlerHelper.insertItem(storage.getInventoryHandler(), new ItemStack(item, amount), false);
            helper.check(rest.isEmpty(), "the storage should have room");
        }

        long held(Item item) {
            var inventory = storage.getInventoryHandler();
            long count = 0;
            for (int slot = 0; slot < inventory.getSlots(); slot++) {
                if (inventory.getStackInSlot(slot).is(item)) {
                    count += inventory.getStackInSlot(slot).getCount();
                }
            }
            return count;
        }

        void list(int slot, ItemStack stack) {
            upgrade.getFilterLogic().getFilterHandler().setStackInSlot(slot, stack);
        }

        void list(Item item) {
            list(0, new ItemStack(item));
        }

        void equal(Object expected, Object actual) {
            helper.assertEquals(CHEST, expected, actual);
        }

        /** Checks on every tick that nothing is lost or appears from nowhere. */
        void conserves(Item item, long amount) {
            helper.onEachTick(() -> equal(amount, stored(item) + held(item) + player.getInventory().countItem(item)));
        }

        ItemEntity drop(Item item, int amount, Vec3 pos) {
            var entity = new ItemEntity(helper.getLevel(), pos.x, pos.y, pos.z, new ItemStack(item, amount), 0, 0, 0);
            helper.getLevel().addFreshEntity(entity);
            return entity;
        }
    }

    private static void network(PlotBuilder plot) {
        plot.creativeEnergyCell(POWER);
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> {
            var cells = drive.getInternalInventory();
            cells.addItems(AEItems.ITEM_CELL_64K.stack());
            cells.addItems(AEItems.FLUID_CELL_64K.stack());
            cells.addItems(ResourceCells.CELLS.stream().filter(cell -> cell.resource() == ResourceType.XP)
                    .findFirst().orElseThrow().cell().stack());
        });
        // Its back is towards the energy cell
        plot.blockState(ACCESS_POINT, AEBlocks.WIRELESS_ACCESS_POINT.block().defaultBlockState()
                .setValue(BlockStateProperties.FACING, Direction.UP));
        plot.block(CHEST, ModBlocks.CHEST.get());
        plot.block(PLAYER.below(), net.minecraft.world.level.block.Blocks.STONE);
    }

    private static ServerPlayer player(PlotTestHelper helper) {
        var player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "compattest")) {
            /** Fake players ignore this. */
            @Override
            public OptionalInt openMenu(MenuProvider provider, Consumer<RegistryFriendlyByteBuf> extraData) {
                containerMenu = provider.createMenu(2, getInventory(), this);
                return OptionalInt.of(2);
            }
        };
        player.setGameMode(GameType.SURVIVAL);
        player.setPos(Vec3.atBottomCenterOf(helper.absolutePos(PLAYER)));
        return player;
    }

    private static ItemStack linked(PlotTestHelper helper, RemoteKind kind) {
        var upgrade = new ItemStack(SophisticatedCompat.UPGRADES.get(kind).get());
        upgrade.set(AEComponents.WIRELESS_LINK_TARGET,
                GlobalPos.of(helper.getLevel().dimension(), helper.absolutePos(ACCESS_POINT)));
        return upgrade;
    }

    private static RemoteUpgradeWrapper install(IStorageWrapper storage, ItemStack upgrade) {
        storage.getUpgradeHandler().setStackInSlot(0, upgrade);
        return storage.getUpgradeHandler().getWrappersThatImplement(RemoteUpgradeWrapper.class).getFirst();
    }

    private static IStorageWrapper chest(PlotTestHelper helper) {
        return ((StorageBlockEntity) helper.getBlockEntity(CHEST)).getStorageWrapper();
    }

    /** In a placed chest, which ticks on its own. */
    private static void inChest(TestPlotCollection plots, String name, RemoteKind kind, Consumer<Setup> test) {
        plots.add("compat_remote_" + name, plot -> {
            network(plot);
            plot.test(helper -> {
                var storage = chest(helper);
                test.accept(new Setup(helper, storage, install(storage, linked(helper, kind)), player(helper)));
            }).maxTicks(500);
        });
    }

    /** In a backpack in the inventory. A fake player does not tick, so its backpack is ticked here. */
    private static void inBackpack(TestPlotCollection plots, String name, RemoteKind kind, Consumer<Setup> test) {
        plots.add("compat_remote_" + name, plot -> {
            network(plot);
            plot.test(helper -> {
                var player = player(helper);
                player.getInventory().setItem(20, new ItemStack(ModItems.NETHERITE_BACKPACK.get()));
                var backpack = player.getInventory().getItem(20);
                var storage = BackpackWrapper.fromStack(backpack);
                // As when it is first opened. It has no slots before that.
                storage.setContentsUuid(UUID.randomUUID());
                var setup = new Setup(helper, storage, install(storage, linked(helper, kind)), player);
                helper.onEachTick(() -> backpack.inventoryTick(helper.getLevel(), player, 20, false));
                test.accept(setup);
            }).maxTicks(500);
        });
    }

    private static void menu(TestPlotCollection plots, String name, RemoteKind kind,
            BiConsumer<Setup, RemoteUpgradeContainer> test) {
        plots.add("compat_remote_" + name, plot -> {
            network(plot);
            plot.test(helper -> {
                var player = player(helper);
                var storage = chest(helper);
                var setup = new Setup(helper, storage, install(storage, linked(helper, kind)), player);
                var menu = new StorageContainerMenu(1, player, helper.absolutePos(CHEST));
                player.containerMenu = menu;
                test.accept(setup, (RemoteUpgradeContainer) menu.getUpgradeContainers().values().iterator().next());
                helper.succeed();
            });
        });
    }

    private static void insertByHand(TestPlotCollection plots, String name, RemoteKind kind, boolean fits,
            BiFunction<PlotTestHelper, ServerPlayer, StorageContainerMenuBase<?>> open) {
        plots.add("compat_remote_" + name, plot -> {
            network(plot);
            plot.test(helper -> {
                var player = player(helper);
                var menu = open.apply(helper, player);
                player.containerMenu = menu;
                var slot = menu.upgradeSlots.getFirst();
                menu.setCarried(linked(helper, kind));
                menu.clicked(slot.index, 0, ClickType.PICKUP, player);
                helper.check(slot.hasItem() == fits, fits ? "should fit" : "should not fit");
                helper.check(menu.getCarried().isEmpty() == fits, "should not lose or duplicate the upgrade");
                helper.check(menu.getUpgradeContainers().isEmpty() != fits, "should have a tab if it fits");
                helper.succeed();
            });
        });
    }

    private static void press(RemoteUpgradeContainer container) {
        var data = new CompoundTag();
        data.putBoolean("action", true);
        container.handlePacket(data);
    }

    @TestPlotGenerator
    public static void upgrades(TestPlotCollection plots) {
        // By hand, through the slot of the screen
        for (var kind : RemoteKind.values()) {
            insertByHand(plots, "chest_slot_" + kind.itemId(), kind, !kind.backpackOnly(),
                    (helper, player) -> new StorageContainerMenu(1, player, helper.absolutePos(CHEST)));
            insertByHand(plots, "backpack_slot_" + kind.itemId(), kind, true, (helper, player) -> {
                var backpack = new ItemStack(ModItems.NETHERITE_BACKPACK.get());
                player.getInventory().setItem(20, backpack);
                BackpackWrapper.fromStack(backpack).setContentsUuid(UUID.randomUUID());
                return new BackpackContainer(1, player,
                        new BackpackContext.Item(PlayerInventoryProvider.MAIN_INVENTORY, 20));
            });
        }
        plots.add("compat_remote_link", plot -> {
            network(plot);
            plot.test(helper -> {
                var player = player(helper);
                var upgrade = new ItemStack(SophisticatedCompat.UPGRADES.get(RemoteKind.DEPOSIT).get());
                player.setItemInHand(InteractionHand.MAIN_HAND, upgrade);
                var pos = helper.absolutePos(ACCESS_POINT);
                var hit = new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false);
                upgrade.useOn(new UseOnContext(player, InteractionHand.MAIN_HAND, hit));
                helper.check(upgrade.get(AEComponents.WIRELESS_LINK_TARGET) == null, "should only link while sneaking");
                player.setShiftKeyDown(true);
                upgrade.useOn(new UseOnContext(player, InteractionHand.MAIN_HAND, hit));
                helper.assertEquals(ACCESS_POINT, GlobalPos.of(helper.getLevel().dimension(), pos),
                        upgrade.get(AEComponents.WIRELESS_LINK_TARGET));
                helper.succeed();
            });
        });

        menu(plots, "terminal", RemoteKind.TERMINAL, (setup, container) -> {
            setup.put(Items.DIAMOND, 10);
            press(container);
            var helper = setup.helper();
            helper.check(setup.player().containerMenu instanceof MEStorageMenu, "should open the terminal");
            var terminal = (MEStorageMenu) setup.player().containerMenu;
            helper.check(terminal.stillValid(setup.player()), "the terminal should stay open");
            helper.assertEquals(CHEST, 10L, terminal.getHost().getInventory().getAvailableStacks()
                    .get(AEItemKey.of(Items.DIAMOND)));
            setup.storage().getUpgradeHandler().setStackInSlot(0, ItemStack.EMPTY);
            // As on the next tick of the player
            terminal.broadcastChanges();
            helper.check(!terminal.stillValid(setup.player()), "should close once the upgrade is taken out");
        });
        menu(plots, "crafting", RemoteKind.CRAFTING, (setup, container) -> {
            press(container);
            setup.helper().check(setup.player().containerMenu instanceof RemoteCraftingTermMenu,
                    "should open the crafting terminal");
        });
        menu(plots, "deposit_button", RemoteKind.DEPOSIT, (setup, container) -> {
            setup.store(Items.DIAMOND, 100);
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            press(container);
            setup.equal(100L, setup.stored(Items.DIAMOND));
            setup.equal(0L, setup.held(Items.DIAMOND));
        });

        inChest(plots, "deposit", RemoteKind.DEPOSIT, setup -> {
            setup.store(Items.DIAMOND, 200);
            setup.store(Items.DIRT, 10);
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            setup.upgrade().setSetting("auto", 1);
            setup.conserves(Items.DIAMOND, 200);
            setup.conserves(Items.DIRT, 10);
            setup.helper().succeedWhen(() -> {
                setup.equal(200L, setup.stored(Items.DIAMOND));
                setup.equal(10L, setup.held(Items.DIRT));
            });
        });
        inChest(plots, "restock", RemoteKind.RESTOCK, setup -> {
            setup.put(Items.DIAMOND, 500);
            setup.list(Items.DIAMOND);
            setup.upgrade().setSetting("amount0", 100);
            setup.upgrade().setSetting("auto", 1);
            setup.conserves(Items.DIAMOND, 500);
            // Late enough to notice if it does not stop at the chosen amount
            setup.helper().runAfterDelay(100, () -> {
                setup.equal(100L, setup.held(Items.DIAMOND));
                setup.helper().succeed();
            });
        });
        inChest(plots, "magnet", RemoteKind.MAGNET, setup -> {
            setup.list(Items.DIRT);
            setup.upgrade().getFilterLogic().setAllowList(false);
            var pos = Vec3.atBottomCenterOf(setup.helper().absolutePos(PLAYER));
            var diamonds = setup.drop(Items.DIAMOND, 30, pos);
            var dirt = setup.drop(Items.DIRT, 5, pos);
            setup.helper().succeedWhen(() -> {
                setup.equal(30L, setup.stored(Items.DIAMOND));
                setup.helper().check(!diamonds.isAlive(), "the picked up stack should be gone");
                setup.helper().check(dirt.isAlive(), "should leave what the filter blocks");
            });
        });
        inChest(plots, "smelting", RemoteKind.SMELTING, setup -> {
            setup.store(Items.RAW_IRON, 2);
            setup.put(Items.COAL, 5);
            setup.list(Items.RAW_IRON);
            setup.helper().onEachTick(() -> setup.equal(2L, setup.held(Items.RAW_IRON)
                    + setup.held(Items.IRON_INGOT) + setup.stored(Items.IRON_INGOT)));
            setup.helper().succeedWhen(() -> {
                setup.equal(2L, setup.stored(Items.IRON_INGOT));
                // One coal is enough for eight
                setup.equal(4L, setup.stored(Items.COAL));
            });
        });

        unavailable(plots, "broken_link", setup -> setup.upgrade().getUpgradeStack().set(
                AEComponents.WIRELESS_LINK_TARGET, GlobalPos.of(setup.helper().getLevel().dimension(),
                        setup.helper().absolutePos(ACCESS_POINT).offset(0, 1, 0))));
        unavailable(plots, "without_access_point",
                setup -> setup.helper().destroyBlock(ACCESS_POINT));
        unavailable(plots, "without_power", setup -> setup.helper().destroyBlock(POWER));

        backpackUpgrades(plots);
    }

    /** Without a network the upgrade leaves everything where it is. */
    private static void unavailable(TestPlotCollection plots, String name, Consumer<Setup> cut) {
        inChest(plots, name, RemoteKind.DEPOSIT, setup -> {
            cut.accept(setup);
            setup.store(Items.DIAMOND, 100);
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            setup.upgrade().setSetting("auto", 1);
            setup.helper().onEachTick(() -> setup.equal(100L, setup.held(Items.DIAMOND)));
            setup.helper().runAfterDelay(100, setup.helper()::succeed);
        });
    }

    private static void backpackUpgrades(TestPlotCollection plots) {
        inBackpack(plots, "backpack_out_of_range", RemoteKind.DEPOSIT, setup -> {
            setup.player().setPos(setup.player().position().add(500, 0, 0));
            setup.store(Items.DIAMOND, 100);
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            setup.upgrade().setSetting("auto", 1);
            setup.helper().onEachTick(() -> setup.equal(100L, setup.held(Items.DIAMOND)));
            setup.helper().runAfterDelay(100, setup.helper()::succeed);
        });
        inBackpack(plots, "backpack_deposit", RemoteKind.DEPOSIT, setup -> {
            setup.store(Items.DIAMOND, 200);
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            setup.upgrade().setSetting("auto", 1);
            setup.conserves(Items.DIAMOND, 200);
            setup.helper().succeedWhen(() -> setup.equal(200L, setup.stored(Items.DIAMOND)));
        });
        inBackpack(plots, "backpack_pickup", RemoteKind.PICKUP, setup -> {
            setup.list(Items.DIAMOND);
            setup.upgrade().getFilterLogic().setAllowList(true);
            var entity = setup.drop(Items.DIAMOND, 30, setup.player().position().add(0, 0, 1));
            // After the first tick of the backpack
            setup.helper().runAfterDelay(5, () -> {
                entity.playerTouch(setup.player());
                setup.equal(30L, setup.stored(Items.DIAMOND));
                setup.equal(0, setup.player().getInventory().countItem(Items.DIAMOND));
                setup.helper().check(!entity.isAlive() || entity.getItem().isEmpty(), "should be picked up once");
                setup.helper().succeed();
            });
        });
        inBackpack(plots, "backpack_refill", RemoteKind.REFILL, setup -> {
            setup.put(Items.TORCH, 200);
            setup.list(2, new ItemStack(Items.TORCH));
            setup.conserves(Items.TORCH, 200);
            setup.helper().succeedWhen(() -> {
                setup.equal(64, setup.player().getInventory().getItem(2).getCount());
                setup.equal(136L, setup.stored(Items.TORCH));
            });
        });
        inBackpack(plots, "backpack_feeding", RemoteKind.FEEDING, setup -> {
            setup.put(Items.BREAD, 10);
            setup.put(Items.ROTTEN_FLESH, 10);
            setup.upgrade().getFilterLogic().setAllowList(false);
            setup.player().getFoodData().setFoodLevel(14);
            setup.helper().succeedWhen(() -> {
                setup.equal(20, setup.player().getFoodData().getFoodLevel());
                setup.equal(8L, setup.stored(Items.BREAD));
                setup.equal(10L, setup.stored(Items.ROTTEN_FLESH));
            });
        });
        inBackpack(plots, "backpack_alchemy", RemoteKind.ALCHEMY, setup -> {
            var potion = PotionContents.createItemStack(Items.POTION, Potions.SWIFTNESS);
            setup.put(AEItemKey.of(potion), 3);
            setup.list(0, potion);
            // Long enough for a second one, which it must not drink
            setup.helper().runAfterDelay(120, () -> {
                setup.helper().check(setup.player().hasEffect(MobEffects.MOVEMENT_SPEED), "should have the effect");
                setup.equal(2L, setup.stored(AEItemKey.of(potion)));
                setup.equal(1L, setup.stored(Items.GLASS_BOTTLE)
                        + setup.player().getInventory().countItem(Items.GLASS_BOTTLE));
                setup.helper().succeed();
            });
        });
        pump(plots, "backpack_pump_to_network", false);
        pump(plots, "backpack_pump_from_network", true);
        inBackpack(plots, "backpack_xp_pump_store", RemoteKind.XP_PUMP, setup -> xpPump(setup, 20, 0));
        inBackpack(plots, "backpack_xp_pump_take", RemoteKind.XP_PUMP, setup -> xpPump(setup, 0, 1000));
    }

    private static void pump(TestPlotCollection plots, String name, boolean fromNetwork) {
        inBackpack(plots, name, RemoteKind.PUMP, setup -> {
            setup.storage().getUpgradeHandler().setStackInSlot(1, new ItemStack(ModItems.TANK_UPGRADE.get()));
            var water = AEFluidKey.of(Fluids.WATER);
            var tank = setup.storage().getFluidHandler().orElseThrow();
            // Adding an upgrade makes new wrappers for all of them
            var pump = setup.storage().getUpgradeHandler().getWrappersThatImplement(RemoteUpgradeWrapper.class)
                    .getFirst();
            pump.getFilterLogic().getFilterHandler().setStackInSlot(0, new ItemStack(Items.WATER_BUCKET));
            if (fromNetwork) {
                pump.setSetting("source", 1);
                setup.put(water, 3000);
            } else {
                setup.equal(3000, tank.fill(new FluidStack(Fluids.WATER, 3000), FluidAction.EXECUTE, true));
            }
            setup.helper().onEachTick(
                    () -> setup.equal(3000L, setup.stored(water) + tank.getFluidInTank(0).getAmount()));
            setup.helper().succeedWhen(() -> setup.equal(fromNetwork ? 0L : 3000L, setup.stored(water)));
        });
    }

    /** Keeps the player at level 10, with experience from or to the network. */
    private static void xpPump(Setup setup, int levels, int stored) {
        var key = ResourceType.XP.key();
        if (stored > 0) {
            setup.put(key, stored);
        }
        setup.player().giveExperienceLevels(levels);
        setup.upgrade().setSetting("direction", 1);
        long total = stored + XpHelper.getPlayerTotalExperience(setup.player());
        // Minecraft keeps the bar as a fraction, which can be off by one point
        Runnable conserved = () -> setup.helper().check(Math.abs(total - setup.stored(key)
                - XpHelper.getPlayerTotalExperience(setup.player())) <= 1, "should not gain or lose experience");
        setup.helper().onEachTick(conserved);
        // Several rounds, so the rounding would add up if it were kept
        setup.helper().runAfterDelay(200, () -> {
            conserved.run();
            setup.helper().check(Math.abs(XpHelper.getPlayerTotalExperience(setup.player())
                    - XpHelper.getExperienceForLevel(10)) <= 1, "should be at level 10");
            setup.helper().succeed();
        });
    }
}
