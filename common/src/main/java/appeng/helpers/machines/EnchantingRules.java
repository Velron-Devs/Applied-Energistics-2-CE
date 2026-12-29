/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.helpers.machines;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import appeng.platform.LoaderHooks;

/**
 * Which enchantments an item can get in the AE Enchanting Table, and for how much.
 */
public final class EnchantingRules {
    public static final long ENERGY_PER_LEVEL = 8_000;

    private EnchantingRules() {
    }

    public static boolean accepts(ItemStack stack) {
        return !stack.isEmpty() && !stack.is(Items.ENCHANTED_BOOK);
    }

    /** The enchantments that the item supports, in a stable order. */
    public static List<Holder.Reference<Enchantment>> getOptions(RegistryAccess registries, ItemStack stack) {
        if (!accepts(stack)) {
            return List.of();
        }
        return registries.registryOrThrow(Registries.ENCHANTMENT).holders()
                .filter(enchantment -> stack.is(Items.BOOK) || LoaderHooks.supportsEnchantment(stack, enchantment))
                .sorted(Comparator.comparing(enchantment -> enchantment.key().location()))
                .toList();
    }

    @Nullable
    public static Holder.Reference<Enchantment> get(RegistryAccess registries, ResourceLocation id) {
        return registries.registryOrThrow(Registries.ENCHANTMENT)
                .getHolder(ResourceKey.create(Registries.ENCHANTMENT, id)).orElse(null);
    }

    public static int getLevel(ItemStack stack, Holder<Enchantment> enchantment) {
        return EnchantmentHelper.getEnchantmentsForCrafting(stack).getLevel(enchantment);
    }

    /** Whether the enchantment conflicts with one that the item has, or one that was chosen for it. */
    public static boolean isBlocked(RegistryAccess registries, ItemStack stack, Holder<Enchantment> enchantment,
            Map<ResourceLocation, Integer> targets) {
        for (var other : EnchantmentHelper.getEnchantmentsForCrafting(stack).keySet()) {
            if (conflicts(enchantment, other)) {
                return true;
            }
        }
        for (var id : targets.keySet()) {
            var other = get(registries, id);
            if (other == null || conflicts(enchantment, other)) {
                return true;
            }
        }
        return false;
    }

    private static boolean conflicts(Holder<Enchantment> a, Holder<Enchantment> b) {
        return !a.equals(b) && !Enchantment.areCompatible(a, b);
    }

    /**
     * @return The energy for the levels that are added, or 0 if there are none or the choice is not possible.
     */
    public static long getCost(RegistryAccess registries, ItemStack stack, Map<ResourceLocation, Integer> targets) {
        var options = getOptions(registries, stack);
        long levels = 0;
        for (var target : targets.entrySet()) {
            var enchantment = get(registries, target.getKey());
            if (enchantment == null || !options.contains(enchantment)
                    || target.getValue() > enchantment.value().getMaxLevel()
                    || isBlocked(registries, stack, enchantment, targets)) {
                return 0;
            }
            levels += Math.max(0, target.getValue() - getLevel(stack, enchantment));
        }
        return levels * ENERGY_PER_LEVEL;
    }

    /** What the item already has is kept. */
    public static ItemStack enchant(RegistryAccess registries, ItemStack stack,
            Map<ResourceLocation, Integer> targets) {
        var result = stack.is(Items.BOOK) ? stack.transmuteCopy(Items.ENCHANTED_BOOK, 1) : stack.copy();
        EnchantmentHelper.updateEnchantments(result, enchantments -> targets.forEach((id, level) -> {
            var enchantment = get(registries, id);
            if (enchantment != null) {
                enchantments.upgrade(enchantment, level);
            }
        }));
        return result;
    }
}
