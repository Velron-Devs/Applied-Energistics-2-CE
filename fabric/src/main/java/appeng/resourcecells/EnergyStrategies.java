package appeng.resourcecells;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;

import team.reborn.energy.api.EnergyStorage;

/**
 * FABRIC: Connects blocks that hold energy to the import, export and storage bus.
 */
final class EnergyStrategies {
    private EnergyStrategies() {
    }

    static void register() {
        ResourcePortStrategy.register(ResourceType.ENERGY, EnergyStorage.SIDED, EnergyPort::new, true);
    }

    private record EnergyPort(EnergyStorage storage) implements ResourcePort {
        @Override
        public long getAmount() {
            return storage.getAmount();
        }

        @Override
        public boolean supportsExtraction() {
            return storage.supportsExtraction();
        }

        @Override
        public long insert(long amount, TransactionContext transaction) {
            return storage.insert(amount, transaction);
        }

        @Override
        public long extract(long amount, TransactionContext transaction) {
            return storage.extract(amount, transaction);
        }
    }
}
