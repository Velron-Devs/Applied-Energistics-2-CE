package appeng.mixins.occult;

import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import appeng.core.definitions.occult.OccultModule;
import appeng.api.integrations.occultism.spirit.SpiritNames;

import com.klikli_dev.occultism.util.ItemNBTUtil;

/**
 * Gives summoned spirits the canonical name, so the books and lamps of a kind stack. Occultism is optional.
 */
@Pseudo
@Mixin(targets = "com.klikli_dev.occultism.util.ItemNBTUtil", remap = false)
public abstract class ItemNBTUtilMixin {
    @Inject(method = "generateBoundSpiritName", at = @At("HEAD"), cancellable = true)
    private static void ae2$useCanonicalName(ItemStack stack, CallbackInfo ci) {
        if (!OccultModule.isActive()) {
            return;
        }
        SpiritNames.canonicalFor(stack).ifPresent(name -> {
            ItemNBTUtil.setBoundSpiritName(stack, name);
            ci.cancel();
        });
    }
}
