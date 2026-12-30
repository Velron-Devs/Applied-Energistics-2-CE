package appeng.integration.modules.occultism.machine;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;

import appeng.block.AEBaseBlockItem;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismHooks;
import appeng.integration.modules.occultism.OccultismText;

/**
 * An empty machine catches the spirit that is clicked with it.
 */
public class SpiritMachineItem extends AEBaseBlockItem {
    public SpiritMachineItem(Block block, Properties props) {
        super(block, props);
    }

    /**
     * What a click on a mob does, before the mob itself reacts to it.
     */
    public static InteractionResult catchSpirit(Player player, InteractionHand hand, Entity target) {
        var held = player.getItemInHand(hand);
        if (player.isSpectator() || !(held.getItem() instanceof SpiritMachineItem)
                || held.has(OccultismContent.CAPTURED_SPIRIT) || !target.isAlive()
                || !CapturedSpirit.canCapture(target)) {
            return InteractionResult.PASS;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        var spirit = (TamableAnimal) target;
        if (!spirit.isTame() || !player.getUUID().equals(spirit.getOwnerUUID()) && !player.hasInfiniteMaterials()) {
            player.displayClientMessage(OccultismText.MachineNotYours.text().withStyle(ChatFormatting.RED), true);
            return InteractionResult.SUCCESS;
        }
        OccultismHooks.takeItems(spirit).forEach(spirit::spawnAtLocation);
        var captured = CapturedSpirit.of(spirit);
        spirit.discard();

        var filled = held.copyWithCount(1);
        filled.set(OccultismContent.CAPTURED_SPIRIT, captured);
        held.consume(1, player);
        if (held.isEmpty()) {
            player.setItemInHand(hand, filled);
        } else {
            player.getInventory().placeItemBackInInventory(filled);
        }
        level.sendParticles(ParticleTypes.PORTAL, spirit.getX(), spirit.getY(0.5), spirit.getZ(), 30, 0.3, 0.5, 0.3,
                0.4);
        level.playSound(null, spirit.blockPosition(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 0.9F,
                1.4F);
        player.displayClientMessage(OccultismText.MachineCaught.text(captured.getDisplayName()), true);
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return stack.has(OccultismContent.CAPTURED_SPIRIT) || super.isFoil(stack);
    }

    @Override
    public void addCheckedInformation(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag flag) {
        super.addCheckedInformation(stack, context, lines, flag);
        var spirit = stack.get(OccultismContent.CAPTURED_SPIRIT);
        if (spirit == null) {
            lines.add(OccultismText.MachineCatchHint.text().withStyle(ChatFormatting.GRAY));
        } else {
            lines.add(OccultismText.ChamberSpirit.text(spirit.getDisplayName()).withStyle(ChatFormatting.GRAY));
            lines.add(OccultismText.MachineReleaseHint.text().withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}
