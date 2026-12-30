package appeng.integration.modules.agriculture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.material.Fluid;

/**
 * Industrial Foregoing only exists for NeoForge.
 */
public final class IndustrialForegoingCompat {
    private IndustrialForegoingCompat() {
    }

    public static boolean isLoaded() {
        return false;
    }

    @Nullable
    public static Fluid latex() {
        return null;
    }

    @Nullable
    public static Fluid pinkSlime() {
        return null;
    }

    @Nullable
    public static Fluid liquidMeat() {
        return null;
    }

    @Nullable
    public static Fluid laserDrillFluid(ServerLevel level, EntityType<?> type) {
        return null;
    }
}
