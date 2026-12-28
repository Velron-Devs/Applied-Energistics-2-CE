package appeng.items.occult;

import appeng.api.config.FuzzyMode;
import appeng.api.integrations.occultism.soul.SoulKeyType;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.cells.IBasicCellItem;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class SoulCellItem extends Item implements IBasicCellItem {
   private final int kilobytes;
   private final double idleDrain;

   public SoulCellItem(Properties properties, int kilobytes, double idleDrain) {
      super(properties.stacksTo(1));
      this.kilobytes = kilobytes;
      this.idleDrain = idleDrain;
   }

   public AEKeyType getKeyType() {
      return SoulKeyType.INSTANCE;
   }

   public int getBytes(ItemStack cell) {
      return this.kilobytes * 1024;
   }

   public int getBytesPerType(ItemStack cell) {
      return this.kilobytes * 8;
   }

   public int getTotalTypes(ItemStack cell) {
      return 63;
   }

   public double getIdleDrain() {
      return this.idleDrain;
   }

   public boolean isEditable(ItemStack is) {
      return false;
   }

   public FuzzyMode getFuzzyMode(ItemStack is) {
      return FuzzyMode.IGNORE_ALL;
   }

   public void setFuzzyMode(ItemStack is, FuzzyMode fzMode) {
   }

   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
      super.appendHoverText(stack, context, lines, flag);
      this.addCellInformationToTooltip(stack, lines);
   }
}
