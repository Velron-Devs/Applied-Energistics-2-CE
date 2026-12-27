package appeng.resourcecells;

import java.util.function.ToLongBiFunction;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;

import team.reborn.energy.api.EnergyStorage;

import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.util.Platform;

/**
 * Charges and discharges energy items from the terminal.
 */
class EnergyContainerStrategy extends ResourceContainerStrategy<SimpleKey.Energy> {
    EnergyContainerStrategy() {
        super(ResourceType.ENERGY);
    }

    @Nullable
    private static EnergyStorage find(SimpleContainer container) {
        var slot = InventoryStorage.of(container, null).getSlot(0);
        return EnergyStorage.ITEM.find(container.getItem(0), ContainerItemContext.ofSingleSlot(slot));
    }

    @Override
    protected boolean isContainer(ItemStack stack) {
        return !stack.isEmpty() && find(new SimpleContainer(stack.copyWithCount(1))) != null;
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        // Tools use their energy up instead of giving it away
        var storage = stack.isEmpty() ? null : find(new SimpleContainer(stack.copyWithCount(1)));
        return storage != null && storage.supportsExtraction() ? super.getFilterForEmpty(stack) : null;
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var storage = stack.isEmpty() ? null : find(new SimpleContainer(stack.copyWithCount(1)));
        if (storage != null && storage.supportsExtraction() && storage.getAmount() > 0) {
            return new GenericStack(ResourceType.ENERGY.key(), storage.getAmount());
        }
        return super.getContainedStack(stack);
    }

    @Override
    public long extract(Context context, SimpleKey.Energy what, long amount, Actionable mode) {
        return move(context, mode, (storage, tx) -> storage.extract(amount, tx));
    }

    @Override
    public long insert(Context context, SimpleKey.Energy what, long amount, Actionable mode) {
        return move(context, mode, (storage, tx) -> storage.insert(amount, tx));
    }

    private static long move(Context context, Actionable mode, ToLongBiFunction<EnergyStorage, Transaction> action) {
        var container = new SimpleContainer(context.getStack().copyWithCount(1));
        var storage = container.isEmpty() ? null : find(container);
        if (storage == null) {
            return 0;
        }
        long moved;
        try (var tx = Platform.openOrJoinTx()) {
            moved = action.applyAsLong(storage, tx);
            if (moved > 0 && mode == Actionable.MODULATE) {
                tx.commit();
            }
        }
        if (moved > 0 && mode == Actionable.MODULATE) {
            context.replaceOne(container.getItem(0));
        }
        return moved;
    }
}
