package appeng.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import appeng.block.AEBaseBlock;

/**
 * The sky stone variants of blocks are black on maps, as NeoForge's IBlockExtension#getMapColor.
 */
@Mixin(BlockBehaviour.BlockStateBase.class)
public class MapColorMixin {
    @Inject(method = "getMapColor", at = @At("RETURN"), cancellable = true)
    private void ae2$getMapColor(BlockGetter level, BlockPos pos, CallbackInfoReturnable<MapColor> cir) {
        var state = (BlockState) (Object) this;
        if (state.getBlock() instanceof AEBaseBlock block && block.isSkyStoneVariant()) {
            cir.setReturnValue(block.getMapColor(state, level, pos, cir.getReturnValue()));
        }
    }
}
