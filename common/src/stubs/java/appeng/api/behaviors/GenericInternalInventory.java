package appeng.api.behaviors;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;

@ApiStatus.Experimental
public interface GenericInternalInventory {
    int size();

    @Nullable
    GenericStack getStack(int slot);

    @Nullable
    AEKey getKey(int slot);

    long getAmount(int slot);

    long getMaxAmount(AEKey key);

    long getCapacity(AEKeyType keyType);

    boolean canInsert();

    boolean canExtract();

    void setStack(int slot, @Nullable GenericStack newStack);

    boolean isSupportedType(AEKeyType type);

    default boolean isSupportedType(AEKey what) {
        throw new AssertionError();
    }

    boolean isAllowedIn(int slot, AEKey what);

    long insert(int slot, AEKey what, long amount, Actionable mode);

    long extract(int slot, AEKey what, long amount, Actionable mode);

    void beginBatch();

    void endBatch();

    void endBatchSuppressed();

    void onChange();
}
