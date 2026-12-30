package appeng.integration.modules.mekanism;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;

import mekanism.api.Action;
import mekanism.api.chemical.IChemicalHandler;

import appeng.api.behaviors.StackExportStrategy;
import appeng.api.behaviors.StackTransferContext;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageHelper;
import appeng.core.AELog;

class ChemicalExportStrategy implements StackExportStrategy {

    private final BlockCapabilityCache<IChemicalHandler, Direction> cache;

    ChemicalExportStrategy(ServerLevel level, BlockPos fromPos, Direction fromSide) {
        this.cache = BlockCapabilityCache.create(MekanismCapabilities.CHEMICAL_BLOCK, level, fromPos, fromSide);
    }

    @Override
    public long transfer(StackTransferContext context, AEKey what, long amount) {
        if (!(what instanceof ChemicalKey key)) {
            return 0;
        }

        var storage = cache.getCapability();
        if (storage == null) {
            return 0;
        }

        var inv = context.getInternalStorage();

        var extracted = StorageHelper.poweredExtraction(context.getEnergySource(), inv.getInventory(), what, amount,
                context.getActionSource(), Actionable.SIMULATE);
        if (extracted <= 0) {
            return 0;
        }

        var wasInserted = extracted
                - storage.insertChemical(key.withAmount(extracted), Action.SIMULATE).getAmount();

        if (wasInserted > 0) {
            extracted = StorageHelper.poweredExtraction(context.getEnergySource(), inv.getInventory(), what,
                    wasInserted, context.getActionSource(), Actionable.MODULATE);

            wasInserted = extracted
                    - storage.insertChemical(key.withAmount(extracted), Action.EXECUTE).getAmount();

            if (wasInserted < extracted) {
                // Be nice and try to give the overflow back
                var leftover = extracted - wasInserted;
                leftover -= inv.getInventory().insert(what, leftover, Actionable.MODULATE, context.getActionSource());

                if (leftover > 0) {
                    AELog.error("Storage export: adjacent block unexpectedly refused insert, voided %sx%s", leftover,
                            what);
                }
            }
        }

        return wasInserted;
    }

    @Override
    public long push(AEKey what, long amount, Actionable mode) {
        if (!(what instanceof ChemicalKey key)) {
            return 0;
        }

        var storage = cache.getCapability();
        if (storage == null) {
            return 0;
        }

        return amount - storage.insertChemical(key.withAmount(amount), Action.fromFluidAction(mode.getFluidAction()))
                .getAmount();
    }
}
