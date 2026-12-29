package appeng.integration.modules.occultism;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import appeng.items.materials.UpgradeCardItem;

public class AltarCardItem extends UpgradeCardItem {
    private final Supplier<? extends Component> hint;

    public AltarCardItem(Properties properties, Supplier<? extends Component> hint) {
        super(properties);
        this.hint = hint;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        lines.add(hint.get().copy().withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, lines, advancedTooltips);
    }
}
