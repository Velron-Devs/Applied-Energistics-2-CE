package appeng.resourcecells;

import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;

/**
 * Charges and discharges energy items from the terminal.
 */
class EnergyContainerStrategy extends ResourceContainerStrategy<SimpleKey.Energy> {
    EnergyContainerStrategy() {
        super(ResourceType.ENERGY);
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return stack.getCapability(Capabilities.EnergyStorage.ITEM) != null;
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        // Tools use their energy up instead of giving it away
        var energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        return energy != null && energy.canExtract() ? super.getFilterForEmpty(stack) : null;
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (storage != null && storage.canExtract() && storage.getEnergyStored() > 0) {
            return new GenericStack(ResourceType.ENERGY.key(), storage.getEnergyStored());
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Energy what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var storage = copy.getCapability(Capabilities.EnergyStorage.ITEM);
        if (storage == null) {
            return 0;
        }
        var extracted = storage.extractEnergy(Ints.saturatedCast(amount), mode.isSimulate());
        if (extracted > 0 && mode == Actionable.MODULATE) {
            context.replaceOne(copy);
        }
        return extracted;
    }

    @Override
    public long insert(Context context, SimpleKey.Energy what, long amount, Actionable mode) {
        var copy = context.getStack().copyWithCount(1);
        var storage = copy.getCapability(Capabilities.EnergyStorage.ITEM);
        if (storage == null) {
            return 0;
        }
        var received = storage.receiveEnergy(Ints.saturatedCast(amount), mode.isSimulate());
        if (received > 0 && mode == Actionable.MODULATE) {
            context.replaceOne(copy);
        }
        return received;
    }
}
