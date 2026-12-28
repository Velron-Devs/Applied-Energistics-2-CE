package appeng.items.occult;

import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.Ascension;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class AscensionSealItem extends Item {
   private final ChamberTier tier;

   public AscensionSealItem(Properties properties, ChamberTier tier) {
      super(properties);
      this.tier = tier;
   }

   public ChamberTier tier() {
      return this.tier;
   }

   public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
      Level level = context.getLevel();
      BlockPos pos = context.getClickedPos();
      BlockState state = level.getBlockState(pos);
      if (!state.hasProperty(Ascension.PROPERTY)) {
         return InteractionResult.PASS;
      }

      AscensionSealItem.Result result = this.apply(level, pos, stack, context.getPlayer());
      return result == AscensionSealItem.Result.ASCENDED ? InteractionResult.sidedSuccess(level.isClientSide) : InteractionResult.FAIL;
   }

   public AscensionSealItem.Result apply(Level level, BlockPos pos, ItemStack stack, Player player) {
      BlockState state = level.getBlockState(pos);
      if (!state.hasProperty(Ascension.PROPERTY)) {
         return AscensionSealItem.Result.NOT_A_MACHINE;
      }

      ChamberTier current = (ChamberTier)state.getValue(Ascension.PROPERTY);
      AscensionSealItem.Result result = current.ordinal() >= this.tier.ordinal()
         ? AscensionSealItem.Result.ALREADY
         : (current.next() != this.tier ? AscensionSealItem.Result.NEEDS_PREVIOUS : AscensionSealItem.Result.ASCENDED);
      if (level.isClientSide) {
         return result;
      }

      switch (result) {
         case ASCENDED:
            level.setBlock(pos, (BlockState)state.setValue(Ascension.PROPERTY, this.tier), 3);
            if (player == null || !player.getAbilities().instabuild) {
               stack.shrink(1);
            }

            level.playSound(null, pos, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 0.8F, 1.2F);
            if (level instanceof ServerLevel server) {
               server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5, 24, 0.45, 0.4, 0.45, 0.02);
            }

            tell(player, Component.translatable("message.ae2.ascension.ascended", new Object[]{state.getBlock().getName(), Ascension.tierName(this.tier)}));
            break;
         case ALREADY:
            tell(player, Component.translatable("message.ae2.ascension.already", new Object[]{Ascension.tierName(current)}).withStyle(ChatFormatting.GRAY));
            break;
         case NEEDS_PREVIOUS:
            tell(
               player,
               Component.translatable("message.ae2.ascension.needs_previous", new Object[]{Ascension.tierName(current.next())})
                  .withStyle(ChatFormatting.RED)
            );
      }

      return result;
   }

   private static void tell(Player player, Component message) {
      if (player != null) {
         player.displayClientMessage(message, true);
      }
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      super.appendHoverText(stack, context, lines, flag);
      ChamberTier from = ChamberTier.values()[this.tier.ordinal() - 1];
      lines.add(
         Component.translatable("item.ae2.ascension_seal.effect", new Object[]{Ascension.tierName(from), Ascension.tierName(this.tier)})
            .withStyle(ChatFormatting.GRAY)
      );
      lines.add(Component.translatable("item.ae2.ascension_seal.hint").withStyle(ChatFormatting.DARK_PURPLE));
   }

   public enum Result {
      ASCENDED,
      ALREADY,
      NEEDS_PREVIOUS,
      NOT_A_MACHINE;
   }
}
