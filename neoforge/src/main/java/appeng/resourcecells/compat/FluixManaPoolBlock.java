package appeng.resourcecells.compat;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;
import velrondevs.botania.common.block.mana.ManaPoolBlock;

import appeng.core.definitions.ResourceContent;

/**
 * A mana pool that holds the mana of the network.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
public class FluixManaPoolBlock extends ManaPoolBlock {
    public FluixManaPoolBlock(Properties properties) {
        super(Variant.DEFAULT, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FluixManaPoolBlockEntity(pos, state);
    }

    /**
     * That of Botania only ticks its own pools.
     */
    @Nullable
    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
            BlockEntityType<T> type) {
        if (type != ResourceContent.Mana.FLUIX_MANA_POOL_ENTITY.get()) {
            return null;
        }
        BlockEntityTicker<FluixManaPoolBlockEntity> ticker = level.isClientSide()
                ? ManaPoolBlockEntity::clientTick
                : FluixManaPoolBlockEntity::serverTick;
        return (BlockEntityTicker<T>) ticker;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
            ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (placer instanceof Player player && level.getBlockEntity(pos) instanceof FluixManaPoolBlockEntity pool) {
            pool.setOwner(player);
        }
    }
}
