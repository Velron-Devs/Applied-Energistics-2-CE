package appeng.block.crafting;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.block.OptionalBlock;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.menu.MenuOpener;
import appeng.menu.crafting.CraftingAssemblerMenu;
import appeng.menu.locator.MenuLocators;

public class CraftingAssemblerBlock extends AEBaseEntityBlock<CraftingAssemblerBlockEntity> implements OptionalBlock {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    private final CraftingAssemblerType machine;

    public CraftingAssemblerBlock(CraftingAssemblerType machine) {
        super(metalProps().noOcclusion());
        this.machine = machine;
        registerDefaultState(defaultBlockState().setValue(POWERED, false));
    }

    public CraftingAssemblerType machine() {
        return machine;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    @Override
    protected BlockState updateBlockStateFromBlockEntity(BlockState currentState, CraftingAssemblerBlockEntity be) {
        return currentState.setValue(POWERED, be.isPowered());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        CraftingAssemblerBlockEntity be = getBlockEntity(level, pos);
        if (be == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(CraftingAssemblerMenu.TYPE, player, MenuLocators.forBlockEntity(be));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
