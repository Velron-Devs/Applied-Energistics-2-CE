/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.block.oritech;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import appeng.blockentity.oritech.MEInterfaceAddonBlockEntity;
import appeng.core.localization.OritechText;

public class MEInterfaceAddonBlock extends MEAddonBlock {
    public MEInterfaceAddonBlock(Properties properties) {
        super(properties, OritechText.TooltipInterfaceAddon);
    }

    @Override
    public Class<? extends BlockEntity> getBlockEntityType() {
        return MEInterfaceAddonBlockEntity.class;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MEInterfaceAddonBlockEntity(pos, state);
    }
}
