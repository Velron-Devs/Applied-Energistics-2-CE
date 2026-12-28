/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.blockentity.multiplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.core.definitions.AEItems;
import appeng.recipes.multiplier.CrystalRecipes;
import appeng.recipes.multiplier.ProcessingRecipe;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Independent columns, each turning one input item into its result. Each acceleration card halves the time and doubles
 * the power use per tick, energy cards lower the power use.
 */
public class CrystalProcessingBlockEntity extends PoweredMachineBlockEntity {
    public static final int MAX_COLUMNS = 9;

    private final AppEngInternalInventory inputs = new AppEngInternalInventory(this, MAX_COLUMNS, 64,
            new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return slot < tier().columns && getLevel() != null
                            && CrystalRecipes.processing(getLevel(), stack) != null;
                }
            });
    private final AppEngInternalInventory outputs = new AppEngInternalInventory(this, MAX_COLUMNS);
    private final double[] progress = new double[MAX_COLUMNS];
    private final int[] ticksRequired = new int[MAX_COLUMNS];
    // Recipe lookups are remembered until the input item or the recipes change
    private final ItemStack[] memoInput = new ItemStack[MAX_COLUMNS];
    private final ProcessingRecipe[] memoRecipe = new ProcessingRecipe[MAX_COLUMNS];
    private RecipeManager memoManager;

    public CrystalProcessingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public AppEngInternalInventory inputs() {
        return inputs;
    }

    @Override
    public AppEngInternalInventory outputs() {
        return outputs;
    }

    @Override
    protected boolean acceptsExternalInput() {
        return true;
    }

    @Nullable
    private ProcessingRecipe recipe(ServerLevel level, int column, ItemStack input) {
        if (memoManager != level.getRecipeManager()) {
            memoManager = level.getRecipeManager();
            java.util.Arrays.fill(memoInput, null);
        }
        if (memoInput[column] == null || !ItemStack.isSameItemSameComponents(memoInput[column], input)) {
            memoInput[column] = input.copyWithCount(1);
            memoRecipe[column] = CrystalRecipes.processing(level, input);
        }
        return memoRecipe[column];
    }

    @Override
    protected void work(ServerLevel level) {
        int speed = getUpgrades().getInstalledUpgrades(AEItems.SPEED_CARD);
        double energyFactor = cardFactor(AEItems.ENERGY_CARD);
        boolean working = false;
        boolean full = false;
        boolean noPower = false;
        double total = 0;
        for (int column = 0; column < tier().columns; column++) {
            var input = inputs.getStackInSlot(column);
            var recipe = input.isEmpty() ? null : recipe(level, column, input);
            if (recipe == null) {
                progress[column] = 0;
                ticksRequired[column] = 0;
                continue;
            }
            var output = outputs.getSlotInv(column);
            if (!fits(recipe.result(), output)) {
                progress[column] = 0;
                full = true;
                continue;
            }
            int ticks = Math.max(1, (int) Math.round(recipe.ticks() / (double) tier().speed));
            ticksRequired[column] = Math.max(1, ticks >> speed);
            double paid = drawPower(((long) recipe.energy() << speed) / energyFactor);
            if (paid <= 0) {
                noPower = true;
                continue;
            }
            total += powerDraw;
            working = true;
            progress[column] += paid;
            if (progress[column] >= ticksRequired[column]) {
                progress[column] = 0;
                var result = recipe.result().copy();
                inputs.extractItem(column, 1, false);
                store(result, output);
            }
        }
        powerDraw = total;
        status = working ? STATUS_WORKING : noPower ? STATUS_NO_POWER : full ? STATUS_OUTPUT_FULL : STATUS_IDLE;
        if (working) {
            saveChanges();
        }
    }

    /** Progress of all columns in percent, 7 bits each. */
    public long packedProgress() {
        long packed = 0;
        for (int column = 0; column < MAX_COLUMNS; column++) {
            if (ticksRequired[column] > 0) {
                long percent = (long) Math.min(100, progress[column] * 100 / ticksRequired[column]);
                packed |= percent << (7 * column);
            }
        }
        return packed;
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        var list = new net.minecraft.nbt.ListTag();
        for (double value : progress) {
            list.add(net.minecraft.nbt.DoubleTag.valueOf(value));
        }
        data.put("progress", list);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        var list = data.getList("progress", net.minecraft.nbt.Tag.TAG_DOUBLE);
        for (int column = 0; column < Math.min(MAX_COLUMNS, list.size()); column++) {
            progress[column] = list.getDouble(column);
        }
    }
}
