package appeng.mixins.connector;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import appeng.me.storage.connector.ConnectorIndex;

/**
 * Tells the ME connectors about placed, broken and changed blocks around them.
 */
@Mixin(ServerLevel.class)
public abstract class BlockStateChangedMixin {
    @Inject(method = "onBlockStateChange", at = @At("HEAD"))
    private void ae2$onConnectorBlockChanged(BlockPos pos, BlockState oldState, BlockState newState, CallbackInfo ci) {
        ConnectorIndex.onBlockStateChanged((ServerLevel) (Object) this, pos, newState);
    }
}
