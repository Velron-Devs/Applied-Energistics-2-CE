package appeng.items.occult;

import appeng.helpers.occult.Demon;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class SigilItem extends Item {
   private final Demon demon;

   public SigilItem(Properties properties, Demon demon) {
      super(properties.stacksTo(1));
      this.demon = demon;
   }

   public Demon demon() {
      return this.demon;
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      super.appendHoverText(stack, context, lines, flag);
      lines.add(this.demon.rank().displayName().copy().withStyle(ChatFormatting.GRAY));
      lines.add(this.demon.boon().copy().withStyle(ChatFormatting.DARK_PURPLE));
   }
}
