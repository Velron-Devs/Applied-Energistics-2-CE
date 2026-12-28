package appeng.api.integrations.occultism.soul;

import appeng.api.integrations.occultism.chamber.ChamberMaterials;
import appeng.api.integrations.occultism.pattern.RitualCache;
import appeng.items.occult.SoulDesignatorItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;
import net.neoforged.neoforge.event.entity.living.MobSplitEvent;
import net.neoforged.neoforge.event.entity.living.LivingConversionEvent.Post;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.EntityInteract;

public final class SoulEvents {
   private SoulEvents() {
   }

   @SubscribeEvent
   public static void onLivingDrops(LivingDropsEvent event) {
      if (SoulSummons.isSoulSummoned(event.getEntity())) {
         event.setCanceled(true);
      }
   }

   @SubscribeEvent
   public static void onMobSplit(MobSplitEvent event) {
      event.getChildren().forEach(child -> SoulSummons.inherit(event.getParent(), child));
   }

   @SubscribeEvent
   public static void onConversion(Post event) {
      SoulSummons.inherit(event.getEntity(), event.getOutcome());
   }

   @SubscribeEvent
   public static void onExperienceDrop(LivingExperienceDropEvent event) {
      if (OccultaeFakePlayer.is(event.getAttackingPlayer()) || SoulSummons.isSoulSummoned(event.getEntity())) {
         event.setCanceled(true);
      }
   }

   @SubscribeEvent
   public static void onEntityInteract(EntityInteract event) {
      ItemStack stack = event.getItemStack();
      if (stack.getItem() instanceof SoulDesignatorItem && event.getTarget() instanceof LivingEntity target) {
         event.setCanceled(true);
         event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));
         if (!event.getLevel().isClientSide) {
            SoulDesignatorItem.designate(event.getEntity(), stack, target, event.getEntity().isShiftKeyDown());
         }
      }
   }

   @SubscribeEvent
   public static void onTagsUpdated(TagsUpdatedEvent event) {
      ChamberMaterials.clearCache();
      RitualCache.clear();
   }
}
