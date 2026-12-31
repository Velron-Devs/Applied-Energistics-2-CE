package appeng.integration.modules.mekanism;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalHandler;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;

/**
 * Exposes the generic inventories of interfaces and pattern providers as chemical tanks.
 */
class GenericStackChemicalStorage implements IChemicalHandler {

    private final GenericInternalInventory inv;

    GenericStackChemicalStorage(GenericInternalInventory inv) {
        this.inv = inv;
    }

    @Override
    public int getChemicalTanks() {
        return inv.size();
    }

    @Override
    public ChemicalStack getChemicalInTank(int tank) {
        if (inv.getKey(tank) instanceof ChemicalKey what) {
            return what.withAmount(inv.getAmount(tank));
        }

        return ChemicalStack.EMPTY;
    }

    @Override
    public void setChemicalInTank(int tank, ChemicalStack stack) {
        throw new UnsupportedOperationException();
    }

    @Override
    public long getChemicalTankCapacity(int tank) {
        return inv.getCapacity(ChemicalKeyType.TYPE);
    }

    @Override
    public boolean isValid(int tank, ChemicalStack stack) {
        var what = ChemicalKey.of(stack);
        return what == null || inv.isAllowedIn(tank, what);
    }

    @Override
    public ChemicalStack insertChemical(int tank, ChemicalStack stack, mekanism.api.Action action) {
        var what = ChemicalKey.of(stack);
        if (what == null) {
            return stack;
        }

        var remainder = stack.getAmount()
                - inv.insert(tank, what, stack.getAmount(), Actionable.ofSimulate(action.simulate()));

        return remainder == 0 ? ChemicalStack.EMPTY : stack.copyWithAmount(remainder);
    }

    @Override
    public ChemicalStack extractChemical(int tank, long amount, mekanism.api.Action action) {
        if (!(inv.getKey(tank) instanceof ChemicalKey what)) {
            return ChemicalStack.EMPTY;
        }

        var extracted = inv.extract(tank, what, amount, Actionable.ofSimulate(action.simulate()));

        return extracted == 0 ? ChemicalStack.EMPTY : what.withAmount(extracted);
    }
}
