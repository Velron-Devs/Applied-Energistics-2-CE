package appeng.helpers.patternprovider;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;

import appeng.api.networking.security.IActionSource;

class PatternProviderTargetCache {
    PatternProviderTargetCache(ServerLevel l, BlockPos pos, Direction direction, IActionSource src) {
    }

    @Nullable
    PatternProviderTarget find() {
        throw new AssertionError();
    }
}
