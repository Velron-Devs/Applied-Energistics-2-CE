package appeng.client.render;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.color.block.BlockColor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.blockentities.IColorableBlockEntity;
import appeng.api.util.AEColor;

/**
 * Tints the casing of a painted ME controller. Unpainted controllers are not tinted at all.
 */
public class ControllerBlockColor implements BlockColor {

    public static final ControllerBlockColor INSTANCE = new ControllerBlockColor();

    @Override
    public int getColor(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos,
            int tintIndex) {
        if (level != null && pos != null && level.getBlockEntity(pos) instanceof IColorableBlockEntity colorable
                && colorable.getColor() != AEColor.TRANSPARENT) {
            return 0xFF000000 | colorable.getColor().mediumVariant;
        }

        return -1;
    }
}
