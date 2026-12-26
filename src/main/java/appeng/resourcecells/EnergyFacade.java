package appeng.resourcecells;

import net.neoforged.neoforge.energy.IEnergyStorage;

class EnergyFacade extends SingleResourceFacade {
    private final IEnergyStorage storage;

    EnergyFacade(IEnergyStorage storage) {
        super(ResourceType.ENERGY);
        this.storage = storage;
    }

    @Override
    protected long getStored() {
        return storage.getEnergyStored();
    }

    @Override
    protected boolean canExtractAny() {
        return storage.canExtract();
    }

    @Override
    protected int insertAmount(int amount, boolean simulate) {
        return storage.receiveEnergy(amount, simulate);
    }

    @Override
    protected int extractAmount(int amount, boolean simulate) {
        return storage.extractEnergy(amount, simulate);
    }
}
