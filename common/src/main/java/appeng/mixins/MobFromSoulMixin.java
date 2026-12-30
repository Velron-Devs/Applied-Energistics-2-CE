package appeng.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import appeng.integration.modules.occultism.SoulMobs;

/**
 * Mobs made from a soul have no loot nor experience, but they do drop what they were given.
 */
@Mixin(LivingEntity.class)
public class MobFromSoulMixin {
    @ModifyExpressionValue(method = "dropAllDeathLoot", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;shouldDropLoot()Z"))
    private boolean ae2$hasLoot(boolean original) {
        return original && !ae2$isFromSoul();
    }

    @WrapWithCondition(method = "dropAllDeathLoot", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;dropExperience(Lnet/minecraft/world/entity/Entity;)V"))
    private boolean ae2$hasExperience(LivingEntity mob, Entity killer) {
        return !ae2$isFromSoul();
    }

    @Unique
    private boolean ae2$isFromSoul() {
        return SoulMobs.isFromSoul((Entity) (Object) this);
    }
}
