/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.api.integrations.oritech.OritechPatternInputStorage;
import appeng.api.integrations.oritech.PatternReturning;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.AEOritechBlocks;
import appeng.helpers.AutoReturnHost;
import appeng.helpers.patternprovider.DirectPatternTargetHost;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.helpers.patternprovider.PatternProviderTarget;
import appeng.menu.locator.MenuLocators;

/**
 * A machine core which is also a pattern provider. It is part of the machine, so it pushes straight into its inputs.
 */
public class MEPatternCoreBlockEntity extends MECoreBlockEntity
        implements PatternProviderLogicHost, DirectPatternTargetHost, AutoReturnHost {

    private final PatternProviderLogic logic;
    private final PatternReturning returning;
    private final IActionSource actionSource;
    private final MEStorage machineInput;

    public MEPatternCoreBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
        this.logic = new PatternProviderLogic(getMainNode(), this, 9);
        this.actionSource = IActionSource.ofMachine(this);
        this.returning = new PatternReturning(this, logic, actionSource, this::setChanged);
        this.machineInput = new OritechPatternInputStorage(() -> this, state.getBlock().getName());
        applyNodeSettings();
    }

    @Override
    public BlockEntityType<?> getType() {
        return AEOritechBlocks.ME_PATTERN_CORE_ENTITY.get();
    }

    @Override
    public PatternProviderLogic getLogic() {
        return logic;
    }

    @Override
    public BlockEntity getBlockEntity() {
        return this;
    }

    /** The sides are only keys here, see {@link #directPatternTarget()}. */
    @Override
    public EnumSet<Direction> getTargets() {
        return isNetworkOnline() && getMachineLink() != null ? EnumSet.allOf(Direction.class)
                : EnumSet.noneOf(Direction.class);
    }

    @Override
    @Nullable
    public PatternProviderTarget directPatternTarget() {
        if (getMachineLink() == null) {
            return null;
        }
        return new PatternProviderTarget() {
            @Override
            public long insert(AEKey what, long amount, Actionable type) {
                return machineInput.insert(what, amount, type, actionSource);
            }

            @Override
            public boolean containsPatternInput(Set<AEKey> patternInputs) {
                for (var stack : machineInput.getAvailableStacks()) {
                    if (patternInputs.contains(stack.getKey().dropSecondary())) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    @Override
    public AEItemKey getTerminalIcon() {
        return AEItemKey.of(getBlockState().getBlock());
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return new ItemStack(getBlockState().getBlock());
    }

    @Override
    public void open(Player player) {
        openMenu(player, MenuLocators.forBlockEntity(this));
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        logic.onMainNodeStateChanged();
    }

    @Override
    protected void onReady() {
        logic.updatePatterns();
    }

    @Override
    protected TickRateModulation transfer() {
        return returning.tick();
    }

    @Override
    public boolean isAutoReturn() {
        return returning.isAutoReturn();
    }

    @Override
    public void toggleAutoReturn() {
        returning.toggleAutoReturn();
        wakeTransfer();
    }

    @Override
    public PatternContainerGroup getTerminalGroup() {
        var pos = controllerPos();
        if (pos != null && level != null) {
            Component name = level.getBlockState(pos).getBlock().getName();
            var icon = AEItemKey.of(level.getBlockState(pos).getBlock());
            return new PatternContainerGroup(icon != null ? icon : getTerminalIcon(), name, List.of());
        }
        return new PatternContainerGroup(getTerminalIcon(), getBlockState().getBlock().getName(), List.of());
    }

    @Override
    protected void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        logic.writeToNBT(data, registries);
        returning.save(data);
    }

    @Override
    protected void loadAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.loadAdditional(data, registries);
        logic.readFromNBT(data, registries);
        returning.load(data);
    }

    @Override
    protected void addAdditionalDrops(List<ItemStack> drops) {
        logic.addDrops(drops);
    }

    @Override
    protected void clearLogicContent() {
        logic.clearContent();
    }
}
