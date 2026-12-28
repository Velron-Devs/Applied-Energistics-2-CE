package appeng.helpers.tiers;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;

public final class ProviderGenericInventory implements GenericInternalInventory {
    private final ProviderHost host;

    public ProviderGenericInventory(ProviderHost host) {
        this.host = host;
    }

    private GenericInternalInventory returns() {
        return host.getLogic().getReturnInv();
    }

    private GenericInternalInventory stock() {
        return host.getInterfaceLogic().getStorage();
    }

    private boolean isReturn(int slot) {
        return slot < returns().size();
    }

    private GenericInternalInventory inv(int slot) {
        return isReturn(slot) ? returns() : stock();
    }

    private int local(int slot) {
        return isReturn(slot) ? slot : slot - returns().size();
    }

    private boolean accepts(int slot) {
        return isReturn(slot) || host.getInterfaceLogic().getConfig().getKey(local(slot)) != null;
    }

    @Override
    public int size() {
        return returns().size() + stock().size();
    }

    @Override
    public @Nullable GenericStack getStack(int slot) {
        return inv(slot).getStack(local(slot));
    }

    @Override
    public @Nullable AEKey getKey(int slot) {
        return inv(slot).getKey(local(slot));
    }

    @Override
    public long getAmount(int slot) {
        return inv(slot).getAmount(local(slot));
    }

    @Override
    public long getMaxAmount(AEKey key) {
        return returns().getMaxAmount(key);
    }

    @Override
    public long getCapacity(AEKeyType keyType) {
        return returns().getCapacity(keyType);
    }

    @Override
    public boolean canInsert() {
        return true;
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public void setStack(int slot, @Nullable GenericStack newStack) {
        inv(slot).setStack(local(slot), newStack);
    }

    @Override
    public boolean isSupportedType(AEKeyType type) {
        return returns().isSupportedType(type);
    }

    @Override
    public boolean isAllowedIn(int slot, AEKey what) {
        return accepts(slot) && inv(slot).isAllowedIn(local(slot), what);
    }

    @Override
    public long insert(int slot, AEKey what, long amount, Actionable mode) {
        return accepts(slot) ? inv(slot).insert(local(slot), what, amount, mode) : 0;
    }

    @Override
    public long extract(int slot, AEKey what, long amount, Actionable mode) {
        return inv(slot).extract(local(slot), what, amount, mode);
    }

    @Override
    public void beginBatch() {
        returns().beginBatch();
        stock().beginBatch();
    }

    @Override
    public void endBatch() {
        returns().endBatch();
        stock().endBatch();
    }

    @Override
    public void endBatchSuppressed() {
        returns().endBatchSuppressed();
        stock().endBatchSuppressed();
    }

    @Override
    public void onChange() {
        returns().onChange();
        stock().onChange();
    }

    public void updateSnapshots(int slot, TransactionContext transaction) {
        inv(slot).updateSnapshots(local(slot), transaction);
    }
}
