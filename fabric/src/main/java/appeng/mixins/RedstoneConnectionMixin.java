package appeng.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;

import appeng.block.networking.CableBusBlock;

/**
 * FABRIC: Replaces NeoForge's IBlockExtension#canConnectRedstone. Redstone dust only connects to the sides of a cable
 * that have a part which uses redstone.
 */
@Mixin(RedStoneWireBlock.class)
public class RedstoneConnectionMixin {
    @WrapOperation(method = "getConnectingSide(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Z)Lnet/minecraft/world/level/block/state/properties/RedstoneSide;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/RedStoneWireBlock;shouldConnectTo(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;)Z"))
    private boolean ae2$canConnectRedstone(BlockState state, Direction direction, Operation<Boolean> original,
            @Local(argsOnly = true) BlockGetter level, @Local(argsOnly = true) BlockPos pos) {
        if (state.getBlock() instanceof CableBusBlock cableBus) {
            return cableBus.canConnectRedstone(state, level, pos.relative(direction), direction);
        }
        return original.call(state, direction);
    }
}
