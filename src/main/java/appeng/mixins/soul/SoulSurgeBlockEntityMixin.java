/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.mixins.soul;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.buuz135.industrialforegoingsouls.block.tile.SoulSurgeBlockEntity;
import com.hrznstudio.titanium.block.RotatableBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import appeng.me.service.soul.SoulAccelerationLocks;

/**
 * Stops Soul Surges from accelerating a block already accelerated by a Soul Card. Industrial Foregoing Souls is
 * optional.
 */
@Pseudo
@Mixin(value = SoulSurgeBlockEntity.class, remap = false)
public abstract class SoulSurgeBlockEntityMixin {
    @Inject(method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;"
            + "Lnet/minecraft/world/level/block/state/BlockState;"
            + "Lcom/buuz135/industrialforegoingsouls/block/tile/SoulSurgeBlockEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isLoaded(Lnet/minecraft/core/BlockPos;)Z"), cancellable = true)
    private void ae2$skipLockedTargets(Level level, BlockPos pos, BlockState state, SoulSurgeBlockEntity surge,
            CallbackInfo ci) {
        if (state.hasProperty(RotatableBlock.FACING_ALL)) {
            var target = pos.relative(state.getValue(RotatableBlock.FACING_ALL).getOpposite());
            if (SoulAccelerationLocks.isLocked(level, target)) {
                ci.cancel();
            }
        }
    }
}
