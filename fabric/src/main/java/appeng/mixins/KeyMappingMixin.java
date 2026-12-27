package appeng.mixins;

import java.util.Map;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.client.KeyMapping;

import appeng.platform.LoaderClientHooks;

/**
 * FABRIC: NeoForge lets several key mappings share a key. In vanilla only one of them gets it, so AE2's modifier keys
 * would either not work or break sneaking and sprinting. They are left out, see {@link LoaderClientHooks#isHeld}.
 */
@Mixin(KeyMapping.class)
public class KeyMappingMixin {
    @WrapOperation(method = "resetMapping", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object ae2$leaveKeyToOthers(Map<Object, Object> map, Object key, Object mapping,
            Operation<Object> original) {
        if (mapping instanceof KeyMapping keyMapping && LoaderClientHooks.isSharedKey(keyMapping)) {
            return null;
        }
        return original.call(map, key, mapping);
    }

    /**
     * What NeoForge's KeyConflictContext.GUI does: keys for the terminal don't conflict with the ones for the world.
     */
    @Inject(method = "same", at = @At("HEAD"), cancellable = true)
    private void ae2$noConflictWithTerminalKeys(KeyMapping other, CallbackInfoReturnable<Boolean> cir) {
        if (LoaderClientHooks.isGuiKey((KeyMapping) (Object) this) != LoaderClientHooks.isGuiKey(other)) {
            cir.setReturnValue(false);
        }
    }
}
