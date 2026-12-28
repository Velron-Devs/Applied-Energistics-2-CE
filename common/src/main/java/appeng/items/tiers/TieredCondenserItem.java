package appeng.items.tiers;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;

import appeng.block.AEBaseBlockItem;
import appeng.core.definitions.tiers.CondenserTier;
import appeng.core.localization.TierText;

public class TieredCondenserItem extends AEBaseBlockItem {
    private final CondenserTier tier;

    public TieredCondenserItem(Block block, Properties properties, CondenserTier tier) {
        super(block, properties);
        this.tier = tier;
    }

    @Override
    public void addCheckedInformation(ItemStack stack, TooltipContext context, List<Component> tooltip,
            TooltipFlag flag) {
        super.addCheckedInformation(stack, context, tooltip, flag);
        tooltip.add(TierText.CondenserMultiplier.text(tier.multiplier()).withStyle(ChatFormatting.GRAY));
    }
}
