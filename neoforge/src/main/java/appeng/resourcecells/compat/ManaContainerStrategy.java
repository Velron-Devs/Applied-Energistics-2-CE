package appeng.resourcecells.compat;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;

import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaItem;
import velrondevs.botania.common.item.ManaMirrorItem;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.resourcecells.ResourceContainerStrategy;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;

/**
 * Fills and empties mana tablets and the like in terminals.
 * <p>
 * Adapted from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593) and Applied Botanics (LGPL-3.0, ramidzkh).
 */
final class ManaContainerStrategy extends ResourceContainerStrategy<SimpleKey.Mana> {
    ManaContainerStrategy() {
        super(ResourceType.MANA);
    }

    @Nullable
    private static ManaItem getManaItem(ItemStack stack) {
        // A mana mirror only shows a copy of what is in its pool, and settles with it later. Two of them would give the
        // same mana twice.
        if (stack.isEmpty() || stack.getItem() instanceof ManaMirrorItem) {
            return null;
        }
        return stack.getCapability(BotaniaCapabilities.MANA_ITEM);
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return getManaItem(stack) != null;
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        var item = getManaItem(stack);
        return item != null && !item.isNoExport() ? super.getFilterForEmpty(stack) : null;
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var item = getManaItem(stack);
        // Some tools keep the mana they are given, such as the Terra Shatterer, which levels up with it
        if (item != null && !item.isNoExport() && item.getMana() > 0) {
            return new GenericStack(ResourceType.MANA.key(), item.getMana());
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Mana what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var item = getManaItem(copy);
        if (item == null || item.isNoExport()) {
            return 0;
        }
        var extracted = (int) Math.min(amount, item.getMana());
        if (extracted > 0 && mode == Actionable.MODULATE) {
            item.addMana(-extracted);
            context.replaceOne(copy);
        }
        return Math.max(0, extracted);
    }

    @Override
    public long insert(Context context, SimpleKey.Mana what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var item = getManaItem(copy);
        if (item == null) {
            return 0;
        }
        var inserted = (int) Math.min(amount, Math.max(0, item.getMaxMana() - item.getMana()));
        if (inserted > 0 && mode == Actionable.MODULATE) {
            item.addMana(inserted);
            context.replaceOne(copy);
        }
        return inserted;
    }
}
