package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

import appeng.wireless.WirelessFeatures;

/**
 * Lets wireless terminals pick items up into the network, as NeoForge's ItemEntityPickupEvent.
 */
@Mixin(ItemEntity.class)
public class WirelessPickupMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    private void ae2$pickUpIntoNetwork(Player player, CallbackInfo ci) {
        if (player instanceof ServerPlayer serverPlayer
                && WirelessFeatures.onItemPickup(serverPlayer, (ItemEntity) (Object) this)) {
            ci.cancel();
        }
    }
}
