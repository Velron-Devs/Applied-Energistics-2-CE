package appeng.integration.modules.occultism.ascension;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.items.AEBaseItem;

/**
 * Binds the next spirit to a machine. They have to be used in order.
 */
public class AscensionSealItem extends AEBaseItem {
    private final ChamberTier tier;

    public AscensionSealItem(Properties properties, ChamberTier tier) {
        super(properties);
        this.tier = tier;
    }

    /**
     * When the player sneaks, as the block doesn't see the click then.
     */
    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        if (!level.getBlockState(context.getClickedPos()).hasProperty(Ascension.PROPERTY)) {
            return InteractionResult.PASS;
        }
        apply(level, context.getClickedPos(), context.getItemInHand(), context.getPlayer());
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    /**
     * @return Whether the machine took the seal. Always false on the client.
     */
    public boolean apply(Level level, BlockPos pos, ItemStack stack, @Nullable Player player) {
        var state = level.getBlockState(pos);
        if (!(level instanceof ServerLevel server) || !state.hasProperty(Ascension.PROPERTY)) {
            return false;
        }
        var current = state.getValue(Ascension.PROPERTY);
        if (current.compareTo(tier) >= 0) {
            tell(player, OccultismText.AscensionAlready.text(Ascension.getName(current)));
            return false;
        }
        if (current.next() != tier) {
            tell(player, OccultismText.AscensionNeedsPrevious.text(Ascension.getName(current.next()))
                    .withStyle(ChatFormatting.RED));
            return false;
        }
        level.setBlock(pos, state.setValue(Ascension.PROPERTY, tier), Block.UPDATE_ALL);
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 0.8F, 1.2F);
        server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5, 24,
                0.45, 0.4, 0.45, 0.02);
        tell(player, OccultismText.AscensionDone.text(state.getBlock().getName(), Ascension.getName(tier)));
        return true;
    }

    private static void tell(@Nullable Player player, Component message) {
        if (player != null) {
            player.displayClientMessage(message, true);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);
        lines.add(OccultismText.SealEffect.text(Ascension.getName(ChamberTier.values()[tier.ordinal() - 1]),
                Ascension.getName(tier)).withStyle(ChatFormatting.GRAY));
        lines.add(OccultismText.SealHint.text().withStyle(ChatFormatting.DARK_GRAY));
    }
}
