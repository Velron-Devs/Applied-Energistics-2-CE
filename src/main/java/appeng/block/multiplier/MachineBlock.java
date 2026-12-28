/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.block.multiplier;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.orientation.IOrientationStrategy;
import appeng.api.orientation.OrientationStrategies;
import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.multiplier.PoweredMachineBlockEntity;
import appeng.core.definitions.multiplier.MultiplierModule;
import appeng.block.OptionalBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

/**
 * Block of all the machines. Mekanism tier installers upgrade a tiered machine in place, keeping its contents.
 */
public class MachineBlock<T extends AEBaseBlockEntity> extends AEBaseEntityBlock<T> implements OptionalBlock {
    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

    private final MultiplierTier tier;
    private final Supplier<MenuType<?>> menu;
    private final Supplier<Block> nextTier;

    public MachineBlock(Properties properties, MultiplierTier tier, Supplier<MenuType<?>> menu,
            Supplier<Block> nextTier) {
        super(properties);
        this.tier = tier;
        this.menu = menu;
        this.nextTier = nextTier;
        registerDefaultState(defaultBlockState().setValue(ACTIVE, false));
    }

    public MultiplierTier tier() {
        return tier;
    }

    @Override
    public IOrientationStrategy getOrientationStrategy() {
        return OrientationStrategies.horizontalFacing();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ACTIVE);
    }

    @Override
    protected BlockState updateBlockStateFromBlockEntity(BlockState currentState, T be) {
        return currentState.setValue(ACTIVE, be instanceof MachineState machine && machine.isWorking());
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack heldItem, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        var next = nextTier.get();
        if (next != null && isInstallerFor(heldItem)) {
            if (!level.isClientSide()) {
                upgrade(state, next, level, pos);
                level.playSound(null, pos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.3f, 1.5f);
                heldItem.consume(1, player);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return super.useItemOn(heldItem, state, level, pos, player, hand, hit);
    }

    private boolean isInstallerFor(ItemStack stack) {
        var next = MultiplierTier.values()[Math.min(tier.ordinal() + 1, MultiplierTier.values().length - 1)];
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals(MultiplierModule.MEKANISM)
                && id.getPath().equals(next.idSuffix.substring(1) + "_tier_installer");
    }

    private void upgrade(BlockState state, Block next, Level level, BlockPos pos) {
        var be = level.getBlockEntity(pos);
        if (!(be instanceof PoweredMachineBlockEntity machine)) {
            return;
        }
        var data = machine.saveWithoutMetadata(level.registryAccess());
        // Emptied so that replacing the block drops nothing
        machine.clearContent();
        level.setBlock(pos, next.withPropertiesOf(state), Block.UPDATE_ALL);
        var upgraded = level.getBlockEntity(pos);
        if (upgraded != null) {
            upgraded.loadWithComponents(data, level.registryAccess());
            upgraded.setChanged();
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        T be = getBlockEntity(level, pos);
        if (be == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(menu.get(), player, MenuLocators.forBlockEntity(be));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
