package appeng.helpers.crafting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import appeng.api.stacks.AEItemKey;

/**
 * Distributes the ingredients of a processing pattern (which have no positions) over the slots of a recipe. Every slot
 * takes one item and all of them have to be used: nothing missing, nothing left over.
 */
public final class IngredientMatcher {
    private IngredientMatcher() {
    }

    /** @return one stack per slot (empty where the ingredient is), or null if they do not fit */
    @Nullable
    public static List<ItemStack> assign(List<Ingredient> slots, Map<AEItemKey, Long> inputs) {
        long needed = slots.stream().filter(ingredient -> !ingredient.isEmpty()).count();
        long given = 0;
        for (long amount : inputs.values()) {
            if (amount <= 0 || amount > needed) {
                return null;
            }
            given += amount;
        }
        if (given != needed) {
            return null;
        }

        int keys = inputs.size();
        ItemStack[] samples = new ItemStack[keys];
        long[] free = new long[keys];
        int index = 0;
        for (Map.Entry<AEItemKey, Long> entry : inputs.entrySet()) {
            samples[index] = entry.getKey().toStack();
            free[index++] = entry.getValue();
        }
        boolean[][] accepts = new boolean[slots.size()][keys];
        for (int slot = 0; slot < slots.size(); slot++) {
            for (int key = 0; key < keys; key++) {
                accepts[slot][key] = !slots.get(slot).isEmpty() && slots.get(slot).test(samples[key]);
            }
        }

        int[] chosen = new int[slots.size()];
        Arrays.fill(chosen, -1);
        for (int slot = 0; slot < slots.size(); slot++) {
            if (!slots.get(slot).isEmpty() && !place(slot, accepts, chosen, free, new boolean[keys])) {
                return null;
            }
        }

        List<ItemStack> result = new ArrayList<>(slots.size());
        for (int key : chosen) {
            result.add(key < 0 ? ItemStack.EMPTY : samples[key].copy());
        }
        return result;
    }

    /** Augmenting path: if a matching item ran out, try to move whoever holds it. */
    private static boolean place(int slot, boolean[][] accepts, int[] chosen, long[] free, boolean[] visited) {
        for (int key = 0; key < free.length; key++) {
            if (!accepts[slot][key] || visited[key]) {
                continue;
            }
            visited[key] = true;
            if (free[key] > 0) {
                free[key]--;
                chosen[slot] = key;
                return true;
            }
            for (int other = 0; other < chosen.length; other++) {
                if (chosen[other] == key && place(other, accepts, chosen, free, visited)) {
                    chosen[slot] = key;
                    return true;
                }
            }
        }
        return false;
    }
}
