/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.mixins.oritech;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;

import rearth.oritech.block.entity.addons.CombiAddonEntity;
import rearth.oritech.util.MachineAddonController;

import appeng.integration.modules.oritech.OritechAddonBlockEntity;
import appeng.integration.modules.oritech.OritechAddonScan;

/** Keeps ME addons working next to a combined addon, whose stats stay the only ones counted. */
@Mixin(value = MachineAddonController.class, remap = false)
public interface MachineAddonControllerMixin {
    @Inject(method = "getAllAddons", at = @At("RETURN"), cancellable = true)
    private void ae2$includeMEAddons(BlockPos brokenAddon,
            CallbackInfoReturnable<List<MachineAddonController.AddonBlock>> callback) {
        var result = OritechAddonScan.withHeart((MachineAddonController) this, brokenAddon);
        if (result != null) {
            callback.setReturnValue(result);
        }
    }

    @Inject(method = "gatherAddonStats", at = @At("HEAD"), cancellable = true)
    private void ae2$preserveHeartStats(List<MachineAddonController.AddonBlock> addons, CallbackInfo callback) {
        var heart = addons.stream().filter(addon -> addon.addonEntity() instanceof CombiAddonEntity).limit(1)
                .toList();
        // With only the combined addon left in the list, this does not recurse
        if (!heart.isEmpty()
                && addons.stream().anyMatch(addon -> addon.addonEntity() instanceof OritechAddonBlockEntity)) {
            ((MachineAddonController) this).gatherAddonStats(heart);
            callback.cancel();
        }
    }
}
