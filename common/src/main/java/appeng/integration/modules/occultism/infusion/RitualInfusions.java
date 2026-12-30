package appeng.integration.modules.occultism.infusion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.GameRules;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageHelper;
import appeng.core.AEConfig;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSouls;
import appeng.integration.modules.occultism.OccultismText;
import appeng.me.helpers.IGridConnectedBlockEntity;
import appeng.me.helpers.PlayerSource;
import appeng.util.InteractionUtil;

/**
 * What the infused gear does. Called by mixins whether or not Occultism is there, so nothing here may need it.
 */
public final class RitualInfusions {
    private static final ResourceLocation THIRD_EYE = ResourceLocation.fromNamespaceAndPath("occultism", "third_eye");
    private static final int CHECK_TICKS = 20;
    private static final int SIGHT_TICKS = 300;
    // Night vision style effects blink when they are about to run out
    private static final int RENEW_TICKS = 260;

    /** Arrows shown to a bow, which the network still has. Stacks are compared by identity. */
    private static final Set<ItemStack> OFFERED_ARROWS = Collections.newSetFromMap(new WeakHashMap<>());

    private record Network(IGrid grid, IActionSource source) {
        long insert(AEKey what, long amount) {
            return StorageHelper.poweredInsert(grid.getEnergyService(), grid.getStorageService().getInventory(), what,
                    amount, source);
        }

        long extract(AEKey what, long amount, Actionable mode) {
            return StorageHelper.poweredExtraction(grid.getEnergyService(), grid.getStorageService().getInventory(),
                    what, amount, source, mode);
        }
    }

    private RitualInfusions() {
    }

    // Linking

    /**
     * Sneaking and using it on any machine of a network.
     */
    public static InteractionResult link(Player player, ItemStack stack, BlockPos pos) {
        var infusion = RitualInfusion.get(stack);
        var level = player.level();
        if (infusion == null || !infusion.needsLink() || player.isSpectator()
                || !InteractionUtil.isInAlternateUseMode(player)
                || !(level.getBlockEntity(pos) instanceof IGridConnectedBlockEntity)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            stack.set(RitualInfusion.LINK, GlobalPos.of(level.dimension(), pos.immutable()));
            player.displayClientMessage(OccultismText.InfusionLinked
                    .text(level.getBlockState(pos).getBlock().getName(), pos.getX(), pos.getY(), pos.getZ())
                    .withStyle(ChatFormatting.GREEN), true);
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.2F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Nullable
    private static Network getNetwork(Player player, ItemStack stack) {
        var link = stack.get(RitualInfusion.LINK);
        var level = player.level();
        if (link == null || !link.dimension().equals(level.dimension()) || !level.isLoaded(link.pos())
                || !(level.getBlockEntity(link.pos()) instanceof IGridConnectedBlockEntity machine)
                || !machine.getMainNode().isActive()) {
            return null;
        }
        return new Network(machine.getMainNode().getGrid(), new PlayerSource(player, machine));
    }

    // Tools

    /**
     * @return What is left to drop.
     */
    public static List<ItemStack> changeDrops(ServerLevel level, @Nullable Entity breaker, ItemStack tool,
            List<ItemStack> drops) {
        var infusion = RitualInfusion.get(tool);
        if (infusion == RitualInfusion.SMELTING_TOOL) {
            var smelted = new ArrayList<ItemStack>();
            drops.forEach(drop -> smelt(level, drop, smelted));
            return smelted;
        }
        if (infusion == RitualInfusion.BOUND_TOOL && breaker instanceof ServerPlayer player
                && level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS)) {
            var network = getNetwork(player, tool);
            if (network != null) {
                var left = new ArrayList<ItemStack>();
                for (var drop : drops) {
                    var inserted = drop.isEmpty() ? 0 : network.insert(AEItemKey.of(drop), drop.getCount());
                    if (inserted < drop.getCount()) {
                        left.add(drop.copyWithCount((int) (drop.getCount() - inserted)));
                    }
                }
                return left;
            }
        }
        return drops;
    }

    private static void smelt(ServerLevel level, ItemStack drop, List<ItemStack> smelted) {
        var input = new SingleRecipeInput(drop);
        var result = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
        if (result.isEmpty()) {
            smelted.add(drop);
            return;
        }
        for (var left = result.getCount() * drop.getCount(); left > 0; left -= result.getMaxStackSize()) {
            smelted.add(result.copyWithCount(Math.min(left, result.getMaxStackSize())));
        }
    }

    // Reaping Blade

    /**
     * Before the Soul Altars get to see the death, as there is only one soul.
     */
    public static void onDeath(LivingEntity mob, DamageSource source) {
        var weapon = source.getWeaponItem();
        if (weapon == null || !RitualInfusion.REAPING_BLADE.isOn(weapon)
                || !(source.getEntity() instanceof ServerPlayer player) || !MobSouls.canTakeSoul(mob)) {
            return;
        }
        var network = getNetwork(player, weapon);
        if (network == null) {
            return;
        }
        var soul = MobSoulKey.of(mob.getType());
        var storage = network.grid().getStorageService().getInventory();
        var energy = network.grid().getEnergyService();
        var cost = MobSouls.getHarvestCost(mob.getType());
        if (storage.insert(soul, 1, Actionable.SIMULATE, network.source()) < 1
                || energy.extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) < cost - 0.01) {
            return;
        }
        MobSouls.markTaken(mob);
        energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
        storage.insert(soul, 1, Actionable.MODULATE, network.source());
        player.serverLevel().sendParticles(ParticleTypes.SOUL, mob.getX(), mob.getY(0.5), mob.getZ(), 12, 0.3, 0.4,
                0.3, 0.02);
    }

    // Soul Aegis

    /**
     * Like a totem that is paid with souls.
     */
    public static boolean saveFromDeath(LivingEntity entity, DamageSource source) {
        var aegis = entity.getItemBySlot(EquipmentSlot.CHEST);
        if (!RitualInfusion.SOUL_AEGIS.isOn(aegis) || !(entity instanceof ServerPlayer player)
                || source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || aegis.getOrDefault(RitualInfusion.READY_AT, 0L) > player.level().getGameTime()) {
            return false;
        }
        var network = getNetwork(player, aegis);
        var souls = AEConfig.instance().getInfusionAegisSouls();
        if (network == null || !takeSouls(network, souls)) {
            return false;
        }
        aegis.set(RitualInfusion.READY_AT,
                player.level().getGameTime() + 20L * AEConfig.instance().getInfusionAegisCooldown());
        player.setHealth(1.0F);
        player.removeAllEffects();
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
        var level = player.serverLevel();
        level.sendParticles(ParticleTypes.SOUL, player.getX(), player.getY(0.5), player.getZ(), 40, 0.5, 0.8, 0.5,
                0.05);
        level.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0F, 0.8F);
        player.displayClientMessage(OccultismText.InfusionSaved.text(souls).withStyle(ChatFormatting.AQUA), true);
        return true;
    }

    /**
     * All or none, from the most plentiful on.
     */
    private static boolean takeSouls(Network network, long amount) {
        var storage = network.grid().getStorageService().getInventory();
        var stored = new ArrayList<MobSoulKey>();
        var available = storage.getAvailableStacks();
        for (var entry : available) {
            if (entry.getKey() instanceof MobSoulKey soul) {
                stored.add(soul);
            }
        }
        stored.sort(Comparator.comparingLong(available::get).reversed());

        var plan = new LinkedHashMap<MobSoulKey, Long>();
        var missing = amount;
        for (var soul : stored) {
            if (missing <= 0) {
                break;
            }
            var found = storage.extract(soul, missing, Actionable.SIMULATE, network.source());
            plan.put(soul, found);
            missing -= found;
        }
        if (missing > 0) {
            return false;
        }
        plan.forEach((soul, count) -> storage.extract(soul, count, Actionable.MODULATE, network.source()));
        return true;
    }

    // Third Eye Helm

    public static void tick(ServerPlayer player) {
        if (player.tickCount % CHECK_TICKS != 0) {
            return;
        }
        var worn = RitualInfusion.THIRD_EYE_HELM.isOn(player.getItemBySlot(EquipmentSlot.HEAD));
        var thirdEye = BuiltInRegistries.MOB_EFFECT.getHolder(THIRD_EYE).orElse(null);
        if (thirdEye == null) {
            return;
        }
        var current = player.getEffect(thirdEye);
        if (worn && (current == null || isFromHelm(current) && current.getDuration() < RENEW_TICKS)) {
            player.addEffect(new MobEffectInstance(thirdEye, SIGHT_TICKS, 0, true, false, false));
        } else if (!worn && current != null && isFromHelm(current)) {
            player.removeEffect(thirdEye);
        }
    }

    /**
     * The one of datura is shown, and has a purple filter.
     */
    public static boolean isFromHelm(MobEffectInstance effect) {
        return effect.getEffect().is(THIRD_EYE) && effect.isAmbient() && !effect.isVisible() && !effect.showIcon();
    }

    public static boolean hasThirdEye(LivingEntity entity) {
        return entity.getActiveEffects().stream().anyMatch(effect -> effect.getEffect().is(THIRD_EYE));
    }

    public static boolean seesThroughHelm(Player player) {
        return player.getActiveEffects().stream().anyMatch(RitualInfusions::isFromHelm);
    }

    // Ethereal Boots

    public static boolean ignoresFalls(LivingEntity entity) {
        return RitualInfusion.ETHEREAL_BOOTS.isOn(entity.getItemBySlot(EquipmentSlot.FEET));
    }

    // Anima Bow

    /**
     * An arrow of the network for a bow whose owner has none. It is only taken out once it is shot.
     */
    public static ItemStack findArrow(Player player, ItemStack bow, ItemStack found) {
        if (!found.isEmpty() || !RitualInfusion.ANIMA_BOW.isOn(bow)
                || !(bow.getItem() instanceof ProjectileWeaponItem weapon)) {
            return found;
        }
        var arrow = new ItemStack(Items.ARROW);
        if (!weapon.getAllSupportedProjectiles().test(arrow)) {
            return found;
        }
        if (player.level().isClientSide()) {
            // Only the server knows if there are any
            return bow.has(RitualInfusion.LINK) ? arrow : found;
        }
        var network = getNetwork(player, bow);
        if (network == null || network.extract(AEItemKey.of(arrow), 1, Actionable.SIMULATE) < 1) {
            return found;
        }
        OFFERED_ARROWS.add(arrow);
        return arrow;
    }

    /**
     * @param ammo What was drawn from, which is empty now unless the shot was free.
     * @return What is shot.
     */
    public static List<ItemStack> payArrow(LivingEntity shooter, ItemStack bow, ItemStack ammo, List<ItemStack> shot) {
        if (shooter.level().isClientSide() || !OFFERED_ARROWS.remove(ammo) || !ammo.isEmpty()
                || !(shooter instanceof Player player)) {
            return shot;
        }
        var network = getNetwork(player, bow);
        return network != null && network.extract(AEItemKey.of(Items.ARROW), 1, Actionable.MODULATE) == 1 ? shot
                : List.of();
    }

    // Gathering Greaves

    /**
     * For an item that the player is allowed to pick up.
     *
     * @return True if nothing is left of it.
     */
    public static boolean pickUp(ServerPlayer player, ItemEntity entity) {
        var greaves = player.getItemBySlot(EquipmentSlot.LEGS);
        var stack = entity.getItem();
        if (!RitualInfusion.GATHERING_GREAVES.isOn(greaves) || player.isShiftKeyDown() || stack.isEmpty()) {
            return false;
        }
        var network = getNetwork(player, greaves);
        var inserted = network == null ? 0 : (int) network.insert(AEItemKey.of(stack), stack.getCount());
        if (inserted <= 0) {
            return false;
        }
        player.take(entity, inserted);
        if (inserted >= stack.getCount()) {
            entity.discard();
            return true;
        }
        entity.setItem(stack.copyWithCount(stack.getCount() - inserted));
        return false;
    }
}
