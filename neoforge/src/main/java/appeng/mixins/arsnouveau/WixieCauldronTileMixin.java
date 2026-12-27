package appeng.mixins.arsnouveau;

import java.util.List;

import com.hollingsworth.arsnouveau.common.block.tile.WixieCauldronTile;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.resourcecells.compat.ArsNouveauNetworkAccess;

/**
 * Makes a wixie craft what the patterns of a pattern provider next to its cauldron make, as if it was on a pedestal.
 */
@Pseudo
@Mixin(value = WixieCauldronTile.class, remap = false)
public abstract class WixieCauldronTileMixin {
    @ModifyExpressionValue(method = "rotateCraft", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;"))
    private BlockEntity addPatterns(BlockEntity blockEntity, @Local List<ItemStack> craftables) {
        ArsNouveauNetworkAccess.addPatternOutputs(blockEntity, craftables);
        return blockEntity;
    }
}
