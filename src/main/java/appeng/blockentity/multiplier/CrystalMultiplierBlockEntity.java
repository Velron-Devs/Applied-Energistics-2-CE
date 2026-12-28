/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.blockentity.multiplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.core.definitions.AEItems;
import appeng.recipes.multiplier.CrystalRecipes;
import appeng.recipes.multiplier.MultiplicationRecipe;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Crystals in the seed slots are never consumed. Every group of 16 is one lane, and each lane adds the result of the
 * recipe to every batch. Acceleration cards add lanes, energy cards lower the power use.
 */
public class CrystalMultiplierBlockEntity extends PoweredMachineBlockEntity {
    public static final int MAX_SEED_SLOTS = 8;
    public static final int MAX_OUTPUT_SLOTS = 12;
    private static final int MAX_LANES = 64;
    private static final double BASE_SPEED = 4;
    private static final double BASE_ENERGY = 0.5;

    private final AppEngInternalInventory seeds = new AppEngInternalInventory(this, MAX_SEED_SLOTS, 64,
            new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return isValidSeed(slot, stack);
                }
            });
    private final AppEngInternalInventory outputs = new AppEngInternalInventory(this, MAX_OUTPUT_SLOTS);
    private double progress;
    private int ticksRequired;
    private int lanes;
    private int crystalsPerLane = MultiplicationRecipe.DEFAULT_CRYSTALS_PER_LANE;

    public CrystalMultiplierBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /** All seed slots hold the same crystal. */
    private boolean isValidSeed(int slot, ItemStack stack) {
        if (slot >= tier().seedSlots || getLevel() == null) {
            return false;
        }
        var first = seed();
        return (first.isEmpty() || ItemStack.isSameItemSameComponents(first, stack))
                && CrystalRecipes.multiplication(getLevel(), stack) != null;
    }

    private ItemStack seed() {
        for (var stack : seeds) {
            if (!stack.isEmpty()) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public AppEngInternalInventory inputs() {
        return seeds;
    }

    @Override
    public AppEngInternalInventory outputs() {
        return outputs;
    }

    @Override
    protected boolean acceptsExternalInput() {
        return false;
    }

    private InternalInventory usableOutputs() {
        return outputs.getSubInventory(0, tier().outputSlots);
    }

    @Override
    protected void work(ServerLevel level) {
        var seed = seed();
        var recipe = CrystalRecipes.multiplication(level, seed);
        lanes = 0;
        if (recipe == null) {
            stop(STATUS_IDLE);
            return;
        }
        int count = 0;
        for (var stack : seeds) {
            if (ItemStack.isSameItemSameComponents(seed, stack)) {
                count += stack.getCount();
            }
        }
        crystalsPerLane = recipe.crystalsPerLane();
        int base = count / crystalsPerLane;
        if (base == 0) {
            stop(STATUS_NEED_SEEDS);
            return;
        }
        lanes = (int) Math.min(MAX_LANES, Math.round(base * cardFactor(AEItems.SPEED_CARD)));

        var batch = recipe.result().copyWithCount(recipe.result().getCount() * lanes);
        if (!fits(batch, usableOutputs())) {
            stop(STATUS_OUTPUT_FULL);
            return;
        }

        int tierSpeed = tier().speed;
        ticksRequired = Math.max(1, (int) Math.round(recipe.ticks() / (tierSpeed * BASE_SPEED)));
        double paid = drawPower((double) recipe.energy() * lanes * tierSpeed * BASE_SPEED * BASE_ENERGY
                / cardFactor(AEItems.ENERGY_CARD));
        if (paid <= 0) {
            status = STATUS_NO_POWER;
            powerDraw = 0;
            return;
        }
        status = STATUS_WORKING;
        progress += paid;
        if (progress >= ticksRequired) {
            progress = 0;
            store(batch, usableOutputs());
        }
        saveChanges();
    }

    private void stop(int reason) {
        status = reason;
        progress = 0;
        powerDraw = 0;
    }

    public int lanes() {
        return lanes;
    }

    public int crystalsPerLane() {
        return crystalsPerLane;
    }

    public int progressPercent() {
        return ticksRequired <= 0 ? 0 : (int) Math.min(100, progress * 100 / ticksRequired);
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.putDouble("progress", progress);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        progress = data.getDouble("progress");
    }
}
