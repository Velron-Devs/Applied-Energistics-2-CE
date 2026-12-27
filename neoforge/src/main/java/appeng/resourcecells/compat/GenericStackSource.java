package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.resourcecells.ResourceType;

/**
 * Lets the machines of Ars Nouveau use the source in an interface or pattern provider.
 * <p>
 * Adapted from Ars Énergistique (LGPL-3.0, 62832).
 */
record GenericStackSource(GenericInternalInventory inventory) implements ISourceCap {
    private static AEKey key() {
        return ResourceType.SOURCE.key();
    }

    @Override
    public boolean canAcceptSource(int amount) {
        return receiveSource(amount, true) > 0;
    }

    @Override
    public boolean canProvideSource(int amount) {
        return extractSource(amount, true) > 0;
    }

    @Override
    public int getMaxExtract() {
        return Integer.MAX_VALUE;
    }

    @Override
    public int getMaxReceive() {
        return Integer.MAX_VALUE;
    }

    @Override
    public int getSource() {
        return extractSource(Integer.MAX_VALUE, true);
    }

    @Override
    public int getSourceCapacity() {
        return GenericStackAmounts.capacity(inventory, key());
    }

    @Override
    public void setSource(int amount) {
        var stored = getSource();
        if (amount > stored) {
            receiveSource(amount - stored, false);
        } else {
            extractSource(stored - amount, false);
        }
    }

    @Override
    public void setMaxSource(int amount) {
        // Set by the slots
    }

    @Override
    public int receiveSource(int amount, boolean simulate) {
        return GenericStackAmounts.insert(inventory, key(), amount, Actionable.ofSimulate(simulate));
    }

    @Override
    public int extractSource(int amount, boolean simulate) {
        return GenericStackAmounts.extract(inventory, key(), amount, Actionable.ofSimulate(simulate));
    }
}
