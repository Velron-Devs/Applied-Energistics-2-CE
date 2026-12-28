/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.items.storage.infinity;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.localization.InfinityText;
import appeng.items.AEBaseItem;

/**
 * A cell that supplies a single fixed content without limit. Nothing is stored in the item.
 */
public class InfinityCellItem extends AEBaseItem {
    private final InfinityCellType type;
    @Nullable
    private AEKey key;

    public InfinityCellItem(InfinityCellType type, Properties properties) {
        super(properties);
        this.type = type;
    }

    /**
     * @return The content of the cell, or null if its id does not exist in this game.
     */
    @Nullable
    public AEKey content() {
        if (key == null) {
            if (type.fluid()) {
                key = BuiltInRegistries.FLUID.getOptional(type.content()).map(AEFluidKey::of).orElse(null);
            } else {
                key = BuiltInRegistries.ITEM.getOptional(type.content()).map(AEItemKey::of).orElse(null);
            }
        }
        return key;
    }

    private Component contentName() {
        var content = content();
        return content != null ? content.getDisplayName() : Component.literal(type.content().toString());
    }

    @Override
    public Component getDescription() {
        return InfinityText.CellName.text(contentName());
    }

    @Override
    public Component getName(ItemStack stack) {
        return getDescription();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(InfinityText.Content.text(contentName()).withStyle(ChatFormatting.GRAY));
        lines.add(InfinityText.Hint.text().withStyle(ChatFormatting.DARK_GRAY));
    }
}
