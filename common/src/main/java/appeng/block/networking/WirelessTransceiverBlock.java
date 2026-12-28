package appeng.block.networking;

import java.util.Locale;

import net.minecraft.core.BlockPos;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.implementations.items.IMemoryCard;
import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.networking.WirelessTransceiverBlockEntity;
import appeng.core.localization.PlayerMessages;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.WirelessTransceiverMenu;
import appeng.menu.locator.MenuLocators;

public class WirelessTransceiverBlock extends AEBaseEntityBlock<WirelessTransceiverBlockEntity> {

    public enum State implements StringRepresentable {
        OFF, ON, LINKED;

        @Override
        public String getSerializedName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }

    public static final EnumProperty<State> STATE = EnumProperty.create("state", State.class);

    public WirelessTransceiverBlock() {
        super(metalProps());
        this.registerDefaultState(this.defaultBlockState().setValue(STATE, State.OFF));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STATE);
    }

    @Override
    protected BlockState updateBlockStateFromBlockEntity(BlockState currentState, WirelessTransceiverBlockEntity be) {
        var state = State.OFF;
        if (be.getMainNode().isPowered()) {
            state = be.getStatus() == WirelessTransceiverBlockEntity.Status.LINKED ? State.LINKED : State.ON;
        }
        return currentState.setValue(STATE, state);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack heldItem, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        var be = this.getBlockEntity(level, pos);
        if (heldItem.getItem() instanceof IMemoryCard && be != null && !level.isClientSide()
                && !be.canConfigure(player)) {
            player.displayClientMessage(PlayerMessages.TransceiverNotOwner.text(), true);
            return ItemInteractionResult.CONSUME;
        }
        return super.useItemOn(heldItem, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var be = this.getBlockEntity(level, pos);
        if (be == null) {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }

        if (!level.isClientSide()) {
            if (be.canConfigure(player)) {
                MenuOpener.open(WirelessTransceiverMenu.TYPE, player, MenuLocators.forBlockEntity(be));
            } else {
                player.displayClientMessage(PlayerMessages.TransceiverNotOwner.text(), true);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
