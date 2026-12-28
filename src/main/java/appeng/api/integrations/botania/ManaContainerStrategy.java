package appeng.api.integrations.botania;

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
 * Fills and drains mana tablets and similar items from the terminal.
 */
public class ManaContainerStrategy extends ResourceContainerStrategy<SimpleKey.Mana> {
    public ManaContainerStrategy() {
        super(ResourceType.MANA);
    }

    @Nullable
    private static ManaItem manaItem(ItemStack stack) {
        // A mana mirror only remembers what to take from its pool later, which may no longer be there
        if (stack.getItem() instanceof ManaMirrorItem) {
            return null;
        }
        return stack.getCapability(BotaniaCapabilities.MANA_ITEM);
    }

    private static int extractable(ManaItem item) {
        return item.isNoExport() || !item.canExportManaToItem(ItemStack.EMPTY) ? 0 : Math.max(0, item.getMana());
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return manaItem(stack) != null;
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var item = manaItem(stack);
        if (item != null) {
            var amount = extractable(item);
            if (amount > 0) {
                return new GenericStack(ResourceType.MANA.key(), amount);
            }
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Mana what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var item = manaItem(copy);
        if (item == null) {
            return 0;
        }
        var extracted = (int) Math.min(amount, extractable(item));
        if (extracted > 0 && mode == Actionable.MODULATE) {
            item.addMana(-extracted);
            context.replaceOne(copy);
        }
        return Math.max(0, extracted);
    }

    @Override
    public long insert(Context context, SimpleKey.Mana what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var item = manaItem(copy);
        if (item == null) {
            return 0;
        }
        var inserted = (int) Math.max(0, Math.min(amount, item.getMaxMana() - item.getMana()));
        if (inserted > 0 && mode == Actionable.MODULATE) {
            item.addMana(inserted);
            context.replaceOne(copy);
        }
        return inserted;
    }
}
