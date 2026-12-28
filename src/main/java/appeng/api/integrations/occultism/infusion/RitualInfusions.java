package appeng.api.integrations.occultism.infusion;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.IGrid;
import appeng.api.networking.energy.IEnergyService;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageHelper;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.AbstractGridBlockEntity;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.api.integrations.occultism.soul.OccultaeFakePlayer;
import appeng.api.integrations.occultism.soul.SoulCosts;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.soul.SoulPayments;
import appeng.api.integrations.occultism.soul.SoulSummons;
import com.klikli_dev.occultism.registry.OccultismEffects;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingGetProjectileEvent;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent.Pre;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent.Post;
import org.jetbrains.annotations.Nullable;

public final class RitualInfusions {
   static final int THIRD_EYE_TICKS = 300;
   @Nullable
   private static ItemStack networkArrow;

   private RitualInfusions() {
   }

   public static boolean link(ItemStack stack, AbstractGridBlockEntity machine) {
      RitualInfusion infusion = RitualInfusion.of(stack);
      if (infusion != null && infusion.needsLink() && machine.getLevel() != null) {
         stack.set(ModRegistry.INFUSION_LINK.get(), GlobalPos.of(machine.getLevel().dimension(), machine.getBlockPos()));
         return true;
      } else {
         return false;
      }
   }

   @Nullable
   public static IGrid linkedGrid(Level level, ItemStack stack) {
      GlobalPos link = (GlobalPos)stack.get(ModRegistry.INFUSION_LINK.get());
      return link != null
            && level instanceof ServerLevel server
            && link.dimension().equals(server.dimension())
            && server.isLoaded(link.pos())
            && server.getBlockEntity(link.pos()) instanceof AbstractGridBlockEntity machine
            && machine.isNodeActive()
            && machine.getActionableNode() != null
         ? machine.getActionableNode().getGrid()
         : null;
   }

   @SubscribeEvent(priority = EventPriority.HIGH)
   public static void onLinkClick(RightClickBlock event) {
      Player player = event.getEntity();
      ItemStack stack = event.getItemStack();
      RitualInfusion infusion = RitualInfusion.of(stack);
      if (player.isShiftKeyDown()
         && infusion != null
         && infusion.needsLink()
         && event.getLevel().getBlockEntity(event.getPos()) instanceof AbstractGridBlockEntity machine) {
         event.setCanceled(true);
         event.setCancellationResult(InteractionResult.SUCCESS);
         if (!event.getLevel().isClientSide() && link(stack, machine)) {
            BlockPos pos = event.getPos();
            player.displayClientMessage(
               Component.translatable(
                  "message.ae2.infusion.linked",
                  new Object[]{event.getLevel().getBlockState(pos).getBlock().getName(), pos.getX(), pos.getY(), pos.getZ()}
               ),
               true
            );
         }
      }
   }

   public static void deliverDrops(Player player, ItemStack tool, List<ItemEntity> drops) {
      if (RitualInfusion.has(tool, RitualInfusion.BOUND_TOOL)) {
         IGrid grid = linkedGrid(player.level(), tool);
         if (grid != null) {
            IActionSource source = IActionSource.ofPlayer(player);
            Iterator<ItemEntity> it = drops.iterator();

            while (it.hasNext()) {
               ItemStack stack = it.next().getItem();
               if (!stack.isEmpty()) {
                  long inserted = StorageHelper.poweredInsert(
                     grid.getEnergyService(), grid.getStorageService().getInventory(), AEItemKey.of(stack), stack.getCount(), source
                  );
                  if (inserted >= stack.getCount()) {
                     it.remove();
                  } else if (inserted > 0L) {
                     stack.shrink((int)inserted);
                  }
               }
            }
         }
      }
   }

   @SubscribeEvent(priority = EventPriority.LOW)
   public static void onBlockDrops(BlockDropsEvent event) {
      if (event.getBreaker() instanceof Player player && !OccultaeFakePlayer.is(player)) {
         deliverDrops(player, event.getTool(), event.getDrops());
      }
   }

   public static boolean reap(Player killer, ItemStack weapon, LivingEntity victim) {
      if (RitualInfusion.has(weapon, RitualInfusion.REAPING_BLADE) && SoulReliquaryBlockEntity.yieldsSoul(victim)) {
         IGrid grid = linkedGrid(killer.level(), weapon);
         if (grid == null) {
            return false;
         }

         double cost = SoulCosts.strike(victim.getType());
         IEnergyService energy = grid.getEnergyService();
         if (cost > 0.0 && energy.extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) < cost - 0.01) {
            return false;
         }

         SoulKey soul = SoulKey.of(victim.getType());
         if (grid.getStorageService().getInventory().insert(soul, 1L, Actionable.MODULATE, IActionSource.ofPlayer(killer)) < 1L) {
            return false;
         }

         energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
         SoulSummons.markSoulTaken(victim);
         if (killer.level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SOUL, victim.getX(), victim.getY() + victim.getBbHeight() / 2.0F, victim.getZ(), 6, 0.2, 0.3, 0.2, 0.02);
         }

         return true;
      } else {
         return false;
      }
   }

   public static int aegisSouls() {
      return (Integer)Config.INFUSION_AEGIS_SOULS.get();
   }

   public static boolean tryAegis(Player player, DamageSource source) {
      ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
      if (RitualInfusion.has(chest, RitualInfusion.SOUL_AEGIS) && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
         long now = player.level().getGameTime();
         if (now < (Long)chest.getOrDefault(ModRegistry.INFUSION_READY_AT.get(), 0L)) {
            return false;
         }

         IGrid grid = linkedGrid(player.level(), chest);
         if (grid != null && takeSouls(grid, aegisSouls(), IActionSource.ofPlayer(player))) {
            chest.set(ModRegistry.INFUSION_READY_AT.get(), now + ((Integer)Config.INFUSION_AEGIS_COOLDOWN.get()).intValue() * 20L);
            player.setHealth(1.0F);
            player.removeAllEffects();
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
            player.level().playSound(null, player.blockPosition(), (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), SoundSource.PLAYERS, 1.5F, 0.8F);
            if (player.level() instanceof ServerLevel server) {
               server.sendParticles(ParticleTypes.SOUL, player.getX(), player.getY() + 1.0, player.getZ(), 30, 0.4, 0.6, 0.4, 0.05);
            }

            player.displayClientMessage(
               Component.translatable("message.ae2.infusion.aegis_saved", new Object[]{aegisSouls()}).withStyle(ChatFormatting.AQUA), true
            );
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean takeSouls(IGrid grid, int count, IActionSource source) {
      return SoulPayments.take(grid, count, source, true);
   }

   @SubscribeEvent(priority = EventPriority.HIGH)
   public static void onDeath(LivingDeathEvent event) {
      LivingEntity victim = event.getEntity();
      if (!victim.level().isClientSide()) {
         if (victim instanceof Player player && tryAegis(player, event.getSource())) {
            event.setCanceled(true);
         }
      }
   }

   @SubscribeEvent(priority = EventPriority.LOWEST)
   public static void onDeathReap(LivingDeathEvent event) {
      LivingEntity victim = event.getEntity();
      if (!event.isCanceled() && !victim.level().isClientSide()) {
         if (event.getSource().getEntity() instanceof ServerPlayer killer && !OccultaeFakePlayer.is(killer)) {
            ItemStack weapon = event.getSource().getWeaponItem();
            reap(killer, weapon != null && !weapon.isEmpty() ? weapon : killer.getMainHandItem(), victim);
         }
      }
   }

   public static void tickThirdEye(Player player) {
      MobEffectInstance current = player.getEffect(OccultismEffects.THIRD_EYE);
      if (wearsThirdEyeHelm(player)) {
         if (current == null || current.getDuration() < 260) {
            player.addEffect(new MobEffectInstance(OccultismEffects.THIRD_EYE, 300, 0, true, false, false));
         }
      } else if (current != null && isFromHelm(current)) {
         player.removeEffect(OccultismEffects.THIRD_EYE);
      }
   }

   public static boolean wearsThirdEyeHelm(Player player) {
      return RitualInfusion.has(player.getItemBySlot(EquipmentSlot.HEAD), RitualInfusion.THIRD_EYE_HELM);
   }

   public static boolean isFromHelm(MobEffectInstance effect) {
      return effect.isAmbient() && !effect.showIcon() && effect.getDuration() <= 300;
   }

   @SubscribeEvent
   public static void onPlayerTick(Post event) {
      Player player = event.getEntity();
      if (!player.level().isClientSide() && player.tickCount % 20 == 0) {
         tickThirdEye(player);
      }
   }

   public static boolean wearsEtherealBoots(LivingEntity entity) {
      return RitualInfusion.has(entity.getItemBySlot(EquipmentSlot.FEET), RitualInfusion.ETHEREAL_BOOTS);
   }

   @SubscribeEvent
   public static void onFall(LivingFallEvent event) {
      if (wearsEtherealBoots(event.getEntity())) {
         event.setDamageMultiplier(0.0F);
      }
   }

   @SubscribeEvent(priority = EventPriority.LOW)
   public static void onGetProjectile(LivingGetProjectileEvent event) {
      ItemStack bow = event.getProjectileWeaponItemStack();
      if (event.getProjectileItemStack().isEmpty()
         && event.getEntity() instanceof Player player
         && bow.getItem() instanceof BowItem
         && RitualInfusion.has(bow, RitualInfusion.ANIMA_BOW)) {
         if (player.level().isClientSide()) {
            if (bow.has(ModRegistry.INFUSION_LINK.get())) {
               event.setProjectileItemStack(new ItemStack(Items.ARROW));
            }
         } else {
            IGrid grid = linkedGrid(player.level(), bow);
            if (grid != null && extractArrows(grid, player, Actionable.SIMULATE) == 1L) {
               networkArrow = new ItemStack(Items.ARROW);
               event.setProjectileItemStack(networkArrow);
            }
         }
      }
   }

   @SubscribeEvent
   public static void onArrowLoose(ArrowLooseEvent event) {
      Player player = event.getEntity();
      ItemStack bow = event.getBow();
      if (event.getLevel() instanceof ServerLevel level && RitualInfusion.has(bow, RitualInfusion.ANIMA_BOW)) {
         networkArrow = null;
         ItemStack ammo = player.getProjectile(bow);
         boolean fromNetwork = !ammo.isEmpty() && ammo == networkArrow;
         networkArrow = null;
         if (fromNetwork) {
            boolean free = player.hasInfiniteMaterials()
               || ammo.getItem() instanceof ArrowItem arrow && arrow.isInfinite(ammo, bow, player)
               || EnchantmentHelper.processAmmoUse(level, bow, ammo, 1) == 0;
            IGrid grid = linkedGrid(level, bow);
            if (!free && (grid == null || extractArrows(grid, player, Actionable.MODULATE) < 1L)) {
               event.setCanceled(true);
            }
         }
      }
   }

   private static long extractArrows(IGrid grid, Player player, Actionable mode) {
      return StorageHelper.poweredExtraction(
         grid.getEnergyService(), grid.getStorageService().getInventory(), AEItemKey.of(Items.ARROW), 1L, IActionSource.ofPlayer(player), mode
      );
   }

   public static ItemStack smeltingResult(ServerLevel level, ItemStack stack) {
      SingleRecipeInput input = new SingleRecipeInput(stack);
      return level.getRecipeManager()
         .getRecipeFor(RecipeType.SMELTING, input, level)
         .map(holder -> ((SmeltingRecipe)holder.value()).assemble(input, level.registryAccess()))
         .orElse(ItemStack.EMPTY);
   }

   public static void smeltDrops(ServerLevel level, ItemStack tool, List<ItemEntity> drops) {
      if (RitualInfusion.has(tool, RitualInfusion.SMELTING_TOOL)) {
         boolean smelted = false;

         for (ItemEntity drop : drops) {
            ItemStack stack = drop.getItem();
            ItemStack result = stack.isEmpty() ? ItemStack.EMPTY : smeltingResult(level, stack);
            if (!result.isEmpty()) {
               drop.setItem(result.copyWithCount(Math.min(result.getCount() * stack.getCount(), result.getMaxStackSize())));
               smelted = true;
            }
         }

         if (smelted) {
            ItemEntity first = drops.getFirst();
            level.sendParticles(ParticleTypes.FLAME, first.getX(), first.getY() + 0.2, first.getZ(), 6, 0.2, 0.2, 0.2, 0.01);
         }
      }
   }

   @SubscribeEvent
   public static void onBlockDropsSmelt(BlockDropsEvent event) {
      if (event.getBreaker() instanceof Player player && !OccultaeFakePlayer.is(player)) {
         smeltDrops(event.getLevel(), event.getTool(), event.getDrops());
      }
   }

   public static boolean wearsGatheringGreaves(Player player) {
      return RitualInfusion.has(player.getItemBySlot(EquipmentSlot.LEGS), RitualInfusion.GATHERING_GREAVES);
   }

   public static boolean gather(Player player, ItemEntity item) {
      ItemStack stack = item.getItem();
      if (!stack.isEmpty()
         && !player.isShiftKeyDown()
         && wearsGatheringGreaves(player)
         && !item.hasPickUpDelay()
         && (item.getTarget() == null || item.getTarget().equals(player.getUUID()))) {
         IGrid grid = linkedGrid(player.level(), player.getItemBySlot(EquipmentSlot.LEGS));
         if (grid == null) {
            return false;
         } else {
            int inserted = (int)StorageHelper.poweredInsert(
               grid.getEnergyService(), grid.getStorageService().getInventory(), AEItemKey.of(stack), stack.getCount(), IActionSource.ofPlayer(player)
            );
            if (inserted <= 0) {
               return false;
            } else {
               player.take(item, inserted);
               if (inserted >= stack.getCount()) {
                  item.discard();
                  return true;
               } else {
                  ItemStack rest = stack.copyWithCount(stack.getCount() - inserted);
                  item.setItem(rest);
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public static void onItemPickup(Pre event) {
      if (!event.getPlayer().level().isClientSide() && !OccultaeFakePlayer.is(event.getPlayer()) && gather(event.getPlayer(), event.getItemEntity())) {
         event.setCanPickup(TriState.FALSE);
      }
   }
}
