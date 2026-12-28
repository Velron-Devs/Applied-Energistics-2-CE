package appeng.items.occult;

import appeng.core.definitions.occult.Config;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class ThaumaturgicCardItem extends Item {
   public static final int MAX_PER_MACHINE = 1;
   private final ThaumaturgicCardItem.Effect effect;

   public ThaumaturgicCardItem(Properties properties, ThaumaturgicCardItem.Effect effect) {
      super(properties.stacksTo(16));
      this.effect = effect;
   }

   public ThaumaturgicCardItem.Effect effect() {
      return this.effect;
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      super.appendHoverText(stack, context, lines, flag);
      lines.add(Component.translatable("item.ae2.thaumaturgic_card." + this.effect.id + ".effect").withStyle(ChatFormatting.AQUA));
      lines.add(Component.translatable("item.ae2.thaumaturgic_card.mill", new Object[]{this.effect.millSpeedup()}).withStyle(ChatFormatting.AQUA));
      lines.add(Component.translatable("item.ae2.thaumaturgic_card.hint").withStyle(ChatFormatting.DARK_PURPLE));
   }

   public enum Effect {
      CELERITY("celerity", 4),
      EPIPHANY("epiphany", Integer.MAX_VALUE);

      private final String id;
      private final int speedup;

      Effect(String id, int speedup) {
         this.id = id;
         this.speedup = speedup;
      }

      public String id() {
         return this.id;
      }

      public int speedup() {
         return this.speedup;
      }

      public boolean instant() {
         return this.speedup == Integer.MAX_VALUE;
      }

      public int millSpeedup() {
         return this == CELERITY ? (Integer)Config.MACHINE_CELERITY_SPEEDUP.get() : (Integer)Config.MACHINE_EPIPHANY_SPEEDUP.get();
      }

      public int apply(int baseTicks) {
         return this.instant() ? 1 : Math.max(1, (int)Math.ceil((double)baseTicks / this.speedup));
      }
   }
}
