package appeng.integration.modules.occultism;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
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

import appeng.api.ids.AEComponents;
import appeng.hooks.AEToolItem;
import appeng.items.AEBaseItem;
import appeng.util.InteractionUtil;

/**
 * Sets the filter of a Soul Altar by clicking mobs.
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
        if (player == null || !InteractionUtil.isInAlternateUseMode(player)
                || !(level.getBlockEntity(pos) instanceof SoulAltarBlockEntity)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            stack.set(AEComponents.SOUL_ALTAR, GlobalPos.of(level.dimension(), pos));
            tell(player, OccultismText.DesignatorLinked.text(pos.getX(), pos.getY(), pos.getZ()), true);
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.2F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    public static void designate(Player player, ItemStack stack, EntityType<?> type) {
        if (!stack.has(AEComponents.SOUL_ALTAR)) {
            tell(player, OccultismText.DesignatorNotLinked.text(), false);
            return;
        }
        var altar = getAltar(player, stack);
        if (altar == null) {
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
    private static SoulAltarBlockEntity getAltar(Player player, ItemStack stack) {
        var linked = stack.get(AEComponents.SOUL_ALTAR);
        var level = player.level();
        return linked != null && linked.dimension().equals(level.dimension()) && level.isLoaded(linked.pos())
                && level.getBlockEntity(linked.pos()) instanceof SoulAltarBlockEntity altar ? altar : null;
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
        super.appendHoverText(stack, context, lines, advancedTooltips);
    }
}
