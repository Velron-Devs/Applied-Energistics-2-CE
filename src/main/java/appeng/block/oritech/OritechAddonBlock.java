/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.block.oritech;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import rearth.oritech.block.blocks.addons.MachineAddonBlock;

import appeng.api.integrations.oritech.AddonConsumption;
import appeng.blockentity.oritech.OritechAddonBlockEntity;
import appeng.core.localization.OritechText;

/** A block of AE2 which Oritech treats as a machine addon. */
public abstract class OritechAddonBlock extends MachineAddonBlock {
    private final OritechText tooltip;

    protected OritechAddonBlock(Properties properties, AddonSettings settings, OritechText tooltip) {
        super(properties, settings);
        this.tooltip = tooltip;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
            ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide() && placer instanceof Player player
                && level.getBlockEntity(pos) instanceof OritechAddonBlockEntity addon) {
            addon.setOwner(player);
        }
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
            BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return null;
        }
        return (tickLevel, pos, tickState, blockEntity) -> {
            if (blockEntity instanceof OritechAddonBlockEntity addon) {
                addon.serverTick();
            }
        };
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!level.isClientSide() && !state.is(newState.getBlock()) && state.getValue(MachineAddonBlock.ADDON_USED)
                && level.getBlockEntity(pos) instanceof OritechAddonBlockEntity addon) {
            var machine = addon.getAddonMachine();
            if (machine != null
                    && !(machine instanceof AddonConsumption consumption && consumption.ae2$isConsumingAddons())) {
                machine.initAddons(pos);
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines,
            TooltipFlag flag) {
        lines.add(tooltip.text().withStyle(ChatFormatting.GRAY));
    }
}
