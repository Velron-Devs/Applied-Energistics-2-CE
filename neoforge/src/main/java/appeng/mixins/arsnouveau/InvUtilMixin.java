package appeng.mixins.arsnouveau;

import com.hollingsworth.arsnouveau.api.util.InvUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.resourcecells.compat.ArsNouveauNetworkAccess;

/**
 * Gives spells and creatures next to an interface the items of its network.
 */
@Pseudo
@Mixin(value = InvUtil.class, remap = false)
public abstract class InvUtilMixin {
    @WrapOperation(method = "adjacentInventories", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getCapability(Lnet/neoforged/neoforge/capabilities/BlockCapability;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/BlockEntity;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object useNetwork(Level level, BlockCapability<?, ?> capability, BlockPos pos, BlockState state,
            BlockEntity blockEntity, Object side, Operation<Object> original) {
        return ArsNouveauNetworkAccess.getAdjacentInventory(level, pos, (Direction) side,
                (IItemHandler) original.call(level, capability, pos, state, blockEntity, side));
    }
}
