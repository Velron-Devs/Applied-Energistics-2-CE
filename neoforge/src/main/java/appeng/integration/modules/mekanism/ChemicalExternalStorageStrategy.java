package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;

import mekanism.api.chemical.IChemicalHandler;

import appeng.api.behaviors.ExternalStorageStrategy;
import appeng.api.storage.MEStorage;

class ChemicalExternalStorageStrategy implements ExternalStorageStrategy {

    private final BlockCapabilityCache<IChemicalHandler, Direction> cache;

    ChemicalExternalStorageStrategy(ServerLevel level, BlockPos fromPos, Direction fromSide) {
        this.cache = BlockCapabilityCache.create(MekanismCapabilities.CHEMICAL_BLOCK, level, fromPos, fromSide);
    }

    @Nullable
    @Override
    public MEStorage createWrapper(boolean extractableOnly, Runnable injectOrExtractCallback) {
        var storage = cache.getCapability();
        if (storage == null) {
            return null;
        }

        return new ChemicalHandlerFacade(storage, extractableOnly, injectOrExtractCallback);
    }
}
