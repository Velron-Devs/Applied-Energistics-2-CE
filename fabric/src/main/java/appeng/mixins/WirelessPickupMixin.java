package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

import appeng.integration.modules.occultism.infusion.RitualInfusions;
import appeng.wireless.WirelessFeatures;

/**
 * Lets wireless terminals and Gathering Greaves pick items up into the network, as NeoForge's ItemEntityPickupEvent.
 */
@Mixin(ItemEntity.class)
public class WirelessPickupMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    private void ae2$pickUpIntoNetwork(Player player, CallbackInfo ci) {
        var entity = (ItemEntity) (Object) this;
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        var allowed = !entity.hasPickUpDelay() && (entity.target == null || entity.target.equals(player.getUUID()));
        if (allowed && RitualInfusions.pickUp(serverPlayer, entity)
                || WirelessFeatures.onItemPickup(serverPlayer, entity)) {
            ci.cancel();
        }
    }
}
