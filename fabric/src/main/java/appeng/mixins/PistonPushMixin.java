package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

import appeng.decorative.solid.BuddingCertusQuartzBlock;
import appeng.decorative.solid.CertusQuartzClusterBlock;

/**
 * FABRIC: NeoForge asks the block, vanilla only knows the block properties. Pistons break budding quartz and its buds.
 */
@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class PistonPushMixin {
    @Shadow
    public abstract Block getBlock();

    @Shadow
    protected abstract BlockState asState();

    @Inject(method = "getPistonPushReaction", at = @At("HEAD"), cancellable = true)
    private void ae2$getPistonPushReaction(CallbackInfoReturnable<PushReaction> cir) {
        if (getBlock() instanceof BuddingCertusQuartzBlock block) {
            cir.setReturnValue(block.getPistonPushReaction(asState()));
        } else if (getBlock() instanceof CertusQuartzClusterBlock block) {
            cir.setReturnValue(block.getPistonPushReaction(asState()));
        }
    }
}
