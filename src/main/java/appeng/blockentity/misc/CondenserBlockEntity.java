/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.blockentity.misc;

import java.util.ArrayList;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.IFluidTank;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import appeng.api.config.CondenserOutput;
import appeng.api.config.Settings;
import appeng.api.implementations.items.IStorageComponent;
import appeng.api.inventories.BaseInternalInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEFluidKey;
import appeng.api.storage.MEStorage;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.AEBaseInvBlockEntity;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.AEItemFilters;

public class CondenserBlockEntity extends AEBaseInvBlockEntity implements IConfigurableObject {

    public static final int BYTE_MULTIPLIER = 8;

    private static final String NBT_CUSTOM_RECIPE = "customRecipe";

    /**
     * The selected recipe if it is neither matter balls nor singularities, which are stored in the output setting.
     */
    @Nullable
    private ResourceLocation customRecipe;

    private final IConfigManager cm = IConfigManager.builder(() -> {
        if (getConfigManager().getSetting(Settings.CONDENSER_OUTPUT) != CondenserOutput.TRASH) {
            customRecipe = null;
        }
        saveChanges();
        addPower(0);
    })
            .registerSetting(Settings.CONDENSER_OUTPUT, CondenserOutput.TRASH)
            .build();

    private final AppEngInternalInventory outputSlot = new AppEngInternalInventory(this, 1);
    private final AppEngInternalInventory storageSlot = new AppEngInternalInventory(this, 1);
    private final InternalInventory inputSlot = new CondenseItemHandler();
    private final IFluidHandler fluidHandler = new FluidHandler();

    /**
     * This is used to expose a fake ME subnetwork that is only composed of this condenser. The purpose of this is to
     * enable the condenser to override the {@link MEStorage#isPreferredStorageFor} method to make sure a condenser is
     * only ever used if an item can't go anywhere else.
     */
    private final CondenserMEStorage meStorage = new CondenserMEStorage(this);

    private final InternalInventory externalInv = new CombinedInternalInventory(this.inputSlot,
            new FilteredInternalInventory(this.outputSlot, AEItemFilters.EXTRACT_ONLY));
    private final InternalInventory combinedInv = new CombinedInternalInventory(this.inputSlot, this.outputSlot,
            this.storageSlot);

    private double storedPower = 0;

    public CondenserBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        this.cm.writeToNBT(data, registries);
        data.putDouble("storedPower", this.getStoredPower());
        if (this.customRecipe != null) {
            data.putString(NBT_CUSTOM_RECIPE, this.customRecipe.toString());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        this.cm.readFromNBT(data, registries);
        this.setStoredPower(data.getDouble("storedPower"));
        this.customRecipe = data.contains(NBT_CUSTOM_RECIPE)
                ? ResourceLocation.tryParse(data.getString(NBT_CUSTOM_RECIPE))
                : null;
    }

    /**
     * @return The id of the condenser recipe this condenser produces, or null if it destroys what it gets.
     */
    @Nullable
    public ResourceLocation getSelectedRecipeId() {
        return switch (this.cm.getSetting(Settings.CONDENSER_OUTPUT)) {
            case MATTER_BALLS -> CondenserRecipes.MATTER_BALL;
            case SINGULARITY -> CondenserRecipes.SINGULARITY;
            default -> this.customRecipe;
        };
    }

    /**
     * Sets what to produce. Anything that is not a condenser recipe selects trash.
     */
    public void selectRecipe(@Nullable ResourceLocation id) {
        if (CondenserRecipes.get(this.level, id) == null) {
            id = null;
        }

        var setting = CondenserOutput.TRASH;
        if (CondenserRecipes.MATTER_BALL.equals(id)) {
            setting = CondenserOutput.MATTER_BALLS;
        } else if (CondenserRecipes.SINGULARITY.equals(id)) {
            setting = CondenserOutput.SINGULARITY;
        }
        this.customRecipe = setting == CondenserOutput.TRASH ? id : null;
        this.cm.putSetting(Settings.CONDENSER_OUTPUT, setting);
        saveChanges();
        addPower(0);
    }

    /**
     * Selects the recipe after the current one, or before it. Trash comes first.
     */
    public void cycleRecipe(boolean backwards) {
        if (this.level == null) {
            return;
        }
        var ids = new ArrayList<ResourceLocation>();
        ids.add(null);
        for (var holder : CondenserRecipes.list(this.level.getRecipeManager())) {
            ids.add(holder.id());
        }
        var index = Math.max(0, ids.indexOf(getSelectedRecipeId()));
        selectRecipe(ids.get(Math.floorMod(index + (backwards ? -1 : 1), ids.size())));
    }

    @Nullable
    private CondenserRecipe getSelectedRecipe() {
        return CondenserRecipes.get(this.level, getSelectedRecipeId());
    }

    public double getStorage() {
        var storage = getComponentStorage();
        var recipe = getSelectedRecipe();
        if (recipe == null || recipe.catalysts().isEmpty()) {
            return storage;
        }
        // A catalyst does not need to be a storage component, so it always holds at least one result
        return recipe.isCatalyst(this.storageSlot.getStackInSlot(0))
                ? Math.max(storage, recipe.requiredPower())
                : 0;
    }

    private double getComponentStorage() {
        final ItemStack is = this.storageSlot.getStackInSlot(0);
        if (!is.isEmpty() && is.getItem() instanceof IStorageComponent sc) {
            if (sc.isStorageComponent(is)) {
                return sc.getBytesLong(is) * (double) BYTE_MULTIPLIER;
            }
        }
        return 0;
    }

    public void addPower(double rawPower) {
        this.setStoredPower(this.getStoredPower() + rawPower);
        this.setStoredPower(Math.max(0.0, Math.min(this.getStorage(), this.getStoredPower())));
        fillOutput();
    }

    private void fillOutput() {
        var requiredPower = this.getRequiredPower();
        var output = this.getOutput();
        if (requiredPower <= 0 || output.isEmpty()) {
            return;
        }

        // Produce as many items as the stored power allows and the output slot can hold in one go
        var power = this.getStoredPower();
        var perResult = output.getCount();
        var results = (int) Math.min(power / requiredPower, output.getMaxStackSize() / perResult);
        if (results <= 0) {
            return;
        }
        output.setCount(results * perResult);
        results = (output.getCount() - this.outputSlot.insertItem(0, output, true).getCount()) / perResult;
        if (results > 0) {
            this.setStoredPower(power - requiredPower * results);
            output.setCount(results * perResult);
            this.outputSlot.insertItem(0, output, false);
        }
    }

    boolean canAddOutput() {
        return this.outputSlot.insertItem(0, getOutput(), true).isEmpty();
    }

    InternalInventory getOutputSlot() {
        return this.outputSlot;
    }

    private ItemStack getOutput() {
        var recipe = getSelectedRecipe();
        if (recipe == null || !recipe.catalysts().isEmpty()
                && !recipe.isCatalyst(this.storageSlot.getStackInSlot(0))) {
            return ItemStack.EMPTY;
        }
        return recipe.result().copy();
    }

    public double getRequiredPower() {
        var recipe = getSelectedRecipe();
        return recipe == null ? 0 : recipe.requiredPower();
    }

    @Override
    public InternalInventory getInternalInventory() {
        return this.combinedInv;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        if (inv == outputSlot)
            fillOutput();
    }

    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }

    public double getStoredPower() {
        return this.storedPower;
    }

    private void setStoredPower(double storedPower) {
        this.storedPower = storedPower;
        // Stored power is not observable from the outside, so only mark the chunk as unsaved instead of using
        // setChanged(), which would also trigger neighbor updates.
        if (this.level != null) {
            this.level.blockEntityChanged(this.getBlockPos());
        }
    }

    public InternalInventory getExternalInv() {
        return externalInv;
    }

    public IFluidHandler getFluidHandler() {
        return fluidHandler;
    }

    public MEStorage getMEStorage() {
        return meStorage;
    }

    private class CondenseItemHandler extends BaseInternalInventory {
        @Override
        public int size() {
            // We only expose the void slot
            return 1;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            // The void slot never has any content
            return ItemStack.EMPTY;
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return canAddOutput();
        }

        @Override
        public void setItemDirect(int slotIndex, ItemStack stack) {
            if (!stack.isEmpty()) {
                CondenserBlockEntity.this.addPower(stack.getCount());
            }
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            if (!canAddOutput()) {
                return stack;
            }
            if (!simulate && !stack.isEmpty()) {
                CondenserBlockEntity.this.addPower(stack.getCount());
            }
            return ItemStack.EMPTY;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }
    }

    /**
     * A fluid handler that exposes a 1 bucket tank that can only be filled, and - when filled - will add power to this
     * condenser.
     */
    private class FluidHandler implements IFluidTank, IFluidHandler {

        @Override
        public FluidStack getFluid() {
            return FluidStack.EMPTY;
        }

        @Override
        public int getFluidAmount() {
            return 0;
        }

        @Override
        public int getCapacity() {
            return AEFluidKey.AMOUNT_BUCKET;
        }

        @Override
        public boolean isFluidValid(FluidStack stack) {
            return !stack.isEmpty();
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            int amount = resource.isEmpty() ? 0 : Math.min(resource.getAmount(), AEFluidKey.AMOUNT_BUCKET);

            if (action == FluidAction.EXECUTE) {
                var what = AEFluidKey.of(resource);
                if (what != null) {
                    var transferFactor = (double) what.getAmountPerOperation();
                    CondenserBlockEntity.this.addPower(amount / transferFactor);
                }
            }

            return amount;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            return FluidStack.EMPTY;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return FluidStack.EMPTY;
        }

        @Override
        public int getTankCapacity(int tank) {
            return tank == 0 ? getCapacity() : 0;
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return tank == 0 && isFluidValid(stack);
        }
    }
}
