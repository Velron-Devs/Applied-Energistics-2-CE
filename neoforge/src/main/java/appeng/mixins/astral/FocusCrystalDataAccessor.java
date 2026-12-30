package appeng.mixins.astral;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import hellfirepvp.astralsorcery.common.tile.TileStarlightFocusCrystal;

@Mixin(value = TileStarlightFocusCrystal.Data.class, remap = false)
public interface FocusCrystalDataAccessor {
    @Invoker("setIsOnFocalNode")
    void appliedas$setIsOnFocalNode(boolean active);
}
