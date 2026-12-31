package appeng.compattest.mixin;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import mekanism.common.tile.qio.TileEntityQIODashboard;

/**
 * An interface of Mekanism asks for getLevel() by the name it has in the published game. Loom does not rename it for
 * dev runs, where the dashboard would crash without this.
 */
@Mixin(value = TileEntityQIODashboard.class, remap = false)
public abstract class QioDashboardMixin {
    public Level method_10997() {
        return ((BlockEntity) (Object) this).getLevel();
    }
}
