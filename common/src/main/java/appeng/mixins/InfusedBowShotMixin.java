package appeng.mixins;

import java.util.List;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * Takes the arrow that the Anima Bow shoots out of its network.
 */
@Mixin(ProjectileWeaponItem.class)
public class InfusedBowShotMixin {
    @ModifyReturnValue(method = "draw", at = @At("RETURN"))
    private static List<ItemStack> ae2$payArrow(List<ItemStack> shot, ItemStack weapon, ItemStack ammo,
            LivingEntity shooter) {
        return RitualInfusions.payArrow(shooter, weapon, ammo, shot);
    }
}
