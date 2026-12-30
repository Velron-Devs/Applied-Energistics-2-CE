package appeng.compattest;

import java.util.List;
import java.util.UUID;

import com.klikli_dev.modonomicon.api.ModonomiconAPI;
import com.klikli_dev.occultism.common.blockentity.GoldenSacrificialBowlBlockEntity;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.mojang.authlib.GameProfile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarBlockEntity;
import appeng.integration.modules.occultism.chamber.ChamberRituals;
import appeng.integration.modules.occultism.infusion.InfusionRitual;
import appeng.integration.modules.occultism.infusion.RitualInfusion;
import appeng.integration.modules.occultism.infusion.RitualInfusions;
import appeng.me.helpers.BaseActionSource;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.util.Platform;

/**
 * Tests of the ritual infusions, with Occultism there.
 */
@TestPlotClass
public final class InfusionTestPlots {
    private static final BlockPos ALTAR = BlockPos.ZERO;
    private static final BlockPos FREE = ALTAR.west(2);
    private static final AEItemKey COBBLESTONE = AEItemKey.of(Items.COBBLESTONE);
    private static final AEItemKey ARROW = AEItemKey.of(Items.ARROW);

    private InfusionTestPlots() {
    }

    private static void network(PlotBuilder plot) {
        plot.block(ALTAR, OccultismContent.SOUL_ALTAR);
        plot.creativeEnergyCell(ALTAR.below());
        plot.blockEntity(ALTAR.east(), AEBlocks.DRIVE, drive -> {
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_1K.stack());
            drive.getInternalInventory().addItems(OccultismContent.CELLS.get("1k").stack());
        });
        plot.block(FREE.below(), Blocks.STONE);
    }

    private static boolean isOnline(PlotTestHelper helper) {
        return helper.<SoulAltarBlockEntity>getBlockEntity(ALTAR).getMainNode().isActive();
    }

    private static long stored(PlotTestHelper helper, AEKey what) {
        return helper.getGrid(ALTAR).getStorageService().getInventory().getAvailableStacks().get(what);
    }

    private static void store(PlotTestHelper helper, AEKey what, long amount) {
        helper.assertEquals(ALTAR, amount, helper.getGrid(ALTAR).getStorageService().getInventory().insert(what,
                amount, Actionable.MODULATE, new BaseActionSource()));
    }

    /**
     * One that things can happen to, unlike a fake player.
     */
    private static ServerPlayer player(PlotTestHelper helper) {
        var level = helper.getLevel();
        var player = new ServerPlayer(level.getServer(), level, new GameProfile(UUID.randomUUID(), "Infused"),
                ClientInformation.createDefault());
        // It ignores all packets
        player.connection = ((ServerPlayer) Platform.getFakePlayer(level, null)).connection;
        player.setGameMode(GameType.SURVIVAL);
        player.moveTo(helper.absolutePos(FREE).getCenter());
        // New players are safe for a while
        for (int i = 0; i < 60; i++) {
            player.tick();
        }
        return player;
    }

    private static ItemStack infused(PlotTestHelper helper, ServerPlayer player, RitualInfusion infusion,
            ItemStack stack, EquipmentSlot slot) {
        var result = infusion.applyTo(stack);
        player.setItemSlot(slot, result);
        player.setShiftKeyDown(true);
        var linked = RitualInfusions.link(player, result, helper.absolutePos(ALTAR));
        helper.check((linked != InteractionResult.PASS) == infusion.needsLink(), "linked: " + infusion);
        helper.check(RitualInfusions.link(player, result, helper.absolutePos(FREE.below())) == InteractionResult.PASS,
                "linked to stone");
        player.setShiftKeyDown(false);
        return result;
    }

    private static List<ItemEntity> drops(PlotTestHelper helper) {
        return helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                new AABB(helper.absolutePos(FREE)).inflate(1.5));
    }

    /**
     * What is on the ground, which is removed.
     */
    private static ItemStack takeDrop(PlotTestHelper helper) {
        var drops = drops(helper);
        helper.check(drops.size() <= 1, "drops: " + drops);
        if (drops.isEmpty()) {
            return ItemStack.EMPTY;
        }
        var stack = drops.getFirst().getItem().copy();
        drops.getFirst().discard();
        return stack;
    }

    @TestPlot("occultism_infusion_rituals")
    public static void rituals(PlotBuilder plot) {
        plot.block(FREE, BuiltInRegistries.BLOCK
                .get(ResourceLocation.fromNamespaceAndPath("occultism", "golden_sacrificial_bowl")));
        plot.test(helper -> {
            var level = helper.getLevel();
            var player = player(helper);
            var gear = java.util.Map.of(RitualInfusion.THIRD_EYE_HELM, Items.IRON_HELMET,
                    RitualInfusion.ETHEREAL_BOOTS, Items.IRON_BOOTS, RitualInfusion.BOUND_TOOL, Items.IRON_PICKAXE,
                    RitualInfusion.ANIMA_BOW, Items.BOW, RitualInfusion.REAPING_BLADE, Items.IRON_SWORD,
                    RitualInfusion.SMELTING_TOOL, Items.IRON_SHOVEL, RitualInfusion.SOUL_AEGIS,
                    Items.IRON_CHESTPLATE, RitualInfusion.GATHERING_GREAVES, Items.IRON_LEGGINGS);
            for (var infusion : RitualInfusion.values()) {
                var id = AppEng.makeId("occultism/infuse_" + infusion.getSerializedName());
                var recipe = (RitualRecipe) level.getRecipeManager().byKey(id).orElseThrow().value();
                helper.check(recipe.getRitual() instanceof InfusionRitual, "ritual of " + id);
                for (var ingredient : recipe.getIngredients()) {
                    helper.check(ingredient.getItems().length > 0 && !ingredient.getItems()[0].is(Items.BARRIER),
                            "missing ingredient of " + id);
                }
                helper.check(!ChamberRituals.get(level).getMaterials(recipe.getPentacleId(), level).isEmpty(),
                        "no pentacle: " + recipe.getPentacleId());
                var stack = new ItemStack(gear.get(infusion));
                helper.check(recipe.getActivationItem().test(stack), id + " doesn't take " + stack);

                stack.setDamageValue(7);
                stack.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.UNBREAKING), 2);
                GoldenSacrificialBowlBlockEntity bowl = helper.getBlockEntity(FREE);
                var input = stack.copy();
                recipe.getRitual().finish(level, bowl.getBlockPos(), bowl, player, input);
                helper.check(input.isEmpty(), "still there: " + input);
                var result = takeDrop(helper);
                helper.check(infusion.isOn(result) && result.is(stack.getItem()) && result.getDamageValue() == 7
                        && result.getEnchantments().equals(stack.getEnchantments()), id + " gives " + result);
                helper.check(!recipe.getRitual().isValid(level, bowl.getBlockPos(), bowl, player, result,
                        recipe.getIngredients()), "twice: " + id);
            }
            helper.succeed();
        });
    }

    /**
     * By hand in the circle, up to the ritual starting.
     */
    @TestPlot("occultism_infusion_by_hand")
    public static void byHand(PlotBuilder plot) {
        plot.block("[-6,6] -1 [-6,6]", Blocks.STONE);
        plot.block("[-6,6] 0 [-6,6]", Blocks.AIR);
        plot.test(helper -> {
            var level = helper.getLevel();
            var center = helper.absolutePos(ALTAR);
            var circle = ModonomiconAPI.get().getMultiblock(AppEng.makeId("anima_foliot"));
            circle.place(level, center, Rotation.NONE);
            helper.startSequence()
                    .thenIdle(2)
                    .thenExecute(() -> {
                        helper.check(circle.validate(level, center) != null, "circle not complete");
                        var player = player(helper);
                        var x = -2;
                        for (var ingredient : List.of(new ItemStack(Items.FEATHER), new ItemStack(Items.FEATHER),
                                new ItemStack(Items.PHANTOM_MEMBRANE), OccultismContent.SPIRIT_QUARTZ.stack())) {
                            var pos = center.offset(x, 0, 5);
                            level.setBlockAndUpdate(pos, BuiltInRegistries.BLOCK.get(ResourceLocation
                                    .fromNamespaceAndPath("occultism", "sacrificial_bowl")).defaultBlockState());
                            use(player, pos, ingredient);
                            x++;
                        }
                        use(player, center, RitualInfusion.ANIMA_BOW.applyTo(new ItemStack(Items.IRON_BOOTS)));
                        var bowl = (GoldenSacrificialBowlBlockEntity) level.getBlockEntity(center);
                        helper.check(bowl.getCurrentRitualRecipe() == null, "infused twice");
                        use(player, center, new ItemStack(Items.IRON_BOOTS));
                        helper.check(bowl.getCurrentRitualRecipe() != null && bowl.getCurrentRitualRecipe().id()
                                .equals(AppEng.makeId("occultism/infuse_ethereal_boots")),
                                "ritual: " + bowl.getCurrentRitualRecipe());
                    })
                    .thenSucceed();
        });
    }

    private static void use(ServerPlayer player, BlockPos pos, ItemStack stack) {
        player.setItemSlot(EquipmentSlot.MAINHAND, stack);
        var level = player.level();
        level.getBlockState(pos).useItemOn(stack, level, player, InteractionHand.MAIN_HAND,
                new BlockHitResult(pos.getCenter(), Direction.UP, pos, false));
    }

    @TestPlot("occultism_infused_tools")
    public static void tools(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(isOnline(helper), "offline", ALTAR))
                .thenExecute(() -> {
                    var level = helper.getLevel();
                    var player = player(helper);
                    var pos = helper.absolutePos(FREE);
                    var tool = infused(helper, player, RitualInfusion.BOUND_TOOL, new ItemStack(Items.IRON_PICKAXE),
                            EquipmentSlot.MAINHAND);
                    level.setBlockAndUpdate(pos, Blocks.STONE.defaultBlockState());
                    helper.check(player.gameMode.destroyBlock(pos), "not broken", FREE);
                    helper.assertEquals(ALTAR, 1L, stored(helper, COBBLESTONE));
                    helper.check(takeDrop(helper).isEmpty(), "dropped as well", FREE);
                    // Like any other pickaxe without its network
                    tool.remove(RitualInfusion.LINK);
                    level.setBlockAndUpdate(pos, Blocks.STONE.defaultBlockState());
                    helper.check(player.gameMode.destroyBlock(pos), "not broken", FREE);
                    helper.assertEquals(ALTAR, 1L, stored(helper, COBBLESTONE));
                    helper.check(takeDrop(helper).is(Items.COBBLESTONE), "not dropped", FREE);

                    infused(helper, player, RitualInfusion.SMELTING_TOOL, new ItemStack(Items.IRON_PICKAXE),
                            EquipmentSlot.MAINHAND);
                    level.setBlockAndUpdate(pos, Blocks.IRON_ORE.defaultBlockState());
                    helper.check(player.gameMode.destroyBlock(pos), "not broken", FREE);
                    helper.check(takeDrop(helper).is(Items.IRON_INGOT), "not smelted", FREE);
                    level.setBlockAndUpdate(pos, Blocks.DIRT.defaultBlockState());
                    helper.check(player.gameMode.destroyBlock(pos), "not broken", FREE);
                    helper.check(takeDrop(helper).is(Items.DIRT), "dirt", FREE);
                })
                .thenSucceed());
    }

    @TestPlot("occultism_infused_weapons")
    public static void weapons(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(isOnline(helper), "offline", ALTAR))
                .thenExecute(() -> {
                    var player = player(helper);
                    var zombie = MobSoulKey.of(EntityType.ZOMBIE);
                    infused(helper, player, RitualInfusion.REAPING_BLADE, new ItemStack(Items.IRON_SWORD),
                            EquipmentSlot.MAINHAND);
                    // Next to the altar, which must not take a second one
                    for (int i = 1; i <= 2; i++) {
                        var mob = (LivingEntity) helper.spawn(EntityType.ZOMBIE, i == 1 ? FREE : FREE.above(8));
                        mob.hurt(player.damageSources().playerAttack(player), 1000);
                        helper.check(mob.isDeadOrDying(), "alive");
                        mob.discard();
                        helper.assertEquals(ALTAR, (long) i, stored(helper, zombie));
                    }
                    drops(helper).forEach(ItemEntity::discard);

                    var bow = infused(helper, player, RitualInfusion.ANIMA_BOW, new ItemStack(Items.BOW),
                            EquipmentSlot.MAINHAND);
                    helper.check(player.getProjectile(bow).isEmpty(), "arrow from nowhere");
                    store(helper, ARROW, 2);
                    // Looking does not use them up
                    helper.check(player.getProjectile(bow).is(Items.ARROW), "no arrow");
                    helper.assertEquals(ALTAR, 2L, stored(helper, ARROW));
                    bow.releaseUsing(helper.getLevel(), player, bow.getUseDuration(player) - 20);
                    helper.assertEquals(ALTAR, 1L, stored(helper, ARROW));
                    var arrows = helper.getLevel().getEntitiesOfClass(AbstractArrow.class,
                            player.getBoundingBox().inflate(3));
                    helper.assertEquals(ALTAR, 1, arrows.size());
                    helper.check(arrows.getFirst().pickup == AbstractArrow.Pickup.ALLOWED, "not a real arrow");
                    arrows.forEach(AbstractArrow::discard);
                    // Its own go first
                    player.getInventory().setItem(5, new ItemStack(Items.ARROW));
                    bow.releaseUsing(helper.getLevel(), player, bow.getUseDuration(player) - 20);
                    helper.assertEquals(ALTAR, 1L, stored(helper, ARROW));
                    helper.check(player.getInventory().getItem(5).isEmpty(), "arrow kept");
                    helper.getLevel().getEntitiesOfClass(AbstractArrow.class, player.getBoundingBox().inflate(3))
                            .forEach(AbstractArrow::discard);
                })
                .thenSucceed());
    }

    @TestPlot("occultism_infused_armor")
    public static void armor(PlotBuilder plot) {
        network(plot);
        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> helper.check(isOnline(helper), "offline", ALTAR))
                .thenExecute(() -> {
                    var level = helper.getLevel();
                    var player = player(helper);

                    // Boots
                    helper.check(player.causeFallDamage(6, 1, level.damageSources().fall()), "no fall damage");
                    player.setHealth(20);
                    player.invulnerableTime = 0;
                    infused(helper, player, RitualInfusion.ETHEREAL_BOOTS, new ItemStack(Items.IRON_BOOTS),
                            EquipmentSlot.FEET);
                    player.causeFallDamage(60, 1, level.damageSources().fall());
                    helper.check(player.getHealth() == 20, "fell");

                    // Leggings
                    infused(helper, player, RitualInfusion.GATHERING_GREAVES, new ItemStack(Items.IRON_LEGGINGS),
                            EquipmentSlot.LEGS);
                    var center = helper.absolutePos(FREE).getCenter();
                    for (var sneaking : List.of(false, true)) {
                        player.setShiftKeyDown(sneaking);
                        var item = new ItemEntity(level, center.x, center.y, center.z,
                                new ItemStack(Items.COBBLESTONE, 5));
                        item.setPickUpDelay(10);
                        item.playerTouch(player);
                        helper.check(!item.isRemoved(), "picked up too early");
                        item.setNoPickUpDelay();
                        item.playerTouch(player);
                        helper.check(item.isRemoved(), "not picked up");
                        helper.assertEquals(ALTAR, 5L, stored(helper, COBBLESTONE));
                        helper.assertEquals(ALTAR, sneaking ? 5 : 0,
                                player.getInventory().countItem(Items.COBBLESTONE));
                    }
                    player.setShiftKeyDown(false);

                    // Chestplate
                    var souls = AEConfig.instance().getInfusionAegisSouls();
                    var aegis = infused(helper, player, RitualInfusion.SOUL_AEGIS,
                            new ItemStack(Items.IRON_CHESTPLATE), EquipmentSlot.CHEST);
                    var pig = MobSoulKey.of(EntityType.PIG);
                    var cow = MobSoulKey.of(EntityType.COW);
                    store(helper, pig, souls - 2);
                    helper.check(!RitualInfusions.saveFromDeath(player, level.damageSources().generic()),
                            "saved for too little");
                    helper.assertEquals(ALTAR, souls - 2L, stored(helper, pig));
                    store(helper, cow, 5);
                    player.invulnerableTime = 0;
                    player.hurt(level.damageSources().generic(), 1000);
                    helper.check(!player.isDeadOrDying() && player.getHealth() == 1
                            && player.hasEffect(MobEffects.REGENERATION), "not saved: " + player.getHealth());
                    helper.assertEquals(ALTAR, 0L, stored(helper, pig));
                    helper.assertEquals(ALTAR, 3L, stored(helper, cow));
                    store(helper, cow, 100);
                    helper.check(!RitualInfusions.saveFromDeath(player, level.damageSources().generic()),
                            "saved twice");
                    aegis.remove(RitualInfusion.READY_AT);
                    helper.check(!RitualInfusions.saveFromDeath(player, level.damageSources().genericKill()),
                            "saved from a command");
                    helper.assertEquals(ALTAR, 103L, stored(helper, cow));

                    // Helmet
                    var thirdEye = BuiltInRegistries.MOB_EFFECT
                            .getHolder(ResourceLocation.fromNamespaceAndPath("occultism", "third_eye")).orElseThrow();
                    player.tickCount = 20;
                    infused(helper, player, RitualInfusion.THIRD_EYE_HELM, new ItemStack(Items.IRON_HELMET),
                            EquipmentSlot.HEAD);
                    RitualInfusions.tick(player);
                    helper.check(player.hasEffect(thirdEye) && RitualInfusions.seesThroughHelm(player), "blind");
                    player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                    RitualInfusions.tick(player);
                    helper.check(!player.hasEffect(thirdEye), "still sees");
                    // The one of datura is left alone
                    player.addEffect(new MobEffectInstance(thirdEye, 100));
                    RitualInfusions.tick(player);
                    helper.check(player.hasEffect(thirdEye) && !RitualInfusions.seesThroughHelm(player), "datura");
                })
                .thenSucceed());
    }

    @TestPlot("occultism_solomonic_brass")
    public static void brass(PlotBuilder plot) {
        plot.block(ALTAR, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var level = helper.getLevel();
            var patterns = ChamberRituals.get(level).getRituals(AppEng.makeId("anima_marid"));
            helper.check(patterns.stream().filter(pattern -> pattern.getPrimaryOutput().what()
                    .equals(AEItemKey.of(OccultismContent.SOLOMONIC_BRASS))).count() == 1, "patterns: " + patterns);
            // Infusions depend on the item that is put in, so chambers don't do them
            helper.check(ChamberRituals.get(level).getRituals(AppEng.makeId("anima_foliot")).isEmpty(), "infusions");
            helper.succeed();
        });
    }
}
