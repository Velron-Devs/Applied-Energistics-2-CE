package appeng.mixins.arsnouveau;

import com.hollingsworth.arsnouveau.api.spell.SpellContext;
import com.hollingsworth.arsnouveau.api.spell.SpellResolver;
import com.hollingsworth.arsnouveau.api.spell.SpellStats;
import com.hollingsworth.arsnouveau.common.spell.effect.EffectName;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import appeng.resourcecells.compat.ArsNouveauNetworkAccess;

/**
 * Lets the spell name our blocks and parts.
 */
@Pseudo
@Mixin(value = EffectName.class, remap = false)
public abstract class EffectNameMixin {
    @Shadow
    public abstract Component getName(Level world, LivingEntity shooter, SpellStats spellStats,
            SpellContext spellContext, SpellResolver resolver);

    @Inject(method = "onResolveBlock", at = @At("HEAD"), cancellable = true)
    private void nameBlock(BlockHitResult hit, Level level, LivingEntity shooter, SpellStats stats,
            SpellContext context, SpellResolver resolver, CallbackInfo ci) {
        if (ArsNouveauNetworkAccess.rename(level, hit, getName(level, shooter, stats, context, resolver))) {
            ci.cancel();
        }
    }
}
