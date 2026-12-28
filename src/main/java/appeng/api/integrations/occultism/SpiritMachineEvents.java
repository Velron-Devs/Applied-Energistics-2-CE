package appeng.api.integrations.occultism;

import appeng.items.occult.SpiritMachineItem;

import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.EntityInteract;

public final class SpiritMachineEvents {
   private SpiritMachineEvents() {
   }

   @SubscribeEvent(priority = EventPriority.HIGH)
   public static void captureSpirit(EntityInteract event) {
      if (event.getTarget() instanceof SpiritEntity spirit
         && event.getItemStack().getItem() instanceof SpiritMachineItem
         && SpiritMachineItem.spiritOf(event.getItemStack()) == null) {
         if (event.getLevel().isClientSide) {
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
         } else {
            SpiritMachineItem.capture(event.getEntity(), event.getHand(), spirit);
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
         }
      }
   }
}
