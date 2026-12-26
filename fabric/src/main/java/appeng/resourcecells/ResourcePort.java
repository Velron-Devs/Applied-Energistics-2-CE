package appeng.resourcecells;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;

/**
 * FABRIC: A block that holds an amount of a single resource, in units of its {@link SimpleKey}.
 */
interface ResourcePort {
    long getAmount();

    boolean supportsExtraction();

    long insert(long amount, TransactionContext transaction);

    long extract(long amount, TransactionContext transaction);
}
