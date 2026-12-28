package appeng.items.occult;

import appeng.block.occult.SpiritMachineBlock;
import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.Ascension;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class SpiritMachineItem extends BlockItem {
   public SpiritMachineItem(SpiritMachineBlock block, Properties properties) {
      super(block, properties);
   }

   @Nullable
   public static CapturedSpirit spiritOf(ItemStack stack) {
      return (CapturedSpirit)stack.get(ModRegistry.CAPTURED_SPIRIT.get());
   }

   public static ItemStack filled(ItemLike item, CapturedSpirit spirit) {
      ItemStack stack = new ItemStack(item);
      stack.set(ModRegistry.CAPTURED_SPIRIT.get(), spirit);
      return stack;
   }

   public static boolean capture(Player player, InteractionHand hand, SpiritEntity spirit) {
      ItemStack held = player.getItemInHand(hand);
      if (!(held.getItem() instanceof SpiritMachineItem)
         || spiritOf(held) != null
         || !CapturedSpirit.canCapture(spirit)
         || !(spirit.level() instanceof ServerLevel server && spirit.isAlive())) {
         return false;
      }

      if (spirit.isTame() && (player.getUUID().equals(spirit.getOwnerUUID()) || player.getAbilities().instabuild)) {
         for (int slot = 0; slot < spirit.getInventory().getSlots(); slot++) {
            ItemStack carried = spirit.getInventory().getStackInSlot(slot);
            if (!carried.isEmpty()) {
               spirit.spawnAtLocation(carried.copy());
               spirit.getInventory().setStackInSlot(slot, ItemStack.EMPTY);
            }
         }

         if (!spirit.getMainHandItem().isEmpty()) {
            spirit.spawnAtLocation(spirit.getMainHandItem().copy());
            spirit.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
         }

         CapturedSpirit captured = CapturedSpirit.of(spirit);
         Vec3 at = spirit.position();
         spirit.discard();
         ItemStack filled = filled(held.getItem(), captured);
         if (!player.getAbilities().instabuild) {
            held.shrink(1);
         }

         if (held.isEmpty()) {
            player.setItemInHand(hand, filled);
         } else if (!player.getInventory().add(filled)) {
            player.drop(filled, false);
         }

         server.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 0.9F, 1.4F);
         server.sendParticles(ParticleTypes.PORTAL, at.x, at.y + 0.8, at.z, 30, 0.3, 0.5, 0.3, 0.4);
         player.displayClientMessage(
            Component.translatable("message.ae2.mill.captured", new Object[]{captured.displayName()}).withStyle(ChatFormatting.GREEN), true
         );
         return true;
      } else {
         player.displayClientMessage(Component.translatable("message.ae2.mill.not_yours").withStyle(ChatFormatting.RED), true);
         return false;
      }
   }

   public static boolean release(ServerLevel level, CapturedSpirit spirit, Vec3 at, Player owner) {
      EntityType<?> type = spirit.entityType();
      if (type.create(level) instanceof SpiritEntity entity) {
         if (!spirit.data().isEmpty()) {
            entity.load(spirit.data().copy());
         }

         entity.moveTo(at.x, at.y, at.z, level.random.nextFloat() * 360.0F, 0.0F);
         if (!owner.getUUID().equals(entity.getOwnerUUID())) {
            entity.tame(owner);
         }

         entity.getEntityData().set(SpiritEntity.SKIN, spirit.skin());
         if (!spirit.name().isEmpty()) {
            entity.setCustomName(Component.literal(spirit.name()));
         }

         level.addFreshEntity(entity);
         level.sendParticles(ParticleTypes.PORTAL, at.x, at.y + 0.8, at.z, 30, 0.3, 0.5, 0.3, 0.4);
         return true;
      } else {
         return false;
      }
   }

   public boolean isFoil(ItemStack stack) {
      return spiritOf(stack) != null;
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
      super.appendHoverText(stack, context, tooltip, flag);
      CapturedSpirit spirit = spiritOf(stack);
      if (spirit == null) {
         tooltip.add(Component.translatable("item.ae2.spirit_mill.empty").withStyle(ChatFormatting.GRAY));
      } else {
         tooltip.add(
            Component.translatable("item.ae2.spirit_mill.captured", new Object[]{spirit.displayName(), Ascension.tierName(spirit.tier())})
               .withStyle(ChatFormatting.GRAY)
         );
         tooltip.add(Component.translatable("item.ae2.spirit_mill.release").withStyle(ChatFormatting.DARK_GRAY));
      }
   }
}
