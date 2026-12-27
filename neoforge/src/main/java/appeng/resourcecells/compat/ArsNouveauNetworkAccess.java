package appeng.resourcecells.compat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

import com.hollingsworth.arsnouveau.common.block.tile.ScribesTile;
import com.hollingsworth.arsnouveau.common.entity.EntityFlyingItem;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.networking.IGrid;
import appeng.api.parts.IPartHost;
import appeng.api.stacks.AEItemKey;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.helpers.InterfaceLogic;
import appeng.helpers.InterfaceLogicHost;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.parts.AEBasePart;

/**
 * What the mixins for Ars Nouveau do with the blocks of a network.
 */
public final class ArsNouveauNetworkAccess {
    /**
     * How far a scribe's table looks for items, same as in {@link ScribesTile#takeNearby()}.
     */
    private static final int TABLE_RANGE = 6;
    private static final int TABLE_RANGE_Y = 2;

    private ArsNouveauNetworkAccess() {
    }

    /**
     * Shows the items of the whole network to spells and creatures that use the inventories next to them.
     *
     * @return The given handler if there is no interface that stands for its network.
     */
    @Nullable
    public static IItemHandler getAdjacentInventory(Level level, BlockPos pos, Direction side,
            @Nullable IItemHandler original) {
        var blockEntity = level.getBlockEntity(pos);
        var host = getHost(blockEntity, side, InterfaceLogicHost.class);
        if (host != null && getExposedGrid(host.getInterfaceLogic()) != null) {
            return new NetworkItemHandler(host.getInterfaceLogic());
        }
        return original;
    }

    /**
     * Takes the next item for a glyph from a network with an interface near the table.
     */
    public static void supplyScribesTable(ScribesTile table) {
        var level = table.getLevel();
        if (level == null || level.isClientSide() || table.recipe == null) {
            return;
        }

        var required = table.getRemainingRequired();
        if (required.isEmpty()) {
            return;
        }

        var tablePos = table.getBlockPos();
        var searched = Collections.<IGrid>newSetFromMap(new IdentityHashMap<>());
        for (var pos : BlockPos.betweenClosed(
                tablePos.offset(-TABLE_RANGE, -TABLE_RANGE_Y, -TABLE_RANGE),
                tablePos.offset(TABLE_RANGE, TABLE_RANGE_Y, TABLE_RANGE))) {
            for (var host : getHosts(level.getBlockEntity(pos), InterfaceLogicHost.class)) {
                var logic = host.getInterfaceLogic();
                var grid = getExposedGrid(logic);
                if (grid == null || !searched.add(grid)) {
                    continue;
                }
                for (var entry : grid.getStorageService().getCachedInventory()) {
                    if (!(entry.getKey() instanceof AEItemKey item) || required.stream().noneMatch(item::matches)) {
                        continue;
                    }
                    if (NetworkItemHandler.extract(logic, grid, item, 1) > 0) {
                        var taken = item.toStack();
                        table.consumedStacks.add(taken);
                        var flyingItem = new EntityFlyingItem(level, pos.immutable(), tablePos);
                        flyingItem.setStack(taken);
                        level.addFreshEntity(flyingItem);
                        table.updateBlock();
                        return;
                    }
                }
            }
        }
    }

    /**
     * Adds what the patterns of a pattern provider make to the items that a wixie should craft.
     */
    public static void addPatternOutputs(@Nullable BlockEntity blockEntity, List<ItemStack> craftables) {
        for (var host : getHosts(blockEntity, PatternProviderLogicHost.class)) {
            for (var pattern : host.getLogic().getAvailablePatterns()) {
                if (pattern.getPrimaryOutput().what() instanceof AEItemKey item) {
                    craftables.add(item.toStack());
                }
            }
        }
    }

    /**
     * Names the block or part that was hit.
     *
     * @param name Null takes the name away.
     * @return False if it is not one of ours.
     */
    public static boolean rename(Level level, BlockHitResult hit, @Nullable Component name) {
        var blockEntity = level.getBlockEntity(hit.getBlockPos());
        if (blockEntity instanceof IPartHost partHost) {
            if (partHost.selectPartWorld(hit.getLocation()).part instanceof AEBasePart part) {
                part.setCustomName(name);
                partHost.markForSave();
                partHost.markForUpdate();
            }
            return true;
        } else if (blockEntity instanceof AEBaseBlockEntity aeBlockEntity) {
            aeBlockEntity.setCustomName(name);
            aeBlockEntity.saveChanges();
            aeBlockEntity.markForUpdate();
            return true;
        }
        return false;
    }

    /**
     * An interface that keeps certain items in stock only shows those, to every other mod too.
     */
    @Nullable
    private static IGrid getExposedGrid(InterfaceLogic logic) {
        var node = logic.getActionableNode();
        return node != null && node.isActive() && logic.getConfig().isEmpty() ? node.getGrid() : null;
    }

    @Nullable
    private static <T> T getHost(@Nullable BlockEntity blockEntity, Direction side, Class<T> type) {
        if (type.isInstance(blockEntity)) {
            return type.cast(blockEntity);
        }
        if (blockEntity instanceof IPartHost partHost && type.isInstance(partHost.getPart(side))) {
            return type.cast(partHost.getPart(side));
        }
        return null;
    }

    private static <T> List<T> getHosts(@Nullable BlockEntity blockEntity, Class<T> type) {
        if (type.isInstance(blockEntity)) {
            return List.of(type.cast(blockEntity));
        }
        if (!(blockEntity instanceof IPartHost)) {
            return List.of();
        }
        var hosts = new ArrayList<T>();
        for (var side : Direction.values()) {
            var host = getHost(blockEntity, side, type);
            if (host != null) {
                hosts.add(host);
            }
        }
        return hosts;
    }
}
