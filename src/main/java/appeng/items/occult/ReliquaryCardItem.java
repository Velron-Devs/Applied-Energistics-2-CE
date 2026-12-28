package appeng.items.occult;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class ReliquaryCardItem extends Item {
   private final ReliquaryCardItem.Effect effect;

   public ReliquaryCardItem(Properties properties, ReliquaryCardItem.Effect effect) {
      super(properties.stacksTo(16));
      this.effect = effect;
   }

   public ReliquaryCardItem.Effect effect() {
      return this.effect;
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      super.appendHoverText(stack, context, lines, flag);
      lines.add(
         Component.translatable("item.ae2.reliquary_card." + this.effect.id + ".effect", new Object[]{this.effect.max}).withStyle(ChatFormatting.AQUA)
      );
      lines.add(Component.translatable("item.ae2.reliquary_card.hint").withStyle(ChatFormatting.DARK_PURPLE));
   }

   public enum Effect {
      RANGE("range", 2),
      AMPLIFY("amplify", 2);

      private final String id;
      private final int max;

      Effect(String id, int max) {
         this.id = id;
         this.max = max;
      }

      public String id() {
         return this.id;
      }

      public int max() {
         return this.max;
      }
   }
}
