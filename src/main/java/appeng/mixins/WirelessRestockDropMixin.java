/*
 * Based on the restock mixins of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.mixins;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

import appeng.wireless.WirelessFeatures;

/**
 * Restocks the held stack after items were dropped from it.
 */
@Mixin(ServerPlayer.class)
public class WirelessRestockDropMixin {
    @Inject(method = "drop(Z)Z", at = @At("HEAD"))
    private void ae2$rememberDroppedItem(boolean dropStack, CallbackInfoReturnable<Boolean> cir,
            @Share("before") LocalRef<ItemStack> before) {
        before.set(((ServerPlayer) (Object) this).getMainHandItem().copy());
    }

    @Inject(method = "drop(Z)Z", at = @At("RETURN"))
    private void ae2$restockDroppedItem(boolean dropStack, CallbackInfoReturnable<Boolean> cir,
            @Share("before") LocalRef<ItemStack> before) {
        if (cir.getReturnValue() && before.get() != null) {
            WirelessFeatures.restockHand((ServerPlayer) (Object) this, InteractionHand.MAIN_HAND, before.get());
        }
    }
}
