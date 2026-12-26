package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.wireless.WirelessFeatures;

/**
 * Restocks arrows, as NeoForge's ArrowLooseEvent.
 */
@Mixin(BowItem.class)
public class WirelessRestockBowMixin {
    @Inject(method = "releaseUsing", at = @At("HEAD"))
    private void ae2$restockArrows(ItemStack bow, Level level, LivingEntity entity, int timeLeft, CallbackInfo ci) {
        if (entity instanceof ServerPlayer player) {
            WirelessFeatures.onArrowLoose(player, bow);
        }
    }
}
