package appeng.integration.modules.mekanism;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;

import mekanism.api.Action;
import mekanism.api.chemical.IChemicalHandler;

import appeng.api.behaviors.StackImportStrategy;
import appeng.api.behaviors.StackTransferContext;
import appeng.api.config.Actionable;
import appeng.core.AELog;

class ChemicalImportStrategy implements StackImportStrategy {

    private final BlockCapabilityCache<IChemicalHandler, Direction> cache;

    ChemicalImportStrategy(ServerLevel level, BlockPos fromPos, Direction fromSide) {
        this.cache = BlockCapabilityCache.create(MekanismCapabilities.CHEMICAL_BLOCK, level, fromPos, fromSide);
    }

    @Override
    public boolean transfer(StackTransferContext context) {
        if (!context.isKeyTypeEnabled(ChemicalKeyType.TYPE)) {
            return false;
        }

        var handler = cache.getCapability();
        if (handler == null) {
            return false;
        }

        var remainingTransferAmount = context.getOperationsRemaining()
                * (long) ChemicalKeyType.TYPE.getAmountPerOperation();

        var inv = context.getInternalStorage();

        // Try to find an extractable resource that fits our filter
        for (var i = 0; i < handler.getChemicalTanks() && remainingTransferAmount > 0; i++) {
            var resource = ChemicalKey.of(handler.getChemicalInTank(i));

            if (resource == null
                    // Regard a filter that is set on the bus
                    || context.isInFilter(resource) == context.isInverted()) {
                continue;
            }

            // Check how much of *this* resource we can actually insert into the network, it might be 0
            // if the cells are partitioned or there's not enough types left, etc.
            var amountForThisResource = inv.getInventory().insert(resource, remainingTransferAmount,
                    Actionable.SIMULATE, context.getActionSource());
            if (amountForThisResource <= 0) {
                continue;
            }

            var amount = handler.extractChemical(resource.withAmount(amountForThisResource), Action.EXECUTE)
                    .getAmount();

            if (amount > 0) {
                var inserted = inv.getInventory().insert(resource, amount, Actionable.MODULATE,
                        context.getActionSource());

                if (inserted < amount) {
                    // Be nice and try to give the overflow back
                    var leftover = handler
                            .insertChemical(resource.withAmount(amount - inserted), Action.EXECUTE).getAmount();

                    if (leftover > 0) {
                        AELog.warn("Extracted %dx%s from adjacent storage and voided it because network refused insert",
                                leftover, resource);
                    }
                }

                var opsUsed = Math.max(1, inserted / ChemicalKeyType.TYPE.getAmountPerOperation());
                context.reduceOperationsRemaining(opsUsed);
                remainingTransferAmount -= inserted;
            }
        }

        return false;
    }
}
