package appeng.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import appeng.integration.modules.occultism.infusion.RitualInfusions;

/**
 * Lets the Anima Bow find the arrows of its network.
 */
@Mixin(Player.class)
public class InfusedBowMixin {
    @ModifyReturnValue(method = "getProjectile", at = @At("RETURN"))
    private ItemStack ae2$findArrow(ItemStack found, ItemStack bow) {
        return RitualInfusions.findArrow((Player) (Object) this, bow, found);
    }
}
