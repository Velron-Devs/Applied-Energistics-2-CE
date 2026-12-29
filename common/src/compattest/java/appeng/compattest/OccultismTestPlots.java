package appeng.compattest;

import java.util.List;

import com.klikli_dev.occultism.registry.OccultismItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.GameType;

import appeng.api.config.Actionable;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageCells;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarBlockEntity;
import appeng.integration.modules.occultism.SoulAltarMenu;
import appeng.me.helpers.BaseActionSource;
import appeng.resourcecells.ResourceType;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.SettingsFrom;

/**
 * Souls of mobs, their cells and the Soul Altar. Both loaders run these, each with its version of Occultism.
 */
@TestPlotClass
public final class OccultismTestPlots {
    private static final BlockPos ALTAR = BlockPos.ZERO;
    private static final MobSoulKey PIG = MobSoulKey.of(EntityType.PIG);
    private static final MobSoulKey ZOMBIE = MobSoulKey.of(EntityType.ZOMBIE);

    private OccultismTestPlots() {
    }

    private static void altar(PlotBuilder plot) {
        plot.creativeEnergyCell(ALTAR.below());
        plot.blockEntity(ALTAR.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(OccultismContent.CELLS.get("1k").stack());
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_1K.stack());
        });
        plot.block(ALTAR, OccultismContent.SOUL_ALTAR);
        plot.block("[-2,8] -2 [-2,2]", AEBlocks.SKY_STONE_BLOCK);
    }

    private static SoulAltarBlockEntity getAltar(PlotTestHelper helper) {
        return helper.getBlockEntity(ALTAR);
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(ALTAR).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static void assertStored(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(ALTAR, what + ": " + amount, what + ": " + stored(helper, what));
    }

    private static <T extends LivingEntity> T spawn(PlotTestHelper helper, EntityType<T> type, BlockPos pos) {
        var mob = type.create(helper.getLevel());
        var center = helper.absolutePos(pos).getBottomCenter();
        mob.moveTo(center.x, center.y, center.z);
        mob.setNoGravity(true);
        helper.getLevel().addFreshEntity(mob);
        return mob;
    }

    private static void kill(PlotTestHelper helper, EntityType<? extends LivingEntity> type, BlockPos pos) {
        var mob = spawn(helper, type, pos);
        mob.kill();
        // A second death gives nothing
        mob.die(helper.getLevel().damageSources().generic());
        mob.discard();
    }

    private static ItemStack soulGem(EntityType<?> type) {
        var data = new CompoundTag();
        data.putString("id", EntityType.getKey(type).toString());
        var gem = new ItemStack(OccultismItems.SOUL_GEM_ITEM.get());
        gem.set(DataComponents.ENTITY_DATA, CustomData.of(data));
        return gem;
    }

    @TestPlot("occultism_soul_altar")
    public static void harvest(PlotBuilder plot) {
        altar(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(getAltar(helper).getMainNode().isActive(), "offline", ALTAR))
                .thenExecute(() -> {
                    var altar = getAltar(helper);
                    helper.assertEquals(ALTAR, 150.0, altar.getEnergyCost(EntityType.PIG));
                    kill(helper, EntityType.PIG, ALTAR.above(2));
                    assertStored(helper, PIG, 1);

                    // Out of range until it has a card
                    var far = ALTAR.east(6);
                    kill(helper, EntityType.PIG, far);
                    assertStored(helper, PIG, 1);
                    altar.getUpgrades().addItems(OccultismContent.RANGE_CARD.stack());
                    helper.assertEquals(ALTAR, 6, altar.getRadius());
                    kill(helper, EntityType.PIG, far);
                    assertStored(helper, PIG, 2);

                    altar.getUpgrades().addItems(OccultismContent.AMPLIFIER_CARD.stack());
                    helper.assertEquals(ALTAR, 450.0, altar.getEnergyCost(EntityType.PIG));
                    kill(helper, EntityType.PIG, far);
                    assertStored(helper, PIG, 4);
                    helper.assertEquals(ALTAR, 4L, altar.getHarvested());

                    kill(helper, EntityType.WITHER, ALTAR.above(2));
                    assertStored(helper, MobSoulKey.of(EntityType.WITHER), 0);
                    kill(helper, EntityType.ARMOR_STAND, ALTAR.above(2));
                    assertStored(helper, MobSoulKey.of(EntityType.ARMOR_STAND), 0);
                })
                .thenSucceed());
    }

    @TestPlot("occultism_soul_altar_filter")
    public static void filter(PlotBuilder plot) {
        altar(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(getAltar(helper).getMainNode().isActive(), "offline", ALTAR))
                .thenExecute(() -> {
                    var altar = getAltar(helper);
                    var player = helper.makeMockPlayer(GameType.SURVIVAL);
                    var menu = new SoulAltarMenu(SoulAltarMenu.TYPE, 1, player.getInventory(), altar);
                    var slots = menu.getSlots(appeng.menu.SlotSemantics.CONFIG);
                    helper.assertEquals(ALTAR, SoulAltarBlockEntity.FILTER_SLOTS, slots.size());

                    // Eggs and Soul Gems stand for their mob, other items don't work
                    slots.get(0).set(new ItemStack(Items.PIG_SPAWN_EGG));
                    slots.get(1).set(soulGem(EntityType.ZOMBIE));
                    slots.get(2).set(new ItemStack(Items.STONE));
                    slots.get(3).set(new ItemStack(Items.WITHER_SPAWN_EGG));
                    var config = altar.getConfig();
                    helper.assertEquals(ALTAR, PIG, config.getKey(0));
                    helper.assertEquals(ALTAR, ZOMBIE, config.getKey(1));
                    helper.check(config.getKey(2) == null && config.getKey(3) == null, "not a mob with a soul", ALTAR);

                    helper.check(altar.passesFilter(EntityType.PIG), "whitelisted", ALTAR);
                    helper.check(!altar.passesFilter(EntityType.COW), "not whitelisted", ALTAR);
                    altar.setBlacklist(true);
                    helper.check(!altar.passesFilter(EntityType.PIG), "blacklisted", ALTAR);
                    helper.check(altar.passesFilter(EntityType.COW), "not blacklisted", ALTAR);
                    kill(helper, EntityType.PIG, ALTAR.above(2));
                    kill(helper, EntityType.COW, ALTAR.above(2));
                    assertStored(helper, PIG, 0);
                    assertStored(helper, MobSoulKey.of(EntityType.COW), 1);

                    altar.setTagFilter("minecraft:undead & !zombies");
                    helper.check(!altar.passesFilter(EntityType.SKELETON), "tag", ALTAR);
                    helper.check(altar.passesFilter(EntityType.HUSK), "excluded tag", ALTAR);
                    altar.setTagFilter("minecraft:undead &");
                    helper.check(!altar.passesFilter(EntityType.HUSK), "malformed", ALTAR);
                    altar.setTagFilter("minecraft:undead");

                    // The memory card copies all of it
                    var settings = altar.exportSettings(SettingsFrom.MEMORY_CARD, player);
                    config.clear();
                    altar.setBlacklist(false);
                    altar.setTagFilter("");
                    helper.check(altar.passesFilter(EntityType.COW), "empty filter", ALTAR);
                    altar.importSettings(SettingsFrom.MEMORY_CARD, settings, player);
                    helper.check(altar.isBlacklist() && altar.getTagFilter().equals("minecraft:undead")
                            && PIG.equals(config.getKey(0)), "memory card", ALTAR);
                })
                .thenSucceed());
    }

    /**
     * Clicking it with a Soul Gem, or piping one in.
     */
    @TestPlot("occultism_soul_gems")
    public static void soulGems(PlotBuilder plot) {
        altar(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(getAltar(helper).getMainNode().isActive(), "offline", ALTAR))
                .thenExecute(() -> {
                    var empty = new ItemStack(OccultismItems.SOUL_GEM_ITEM.get());
                    var player = helper.makeMockPlayer(GameType.SURVIVAL);
                    player.setItemInHand(InteractionHand.MAIN_HAND, soulGem(EntityType.PIG));
                    helper.useBlock(ALTAR, player);
                    assertStored(helper, PIG, 1);
                    helper.check(ItemStack.matches(empty, player.getMainHandItem()),
                            "in hand: " + player.getMainHandItem(), ALTAR);

                    // What hoppers and pipes see on each loader
                    var pipe = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(ALTAR), null);
                    var gem = soulGem(EntityType.PIG);
                    helper.check(pipe.simulateAdd(gem).isEmpty(), "simulated", ALTAR);
                    assertStored(helper, PIG, 1);
                    helper.check(pipe.addItems(gem).isEmpty(), "inserted", ALTAR);
                    assertStored(helper, PIG, 2);
                    assertStored(helper, AEItemKey.of(empty), 1);
                    helper.check(pipe.addItems(empty).getCount() == 1, "empty gem", ALTAR);

                    // Without room it stays outside
                    helper.<appeng.blockentity.storage.DriveBlockEntity>getBlockEntity(ALTAR.east())
                            .getInternalInventory().setItemDirect(0, ItemStack.EMPTY);
                })
                .thenExecuteAfter(5, () -> {
                    var gem = soulGem(EntityType.PIG);
                    helper.check(InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(ALTAR), null)
                            .addItems(gem).getCount() == 1, "no room", ALTAR);
                    var mob = spawn(helper, EntityType.PIG, ALTAR.above(2));
                    mob.kill();
                    helper.check(!mob.getTags().contains("ae2.soul_taken"), "soul lost", ALTAR);
                })
                .thenSucceed());
    }

    /**
     * Mobs that never finish dying are removed, for their soul.
     */
    @TestPlot("occultism_stuck_mobs")
    public static void stuckMobs(PlotBuilder plot) {
        altar(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(getAltar(helper).getMainNode().isActive(), "offline", ALTAR))
                .thenExecute(() -> {
                    var pig = spawn(helper, EntityType.PIG, ALTAR.above(2));
                    pig.deathTime = -100000;
                    pig.setHealth(0);
                })
                .thenExecuteAfter(60, () -> assertStored(helper, PIG, 0))
                .thenWaitUntil(() -> assertStored(helper, PIG, 1))
                .thenSucceed()).maxTicks(300);
    }

    @TestPlot("occultism_soul_cells")
    public static void cells(PlotBuilder plot) {
        plot.block(ALTAR, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            helper.check(OccultismCompat.isActive(), "not active");
            var registries = helper.getLevel().registryAccess();
            helper.assertEquals(ALTAR, PIG, AEKey.fromTagGeneric(registries, PIG.toTagGeneric(registries)));
            helper.assertEquals(ALTAR, PIG, AEKey.CODEC.encodeStart(NbtOps.INSTANCE, PIG)
                    .flatMap(tag -> AEKey.CODEC.parse(NbtOps.INSTANCE, tag)).getOrThrow());

            for (var cell : OccultismContent.CELLS.values()) {
                var stack = cell.stack();
                var storage = StorageCells.getCellInventory(stack, null);
                helper.check(storage != null, "no cell: " + cell.id());
                var source = new BaseActionSource();
                // The souls of Industrial Foregoing Souls are something else
                helper.assertEquals(ALTAR, 0L,
                        storage.insert(ResourceType.SOUL.key(), 1, Actionable.MODULATE, source));
                helper.assertEquals(ALTAR, 100L, storage.insert(PIG, 100, Actionable.MODULATE, source));
                helper.assertEquals(ALTAR, 1L, storage.insert(ZOMBIE, 1, Actionable.MODULATE, source));
                storage.persist();
                var types = StorageCells.getCellInventory(stack, null).getAvailableStacks();
                helper.check(types.get(PIG) == 100 && types.get(ZOMBIE) == 1, "stored: " + types);
                helper.assertEquals(ALTAR, 1, Upgrades.getMaxInstallable(AEItems.VOID_CARD, cell));
            }
            helper.succeed();
        });
    }

    @TestPlot("occultism_recipes")
    public static void recipes(PlotBuilder plot) {
        plot.block(ALTAR, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var recipes = helper.getLevel().getRecipeManager();
            for (var id : List.of("soul_reliquary", "reliquary_card_range", "reliquary_card_amplifier",
                    "soul_designator", "mob_soul_storage_cell_1k", "mob_soul_storage_cell_4k",
                    "mob_soul_storage_cell_16k", "mob_soul_storage_cell_64k", "chalk_anima", "chalk_anima_impure",
                    "spirit_quartz", "anima_press_copy", "printed_anima_circuit", "anima_processor",
                    "craft_anima_alloy", "craft_anima_press")) {
                var recipe = recipes.byKey(AppEng.makeId("occultism/" + id)).orElse(null);
                helper.check(recipe != null, "no recipe " + id);
                for (var ingredient : recipe.value().getIngredients()) {
                    // NeoForge turns an empty tag into a barrier
                    var items = ingredient.getItems();
                    helper.check(ingredient.isEmpty() || items.length > 0 && !items[0].is(Items.BARRIER),
                            "missing ingredient in " + id);
                }
                var result = recipe.value().getResultItem(helper.getLevel().registryAccess());
                helper.check(BuiltInRegistries.ITEM.getKey(result.getItem()).getNamespace().equals("ae2"),
                        id + " gives " + result);
            }
            helper.check(EntityType.COW.is(net.minecraft.tags.TagKey.create(
                    net.minecraft.core.registries.Registries.ENTITY_TYPE, AppEng.makeId("anima_donors"))), "donors");
            helper.succeed();
        });
    }
}
