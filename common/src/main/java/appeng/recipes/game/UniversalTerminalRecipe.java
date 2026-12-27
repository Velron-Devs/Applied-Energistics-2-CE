/*
 * Based on the universal terminal recipes of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.recipes.game;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

import appeng.core.definitions.AEItems;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.wireless.WirelessTerminalKind;

/**
 * Combines two wireless terminals (single or universal) with different terminal types into a universal terminal.
 */
public class UniversalTerminalRecipe extends CustomRecipe {
    public static final RecipeSerializer<UniversalTerminalRecipe> SERIALIZER = new SimpleCraftingRecipeSerializer<>(
            UniversalTerminalRecipe::new);

    public UniversalTerminalRecipe(CraftingBookCategory category) {
        super(category);
    }

    private record Match(List<ItemStack> terminals, int mask) {
    }

    @Nullable
    private static Match match(CraftingInput input) {
        var terminals = new ArrayList<ItemStack>(2);
        int mask = 0;
        for (var stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            int kinds = terminalMask(stack);
            if (kinds == 0 || (mask & kinds) != 0 || terminals.size() == 2) {
                return null;
            }
            mask |= kinds;
            terminals.add(stack);
        }
        return terminals.size() == 2 ? new Match(terminals, mask) : null;
    }

    private static int terminalMask(ItemStack stack) {
        if (stack.getItem() instanceof UniversalTerminalItem) {
            return UniversalTerminalItem.getTerminalMask(stack);
        } else if (stack.is(AEItems.WIRELESS_CRAFTING_TERMINAL.asItem())) {
            return WirelessTerminalKind.CRAFTING.bit();
        } else if (stack.is(AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL.asItem())) {
            return WirelessTerminalKind.PATTERN_ENCODING.bit();
        } else if (stack.is(AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL.asItem())) {
            return WirelessTerminalKind.PATTERN_ACCESS.bit();
        } else if (stack.is(AEItems.WIRELESS_FILTER_TERMINAL.asItem())) {
            return WirelessTerminalKind.FILTER.bit();
        } else if (stack.is(AEItems.WIRELESS_DRIVE_TERMINAL.asItem())) {
            return WirelessTerminalKind.DRIVE.bit();
        }
        return 0;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return match(input) != null;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        var match = match(input);
        if (match == null) {
            return ItemStack.EMPTY;
        }
        return AEItems.WIRELESS_UNIVERSAL_TERMINAL.get().merge(match.terminals(), match.mask()).result();
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        var remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        var match = match(input);
        if (match != null) {
            // Give back cards that do not fit into the universal terminal
            var leftover = AEItems.WIRELESS_UNIVERSAL_TERMINAL.get().merge(match.terminals(), match.mask()).leftover();
            for (int i = 0; i < leftover.size() && i < remaining.size(); i++) {
                remaining.set(i, leftover.get(i));
            }
        }
        return remaining;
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
