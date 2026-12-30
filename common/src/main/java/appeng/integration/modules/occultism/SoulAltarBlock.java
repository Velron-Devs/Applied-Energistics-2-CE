package appeng.integration.modules.occultism;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.integration.modules.occultism.ascension.AscendableBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class SoulAltarBlock extends AscendableBlock<SoulAltarBlockEntity> {
    public SoulAltarBlock() {
        super(metalProps().noOcclusion().lightLevel(state -> 9));
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        var altar = getBlockEntity(level, pos);
        if (altar != null && MobSouls.getContents(stack) != null) {
            if (!level.isClientSide()) {
                altar.absorb(player, hand);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var altar = getBlockEntity(level, pos);
        if (altar == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(SoulAltarMenu.TYPE, player, MenuLocators.forBlockEntity(altar));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
