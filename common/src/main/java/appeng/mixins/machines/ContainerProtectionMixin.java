package appeng.mixins.machines;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;

import appeng.helpers.machines.ContainerProtection;

/**
 * For the AE Container Protection. The first injection is only there to say it before the player has dug through.
 */
@Mixin(ServerPlayerGameMode.class)
public class ContainerProtectionMixin {
    @Shadow
    @Final
    protected ServerPlayer player;

    @Inject(method = "handleBlockBreakAction", at = @At("HEAD"), cancellable = true)
    private void ae2$refuseToStart(BlockPos pos, ServerboundPlayerActionPacket.Action action, Direction side,
            int maxBuildHeight, int sequence, CallbackInfo ci) {
        if (action == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK
                && player.canInteractWithBlock(pos, 1.0) && ContainerProtection.refuse(player, pos)) {
            ci.cancel();
        }
    }

    @WrapMethod(method = "destroyBlock")
    private boolean ae2$protectContainers(BlockPos pos, Operation<Boolean> original) {
        return ContainerProtection.destroyBlock(player, pos, () -> original.call(pos));
    }
}
