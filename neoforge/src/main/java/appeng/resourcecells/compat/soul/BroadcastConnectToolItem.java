package appeng.resourcecells.compat.soul;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import appeng.api.ids.AEComponents;
import appeng.items.AEBaseItem;

/**
 * Links machines to a Soul Broadcast: right-click the broadcast to select it (again to clear the selection), then
 * right-click machines to link or unlink them. Right-clicking the air while sneaking clears the selection. Holding it
 * highlights the selected broadcast and the machines linked to it (see {@code BroadcastHighlightRenderer}). Adapted
 * from Applied Soul's {@code BroadcastConnectToolItem} (MIT, Y_Xiao233).
 */
public class BroadcastConnectToolItem extends AEBaseItem {
    public BroadcastConnectToolItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public static @Nullable GlobalPos getTarget(ItemStack stack) {
        return stack.get(AEComponents.BROADCAST_TARGET);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown() && getTarget(stack) != null) {
            if (!level.isClientSide()) {
                stack.remove(AEComponents.BROADCAST_TARGET);
                tell(player, SoulText.BroadcastCleared.text(), true);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        return InteractionResultHolder.pass(stack);
    }

    // Before the clicked block is used, so that linking a machine never opens its screen.
    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        var player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }

        var pos = context.getClickedPos();
        var here = GlobalPos.of(level.dimension(), pos);
        var target = getTarget(stack);

        if (level.getBlockEntity(pos) instanceof SoulBroadcastBlockEntity) {
            if (here.equals(target)) {
                stack.remove(AEComponents.BROADCAST_TARGET);
                tell(player, SoulText.BroadcastCleared.text(), true);
            } else {
                stack.set(AEComponents.BROADCAST_TARGET, here);
                tell(player, SoulText.BroadcastSelected.text(pos.getX(), pos.getY(), pos.getZ()), true);
            }
            return InteractionResult.SUCCESS;
        }

        if (target == null) {
            tell(player, SoulText.BroadcastNeeded.text(), false);
            return InteractionResult.SUCCESS;
        }
        if (!target.dimension().equals(level.dimension())) {
            tell(player, SoulText.BroadcastOtherDimension.text(), false);
            return InteractionResult.SUCCESS;
        }
        if (!(level.getBlockEntity(target.pos()) instanceof SoulBroadcastBlockEntity broadcast)) {
            stack.remove(AEComponents.BROADCAST_TARGET);
            tell(player, SoulText.BroadcastMissing.text(), false);
            return InteractionResult.SUCCESS;
        }

        switch (broadcast.toggle(pos)) {
            case CONNECTED -> tell(player, SoulText.MachineConnected.text(), true);
            case DISCONNECTED -> tell(player, SoulText.MachineDisconnected.text(), true);
            case TAKEN -> tell(player, SoulText.MachineTaken.text(), false);
            case OUT_OF_RANGE -> tell(player, SoulText.MachineOutOfRange.text(broadcast.getRange()), false);
            case CANNOT_ACCELERATE -> tell(player, SoulText.MachineCannotAccelerate.text(), false);
        }
        return InteractionResult.SUCCESS;
    }

    private static void tell(Player player, Component message, boolean done) {
        player.displayClientMessage(message.copy().withStyle(done ? ChatFormatting.GREEN : ChatFormatting.RED), true);
    }

    @Override
    @SuppressWarnings("deprecation") // Item#appendHoverText: deprecated in 26.1 with no replacement; AE2 overrides it
                                     // too
    public void appendHoverText(
            ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        var target = getTarget(stack);
        if (target != null) {
            var pos = target.pos();
            lines.add(SoulText.BroadcastTarget.text(pos.getX(), pos.getY(), pos.getZ())
                    .withStyle(ChatFormatting.GOLD));
            lines.add(SoulText.BroadcastDimension.text(target.dimension().location().toString())
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
