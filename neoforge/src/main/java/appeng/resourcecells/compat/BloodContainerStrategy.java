package appeng.resourcecells.compat;

import com.breakinblocks.neovitae.common.block.BloodTankBlock;
import com.breakinblocks.neovitae.common.blockentity.BloodTankBlockEntity;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.breakinblocks.neovitae.common.item.OrbFluidHandler;
import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.resourcecells.ResourceContainerStrategy;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;

/**
 * Fills and empties blood tanks in terminals, and fills blood orbs, which don't give their blood back.
 * <p>
 * The item of a blood tank has no fluid capability, so its content is changed directly. Buckets are left to the fluids.
 */
final class BloodContainerStrategy extends ResourceContainerStrategy<SimpleKey.Blood> {
    BloodContainerStrategy() {
        super(ResourceType.BLOOD);
    }

    private static boolean isTank(ItemStack stack) {
        return stack.getItem() instanceof BlockItem item && item.getBlock() instanceof BloodTankBlock;
    }

    @Nullable
    private static IFluidHandlerItem getOrb(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getCapability(Capabilities.FluidHandler.ITEM) instanceof OrbFluidHandler orb ? orb : null;
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return isTank(stack) || getOrb(stack) != null;
    }

    private static FluidStack blood(int amount) {
        return new FluidStack(NVFluids.ESSENTIA_VITAE_SOURCE.get(), amount);
    }

    private static FluidStack getContent(ItemStack tank) {
        return tank.getOrDefault(NVDataComponents.FLUID_CONTENT, SimpleFluidContent.EMPTY).copy();
    }

    /**
     * The same as for a placed tank.
     */
    private static int getCapacity(ItemStack tank) {
        int tier = tank.getOrDefault(NVDataComponents.CONTAINER_TIER, 0);
        var capacities = BloodTankBlockEntity.CAPACITIES;
        return tier >= 1 && tier <= capacities.length ? 1000 * capacities[tier - 1] : 1000;
    }

    private static void setBlood(Context context, int amount) {
        var copy = context.getStack().copyWithCount(1);
        copy.set(NVDataComponents.FLUID_CONTENT,
                amount > 0 ? SimpleFluidContent.copyOf(blood(amount)) : SimpleFluidContent.EMPTY);
        context.replaceOne(copy);
    }

    /**
     * @return -1 if there is another fluid in the tank.
     */
    private static int getBlood(ItemStack tank) {
        var content = getContent(tank);
        if (content.isEmpty()) {
            return 0;
        }
        return content.is(NVFluids.ESSENTIA_VITAE_SOURCE.get()) ? content.getAmount() : -1;
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        // Not for a tank with another fluid
        return isTank(stack) && getBlood(stack) < 0 ? null : super.getFilterForEmpty(stack);
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        if (isTank(stack)) {
            var stored = getBlood(stack);
            return stored > 0 ? new GenericStack(ResourceType.BLOOD.key(), stored) : null;
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Blood what, long amount, Actionable mode) {
        if (!isTank(context.getStack())) {
            return 0;
        }
        var stored = getBlood(context.getStack());
        var extracted = (int) Math.min(amount, stored);
        if (extracted <= 0) {
            return 0;
        }
        if (mode == Actionable.MODULATE) {
            setBlood(context, stored - extracted);
        }
        return extracted;
    }

    @Override
    public long insert(Context context, SimpleKey.Blood what, long amount, Actionable mode) {
        if (!isTank(context.getStack())) {
            var copy = context.getStack().copyWithCount(1);
            var orb = getOrb(copy);
            if (orb == null) {
                return 0;
            }
            var filled = orb.fill(blood(Ints.saturatedCast(amount)), mode.getFluidAction());
            if (filled > 0 && mode == Actionable.MODULATE) {
                context.replaceOne(orb.getContainer());
            }
            return filled;
        }
        var stored = getBlood(context.getStack());
        var inserted = stored < 0 ? 0 : (int) Math.min(amount, Math.max(0, getCapacity(context.getStack()) - stored));
        if (inserted > 0 && mode == Actionable.MODULATE) {
            setBlood(context, stored + inserted);
        }
        return inserted;
    }
}
