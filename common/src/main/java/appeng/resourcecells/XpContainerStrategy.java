package appeng.resourcecells;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;

/**
 * Bottles experience from the terminal: a bottle o' enchanting holds 7 points, which is its average yield.
 */
class XpContainerStrategy extends ResourceContainerStrategy<SimpleKey.Xp> {
    static final int POINTS_PER_BOTTLE = 7;

    XpContainerStrategy() {
        super(ResourceType.XP);
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return stack.is(Items.GLASS_BOTTLE) || stack.is(Items.EXPERIENCE_BOTTLE);
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        return null; // Empty bottles can hold other things
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        if (stack.is(Items.EXPERIENCE_BOTTLE)) {
            return new GenericStack(ResourceType.XP.key(), POINTS_PER_BOTTLE);
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Xp what, long amount, Actionable mode) {
        if (amount < POINTS_PER_BOTTLE || !context.getStack().is(Items.EXPERIENCE_BOTTLE)) {
            return 0;
        }
        if (mode == Actionable.MODULATE) {
            context.replaceOne(new ItemStack(Items.GLASS_BOTTLE));
        }
        return POINTS_PER_BOTTLE;
    }

    @Override
    public long insert(Context context, SimpleKey.Xp what, long amount, Actionable mode) {
        if (amount < POINTS_PER_BOTTLE || !context.getStack().is(Items.GLASS_BOTTLE)) {
            return 0;
        }
        if (mode == Actionable.MODULATE) {
            context.replaceOne(new ItemStack(Items.EXPERIENCE_BOTTLE));
        }
        return POINTS_PER_BOTTLE;
    }
}
