/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.mixins.oritech;

import java.util.List;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.block.entity.interaction.ShrinkerBlockEntity;

import appeng.integration.modules.oritech.AddonConsumption;
import appeng.integration.modules.oritech.MEAddonBlockEntity;

/** The machine shrinker must drop provider and interface addons instead of swallowing them. */
@Mixin(value = ShrinkerBlockEntity.class, remap = false)
public abstract class ShrinkerBlockEntityMixin implements AddonConsumption {
    @Unique
    private boolean ae2$consumingAddons;

    @Override
    public boolean ae2$isConsumingAddons() {
        return ae2$consumingAddons;
    }

    @WrapOperation(method = "doShrink", at = @At(value = "INVOKE", target = "Ljava/util/List;reversed()Ljava/util/List;"))
    private List<BlockPos> ae2$snapshotAddons(List<BlockPos> addons, Operation<List<BlockPos>> original) {
        return original.call(List.copyOf(addons));
    }

    @WrapOperation(method = "doShrink", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z", remap = true))
    private boolean ae2$consumeAddon(Level level, BlockPos pos, BlockState state, int flags,
            Operation<Boolean> original) {
        var wasConsuming = ae2$consumingAddons;
        ae2$consumingAddons = true;
        try {
            var addon = level.getBlockEntity(pos);
            if (addon instanceof MEAddonBlockEntity) {
                Block.dropResources(level.getBlockState(pos), level, pos, addon);
            }
            return original.call(level, pos, state, flags);
        } finally {
            ae2$consumingAddons = wasConsuming;
        }
    }
}
