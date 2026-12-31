package appeng.integration.modules.mekanism;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;

import mekanism.api.chemical.IChemicalHandler;

import appeng.api.behaviors.ExternalStorageStrategy;
import appeng.api.storage.MEStorage;

class ChemicalExternalStorageStrategy implements ExternalStorageStrategy {

    private final Supplier<@Nullable IChemicalHandler> cache;

    ChemicalExternalStorageStrategy(ServerLevel level, BlockPos fromPos, Direction fromSide) {
        this.cache = MekanismCapabilities.adjacent(level, fromPos, fromSide);
    }

    @Nullable
    @Override
    public MEStorage createWrapper(boolean extractableOnly, Runnable injectOrExtractCallback) {
        var storage = cache.get();
        if (storage == null) {
            return null;
        }

        return new ChemicalHandlerFacade(storage, extractableOnly, injectOrExtractCallback);
    }
}
