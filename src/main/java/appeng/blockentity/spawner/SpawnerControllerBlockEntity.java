/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.blockentity.spawner;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.helpers.IConfigInvHost;
import appeng.util.ConfigInventory;

/**
 * Filters and boosts the products that the spawners of its network send into it. Only one controller per network works:
 * the one with the lowest position.
 */
public class SpawnerControllerBlockEntity extends SpawnerMachineBlockEntity implements IConfigInvHost {
    private final ConfigInventory config = ConfigInventory.configTypes(63)
            .supportedType(AEKeyType.items())
            .changeListener(this::saveChanges)
            .build();

    public SpawnerControllerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, 6);
    }

    @Override
    public ConfigInventory getConfig() {
        return config;
    }

    public boolean hasConflict() {
        var grid = activeGrid();
        if (grid == null) {
            return false;
        }
        for (var other : grid.getMachines(SpawnerControllerBlockEntity.class)) {
            if (other != this && other.getMainNode().isActive() && other.getBlockPos().compareTo(worldPosition) < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isActiveController() {
        return activeGrid() != null && !hasConflict();
    }

    @Override
    protected boolean isOnline() {
        return isActiveController();
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(20, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        updateOnlineState();
        return TickRateModulation.SLOWER;
    }

    @Override
    protected void serverTick(ServerLevel level, int ticksSinceLastCall) {
    }

    private boolean isMarked(AEItemKey key) {
        for (var i = 0; i < config.size(); i++) {
            if (config.getKey(i) instanceof AEItemKey marked && marked.getItem() == key.getItem()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Takes over a product of a spawner. With marks only marked items pass, the inverter card turns that around. The
     * other products are voided, or turned into experience crystals with the experience conversion card.
     */
    void handleProduct(AEItemKey key, long amount) {
        var boosted = amount * getLootingMultiplier();
        var allowed = config.isEmpty() || isMarked(key);
        if (getUpgrades().isInstalled(AEItems.INVERTER_CARD)) {
            allowed = !allowed;
        }

        if (allowed) {
            output(key, boosted);
        } else if (getUpgrades().isInstalled(SpawnerModule.EXPERIENCE_CONVERSION_CARD.get())) {
            output(AEItemKey.of(SpawnerModule.EXPERIENCE_CRYSTAL.get()), boosted);
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        config.writeToChildTag(data, "config", registries);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        config.readFromChildTag(data, "config", registries);
    }
}
