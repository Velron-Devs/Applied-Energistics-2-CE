package appeng.integration.modules.occultism.conclave;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import appeng.items.AEBaseItem;

/**
 * Tells the throne which demon to call.
 */
public class SigilItem extends AEBaseItem {
    private final Demon demon;

    public SigilItem(Properties properties, Demon demon) {
        super(properties.stacksTo(1));
        this.demon = demon;
    }

    public Demon getDemon() {
        return demon;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);
        lines.add(demon.getRank().getDisplayName().copy().withStyle(ChatFormatting.GRAY));
        lines.add(demon.getBoon().copy().withStyle(ChatFormatting.DARK_PURPLE));
    }
}
