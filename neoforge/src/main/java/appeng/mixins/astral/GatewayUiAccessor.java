package appeng.mixins.astral;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import hellfirepvp.astralsorcery.client.helper.GatewayInterfaceRenderHelper;
import hellfirepvp.astralsorcery.client.helper.GatewayUserInterface;

@Mixin(value = GatewayInterfaceRenderHelper.class, remap = false)
public interface GatewayUiAccessor {
    @Accessor("currentUI")
    void appliedas$setCurrentUI(GatewayUserInterface ui);
}
