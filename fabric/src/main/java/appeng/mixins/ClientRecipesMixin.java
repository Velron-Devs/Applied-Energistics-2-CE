package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;

import appeng.recipes.transform.TransformLogic;

/**
 * FABRIC: Replaces NeoForge's RecipesUpdatedEvent.
 */
@Mixin(ClientPacketListener.class)
public class ClientRecipesMixin {
    @Inject(method = "handleUpdateRecipes", at = @At("TAIL"))
    private void ae2$onRecipesUpdated(ClientboundUpdateRecipesPacket packet, CallbackInfo ci) {
        TransformLogic.onClientRecipesUpdated();
    }
}
