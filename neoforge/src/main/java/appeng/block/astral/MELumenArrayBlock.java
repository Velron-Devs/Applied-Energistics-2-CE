package appeng.block.astral;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

import com.mojang.serialization.MapCodec;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import hellfirepvp.astralsorcery.common.block.tile.LumenArrayBlock;
import hellfirepvp.astralsorcery.common.util.data.TileRegistryObject;

import appeng.blockentity.astral.MELumenArrayBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.menu.astral.MELumenArrayMenu;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class MELumenArrayBlock extends LumenArrayBlock {
    public static final BooleanProperty LIT = BooleanProperty.create("lit");
    public static final BooleanProperty WORKING = BooleanProperty.create("working");
    public static final MapCodec<MELumenArrayBlock> CODEC = simpleCodec(MELumenArrayBlock::new);

    public MELumenArrayBlock() {
        this(Properties.of().strength(2.0F).sound(SoundType.STONE).noOcclusion());
    }

    private MELumenArrayBlock(Properties properties) {
        this(properties, new TileRegistryObject<>(AstralContent.ARRAY_ENTITY));
    }

    protected MELumenArrayBlock(Properties properties, TileRegistryObject<?> type) {
        super(properties, type);
        registerDefaultState(defaultBlockState().setValue(LIT, false).setValue(WORKING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIT, WORKING);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        var result = MachineMemoryCard.use(stack, level, pos, player);
        if (result != ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION)
            return result;
        if (player.isShiftKeyDown())
            return super.useItemOn(stack, state, level, pos, player, hand, hit);
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
            Player player, BlockHitResult hit) {
        if (player.isSpectator())
            return InteractionResult.PASS;
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MELumenArrayBlockEntity array) {
            player.openMenu(new SimpleMenuProvider((id, inventory, owner) -> new MELumenArrayMenu(id, inventory, array),
                    getName()));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
            ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (placer instanceof Player player && level.getBlockEntity(pos) instanceof MELumenArrayBlockEntity array) {
            array.getMainNode().setOwningPlayer(player);
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moved) {
        if (!state.is(next.getBlock()) && level.getBlockEntity(pos) instanceof MELumenArrayBlockEntity machine)
            machine.upgrades().drop(level, pos);
        super.onRemove(state, level, pos, next, moved);
    }
}
