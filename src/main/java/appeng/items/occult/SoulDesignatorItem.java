package appeng.items.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.blockentity.occult.SummonerBlockEntity;
import appeng.menu.occult.SoulReliquaryMenu;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public class SoulDesignatorItem extends Item {
   public SoulDesignatorItem(Properties properties) {
      super(properties);
   }

   public InteractionResult useOn(UseOnContext context) {
      Player player = context.getPlayer();
      Level level = context.getLevel();
      BlockPos pos = context.getClickedPos();
      BlockEntity target = level.getBlockEntity(pos);
      boolean anchor = level.getBlockState(pos).is((Block)ModRegistry.SUMMON_ANCHOR.get());
      if (player != null && player.isShiftKeyDown() && (target instanceof SoulReliquaryBlockEntity || target instanceof SummonerBlockEntity || anchor)) {
         if (!level.isClientSide) {
            ItemStack stack = context.getItemInHand();
            if (target instanceof SoulReliquaryBlockEntity) {
               stack.set(ModRegistry.LINKED_RELIQUARY.get(), GlobalPos.of(level.dimension(), pos));
               player.displayClientMessage(
                  Component.translatable("message.ae2.designator.linked", new Object[]{pos.getX(), pos.getY(), pos.getZ()}).withStyle(ChatFormatting.AQUA),
                  true
               );
               level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.2F);
            } else if (target instanceof SummonerBlockEntity) {
               stack.set(ModRegistry.LINKED_SUMMONER.get(), GlobalPos.of(level.dimension(), pos));
               player.displayClientMessage(
                  Component.translatable("message.ae2.designator.summoner_linked", new Object[]{pos.getX(), pos.getY(), pos.getZ()})
                     .withStyle(ChatFormatting.AQUA),
                  true
               );
               level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.1F);
            } else {
               pointAnchor(player, stack, pos);
            }
         }

         return InteractionResult.sidedSuccess(level.isClientSide);
      } else {
         return InteractionResult.PASS;
      }
   }

   public static boolean pointAnchor(Player player, ItemStack stack, BlockPos anchor) {
      SummonerBlockEntity summoner = linkedSummoner(player, stack);
      if (summoner == null) {
         return false;
      }

      if (anchor.equals(summoner.selectedAnchor())) {
         summoner.unlinkAnchor(anchor);
         player.displayClientMessage(Component.translatable("message.ae2.designator.anchor_cleared").withStyle(ChatFormatting.GOLD), true);
      } else {
         if (!summoner.anchorsUnlocked()) {
            player.displayClientMessage(Component.translatable("message.ae2.designator.anchor_needs_afrit").withStyle(ChatFormatting.RED), true);
            return false;
         }

         if (!summoner.linkAnchor(anchor)) {
            player.displayClientMessage(Component.translatable("message.ae2.designator.anchor_full", new Object[]{16}).withStyle(ChatFormatting.RED), true);
            return false;
         }

         player.displayClientMessage(
            Component.translatable("message.ae2.designator.anchor_selected", new Object[]{anchor.getX(), anchor.getY(), anchor.getZ()})
               .withStyle(ChatFormatting.GREEN),
            true
         );
      }

      player.level().playSound(null, anchor, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.3F);
      return true;
   }

   @Nullable
   private static SummonerBlockEntity linkedSummoner(Player player, ItemStack stack) {
      GlobalPos linked = (GlobalPos)stack.get(ModRegistry.LINKED_SUMMONER.get());
      if (linked == null) {
         player.displayClientMessage(Component.translatable("message.ae2.designator.no_summoner").withStyle(ChatFormatting.RED), true);
         return null;
      }

      if (linked.dimension().equals(player.level().dimension())
         && player.level().isLoaded(linked.pos())
         && player.level().getBlockEntity(linked.pos()) instanceof SummonerBlockEntity summoner) {
         return summoner;
      }

      player.displayClientMessage(Component.translatable("message.ae2.designator.summoner_unavailable").withStyle(ChatFormatting.RED), true);
      return null;
   }

   public static boolean designate(Player player, ItemStack stack, LivingEntity target, boolean remove) {
      SoulReliquaryBlockEntity reliquary = linkedReliquary(player, stack);
      if (reliquary == null) {
         return false;
      }

      boolean changed;
      if (remove) {
         changed = reliquary.removeFromFilter(target.getType());
         player.displayClientMessage(
            Component.translatable(
                  changed ? "message.ae2.filter.removed" : "message.ae2.filter.not_listed", new Object[]{target.getType().getDescription()}
               )
               .withStyle(changed ? ChatFormatting.GOLD : ChatFormatting.YELLOW),
            true
         );
      } else {
         changed = SoulReliquaryMenu.addAndReport(reliquary, target.getType(), player);
      }

      if (changed && player.level() instanceof ServerLevel server) {
         server.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY() + target.getBbHeight() / 2.0F, target.getZ(), 8, 0.3, 0.4, 0.3, 0.02);
         server.playSound(null, target.blockPosition(), (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), SoundSource.PLAYERS, 0.6F, remove ? 0.7F : 1.3F);
      }

      return changed;
   }

   @Nullable
   private static SoulReliquaryBlockEntity linkedReliquary(Player player, ItemStack stack) {
      GlobalPos linked = (GlobalPos)stack.get(ModRegistry.LINKED_RELIQUARY.get());
      String problem;
      if (linked == null) {
         problem = "message.ae2.designator.not_linked";
      } else if (!linked.dimension().equals(player.level().dimension())) {
         problem = "message.ae2.designator.other_dimension";
      } else if (!player.level().isLoaded(linked.pos())) {
         problem = "message.ae2.designator.unloaded";
      } else {
         if (player.level().getBlockEntity(linked.pos()) instanceof SoulReliquaryBlockEntity reliquary) {
            return reliquary;
         }

         problem = "message.ae2.designator.missing";
      }

      player.displayClientMessage(Component.translatable(problem).withStyle(ChatFormatting.RED), true);
      return null;
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      GlobalPos linked = (GlobalPos)stack.get(ModRegistry.LINKED_RELIQUARY.get());
      if (linked == null) {
         lines.add(Component.translatable("tooltip.ae2.designator.unlinked").withStyle(ChatFormatting.RED));
      } else {
         BlockPos pos = linked.pos();
         lines.add(
            Component.translatable(
                  "tooltip.ae2.designator.linked", new Object[]{pos.getX(), pos.getY(), pos.getZ(), linked.dimension().location().toString()}
               )
               .withStyle(ChatFormatting.AQUA)
         );
      }

      GlobalPos summoner = (GlobalPos)stack.get(ModRegistry.LINKED_SUMMONER.get());
      if (summoner != null) {
         BlockPos pos = summoner.pos();
         lines.add(
            Component.translatable(
                  "tooltip.ae2.designator.summoner", new Object[]{pos.getX(), pos.getY(), pos.getZ(), summoner.dimension().location().toString()}
               )
               .withStyle(ChatFormatting.LIGHT_PURPLE)
         );
      }

      lines.add(Component.translatable("tooltip.ae2.designator.usage_link").withStyle(ChatFormatting.GRAY));
      lines.add(Component.translatable("tooltip.ae2.designator.usage_add").withStyle(ChatFormatting.GRAY));
      lines.add(Component.translatable("tooltip.ae2.designator.usage_remove").withStyle(ChatFormatting.GRAY));
      lines.add(Component.translatable("tooltip.ae2.designator.usage_summoner").withStyle(ChatFormatting.GRAY));
      lines.add(Component.translatable("tooltip.ae2.designator.usage_anchor").withStyle(ChatFormatting.GRAY));
   }
}
