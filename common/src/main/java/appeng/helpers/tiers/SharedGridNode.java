package appeng.helpers.tiers;

import java.util.Set;
import java.util.function.BiConsumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeService;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.util.AEColor;
import appeng.core.settings.TickRates;

public final class SharedGridNode implements IManagedGridNode {
    private final IManagedGridNode node;
    private IGridTickable ticker;

    public SharedGridNode(IManagedGridNode node) {
        this.node = node;
    }

    public static void combineTickers(IManagedGridNode node, SharedGridNode first, SharedGridNode second) {
        var a = first.ticker;
        var b = second.ticker;
        node.addService(IGridTickable.class, new IGridTickable() {
            @Override
            public TickingRequest getTickingRequest(IGridNode gridNode) {
                boolean sleeping = a.getTickingRequest(gridNode).isSleeping()
                        && b.getTickingRequest(gridNode).isSleeping();
                return new TickingRequest(TickRates.Interface, sleeping);
            }

            @Override
            public TickRateModulation tickingRequest(IGridNode gridNode, int ticksSinceLastCall) {
                var x = a.tickingRequest(gridNode, ticksSinceLastCall);
                var y = b.tickingRequest(gridNode, ticksSinceLastCall);
                return x.compareTo(y) >= 0 ? x : y;
            }
        });
    }

    @Override
    public <T extends IGridNodeService> IManagedGridNode addService(Class<T> serviceClass, T service) {
        if (serviceClass == IGridTickable.class) {
            ticker = (IGridTickable) service;
        } else {
            node.addService(serviceClass, service);
        }
        return this;
    }

    @Override
    public boolean ifPresent(BiConsumer<IGrid, IGridNode> action) {
        return node.ifPresent((IGrid grid, IGridNode gridNode) -> {
            action.accept(grid, gridNode);
            grid.getTickManager().alertDevice(gridNode);
        });
    }

    @Override
    public void destroy() {
        node.destroy();
    }

    @Override
    public void create(Level level, @Nullable BlockPos blockPos) {
        node.create(level, blockPos);
    }

    @Override
    public void loadFromNBT(CompoundTag nodeData) {
        node.loadFromNBT(nodeData);
    }

    @Override
    public void saveToNBT(CompoundTag nodeData) {
        node.saveToNBT(nodeData);
    }

    @Override
    public IManagedGridNode setFlags(GridFlags... flags) {
        node.setFlags(flags);
        return this;
    }

    @Override
    public IManagedGridNode setExposedOnSides(Set<Direction> directions) {
        node.setExposedOnSides(directions);
        return this;
    }

    @Override
    public IManagedGridNode setIdlePowerUsage(double usagePerTick) {
        node.setIdlePowerUsage(usagePerTick);
        return this;
    }

    @Override
    public IManagedGridNode setVisualRepresentation(@Nullable AEItemKey visualRepresentation) {
        node.setVisualRepresentation(visualRepresentation);
        return this;
    }

    @Override
    public IManagedGridNode setInWorldNode(boolean accessible) {
        node.setInWorldNode(accessible);
        return this;
    }

    @Override
    public IManagedGridNode setTagName(String tagName) {
        node.setTagName(tagName);
        return this;
    }

    @Override
    public IManagedGridNode setGridColor(AEColor gridColor) {
        node.setGridColor(gridColor);
        return this;
    }

    @Override
    public boolean isReady() {
        return node.isReady();
    }

    @Override
    public boolean isActive() {
        return node.isActive();
    }

    @Override
    public boolean isOnline() {
        return node.isOnline();
    }

    @Override
    public boolean isPowered() {
        return node.isPowered();
    }

    @Override
    public boolean hasGridBooted() {
        return node.hasGridBooted();
    }

    @Override
    public void setOwningPlayerId(int ownerPlayerId) {
        node.setOwningPlayerId(ownerPlayerId);
    }

    @Override
    public void setOwningPlayer(Player ownerPlayer) {
        node.setOwningPlayer(ownerPlayer);
    }

    @Override
    public @Nullable IGridNode getNode() {
        return node.getNode();
    }
}
