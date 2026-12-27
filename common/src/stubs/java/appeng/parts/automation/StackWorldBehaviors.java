package appeng.parts.automation;

import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;

import appeng.api.behaviors.ExternalStorageStrategy;
import appeng.api.behaviors.PickupStrategy;
import appeng.api.behaviors.PlacementStrategy;
import appeng.api.behaviors.StackExportStrategy;
import appeng.api.behaviors.StackImportStrategy;
import appeng.api.stacks.AEKeyType;

public final class StackWorldBehaviors {
    public static void registerImportStrategy(AEKeyType type, StackImportStrategy.Factory factory) {
    }

    public static void registerExportStrategy(AEKeyType type, StackExportStrategy.Factory factory) {
    }

    public static void registerExternalStorageStrategy(AEKeyType type, ExternalStorageStrategy.Factory factory) {
    }

    public static void registerPlacementStrategy(AEKeyType type, PlacementStrategy.Factory factory) {
    }

    public static void registerPickupStrategy(AEKeyType type, PickupStrategy.Factory factory) {
    }

    public static Predicate<AEKeyType> hasImportStrategyTypeFilter() {
        throw new AssertionError();
    }

    public static Set<AEKeyType> withImportStrategy() {
        throw new AssertionError();
    }

    public static Set<AEKeyType> withExportStrategy() {
        throw new AssertionError();
    }

    public static StackImportStrategy createImportFacade(ServerLevel level, BlockPos fromPos, Direction fromSide,
            Predicate<AEKeyType> forTypes) {
        throw new AssertionError();
    }

    public static StackExportStrategy createExportFacade(ServerLevel level, BlockPos fromPos, Direction fromSide) {
        throw new AssertionError();
    }

    public static Map<AEKeyType, ExternalStorageStrategy> createExternalStorageStrategies(ServerLevel level,
            BlockPos fromPos, Direction fromSide) {
        throw new AssertionError();
    }

}
