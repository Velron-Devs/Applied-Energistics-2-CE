/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.blockentity.machines;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.platform.LoaderHooks;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * A brewing stand without blaze powder. It also fills glass bottles with water.
 */
public class BrewingMachineBlockEntity extends ExportingMachineBlockEntity {
    public static final int ENERGY_PER_BATCH = 16_000;
    public static final int BOTTLES = 3;
    public static final int INGREDIENT_SLOT = 3;

    /** Three bottles and the ingredient. */
    private final AppEngInternalInventory input = new AppEngInternalInventory(this, BOTTLES + 1, 1,
            new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return slot == INGREDIENT_SLOT ? !isBottle(stack) && level != null
                            && level.potionBrewing().isIngredient(stack) : isBottle(stack);
                }
            });
    private final AppEngInternalInventory output = new AppEngInternalInventory(this, BOTTLES);
    private final InternalInventory inventory = new CombinedInternalInventory(input, output);
    private final InternalInventory exposed = new CombinedInternalInventory(
            new FilteredInternalInventory(input, AEItemFilters.INSERT_ONLY),
            new FilteredInternalInventory(output, AEItemFilters.EXTRACT_ONLY));

    private int progress;
    /** What was left of an ingredient, until the network takes it. */
    private ItemStack remainder = ItemStack.EMPTY;

    public BrewingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    private static boolean isBottle(ItemStack stack) {
        return stack.getItem() instanceof PotionItem || stack.is(Items.GLASS_BOTTLE);
    }

    @Override
    public InternalInventory getInternalInventory() {
        return inventory;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return exposed;
    }

    public AppEngInternalInventory getInput() {
        return input;
    }

    @Override
    public AppEngInternalInventory getOutput() {
        return output;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        if (inv == input) {
            progress = 0;
        }
        super.onChangeInventory(inv, slot);
    }

    public int getProgress() {
        return progress;
    }

    public int getDuration() {
        return 400 - 20 * getSpeedCards();
    }

    /** What each of the three bottles turns into, or empty. */
    private ItemStack getResult() {
        var bottle = input.getStackInSlot(0);
        for (var i = 0; i < BOTTLES; i++) {
            if (bottle.isEmpty() || !ItemStack.matches(bottle, input.getStackInSlot(i))) {
                return ItemStack.EMPTY;
            }
        }
        var ingredient = input.getStackInSlot(INGREDIENT_SLOT);
        if (isFilling()) {
            return ingredient.isEmpty() ? PotionContents.createItemStack(Items.POTION, Potions.WATER)
                    : ItemStack.EMPTY;
        }
        var brewing = level.potionBrewing();
        if (ingredient.isEmpty() || !brewing.hasMix(bottle, ingredient)) {
            return ItemStack.EMPTY;
        }
        var result = brewing.mix(ingredient.copy(), bottle.copy());
        return result.has(DataComponents.POTION_CONTENTS) ? result : ItemStack.EMPTY;
    }

    private boolean isFilling() {
        return input.getStackInSlot(0).is(Items.GLASS_BOTTLE);
    }

    private boolean fits(ItemStack result) {
        for (var i = 0; i < BOTTLES; i++) {
            if (!output.insertItem(i, result.copy(), true).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected boolean serverTick(ServerLevel level) {
        export();
        storeRemainder();

        var result = getResult();
        var cost = isFilling() ? 0 : ENERGY_PER_BATCH;
        if (result.isEmpty()) {
            progress = 0;
            return false;
        }
        if (!isOnline() || !remainder.isEmpty() || getInternalCurrentPower() < cost || !fits(result)) {
            return false;
        }

        if (++progress >= getDuration() || isFilling()) {
            extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.ONE);
            remainder = LoaderHooks.getCraftingRemainder(input.getStackInSlot(INGREDIENT_SLOT));
            // Also resets the progress
            input.clear();
            for (var i = 0; i < BOTTLES; i++) {
                output.insertItem(i, result.copy(), false);
            }
            storeRemainder();
        }
        saveChanges();
        return true;
    }

    private void storeRemainder() {
        if (!remainder.isEmpty() && isOnline()) {
            getMainNode().ifPresent(grid -> {
                var stored = grid.getStorageService().getInventory().insert(AEItemKey.of(remainder),
                        remainder.getCount(), Actionable.MODULATE, source);
                remainder.shrink((int) stored);
            });
            saveChanges();
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.putInt("progress", progress);
        data.put("remainder", remainder.saveOptional(registries));
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        progress = data.getInt("progress");
        remainder = ItemStack.parseOptional(registries, data.getCompound("remainder"));
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        if (!remainder.isEmpty()) {
            drops.add(remainder);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        remainder = ItemStack.EMPTY;
    }
}
