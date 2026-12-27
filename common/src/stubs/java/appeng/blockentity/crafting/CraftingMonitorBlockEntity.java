package appeng.blockentity.crafting;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.blockentities.IColorableBlockEntity;
import appeng.api.stacks.GenericStack;
import appeng.api.util.AEColor;

public class CraftingMonitorBlockEntity extends CraftingBlockEntity implements IColorableBlockEntity {
    public CraftingMonitorBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public void setJob(@Nullable GenericStack stack) {
    }

    @Nullable
    public GenericStack getJobProgress() {
        throw new AssertionError();
    }

    public AEColor getColor() {
        throw new AssertionError();
    }

    public boolean recolourBlock(Direction side, AEColor newPaintedColor, Player who) {
        throw new AssertionError();
    }

}
