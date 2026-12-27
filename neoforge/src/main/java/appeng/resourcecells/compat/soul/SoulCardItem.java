package appeng.resourcecells.compat.soul;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import appeng.api.ids.AEComponents;
import appeng.items.materials.UpgradeCardItem;

/**
 * The Soul Card: in a part (import or export bus, interface, pattern provider), it accelerates the block the part faces
 * with souls from the network, as 1 to 6 Soul Surges on that block would, and pays as many surges' souls (see
 * {@link SoulCardService}). The multiplier is the card's own: right-click it in hand to raise it, sneak to lower it.
 * Our own take on ME Soul Card's idea (yrley): none of its code.
 */
public class SoulCardItem extends UpgradeCardItem {
    public static final int MAX_MULTIPLIER = 6;

    public SoulCardItem(Properties properties) {
        super(properties);
    }

    public static int getMultiplier(ItemStack stack) {
        return Math.clamp(stack.getOrDefault(AEComponents.SOUL_CARD_MULTIPLIER, 1), 1, MAX_MULTIPLIER);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            var step = player.isShiftKeyDown() ? -1 : 1;
            var multiplier = Math.floorMod(getMultiplier(stack) - 1 + step, MAX_MULTIPLIER) + 1;
            stack.set(AEComponents.SOUL_CARD_MULTIPLIER, multiplier);
            player.displayClientMessage(
                    SoulText.SoulCardMultiplier.text(multiplier).withStyle(ChatFormatting.GREEN), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(
            ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(SoulText.SoulCardMultiplier.text(getMultiplier(stack)).withStyle(ChatFormatting.GOLD));
        lines.add(SoulText.SoulCardHint.text().withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, lines, flag);
    }
}
