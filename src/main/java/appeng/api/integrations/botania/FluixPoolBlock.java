package appeng.api.integrations.botania;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import velrondevs.botania.common.block.mana.ManaPoolBlock;

/**
 * A mana pool connected to an ME network: its mana is the mana stored in the network. Ported from Applied Botanics.
 */
public class FluixPoolBlock extends ManaPoolBlock {
    public FluixPoolBlock() {
        super(Variant.DEFAULT, BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BROWN)
                .strength(2.0F, 10.0F)
                .sound(SoundType.STONE));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FluixPoolBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
            BlockEntityType<T> type) {
        if (type != BotaniaIntegration.fluixPoolBlockEntity()) {
            return null;
        }
        BlockEntityTicker<FluixPoolBlockEntity> ticker = level.isClientSide ? FluixPoolBlockEntity::tickClient
                : FluixPoolBlockEntity::tickServer;
        return (BlockEntityTicker<T>) ticker;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
            ItemStack stack) {
        if (placer instanceof Player player && level.getBlockEntity(pos) instanceof FluixPoolBlockEntity pool) {
            pool.getMainNode().setOwningPlayer(player);
        }
    }
}
