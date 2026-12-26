package appeng.resourcecells;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.StorageCells;
import appeng.items.storage.BasicStorageCell;

/**
 * Experience cell that can be filled and emptied by the player holding it, which works without any other mod.
 */
public class XpStorageCell extends BasicStorageCell {
    public XpStorageCell(Properties properties, double idleDrain, long kilobytes, long bytesPerType) {
        super(properties, idleDrain, kilobytes, bytesPerType, 1, ResourceType.XP.keyType());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        super.appendHoverText(stack, context, lines, advancedTooltips);
        lines.add(ResourceText.XP_CELL_HINT.text().withStyle(ChatFormatting.GRAY));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        var cell = StorageCells.getCellInventory(stack, null);
        if (cell == null) {
            return InteractionResultHolder.pass(stack);
        }

        var key = ResourceType.XP.key();
        var stored = cell.getAvailableStacks().get(key);
        var takingOut = player.isShiftKeyDown();

        // An empty cell can still be disassembled by sneak-clicking
        if (takingOut && stored <= 0) {
            return super.use(level, player, hand);
        }

        if (player instanceof ServerPlayer serverPlayer) {
            var source = IActionSource.ofPlayer(player);
            if (takingOut) {
                var amount = cell.extract(key, Math.min(stored, Integer.MAX_VALUE / 2), Actionable.MODULATE, source);
                serverPlayer.giveExperiencePoints((int) amount);
            } else {
                var points = getExperiencePoints(serverPlayer);
                var inserted = cell.insert(key, points, Actionable.MODULATE, source);
                if (inserted > 0) {
                    serverPlayer.setExperienceLevels(0);
                    serverPlayer.setExperiencePoints(0);
                    serverPlayer.giveExperiencePoints((int) (points - inserted));
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        var cell = StorageCells.getCellInventory(stack, null);
        if (cell != null && !cell.getAvailableStacks().isEmpty()) {
            return InteractionResult.PASS;
        }
        return super.onItemUseFirst(stack, context);
    }

    private static long getExperiencePoints(Player player) {
        long level = player.experienceLevel;
        long points;
        if (level <= 16) {
            points = level * level + 6 * level;
        } else if (level <= 31) {
            points = (5 * level * level - 81 * level + 720) / 2;
        } else {
            points = (9 * level * level - 325 * level + 4440) / 2;
        }
        return points + Math.round(player.experienceProgress * player.getXpNeededForNextLevel());
    }
}
