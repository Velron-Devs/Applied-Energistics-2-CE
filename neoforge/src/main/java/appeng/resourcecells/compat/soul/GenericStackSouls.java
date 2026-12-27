package appeng.resourcecells.compat.soul;

import com.buuz135.industrialforegoingsouls.capabilities.ISoulHandler;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.GenericStackAmounts;

/**
 * Lets the machines and pipes of Industrial Foregoing Souls use the souls in an interface or pattern provider.
 */
record GenericStackSouls(GenericInternalInventory inventory) implements ISoulHandler {
    private static AEKey key() {
        return ResourceType.SOUL.key();
    }

    @Override
    public int getSoulTanks() {
        return 1;
    }

    @Override
    public int getSoulInTank(int tank) {
        return drain(Integer.MAX_VALUE, Action.SIMULATE);
    }

    @Override
    public int getTankCapacity(int tank) {
        return GenericStackAmounts.capacity(inventory, key());
    }

    @Override
    public int fill(int amount, Action action) {
        return GenericStackAmounts.insert(inventory, key(), amount, Actionable.ofSimulate(action.simulate()));
    }

    @Override
    public int drain(int amount, Action action) {
        return GenericStackAmounts.extract(inventory, key(), amount, Actionable.ofSimulate(action.simulate()));
    }
}
