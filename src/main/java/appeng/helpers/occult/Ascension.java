package appeng.helpers.occult;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;

public final class Ascension {
   public static final EnumProperty<ChamberTier> PROPERTY = EnumProperty.create("ascension", ChamberTier.class, tier -> tier != ChamberTier.EMPTY);
   private static final ChatFormatting[] COLORS = new ChatFormatting[]{
      ChatFormatting.GRAY, ChatFormatting.GREEN, ChatFormatting.LIGHT_PURPLE, ChatFormatting.GOLD, ChatFormatting.AQUA
   };

   private Ascension() {
   }

   public static ChamberTier of(BlockState state) {
      return state.hasProperty(PROPERTY) ? (ChamberTier)state.getValue(PROPERTY) : ChamberTier.FOLIOT;
   }

   public static int steps(ChamberTier tier) {
      return Math.max(0, tier.ordinal() - ChamberTier.FOLIOT.ordinal());
   }

   public static boolean atLeast(BlockState state, ChamberTier tier) {
      return of(state).ordinal() >= tier.ordinal();
   }

   @Nullable
   public static ChamberTier ofItem(ItemStack stack) {
      BlockItemStateProperties props = (BlockItemStateProperties)stack.get(DataComponents.BLOCK_STATE);
      return props == null ? null : (ChamberTier)props.get(PROPERTY);
   }

   public static Component tierName(ChamberTier tier) {
      return tier.displayName().copy().withStyle(COLORS[tier.ordinal()]);
   }

   public static Component line(ChamberTier tier) {
      return Component.translatable("message.ae2.ascension.tier", new Object[]{tierName(tier)});
   }
}
