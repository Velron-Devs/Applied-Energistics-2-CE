package appeng.recipes.spawner;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

import appeng.items.spawner.MonsterDiskItem;

/**
 * A monster disk with room plus a spawn egg adds the egg's mob, already formed.
 */
public class DiskEggRecipe extends CustomRecipe {
    public static final RecipeSerializer<DiskEggRecipe> SERIALIZER = new SimpleCraftingRecipeSerializer<>(
            DiskEggRecipe::new);

    /** Above every formed threshold. */
    private static final int FORMED = 1_000_000;

    public DiskEggRecipe(CraftingBookCategory category) {
        super(category);
    }

    private record Inputs(ItemStack disk, ItemStack egg) {
    }

    @Nullable
    private static Inputs find(CraftingInput input) {
        ItemStack disk = null;
        ItemStack egg = null;
        for (var stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            if (disk == null && stack.getItem() instanceof MonsterDiskItem) {
                disk = stack;
            } else if (egg == null && stack.getItem() instanceof SpawnEggItem) {
                egg = stack;
            } else {
                return null;
            }
        }
        return disk != null && egg != null ? new Inputs(disk, egg) : null;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        var inputs = find(input);
        if (inputs == null) {
            return false;
        }
        var disk = (MonsterDiskItem) inputs.disk.getItem();
        return disk.getEntries(inputs.disk).size() < disk.getCapacity();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        var inputs = find(input);
        if (inputs == null) {
            return ItemStack.EMPTY;
        }
        var result = inputs.disk.copyWithCount(1);
        var type = ((SpawnEggItem) inputs.egg.getItem()).getType(inputs.egg);
        ((MonsterDiskItem) result.getItem()).writeEntry(result, type, FORMED);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}
