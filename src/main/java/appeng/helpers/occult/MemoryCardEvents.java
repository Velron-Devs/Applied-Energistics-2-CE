package appeng.helpers.occult;

import appeng.api.implementations.items.IMemoryCard;
import appeng.util.InteractionUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;

public final class MemoryCardEvents {
   private MemoryCardEvents() {
   }

   @SubscribeEvent(priority = EventPriority.HIGH)
   public static void useMemoryCard(RightClickBlock event) {
      Player holder = event.getEntity();
      ItemStack card = event.getItemStack();
      if (event.getHand() == InteractionHand.OFF_HAND) {
         if (holder.getMainHandItem().getItem() instanceof IMemoryCard) {
            return;
         }
      } else if (!(card.getItem() instanceof IMemoryCard)) {
         card = holder.getOffhandItem();
      }

      Level level = event.getLevel();
      if (card.getItem() instanceof IMemoryCard memoryCard && level.getBlockEntity(event.getPos()) instanceof MemoryCardConfigurable target) {
         event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
         event.setCanceled(true);
         if (!level.isClientSide) {
            Player player = event.getEntity();
            memoryCard.notifyUser(
               player,
               MemoryCardSupport.use(
                  card,
                  target,
                  level.getBlockState(event.getPos()).getBlock().getName(),
                  player,
                  InteractionUtil.isInAlternateUseMode(player),
                  level.registryAccess()
               )
            );
         }
      }
   }
}
