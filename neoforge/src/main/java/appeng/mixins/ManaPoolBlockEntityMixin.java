package appeng.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;

import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;

import appeng.resourcecells.compat.ManaCraftingTarget;

/**
 * Returns what a pool made to the pattern provider that sent the item, instead of dropping it into the pool.
 */
@Pseudo
@Mixin(ManaPoolBlockEntity.class)
public abstract class ManaPoolBlockEntityMixin {
    @WrapOperation(method = "collideEntityItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private boolean returnToPatternProvider(Level level, Entity result, Operation<Boolean> original,
            ItemEntity input) {
        if (result instanceof ItemEntity item && ManaCraftingTarget.returnInfusion(this, input, item)) {
            return true;
        }
        return original.call(level, result);
    }
}
