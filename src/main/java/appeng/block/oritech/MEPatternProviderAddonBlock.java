/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.block.oritech;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import appeng.blockentity.oritech.MEPatternProviderAddonBlockEntity;
import appeng.core.localization.OritechText;

public class MEPatternProviderAddonBlock extends MEAddonBlock {
    public MEPatternProviderAddonBlock(Properties properties) {
        super(properties, OritechText.TooltipPatternAddon);
    }

    @Override
    public Class<? extends BlockEntity> getBlockEntityType() {
        return MEPatternProviderAddonBlockEntity.class;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MEPatternProviderAddonBlockEntity(pos, state);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
            ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MEPatternProviderAddonBlockEntity provider) {
            provider.setCustomName(stack.get(DataComponents.CUSTOM_NAME));
        }
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        var drops = super.getDrops(state, builder);
        if (builder.getOptionalParameter(
                LootContextParams.BLOCK_ENTITY) instanceof MEPatternProviderAddonBlockEntity provider
                && provider.getCustomName() != null) {
            for (var stack : drops) {
                if (stack.is(asItem())) {
                    stack.set(DataComponents.CUSTOM_NAME, provider.getCustomName());
                }
            }
        }
        return drops;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos,
            boolean isMoving) {
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MEPatternProviderAddonBlockEntity provider) {
            provider.getLogic().updateRedstoneState();
        }
    }
}
