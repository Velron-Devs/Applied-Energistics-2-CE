package appeng.mixins.industrialforegoingsouls;

import com.buuz135.industrialforegoingsouls.block.tile.SoulSurgeBlockEntity;
import com.hrznstudio.titanium.block.RotatableBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import appeng.resourcecells.compat.soul.SoulClaims;

/**
 * A Soul Surge does not accelerate, or use souls for, a machine that a Soul Broadcast or Soul Card already accelerates.
 * <p>
 * From Applied Soul (MIT, Y_Xiao233).
 */
@Mixin(SoulSurgeBlockEntity.class)
public abstract class SoulSurgeBlockEntityMixin {
    @Inject(method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lcom/buuz135/industrialforegoingsouls/block/tile/SoulSurgeBlockEntity;)V", at = @At("HEAD"), cancellable = true)
    private void ae2$skipClaimedMachine(Level level, BlockPos pos, BlockState state, SoulSurgeBlockEntity surge,
            CallbackInfo ci) {
        if (level instanceof ServerLevel serverLevel && state.hasProperty(RotatableBlock.FACING_ALL)
                && SoulClaims.isClaimed(serverLevel,
                        pos.relative(state.getValue(RotatableBlock.FACING_ALL).getOpposite()))) {
            ci.cancel();
        }
    }
}
