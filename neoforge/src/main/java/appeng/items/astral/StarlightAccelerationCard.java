package appeng.items.astral;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

public final class StarlightAccelerationCard extends Item {
    public StarlightAccelerationCard() {
        super(new Properties());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable("tooltip.ae2.astral.acceleration.speed").withStyle(ChatFormatting.AQUA));
        lines.add(Component.translatable("tooltip.ae2.astral.acceleration.use").withStyle(ChatFormatting.GRAY));
    }
}
