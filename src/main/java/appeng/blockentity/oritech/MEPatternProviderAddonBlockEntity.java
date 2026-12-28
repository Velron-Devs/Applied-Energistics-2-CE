/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.EnumSet;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.api.integrations.oritech.OritechMachineLink;
import appeng.api.integrations.oritech.PatternReturning;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.stacks.AEItemKey;
import appeng.core.definitions.AEOritechBlocks;
import appeng.helpers.AutoReturnHost;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.menu.locator.MenuLocators;

/** A pattern provider which makes an Oritech machine available to autocrafting. */
public class MEPatternProviderAddonBlockEntity extends MEAddonBlockEntity
        implements PatternProviderLogicHost, AutoReturnHost, Nameable {

    private final PatternProviderLogic logic;
    private final PatternReturning returning;
    private boolean patternsLoaded;
    @Nullable
    private Component customName;

    public MEPatternProviderAddonBlockEntity(BlockPos pos, BlockState state) {
        super(AEOritechBlocks.ME_PATTERN_PROVIDER_ADDON_ENTITY.get(), pos, state);
        this.logic = new PatternProviderLogic(getMainNode(), this, 9);
        this.returning = new PatternReturning(this, logic, IActionSource.ofMachine(this), this::setChanged);
        applyGroupFlags();
    }

    @Override
    public PatternProviderLogic getLogic() {
        return logic;
    }

    @Override
    public BlockEntity getBlockEntity() {
        return this;
    }

    /** The neighbors which belong to the machine. The provider logic modifies the returned set. */
    @Override
    public EnumSet<Direction> getTargets() {
        if (!isNetworkOnline()) {
            return EnumSet.noneOf(Direction.class);
        }
        var machine = getMachine();
        var sides = OritechMachineLink.sidesFacingMachine(level, worldPosition,
                machine == null ? null : machine.getPosForAddon());
        var dock = getDock();
        for (var side : Direction.values()) {
            if (dock != null && worldPosition.relative(side).equals(dock.getBlockPos())) {
                sides.add(side);
            }
        }
        return sides;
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
    public void serverTick() {
        if (!patternsLoaded) {
            patternsLoaded = true;
            logic.updatePatterns();
        }
        super.serverTick();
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
    public Component getName() {
        if (customName != null) {
            return customName;
        }
        var machine = getMachine();
        if (machine != null && level != null) {
            return level.getBlockState(machine.getPosForAddon()).getBlock().getName();
        }
        return getBlockState().getBlock().getName();
    }

    @Nullable
    @Override
    public Component getCustomName() {
        return customName;
    }

    public void setCustomName(@Nullable Component name) {
        customName = name;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public PatternContainerGroup getTerminalGroup() {
        var machine = getMachine();
        var icon = customName == null && machine != null && level != null
                ? AEItemKey.of(level.getBlockState(machine.getPosForAddon()).getBlock())
                : null;
        return new PatternContainerGroup(icon != null ? icon : getTerminalIcon(), getName(), List.of());
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        var data = new CompoundTag();
        writeName(data, registries);
        return data;
    }

    @Override
    public void handleUpdateTag(CompoundTag data, HolderLookup.Provider registries) {
        readName(data, registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    private void writeName(CompoundTag data, HolderLookup.Provider registries) {
        if (customName != null) {
            data.putString("CustomName", Component.Serializer.toJson(customName, registries));
        }
    }

    private void readName(CompoundTag data, HolderLookup.Provider registries) {
        customName = data.contains("CustomName")
                ? Component.Serializer.fromJson(data.getString("CustomName"), registries)
                : null;
    }

    @Override
    protected void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        logic.writeToNBT(data, registries);
        returning.save(data);
        writeName(data, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.loadAdditional(data, registries);
        logic.readFromNBT(data, registries);
        returning.load(data);
        readName(data, registries);
    }

    @Override
    public void addAdditionalDrops(List<ItemStack> drops) {
        logic.addDrops(drops);
    }

    @Override
    public void clearLogicContent() {
        logic.clearContent();
    }
}
