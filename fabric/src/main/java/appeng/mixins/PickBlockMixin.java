package appeng.mixins;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.client.Minecraft;

import appeng.client.PickBlockFromNetwork;

/**
 * Lets pick-block get the block from the network before vanilla looks for it.
 */
@Mixin(Minecraft.class)
public class PickBlockMixin {
    @WrapWithCondition(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;pickBlock()V"))
    private boolean ae2$pickBlockFromNetwork(Minecraft minecraft) {
        return !PickBlockFromNetwork.tryPickBlock();
    }
}
