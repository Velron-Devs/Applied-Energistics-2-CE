package appeng.block.connector;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.connector.ConnectorBlockEntity;
import appeng.core.localization.ConnectorText;
import appeng.block.OptionalBlock;

public class ConnectorBlock extends AEBaseEntityBlock<ConnectorBlockEntity> implements OptionalBlock {
    private final ConnectorType type;

    public ConnectorBlock(Properties properties, ConnectorType type) {
        super(properties);
        this.type = type;
    }

    public ConnectorType type() {
        return type;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hit) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof ConnectorBlockEntity be) {
            player.displayClientMessage(be.describeUsage(), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip,
            TooltipFlag flag) {
        tooltip.add(ConnectorText.Tooltip.text(type.modName()).withStyle(ChatFormatting.GRAY));
    }
}
