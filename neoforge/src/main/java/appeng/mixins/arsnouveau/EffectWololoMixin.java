package appeng.mixins.arsnouveau;

import com.hollingsworth.arsnouveau.api.ANFakePlayer;
import com.hollingsworth.arsnouveau.common.spell.effect.EffectWololo;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.implementations.blockentities.IColorableBlockEntity;
import appeng.api.util.AEColor;

/**
 * Lets the spell color cables. Without a dye it does nothing else.
 */
@Pseudo
@Mixin(value = EffectWololo.class, remap = false)
public abstract class EffectWololoMixin {
    @ModifyExpressionValue(method = "onResolveBlock", at = @At(value = "INVOKE", target = "Lcom/hollingsworth/arsnouveau/common/spell/effect/EffectWololo;getDye(Lnet/minecraft/world/entity/LivingEntity;Lcom/hollingsworth/arsnouveau/api/spell/SpellStats;Lcom/hollingsworth/arsnouveau/api/spell/SpellContext;)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack colorBlock(ItemStack stack, @Local(argsOnly = true) BlockHitResult hit,
            @Local(argsOnly = true) Level level, @Local(argsOnly = true) LivingEntity shooter) {
        if (stack.getItem() instanceof DyeItem dye && level instanceof ServerLevel serverLevel
                && level.getBlockEntity(hit.getBlockPos()) instanceof IColorableBlockEntity colorable) {
            colorable.recolourBlock(hit.getDirection(), AEColor.fromDye(dye.getDyeColor()),
                    ANFakePlayer.getOrFakePlayer(serverLevel, shooter));
            return ItemStack.EMPTY;
        }
        return stack;
    }
}
