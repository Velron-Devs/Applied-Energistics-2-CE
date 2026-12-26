package appeng.block.misc;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.ids.AEComponents;
import appeng.api.stacks.AmountFormat;
import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.misc.ReplenisherBlockEntity;
import appeng.menu.locator.MenuLocators;
import appeng.util.Platform;
import appeng.util.SettingsFrom;

public class ReplenisherBlock extends AEBaseEntityBlock<ReplenisherBlockEntity> {
    private static final int MAX_TOOLTIP_ENTRIES = 5;

    public ReplenisherBlock() {
        super(metalProps());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof ReplenisherBlockEntity be) {
            if (!level.isClientSide()) {
                be.openMenu(player, MenuLocators.forBlockEntity(be));
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return super.useWithoutItem(state, level, pos, player, hitResult);
    }

    /**
     * Covers removal by anything that doesn't ask for the block's drops, such as other mods or
     * {@code Level#destroyBlock} without drops. The vanilla commands that replace blocks clear the contents first, like
     * they do for chests.
     */
    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!level.isClientSide() && !newState.is(state.getBlock())
                && level.getBlockEntity(pos) instanceof ReplenisherBlockEntity be
                && !be.wereContentsDropped()
                && !be.getInterfaceLogic().getStoredContents().isEmpty()) {
            Platform.spawnDrops(level, pos, List.of(createFilledItem(be, null)));
            be.getInterfaceLogic().getStorage().clear();
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    /**
     * Ensures that the block item carrying the contents is always dropped, even if the loot table would drop nothing (for
     * example due to an explosion).
     */
    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        var drops = new ArrayList<>(super.getDrops(state, builder));
        if (builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ReplenisherBlockEntity be
                && !be.getInterfaceLogic().getStoredContents().isEmpty()
                && drops.stream().noneMatch(drop -> drop.is(asItem()))) {
            drops.add(createFilledItem(be, null));
        }
        if (builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ReplenisherBlockEntity be
                && drops.stream().anyMatch(drop -> drop.has(AEComponents.REPLENISHER_CONTENTS))) {
            be.markContentsDropped();
        }
        return drops;
    }

    /**
     * The loot table is not used when the block is broken in creative mode or without the required tool.
     */
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof ReplenisherBlockEntity be
                && !be.getInterfaceLogic().getStoredContents().isEmpty()
                && (player.isCreative() || !state.canHarvestBlock(level, pos, player))) {
            Platform.spawnDrops(level, pos, List.of(createFilledItem(be, player)));
        }
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof ReplenisherBlockEntity be) {
            // In survival the loot drops are only generated after the block has been removed
            be.markContentsDropped();
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    private ItemStack createFilledItem(ReplenisherBlockEntity be, @Nullable Player player) {
        var stack = new ItemStack(this);
        stack.applyComponents(be.exportSettings(SettingsFrom.DISMANTLE_ITEM, player));
        return stack;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip,
            TooltipFlag flag) {
        var contents = stack.get(AEComponents.REPLENISHER_CONTENTS);
        if (contents == null) {
            return;
        }

        for (int i = 0; i < Math.min(MAX_TOOLTIP_ENTRIES, contents.size()); i++) {
            var entry = contents.get(i);
            tooltip.add(Component.empty()
                    .append(entry.what().getDisplayName())
                    .append(" x " + entry.what().formatAmount(entry.amount(), AmountFormat.FULL))
                    .withStyle(ChatFormatting.GRAY));
        }
        if (contents.size() > MAX_TOOLTIP_ENTRIES) {
            tooltip.add(Component.literal("+" + (contents.size() - MAX_TOOLTIP_ENTRIES))
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
