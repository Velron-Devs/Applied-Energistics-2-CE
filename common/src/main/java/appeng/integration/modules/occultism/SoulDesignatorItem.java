package appeng.integration.modules.occultism;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.api.ids.AEComponents;
import appeng.hooks.AEToolItem;
import appeng.integration.modules.occultism.summoner.SummonAnchorBlock;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.items.AEBaseItem;
import appeng.util.InteractionUtil;

/**
 * Sets the filter of a Soul Altar by clicking mobs, and links Summoning Anchors to a Summoner.
 */
public class SoulDesignatorItem extends AEBaseItem implements AEToolItem {
    public SoulDesignatorItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var player = context.getPlayer();
        if (player == null || !InteractionUtil.isInAlternateUseMode(player)) {
            return InteractionResult.PASS;
        }
        if (level.getBlockEntity(pos) instanceof SoulAltarBlockEntity) {
            if (!level.isClientSide()) {
                stack.set(AEComponents.SOUL_ALTAR, GlobalPos.of(level.dimension(), pos));
                tellLinked(player, pos, OccultismText.DesignatorLinked);
            }
        } else if (level.getBlockEntity(pos) instanceof SummonerBlockEntity) {
            if (!level.isClientSide()) {
                stack.set(OccultismContent.LINKED_SUMMONER, GlobalPos.of(level.dimension(), pos));
                tellLinked(player, pos, OccultismText.DesignatorSummoner);
            }
        } else if (level.getBlockState(pos).getBlock() instanceof SummonAnchorBlock) {
            if (!level.isClientSide()) {
                toggleAnchor(player, stack, pos);
            }
        } else {
            return InteractionResult.PASS;
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    private static void tellLinked(Player player, BlockPos pos, OccultismText message) {
        tell(player, message.text(pos.getX(), pos.getY(), pos.getZ()), true);
        player.level().playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.2F);
    }

    private static void toggleAnchor(Player player, ItemStack stack, BlockPos pos) {
        if (!stack.has(OccultismContent.LINKED_SUMMONER)) {
            tell(player, OccultismText.DesignatorNoSummoner.text(), false);
            return;
        }
        if (!(getLinked(player, stack.get(OccultismContent.LINKED_SUMMONER)) instanceof SummonerBlockEntity summoner)) {
            tell(player, OccultismText.DesignatorSummonerUnavailable.text(), false);
            return;
        }
        var used = summoner.toggleAnchor(pos);
        if (used == null) {
            tell(player, OccultismText.DesignatorAnchorsFull.text(), false);
        } else {
            tell(player, (used ? OccultismText.DesignatorAnchorLinked : OccultismText.DesignatorAnchorUnlinked).text(),
                    true);
        }
    }

    public static void designate(Player player, ItemStack stack, EntityType<?> type) {
        if (!stack.has(AEComponents.SOUL_ALTAR)) {
            tell(player, OccultismText.DesignatorNotLinked.text(), false);
            return;
        }
        if (!(getLinked(player, stack.get(AEComponents.SOUL_ALTAR)) instanceof SoulAltarBlockEntity altar)) {
            tell(player, OccultismText.DesignatorUnavailable.text(), false);
            return;
        }
        var name = type.getDescription();
        switch (altar.toggleInFilter(type)) {
            case ADDED -> tell(player, OccultismText.DesignatorAdded.text(name), true);
            case REMOVED -> tell(player, OccultismText.DesignatorRemoved.text(name), true);
            case FULL -> tell(player, OccultismText.DesignatorFull.text(), false);
            case SOULLESS -> tell(player, OccultismText.DesignatorSoulless.text(name), false);
        }
    }

    @Nullable
    private static BlockEntity getLinked(Player player, @Nullable GlobalPos linked) {
        var level = player.level();
        return linked != null && linked.dimension().equals(level.dimension()) && level.isLoaded(linked.pos())
                ? level.getBlockEntity(linked.pos())
                : null;
    }

    private static void tell(Player player, Component message, boolean done) {
        player.displayClientMessage(message.copy().withStyle(done ? ChatFormatting.GREEN : ChatFormatting.RED), true);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        var linked = stack.get(AEComponents.SOUL_ALTAR);
        if (linked == null) {
            lines.add(OccultismText.DesignatorNotLinked.text().withStyle(ChatFormatting.GRAY));
        } else {
            var pos = linked.pos();
            lines.add(OccultismText.DesignatorTarget.text(pos.getX(), pos.getY(), pos.getZ())
                    .withStyle(ChatFormatting.GOLD));
            lines.add(OccultismText.DesignatorHint.text().withStyle(ChatFormatting.GRAY));
        }
        var summoner = stack.get(OccultismContent.LINKED_SUMMONER);
        if (summoner != null) {
            var pos = summoner.pos();
            lines.add(OccultismText.DesignatorSummonerTarget.text(pos.getX(), pos.getY(), pos.getZ())
                    .withStyle(ChatFormatting.GOLD));
            lines.add(OccultismText.DesignatorSummonerHint.text().withStyle(ChatFormatting.GRAY));
        }
        super.appendHoverText(stack, context, lines, advancedTooltips);
    }
}
