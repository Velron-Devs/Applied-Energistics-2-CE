/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.block.oritech;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import appeng.blockentity.oritech.MEDockBlockEntity;
import appeng.core.localization.OritechText;

/** Where ME cables connect to an Oritech machine. It also extends the addons of the machine. */
public class MEDockBlock extends OritechAddonBlock {
    public static final BooleanProperty ONLINE = BooleanProperty.create("online");

    public MEDockBlock(Properties properties) {
        super(properties, AddonSettings.getDefaultSettings().withExtender(true).withNeedsSupport(false),
                OritechText.TooltipDock);
        registerDefaultState(defaultBlockState().setValue(ONLINE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ONLINE);
    }

    @Override
    public Class<? extends BlockEntity> getBlockEntityType() {
        return MEDockBlockEntity.class;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MEDockBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MEDockBlockEntity dock) {
            var message = dock.getMachine() == null ? OritechText.NotAttached.text()
                    : dock.isOnline() ? OritechText.DockOnline.text(dock.findGroupAddons().size())
                            : OritechText.DockOffline.text();
            player.displayClientMessage(message, true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
