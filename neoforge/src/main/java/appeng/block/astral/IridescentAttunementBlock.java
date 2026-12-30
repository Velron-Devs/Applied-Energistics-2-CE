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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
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
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import appeng.blockentity.astral.IridescentAttunementBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.menu.astral.UpgradeMenu;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class IridescentAttunementBlock extends BaseEntityBlock {
    public static final MapCodec<IridescentAttunementBlock> CODEC = simpleCodec(IridescentAttunementBlock::new);
    private static final VoxelShape CRYSTAL = box(6, 6.5, 6, 10, 15.5, 10);
    // The slab overhangs the block like the AS attunement altar's; it only collides within the block.
    private static final VoxelShape SHAPE = Shapes.or(box(-2, 0, -2, 18, 6, 18), CRYSTAL);
    private static final VoxelShape COLLISION_SHAPE = Shapes.or(box(0, 0, 0, 16, 6, 16), CRYSTAL);
    private java.util.function.Function<IridescentAttunementBlockEntity, IridescentAttunementBlockEntity.ClientEffects> clientEffectsFactory = altar -> IridescentAttunementBlockEntity.ClientEffects.NONE;

    public void setClientEffectsFactory(
            java.util.function.Function<IridescentAttunementBlockEntity, IridescentAttunementBlockEntity.ClientEffects> factory) {
        clientEffectsFactory = factory;
    }

    public IridescentAttunementBlockEntity.ClientEffects createClientEffects(IridescentAttunementBlockEntity altar) {
        return clientEffectsFactory.apply(altar);
    }

    public IridescentAttunementBlock() {
        this(Properties.of().mapColor(MapColor.QUARTZ).strength(4).sound(SoundType.STONE)
                .requiresCorrectToolForDrops().noOcclusion().lightLevel(state -> 8));
    }

    private IridescentAttunementBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos,
            CollisionContext context) {
        return COLLISION_SHAPE;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new IridescentAttunementBlockEntity(pos, state);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
            BlockEntityType<T> type) {
        return createTickerHelper(type, AstralContent.IRIDESCENT_ATTUNEMENT_ENTITY.get(),
                (world, pos, blockState, entity) -> {
                    if (world instanceof ServerLevel server)
                        entity.serverTick(server);
                    else
                        entity.clientTick(world);
                });
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moved) {
        if (!state.is(next.getBlock()) && level.getBlockEntity(pos) instanceof IridescentAttunementBlockEntity altar) {
            altar.upgrades().drop(level, pos);
            altar.onTileEntityRemove(level, pos);
        }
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
        if (level.getBlockEntity(pos) instanceof IridescentAttunementBlockEntity machine)
            return UpgradeMenu.open(player, machine, machine.upgrades());
        return InteractionResult.PASS;
    }
}
