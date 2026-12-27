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
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import appeng.wireless.WirelessFeatures;

/**
 * Restocks the used stack from the network after it was used.
 */
@Mixin(ServerPlayerGameMode.class)
public class WirelessRestockGameModeMixin {
    @Inject(method = "useItem", at = @At("HEAD"))
    private void ae2$rememberUsedItem(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand,
            CallbackInfoReturnable<InteractionResult> cir, @Share("before") LocalRef<ItemStack> before) {
        before.set(stack.copy());
    }

    @Inject(method = "useItem", at = @At("RETURN"))
    private void ae2$restockUsedItem(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand,
            CallbackInfoReturnable<InteractionResult> cir, @Share("before") LocalRef<ItemStack> before) {
        ae2$restock(player, hand, before.get());
    }

    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void ae2$rememberPlacedItem(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand,
            BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir,
            @Share("before") LocalRef<ItemStack> before) {
        before.set(stack.copy());
    }

    @Inject(method = "useItemOn", at = @At("RETURN"))
    private void ae2$restockPlacedItem(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand,
            BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir,
            @Share("before") LocalRef<ItemStack> before) {
        ae2$restock(player, hand, before.get());
    }

    private static void ae2$restock(ServerPlayer player, InteractionHand hand, ItemStack before) {
        // Only when something was actually used up
        if (before != null && !before.isEmpty() && player.getItemInHand(hand).getCount() < before.getCount()) {
            WirelessFeatures.restockHand(player, hand, before);
        }
    }
}
