/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.blockentity.oritech;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.integrations.oritech.InterfaceStocking;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.definitions.AEOritechBlocks;
import appeng.helpers.AutoReturnHost;
import appeng.helpers.InterfaceLogic;
import appeng.helpers.InterfaceLogicHost;
import appeng.menu.locator.MenuLocators;

/** A machine core which is also an interface stocking its machine. */
public class MEInterfaceCoreBlockEntity extends MECoreBlockEntity
        implements InterfaceLogicHost, AutoReturnHost, ISegmentedInventory {

    private final InterfaceLogic logic;
    private final InterfaceStocking stocking;

    public MEInterfaceCoreBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
        this.logic = new InterfaceLogic(getMainNode(), this, state.getBlock().asItem(), 9);
        this.stocking = new InterfaceStocking(this, logic, getMainNode(), IActionSource.ofMachine(this),
                this::setChanged);
        applyNodeSettings();
    }

    @Override
    public BlockEntityType<?> getType() {
        return AEOritechBlocks.ME_INTERFACE_CORE_ENTITY.get();
    }

    @Override
    public InterfaceLogic getInterfaceLogic() {
        return logic;
    }

    @Override
    public BlockEntity getBlockEntity() {
        return this;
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
        if (getMainNode().hasGridBooted()) {
            logic.notifyNeighbors();
        }
    }

    @Override
    protected void onGridChanged() {
        logic.gridChanged();
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(UPGRADES) ? logic.getUpgrades() : null;
    }

    @Override
    protected TickRateModulation transfer() {
        return stocking.tick();
    }

    @Override
    public boolean isAutoReturn() {
        return stocking.isAutoReturn();
    }

    @Override
    public void toggleAutoReturn() {
        stocking.toggleAutoReturn();
        wakeTransfer();
    }

    @Override
    protected void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        logic.writeToNBT(data, registries);
        stocking.save(data);
    }

    @Override
    protected void loadAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.loadAdditional(data, registries);
        logic.readFromNBT(data, registries);
        stocking.load(data);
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
