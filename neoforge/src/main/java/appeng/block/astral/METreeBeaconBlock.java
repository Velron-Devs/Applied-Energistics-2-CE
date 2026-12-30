package appeng.block.astral;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

import com.mojang.serialization.MapCodec;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import hellfirepvp.astralsorcery.common.block.tile.TreeBeaconBlock;

import appeng.blockentity.astral.METreeBeaconBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.menu.astral.UpgradeMenu;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class METreeBeaconBlock extends TreeBeaconBlock {
    public static final MapCodec<METreeBeaconBlock> CODEC = simpleCodec(METreeBeaconBlock::new);

    public METreeBeaconBlock() {
        this(Properties.of().strength(2.0F).sound(SoundType.STONE).noOcclusion());
    }

    private METreeBeaconBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new METreeBeaconBlockEntity(pos, state);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, AstralContent.TREE_BEACON_ENTITY.get(), (world, pos, blockState, beacon) -> {
            if (world instanceof ServerLevel server)
                beacon.serverTick(server);
            else
                beacon.clientTick(world);
        });
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
            @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (placer instanceof Player player && level.getBlockEntity(pos) instanceof METreeBeaconBlockEntity beacon)
            beacon.getMainNode().setOwningPlayer(player);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moved) {
        if (!state.is(next.getBlock()) && level.getBlockEntity(pos) instanceof METreeBeaconBlockEntity machine)
            machine.upgrades().drop(level, pos);
        super.onRemove(state, level, pos, next, moved);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        var result = MachineMemoryCard.use(stack, level, pos, player);
        return result != ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION ? result
                : super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
            Player player, BlockHitResult hit) {
        if (!player.getMainHandItem().isEmpty()
                && !player.getMainHandItem().is(AstralContent.STARLIGHT_ACCELERATION_CARD.get()))
            return InteractionResult.PASS;
        if (level.getBlockEntity(pos) instanceof METreeBeaconBlockEntity machine)
            return UpgradeMenu.open(player, machine, machine.upgrades());
        return InteractionResult.PASS;
    }
}
