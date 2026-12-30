package appeng.helpers.crafting;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.item.ItemStack;

import it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;

/**
 * What an already validated job produces.
 *
 * @param outputs  result and remainders, grouped
 * @param energy   extra AE energy the recipe costs
 * @param duration required progress (100 is what a molecular assembler takes)
 */
public record CraftResult(List<GenericStack> outputs, double energy, int duration) {
    public static CraftResult of(ItemStack result, List<ItemStack> remainders, double energy, int duration) {
        Object2LongLinkedOpenHashMap<AEItemKey> amounts = new Object2LongLinkedOpenHashMap<>();
        amounts.addTo(AEItemKey.of(result), result.getCount());
        for (ItemStack stack : remainders) {
            if (!stack.isEmpty()) {
                amounts.addTo(AEItemKey.of(stack), stack.getCount());
            }
        }
        List<GenericStack> outputs = new ArrayList<>(amounts.size());
        amounts.object2LongEntrySet()
                .forEach(entry -> outputs.add(new GenericStack(entry.getKey(), entry.getLongValue())));
        return new CraftResult(outputs, energy, duration);
    }
}
