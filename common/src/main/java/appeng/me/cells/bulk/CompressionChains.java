package appeng.me.cells.bulk;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;

import appeng.api.ids.AETags;
import appeng.api.stacks.AEItemKey;
import appeng.core.AELog;
import appeng.core.AppEng;

/**
 * Finds the {@link CompressionChain} of an item in the crafting recipes: one recipe has to make the larger item out of
 * the smaller ones, and another one has to undo it. Based on MEGA Cells (LGPL-3.0).
 */
public final class CompressionChains {
    /**
     * Items that count as compressible although the recipe cannot be undone, by the smaller item.
     */
    private static final Map<Item, Item> OVERRIDES = Map.ofEntries(
            Map.entry(Items.AMETHYST_SHARD, Items.AMETHYST_BLOCK),
            Map.entry(Items.CLAY_BALL, Items.CLAY),
            Map.entry(Items.GLOWSTONE_DUST, Items.GLOWSTONE),
            Map.entry(Items.HONEYCOMB, Items.HONEYCOMB_BLOCK),
            Map.entry(Items.ICE, Items.PACKED_ICE),
            Map.entry(Items.MAGMA_CREAM, Items.MAGMA_BLOCK),
            Map.entry(Items.MELON_SLICE, Items.MELON),
            Map.entry(Items.PACKED_ICE, Items.BLUE_ICE),
            Map.entry(Items.POINTED_DRIPSTONE, Items.DRIPSTONE_BLOCK),
            Map.entry(Items.QUARTZ, Items.QUARTZ_BLOCK),
            Map.entry(Items.SNOWBALL, Items.SNOW_BLOCK),
            Map.entry(Items.STRING, Items.WHITE_WOOL));

    /**
     * The chains by each item in them. The recipes tell when they are outdated, since every reload replaces them.
     */
    private record Cache(Collection<RecipeHolder<?>> recipes, Map<AEItemKey, CompressionChain> chains) {
    }

    @Nullable
    private static volatile Cache serverCache;
    @Nullable
    private static volatile Cache clientCache;

    private CompressionChains() {
    }

    /**
     * @return An empty chain if the item cannot be compressed or decompressed.
     */
    public static CompressionChain get(@Nullable AEItemKey item) {
        if (item == null) {
            return CompressionChain.EMPTY;
        }

        var server = AppEng.instance().getCurrentServer();
        if (server != null && server.isSameThread()) {
            var cache = serverCache;
            if (cache == null || cache.recipes() != server.getRecipeManager().getRecipes()) {
                serverCache = cache = build(server.getRecipeManager(), server.registryAccess());
            }
            return cache.chains().getOrDefault(item, CompressionChain.EMPTY);
        }

        var level = AppEng.instance().getClientLevel();
        if (level == null) {
            return CompressionChain.EMPTY;
        }
        var cache = clientCache;
        if (cache == null || cache.recipes() != level.getRecipeManager().getRecipes()) {
            clientCache = cache = build(level.getRecipeManager(), level.registryAccess());
        }
        return cache.chains().getOrDefault(item, CompressionChain.EMPTY);
    }

    /**
     * @param input  What the recipe takes, any of these.
     * @param count  How many of them.
     * @param result What it makes.
     */
    private record Conversion(List<ItemStack> input, int count, ItemStack result) {
    }

    private static Cache build(RecipeManager recipeManager, RegistryAccess registries) {
        var recipes = recipeManager.getRecipes();

        var compressing = new ArrayList<Conversion>();
        var decompressing = new ArrayList<Conversion>();
        // Sorted, so that the server and the client find the same chains
        recipeManager.getAllRecipesFor(RecipeType.CRAFTING).stream()
                .sorted(Comparator.comparing(RecipeHolder::id))
                .forEach(holder -> addConversion(holder.value(), registries, compressing, decompressing));

        // The larger and the smaller item of the overrides, with how many of the smaller ones are needed
        var overrides = new ArrayList<ForcedStep>();
        var decompressingByResult = byResult(decompressing);
        var compressingByResult = byResult(compressing);
        compressing.removeIf(c -> !addOverride(c, overrides) && !isReversible(c, decompressingByResult));
        decompressing.removeIf(c -> !isReversible(c, compressingByResult));

        // Prefer recipes that take only one item, which avoids mixing up the materials of different mods
        var fewestInputs = Comparator.<Conversion>comparingInt(c -> c.input().size());
        compressing.sort(fewestInputs);
        decompressing.sort(fewestInputs);

        var chains = new HashMap<AEItemKey, CompressionChain>();
        while (!compressing.isEmpty()) {
            var base = compressing.removeFirst().result();
            decompressing.removeIf(c -> ItemStack.isSameItemSameComponents(base, c.result()));
            var chain = buildChain(base, compressing, decompressing, overrides);
            if (chain.size() > 1) {
                for (int i = 0; i < chain.size(); i++) {
                    chains.putIfAbsent(chain.getItem(i), chain);
                }
            }
        }
        AELog.debug("Found compression chains for %d items", chains.size());
        return new Cache(recipes, Map.copyOf(chains));
    }

    private record ForcedStep(ItemStack larger, ItemStack smaller, int count) {
    }

    private static void addConversion(CraftingRecipe recipe, RegistryAccess registries, List<Conversion> compressing,
            List<Conversion> decompressing) {
        if (recipe.isSpecial()) {
            return;
        }
        var ingredients = recipe.getIngredients().stream().filter(ingredient -> !ingredient.isEmpty()).toList();
        var result = recipe.getResultItem(registries);
        if (ingredients.isEmpty() || result.isEmpty() || isExcluded(result)) {
            return;
        }

        var input = List.of(ingredients.getFirst().getItems());
        if (input.stream().anyMatch(CompressionChains::isExcluded)) {
            return;
        }
        var conversion = new Conversion(input, ingredients.size(), result);
        if (ingredients.size() == 1) {
            decompressing.add(conversion);
        } else if (result.getCount() == 1 && ingredients.stream().distinct().allMatch(i -> accepts(i, input))) {
            compressing.add(conversion);
        }
    }

    private static boolean accepts(Ingredient ingredient, List<ItemStack> items) {
        var accepted = ingredient.getItems();
        if (accepted.length != items.size()) {
            return false;
        }
        for (int i = 0; i < accepted.length; i++) {
            if (!ItemStack.isSameItemSameComponents(accepted[i], items.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isExcluded(ItemStack stack) {
        return stack.is(AETags.NOT_COMPRESSIBLE);
    }

    private static Map<Item, List<Conversion>> byResult(List<Conversion> conversions) {
        var result = new HashMap<Item, List<Conversion>>();
        for (var conversion : conversions) {
            result.computeIfAbsent(conversion.result().getItem(), item -> new ArrayList<>()).add(conversion);
        }
        return result;
    }

    /**
     * Whether another recipe gives back exactly what this one used.
     */
    private static boolean isReversible(Conversion conversion, Map<Item, List<Conversion>> oppositeByResult) {
        for (var input : conversion.input()) {
            for (var opposite : oppositeByResult.getOrDefault(input.getItem(), List.of())) {
                if (opposite.result().getCount() == conversion.count()
                        && conversion.result().getCount() == opposite.count()
                        && opposite.input().stream().anyMatch(stack -> stack.is(conversion.result().getItem()))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean addOverride(Conversion conversion, List<ForcedStep> overrides) {
        for (var input : conversion.input()) {
            if (OVERRIDES.get(input.getItem()) == conversion.result().getItem()) {
                overrides.add(new ForcedStep(conversion.result(), input, conversion.count()));
                return true;
            }
        }
        return false;
    }

    private static CompressionChain buildChain(ItemStack base, List<Conversion> compressing,
            List<Conversion> decompressing, List<ForcedStep> overrides) {
        var seen = new HashSet<AEItemKey>();
        seen.add(AEItemKey.of(base));

        // Down from the base, where each step says how many of the smaller item the larger one gives
        var smaller = new ArrayList<ItemStack>();
        var counts = new ArrayList<Integer>();
        for (var step = findNext(base, decompressing, overrides, false); step != null
                && seen.add(AEItemKey.of(step.item())); step = findNext(step.item(), decompressing, overrides, false)) {
            var item = step.item();
            smaller.add(item);
            counts.add(step.count());
            compressing.removeIf(c -> ItemStack.isSameItemSameComponents(item, c.result()));
        }

        var variants = new ArrayList<CompressionChain.Variant>();
        for (int i = smaller.size() - 1; i >= 0; i--) {
            variants.add(new CompressionChain.Variant(AEItemKey.of(smaller.get(i)),
                    i == smaller.size() - 1 ? 1 : counts.get(i + 1)));
        }
        variants.add(new CompressionChain.Variant(AEItemKey.of(base), counts.isEmpty() ? 1 : counts.getFirst()));

        // Up from the base
        for (var step = findNext(base, compressing, overrides, true); step != null
                && seen.add(AEItemKey.of(step.item())); step = findNext(step.item(), compressing, overrides, true)) {
            var item = step.item();
            variants.add(new CompressionChain.Variant(AEItemKey.of(item), step.count()));
            decompressing.removeIf(c -> ItemStack.isSameItemSameComponents(item, c.result()));
        }
        return new CompressionChain(variants);
    }

    /**
     * @param count How many of the smaller item make the larger one.
     */
    private record Step(ItemStack item, int count) {
    }

    @Nullable
    private static Step findNext(ItemStack item, List<Conversion> conversions, List<ForcedStep> overrides,
            boolean compressing) {
        for (var it = overrides.iterator(); it.hasNext();) {
            var override = it.next();
            if (ItemStack.isSameItemSameComponents(compressing ? override.smaller() : override.larger(), item)) {
                it.remove();
                return new Step(compressing ? override.larger() : override.smaller(), override.count());
            }
        }
        for (var it = conversions.iterator(); it.hasNext();) {
            var conversion = it.next();
            if (conversion.input().stream().anyMatch(input -> ItemStack.isSameItemSameComponents(item, input))) {
                it.remove();
                return new Step(conversion.result(),
                        compressing ? conversion.count() : conversion.result().getCount());
            }
        }
        return null;
    }
}
