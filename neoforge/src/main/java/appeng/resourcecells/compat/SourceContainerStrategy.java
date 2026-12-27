package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.common.block.CreativeSourceJar;
import com.hollingsworth.arsnouveau.common.block.SourceJar;
import com.hollingsworth.arsnouveau.common.items.data.BlockFillContents;
import com.hollingsworth.arsnouveau.setup.registry.DataComponentRegistry;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.resourcecells.ResourceContainerStrategy;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;

/**
 * Fills and empties source jars in terminals.
 * <p>
 * Adapted from Ars Énergistique (LGPL-3.0, 62832).
 */
final class SourceContainerStrategy extends ResourceContainerStrategy<SimpleKey.Source> {
    /** What a placed jar holds. */
    private static final int CAPACITY = 10_000;

    SourceContainerStrategy() {
        super(ResourceType.SOURCE);
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return stack.getItem() instanceof BlockItem item && item.getBlock() instanceof SourceJar;
    }

    private static boolean isCreative(ItemStack stack) {
        return stack.getItem() instanceof BlockItem item && item.getBlock() instanceof CreativeSourceJar;
    }

    private static int getSource(ItemStack stack) {
        return isCreative(stack) ? CAPACITY : BlockFillContents.get(stack);
    }

    private static void setSource(Context context, int amount) {
        if (isCreative(context.getStack())) {
            return;
        }
        var copy = context.getStack().copyWithCount(1);
        if (amount > 0) {
            copy.set(DataComponentRegistry.BLOCK_FILL_CONTENTS, new BlockFillContents(amount));
        } else {
            // Stacks with new ones
            copy.remove(DataComponentRegistry.BLOCK_FILL_CONTENTS);
        }
        context.replaceOne(copy);
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        if (isContainer(stack) && getSource(stack) > 0) {
            return new GenericStack(ResourceType.SOURCE.key(), getSource(stack));
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Source what, long amount, Actionable mode) {
        if (!isContainer(context.getStack())) {
            return 0;
        }
        var stored = getSource(context.getStack());
        var extracted = (int) Math.min(amount, stored);
        if (extracted > 0 && mode == Actionable.MODULATE) {
            setSource(context, stored - extracted);
        }
        return extracted;
    }

    @Override
    public long insert(Context context, SimpleKey.Source what, long amount, Actionable mode) {
        if (!isContainer(context.getStack())) {
            return 0;
        }
        var stored = getSource(context.getStack());
        var inserted = (int) Math.min(amount, Math.max(0, CAPACITY - stored));
        if (inserted > 0 && mode == Actionable.MODULATE) {
            setSource(context, stored + inserted);
        }
        return inserted;
    }
}
