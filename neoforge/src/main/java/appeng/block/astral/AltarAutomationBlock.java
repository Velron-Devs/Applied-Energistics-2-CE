package appeng.block.astral;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;

import appeng.blockentity.astral.AltarAutomationBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.menu.astral.UpgradeMenu;

public final class AltarAutomationBlock extends BaseEntityBlock {
    public static final MapCodec<AltarAutomationBlock> CODEC = simpleCodec(AltarAutomationBlock::new);

    public AltarAutomationBlock() {
        this(Properties.of().mapColor(MapColor.QUARTZ).strength(3.5F).sound(SoundType.STONE)
                .requiresCorrectToolForDrops());
    }

    private AltarAutomationBlock(Properties properties) {
        super(properties);
    }

    @Override
    @Nonnull
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    @Nonnull
    @ParametersAreNonnullByDefault
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    @ParametersAreNonnullByDefault
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AltarAutomationBlockEntity(pos, state);
    }

    @Override
    @ParametersAreNonnullByDefault
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
            BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, AstralContent.ALTAR_AUTOMATION_ENTITY.get(),
                        (world, pos, blockState, entity) -> entity.serverTick());
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        var result = MachineMemoryCard.use(stack, level, pos, player);
        return result != ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION ? result
                : super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    @Nonnull
    @ParametersAreNonnullByDefault
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hit) {
        if ((player.isShiftKeyDown() || player.getMainHandItem().is(AstralContent.STARLIGHT_ACCELERATION_CARD.get()))
                && level.getBlockEntity(pos) instanceof AltarAutomationBlockEntity machine)
            return UpgradeMenu.open(player, machine, machine.upgrades());
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof AltarAutomationBlockEntity entity) {
            player.displayClientMessage(entity.getStatus(), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    @ParametersAreNonnullByDefault
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
        if (!state.is(next.getBlock()) && level.getBlockEntity(pos) instanceof AltarAutomationBlockEntity entity) {
            entity.dropContents();
        }
        super.onRemove(state, level, pos, next, moving);
    }
}
