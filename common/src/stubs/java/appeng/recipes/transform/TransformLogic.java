package appeng.recipes.transform;

import java.util.function.Predicate;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.material.FluidState;

public final class TransformLogic {
    public static boolean canTransformInFluid(ItemEntity entity, FluidState fluid) {
        throw new AssertionError();
    }

    public static boolean canTransformInAnyFluid(ItemEntity entity) {
        throw new AssertionError();
    }

    public static boolean canTransformInExplosion(ItemEntity entity) {
        throw new AssertionError();
    }

    public static boolean tryTransform(ItemEntity entity, Predicate<TransformCircumstance> circumstancePredicate) {
        throw new AssertionError();
    }

}
