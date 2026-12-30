package appeng.compattest;

import java.util.List;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;

import appeng.api.config.Actionable;
import appeng.api.inventories.InternalInventory;
import appeng.api.inventories.ItemTransfer;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismHooks;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.machine.CapturedSpirit;
import appeng.integration.modules.occultism.machine.LampWardenBlockEntity;
import appeng.integration.modules.occultism.machine.LampWardenMenu;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity.Output;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity.Status;
import appeng.integration.modules.occultism.machine.SpiritMachineItem;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;
import appeng.integration.modules.occultism.machine.SpiritMachineMenu;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.SettingsFrom;

/**
 * The machines with a spirit in them, and the Lamp Warden. Both loaders run these.
 */
@TestPlotClass
public final class SpiritMachineTestPlots {
    private static final BlockPos MILL = BlockPos.ZERO;
    private static final Map<SpiritMachineKind, BlockPos> MACHINES = Map.of(
            SpiritMachineKind.MILL, MILL,
            SpiritMachineKind.CRYSTALLIZER, MILL.east(),
            SpiritMachineKind.FURNACE, MILL.south(),
            SpiritMachineKind.TRADER, MILL.west());
    private static final BlockPos WARDEN = BlockPos.ZERO;
    private static final BlockPos MINESHAFT = WARDEN.east();

    private SpiritMachineTestPlots() {
    }

    private static ResourceLocation occultism(String path) {
        return ResourceLocation.fromNamespaceAndPath("occultism", path);
    }

    private static Item item(String path) {
        return BuiltInRegistries.ITEM.getOptional(occultism(path)).orElseThrow();
    }

    private static AEItemKey key(String path) {
        return AEItemKey.of(item(path));
    }

    private static void network(PlotBuilder plot) {
        MACHINES.forEach((kind, pos) -> plot.block(pos, OccultismContent.SPIRIT_MACHINES.get(kind)));
        plot.creativeEnergyCell(MILL.below());
        drive(plot);
    }

    private static void drive(PlotBuilder plot) {
        plot.blockEntity(BlockPos.ZERO.north(), AEBlocks.DRIVE,
                drive -> drive.getInternalInventory().addItems(AEItems.ITEM_CELL_64K.stack()));
    }

    private static SpiritMachineBlockEntity get(PlotTestHelper helper, SpiritMachineKind kind) {
        return helper.getBlockEntity(MACHINES.get(kind));
    }

    private static ItemTransfer pipe(PlotTestHelper helper, SpiritMachineKind kind) {
        return InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(MACHINES.get(kind)),
                Direction.UP);
    }

    private static void waitForNetwork(PlotTestHelper helper) {
        for (var kind : SpiritMachineKind.values()) {
            helper.check(get(helper, kind).getMainNode().isActive(), "offline", MACHINES.get(kind));
        }
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(BlockPos.ZERO).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static void checkStored(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(BlockPos.ZERO, amount, stored(helper, what));
    }

    private static void store(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(BlockPos.ZERO, amount,
                helper.getGrid(BlockPos.ZERO).getStorageService().getInventory().insert(what,
                        amount, Actionable.MODULATE, new BaseActionSource()));
    }

    /**
     * The mill and the crystallizer would pass End Stone on forever.
     */
    @TestPlot("occultism_spirit_machines")
    public static void machines(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenIdle(5)
                .thenExecute(() -> {
                    var mill = get(helper, SpiritMachineKind.MILL);
                    helper.assertEquals(MILL, Status.NO_SPIRIT, mill.getStatus());
                    var endStone = new ItemStack(Items.END_STONE, 64);
                    helper.assertEquals(MILL, 64, pipe(helper, SpiritMachineKind.MILL).addItems(endStone).getCount());

                    var marid = CapturedSpirit.of(ChamberTier.MARID, "");
                    mill.setSpirit(marid);
                    get(helper, SpiritMachineKind.CRYSTALLIZER).setSpirit(marid);
                    helper.assertEquals(MILL, 8, mill.getItemsPerOperation());
                    // 200 ticks * 0.3 / 15
                    helper.assertEquals(MILL, 4, mill.getTicksPerOperation());
                    mill.getUpgrades().addItems(OccultismContent.CELERITY_CARD.stack());
                    helper.assertEquals(MILL, 1, mill.getTicksPerOperation());
                    mill.setSpirit(CapturedSpirit.of(ChamberTier.FOLIOT, ""));
                    helper.assertEquals(MILL, 7, mill.getTicksPerOperation());
                    mill.setSpirit(marid);

                    helper.check(pipe(helper, SpiritMachineKind.MILL).addItems(endStone).isEmpty(), "End Stone", MILL);
                    helper.assertEquals(MILL, 1,
                            pipe(helper, SpiritMachineKind.MILL).addItems(new ItemStack(Items.DIRT)).getCount());
                    helper.check(pipe(helper, SpiritMachineKind.MILL).removeItems(1, ItemStack.EMPTY, null).isEmpty(),
                            "extracted", MILL);

                    var furnace = get(helper, SpiritMachineKind.FURNACE);
                    furnace.setSpirit(CapturedSpirit.of(ChamberTier.FOLIOT, ""));
                    furnace.setOutputMode(Output.NETWORK);
                    furnace.getConfig().setStack(0, new GenericStack(AEItemKey.of(Items.RAW_IRON), 1));
                    store(helper, AEItemKey.of(Items.RAW_IRON), 100);

                    var trader = get(helper, SpiritMachineKind.TRADER);
                    trader.setSpirit(marid);
                    // The mill can use it too
                    trader.setOutputMode(Output.NETWORK);
                    trader.getConfig().setStack(3, new GenericStack(AEItemKey.of(Items.STONE), 1));
                    store(helper, AEItemKey.of(Items.STONE), 100);
                })
                .thenWaitUntil(() -> {
                    helper.assertEquals(MILL, 64L, get(helper, SpiritMachineKind.MILL).getProcessed());
                    helper.assertEquals(MILL, 64L, get(helper, SpiritMachineKind.CRYSTALLIZER).getProcessed());
                    checkStored(helper, AEItemKey.of(Items.END_STONE), 64);
                    checkStored(helper, AEItemKey.of(Items.IRON_INGOT), 100);
                })
                .thenExecute(() -> {
                    var trader = get(helper, SpiritMachineKind.TRADER);
                    helper.assertEquals(MILL, Status.WRONG_SPIRIT, trader.getStatus());
                    checkStored(helper, AEItemKey.of(Items.STONE), 100);
                    trader.setSpirit(CapturedSpirit.of(ChamberTier.FOLIOT, "occultism:trader_otherstone"));
                })
                .thenWaitUntil(() -> checkStored(helper, key("otherstone"), 200))
                .thenSucceed()).maxTicks(400);
    }

    /**
     * Turned off, with its output kept, and with everything full.
     */
    @TestPlot("occultism_spirit_machine_output")
    public static void output(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> waitForNetwork(helper))
                .thenExecute(() -> {
                    var furnace = get(helper, SpiritMachineKind.FURNACE);
                    furnace.setSpirit(CapturedSpirit.of(ChamberTier.MARID, ""));
                    furnace.getConfig().setStack(0, new GenericStack(AEItemKey.of(Items.COBBLESTONE), 1));
                    store(helper, AEItemKey.of(Items.COBBLESTONE), 1000);
                    furnace.setOutputMode(Output.KEEP);
                    furnace.setEnabled(false);
                })
                .thenIdle(20)
                .thenExecute(() -> {
                    var furnace = get(helper, SpiritMachineKind.FURNACE);
                    checkStored(helper, AEItemKey.of(Items.COBBLESTONE), 1000);
                    helper.assertEquals(MILL, Status.TURNED_OFF, furnace.getStatus());
                    helper.check(!pipe(helper, SpiritMachineKind.FURNACE).addItems(new ItemStack(Items.SAND)).isEmpty(),
                            "sand", MILL);
                    furnace.setEnabled(true);
                })
                .thenWaitUntil(() -> helper.assertEquals(MILL, Status.OUTPUT_FULL,
                        get(helper, SpiritMachineKind.FURNACE).getStatus()))
                .thenExecute(() -> {
                    var furnace = get(helper, SpiritMachineKind.FURNACE);
                    checkStored(helper, AEItemKey.of(Items.STONE), 0);

                    // Saved and broken with the whole lot
                    var registries = helper.getLevel().registryAccess();
                    var copy = new SpiritMachineBlockEntity(furnace.getType(), furnace.getBlockPos(),
                            furnace.getBlockState());
                    copy.setLevel(helper.getLevel());
                    copy.loadTag(furnace.saveWithoutMetadata(registries), registries);
                    helper.assertEquals(MILL, furnace.getSpirit(), copy.getSpirit());
                    helper.assertEquals(MILL, furnace.getProcessed(), copy.getProcessed());
                    helper.assertEquals(MILL, Output.KEEP, copy.getOutputMode());
                    var drops = new java.util.ArrayList<ItemStack>();
                    copy.addAdditionalDrops(helper.getLevel(), copy.getBlockPos(), drops);
                    helper.assertEquals(MILL, 1000 - (int) stored(helper, AEItemKey.of(Items.COBBLESTONE)),
                            drops.stream().mapToInt(ItemStack::getCount).sum());

                    helper.check(
                            pipe(helper, SpiritMachineKind.FURNACE).removeItems(64, ItemStack.EMPTY, null)
                                    .is(Items.STONE),
                            "nothing to extract", MILL);
                    // The mill has no spirit, so it goes to the network
                    furnace.setOutputMode(Output.MACHINES);
                })
                .thenWaitUntil(() -> checkStored(helper, AEItemKey.of(Items.STONE), 1000 - 64))
                .thenExecute(() -> {
                    var menu = new SpiritMachineMenu(SpiritMachineMenu.TYPE, 1,
                            helper.makeMockPlayer(GameType.SURVIVAL).getInventory(),
                            get(helper, SpiritMachineKind.FURNACE));
                    menu.setOutput(Output.NETWORK);
                    menu.setEnabled(false);
                    menu.broadcastChanges();
                    helper.check(!menu.enabled && menu.output == Output.NETWORK && menu.processed == 1000, "menu",
                            MILL);
                })
                .thenSucceed()).maxTicks(400);
    }

    @TestPlot("occultism_spirit_catching")
    public static void catching(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> {
            var level = helper.getLevel();
            var player = helper.makeMockPlayer(GameType.SURVIVAL);
            var other = helper.makeMockPlayer(GameType.SURVIVAL);
            var above = helper.absolutePos(MILL).above(2);
            var spirit = (TamableAnimal) BuiltInRegistries.ENTITY_TYPE.get(occultism("djinni")).create(level);
            var job = new CompoundTag();
            job.putString("factoryId", "occultism:trader_otherstone");
            var data = spirit.saveWithoutId(new CompoundTag());
            data.put("spiritJob", job);
            spirit.load(data);
            spirit.moveTo(above.getX() + 0.5, above.getY(), above.getZ() + 0.5);
            OccultismHooks.setSkin(spirit, 1);
            spirit.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DIAMOND, 3));
            spirit.setCustomName(net.minecraft.network.chat.Component.literal("Bob"));
            level.addFreshEntity(spirit);

            var machine = OccultismContent.SPIRIT_MACHINES.get(SpiritMachineKind.MILL);
            player.setItemInHand(InteractionHand.MAIN_HAND, machine.stack(2));
            SpiritMachineItem.catchSpirit(player, InteractionHand.MAIN_HAND, spirit);
            helper.check(spirit.isAlive(), "it was wild");
            spirit.tame(other);
            SpiritMachineItem.catchSpirit(player, InteractionHand.MAIN_HAND, spirit);
            helper.check(spirit.isAlive(), "it was not theirs");
            spirit.tame(player);
            helper.check(SpiritMachineItem.catchSpirit(player, InteractionHand.MAIN_HAND,
                    spirit) == InteractionResult.SUCCESS && spirit.isRemoved(), "not caught");
            var diamonds = level.getEntitiesOfClass(ItemEntity.class, helper.getBounds().inflate(2),
                    entity -> entity.getItem().is(Items.DIAMOND));
            helper.assertEquals(MILL, 3, diamonds.stream().mapToInt(entity -> entity.getItem().getCount()).sum());

            helper.assertEquals(MILL, 1, player.getMainHandItem().getCount());
            var filled = player.getInventory().items.stream()
                    .filter(stack -> stack.has(OccultismContent.CAPTURED_SPIRIT)).findFirst().orElseThrow();
            var captured = filled.get(OccultismContent.CAPTURED_SPIRIT);
            helper.check(
                    captured.name().equals("Bob") && captured.skin() == 1
                            && captured.job().equals("occultism:trader_otherstone")
                            && captured.getTier() == ChamberTier.DJINNI && !captured.data().contains("UUID"),
                    "" + captured);

            // Placed, broken, placed again and let go
            var mill = get(helper, SpiritMachineKind.MILL);
            mill.importSettings(SettingsFrom.DISMANTLE_ITEM, filled.getComponents(), null);
            helper.assertEquals(MILL, captured, mill.getSpirit());
            var drops = Block.getDrops(mill.getBlockState(), level, mill.getBlockPos(), mill);
            helper.check(drops.size() == 1
                    && captured.equals(drops.getFirst().get(OccultismContent.CAPTURED_SPIRIT)), "drops: " + drops);
            mill.releaseSpirit(player);
            helper.check(mill.getSpirit() == null, "still there", MILL);
            var free = level.getEntitiesOfClass(TamableAnimal.class, helper.getBounds().inflate(2));
            helper.check(free.size() == 1 && player.getUUID().equals(free.getFirst().getOwnerUUID())
                    && OccultismHooks.getJob(free.getFirst()).equals("occultism:trader_otherstone")
                    && free.getFirst().getMainHandItem().isEmpty(), "released: " + free);
            free.getFirst().discard();
            diamonds.forEach(ItemEntity::discard);
            helper.succeed();
        });
    }

    // The Lamp Warden

    private static ItemStack lamp(String kind, double wear) {
        var stack = new ItemStack(item(kind));
        stack.setDamageValue((int) (stack.getMaxDamage() * wear));
        return stack;
    }

    private static ItemStack getLamp(PlotTestHelper helper) {
        return OccultismHooks.getLamp(helper.getLevel().getBlockEntity(helper.absolutePos(MINESHAFT)));
    }

    private static void setLamp(PlotTestHelper helper, ItemStack lamp) {
        var mineshaft = helper.getLevel().getBlockEntity(helper.absolutePos(MINESHAFT));
        OccultismHooks.takeLamp(mineshaft);
        helper.check(lamp.isEmpty() || OccultismHooks.insertLamp(mineshaft, lamp).isEmpty(), "lamp", MINESHAFT);
    }

    private static void checkLamp(PlotTestHelper helper, String kind, boolean likeNew) {
        var lamp = getLamp(helper);
        helper.check(lamp.is(item(kind)) && lamp.getDamageValue() < lamp.getMaxDamage() * (likeNew ? 0.2 : 0.9),
                "lamp: " + lamp + " worn " + lamp.getDamageValue() + ", stored: "
                        + helper.getGrid(WARDEN).getStorageService().getInventory().getAvailableStacks().keySet(),
                MINESHAFT);
    }

    @TestPlot("occultism_lamp_warden")
    public static void lampWarden(PlotBuilder plot) {
        plot.blockState(WARDEN, OccultismContent.LAMP_WARDEN.block().defaultBlockState()
                .setValue(Ascension.PROPERTY, ChamberTier.AFRIT));
        plot.block(MINESHAFT, BuiltInRegistries.BLOCK.get(occultism("dimensional_mineshaft")));
        plot.creativeEnergyCell(WARDEN.below());
        drive(plot);
        plot.block(WARDEN.west(), AEBlocks.CRAFTING_STORAGE_64K);
        plot.block(WARDEN.west(2), AEBlocks.CRAFTING_ACCELERATOR);
        plot.block(WARDEN.south(), OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID));
        plot.test(helper -> {
            var marid = "miner_marid_master";
            var foliot = "miner_foliot_unspecialized";
            helper.startSequence()
                    .thenWaitUntil(() -> {
                        LampWardenBlockEntity warden = helper.getBlockEntity(WARDEN);
                        helper.check(warden.getMainNode().isActive(), "offline", WARDEN);
                    })
                    .thenExecute(() -> {
                        RitualChamberBlockEntity chamber = helper.getBlockEntity(WARDEN.south());
                        chamber.getUpgrades().addItems(OccultismContent.EPIPHANY_CARD.stack());
                        store(helper, AEItemKey.of(lamp(marid, 0.95)), 1);
                        store(helper, key(foliot), 1);
                    })
                    // The better one is as good as broken
                    .thenWaitUntil(() -> checkLamp(helper, foliot, true))
                    .thenExecute(() -> {
                        store(helper, key("miner_djinni_ores"), 1);
                        store(helper, key("miner_afrit_deeps"), 1);
                    })
                    .thenWaitUntil(() -> checkLamp(helper, "miner_afrit_deeps", true))
                    .thenWaitUntil(() -> checkStored(helper, key("miner_djinni_ores"), 1))
                    .thenExecute(() -> {
                        LampWardenBlockEntity warden = helper.getBlockEntity(WARDEN);
                        helper.assertEquals(WARDEN, 1L, warden.getSwaps());
                        helper.assertEquals(WARDEN, 0, warden.getOrdered());
                        warden.setUsingBest(false);
                        // It only takes another Afrit, and there is none
                        var named = lamp("miner_afrit_deeps", 0.95);
                        named.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME,
                                net.minecraft.network.chat.Component.literal("Mine"));
                        setLamp(helper, named);
                    })
                    .thenWaitUntil(() -> {
                        LampWardenBlockEntity warden = helper.getBlockEntity(WARDEN);
                        helper.assertEquals(WARDEN, 1, warden.getOrdered());
                        helper.check(getLamp(helper).isEmpty(), "lamp", MINESHAFT);
                        var menu = new LampWardenMenu(LampWardenMenu.TYPE, 1,
                                helper.makeMockPlayer(GameType.SURVIVAL).getInventory(), warden);
                        menu.broadcastChanges();
                        helper.check(menu.online && !menu.best && menu.lamps.list().size() == 1, "menu", WARDEN);
                    })
                    .thenExecute(() -> {
                        // What repairs one
                        store(helper, key("otherworld_essence"), 3);
                        store(helper, key("spirit_attuned_gem"), 1);
                    })
                    .thenWaitUntil(() -> {
                        checkLamp(helper, "miner_afrit_deeps", true);
                        helper.assertEquals(MINESHAFT, "Mine", getLamp(helper).getHoverName().getString());
                    })
                    .thenExecute(() -> {
                        LampWardenBlockEntity warden = helper.getBlockEntity(WARDEN);
                        helper.assertEquals(WARDEN, 0, warden.getOrdered());
                    })
                    .thenSucceed();
        }).maxTicks(900);
    }

    @TestPlot("occultism_spirit_machine_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(MILL, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            for (var id : List.of("spirit_mill", "spirit_furnace", "spirit_crystallizer", "spirit_trader",
                    "lamp_warden")) {
                var recipe = helper.getLevel().getRecipeManager().byKey(AppEng.makeId("occultism/" + id)).orElse(null);
                helper.check(recipe != null, "no recipe " + id);
                for (var ingredient : recipe.value().getIngredients()) {
                    helper.check(ingredient.isEmpty() || ingredient.getItems().length > 0
                            && !ingredient.getItems()[0].is(Items.BARRIER), "ingredient in " + id);
                }
            }
            helper.succeed();
        });
    }
}
