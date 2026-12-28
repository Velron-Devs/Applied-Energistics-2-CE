package appeng.items.tiers;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;

import appeng.core.definitions.tiers.ExtraTiers;
import appeng.core.localization.TierText;

public class PatternPackageItem extends Item {
    private static final int PER_PACKAGE = 64;
    private static final int LOOSE_LIMIT = 36;

    public PatternPackageItem(Properties properties) {
        super(properties);
    }

    public static List<ItemStack> packIfMany(List<ItemStack> patterns) {
        if (patterns.size() <= LOOSE_LIMIT) {
            return patterns;
        }
        List<ItemStack> packages = new ArrayList<>();
        for (int i = 0; i < patterns.size(); i += PER_PACKAGE) {
            var stack = new ItemStack(ExtraTiers.PATTERN_PACKAGE.asItem());
            stack.set(DataComponents.CONTAINER, ItemContainerContents
                    .fromItems(patterns.subList(i, Math.min(i + PER_PACKAGE, patterns.size()))));
            packages.add(stack);
        }
        return packages;
    }

    public static ItemContainerContents contents(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            var patterns = contents(stack).nonEmptyItemsCopy();
            stack.shrink(1);
            patterns.forEach(player.getInventory()::placeItemBackInInventory);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(
                TierText.PackageCount.text(contents(stack).nonEmptyStream().count()).withStyle(ChatFormatting.GRAY));
        tooltip.add(TierText.PackageHint.text()
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}
