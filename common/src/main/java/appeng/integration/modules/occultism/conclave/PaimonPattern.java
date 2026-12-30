package appeng.integration.modules.occultism.conclave;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.core.AELog;
import appeng.integration.modules.occultism.OccultismContent;

/**
 * A recipe of the crafting table that nobody encoded.
 */
public final class PaimonPattern implements IPatternDetails {
    private record Loaded(Object recipes, List<IPatternDetails> patterns) {
    }

    private static final Map<RecipeManager, Loaded> LOADED = new WeakHashMap<>();

    private final AEItemKey definition;
    private final CraftingRecipe recipe;
    private final int width;
    private final int height;
    /** Where in the grid each input goes. */
    private final int[] slots;
    private final Input[] inputs;
    private final GenericStack output;

    private PaimonPattern(ResourceLocation id, CraftingRecipe recipe, int width, int height, List<Integer> slots,
            List<Ingredient> ingredients, GenericStack output) {
        this.recipe = recipe;
        this.width = width;
        this.height = height;
        this.slots = slots.stream().mapToInt(Integer::intValue).toArray();
        this.output = output;
        inputs = new Input[ingredients.size()];
        for (var i = 0; i < inputs.length; i++) {
            inputs[i] = new Input(i, ingredients.get(i));
        }
        // There is no item for these, players never see it
        var stack = OccultismContent.CONCLAVE_THRONE.stack();
        stack.set(OccultismContent.PAIMON_RECIPE, id);
        definition = AEItemKey.of(stack);
    }

    /**
     * The patterns of all recipes. The list stays the same one until recipes are loaded again.
     */
    public static List<IPatternDetails> getAll(Level level) {
        var manager = level.getRecipeManager();
        var recipes = manager.getRecipes();
        synchronized (LOADED) {
            var loaded = LOADED.get(manager);
            if (loaded == null || loaded.recipes != recipes) {
                var patterns = new ArrayList<IPatternDetails>();
                for (var holder : manager.getAllRecipesFor(RecipeType.CRAFTING)) {
                    var pattern = of(holder, level);
                    if (pattern != null) {
                        patterns.add(pattern);
                    }
                }
                loaded = new Loaded(recipes, List.copyOf(patterns));
                LOADED.put(manager, loaded);
            }
            return loaded.patterns;
        }
    }

    /**
     * @return Null for recipes whose result depends on what is put in, or that use up their own result.
     */
    @Nullable
    static PaimonPattern of(RecipeHolder<CraftingRecipe> holder, Level level) {
        try {
            var recipe = holder.value();
            var result = recipe.isSpecial() ? ItemStack.EMPTY : recipe.getResultItem(level.registryAccess());
            var width = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 3;
            var height = recipe instanceof ShapedRecipe shaped ? shaped.getHeight() : 3;
            var grid = recipe.getIngredients();
            if (result.isEmpty() || grid.size() > width * height) {
                return null;
            }
            var slots = new ArrayList<Integer>();
            var ingredients = new ArrayList<Ingredient>();
            for (var i = 0; i < grid.size(); i++) {
                var ingredient = grid.get(i);
                if (ingredient.isEmpty()) {
                    continue;
                }
                if (Arrays.stream(ingredient.getItems()).allMatch(ItemStack::isEmpty) || ingredient.test(result)) {
                    return null;
                }
                slots.add(i);
                ingredients.add(ingredient);
            }
            return ingredients.isEmpty() ? null
                    : new PaimonPattern(holder.id(), recipe, width, height, slots, ingredients,
                            new GenericStack(AEItemKey.of(result), result.getCount()));
        } catch (RuntimeException e) {
            // Recipes of other mods may expect more than this
            AELog.debug("No pattern for the recipe %s: %s", holder.id(), e);
            return null;
        }
    }

    /**
     * @return The result and what is left of the inputs, or null if they don't fit.
     */
    @Nullable
    List<ItemStack> craft(KeyCounter[] inputHolder, Level level) {
        if (inputHolder.length != inputs.length) {
            return null;
        }
        var items = new ArrayList<ItemStack>();
        for (var counter : inputHolder) {
            var entry = counter.getFirstEntry();
            if (entry == null || !(entry.getKey() instanceof AEItemKey item)) {
                return null;
            }
            items.add(item.toStack());
        }
        var grid = createGrid(items);
        if (!recipe.matches(grid, level)) {
            return null;
        }
        var made = new ArrayList<ItemStack>();
        made.add(recipe.assemble(grid, level.registryAccess()));
        for (var left : recipe.getRemainingItems(grid)) {
            if (!left.isEmpty()) {
                made.add(left);
            }
        }
        return made;
    }

    private CraftingInput createGrid(List<ItemStack> items) {
        var grid = NonNullList.withSize(width * height, ItemStack.EMPTY);
        for (var i = 0; i < slots.length; i++) {
            grid.set(slots[i], items.get(i));
        }
        return CraftingInput.of(width, height, grid);
    }

    @Override
    public AEItemKey getDefinition() {
        return definition;
    }

    @Override
    public IInput[] getInputs() {
        return inputs;
    }

    @Override
    public List<GenericStack> getOutputs() {
        return List.of(output);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PaimonPattern pattern && pattern.definition.equals(definition);
    }

    @Override
    public int hashCode() {
        return definition.hashCode();
    }

    private final class Input implements IInput {
        private final int index;
        private final Ingredient ingredient;
        private final GenericStack[] possible;

        private Input(int index, Ingredient ingredient) {
            this.index = index;
            this.ingredient = ingredient;
            this.possible = Arrays.stream(ingredient.getItems()).filter(stack -> !stack.isEmpty())
                    .map(AEItemKey::of).distinct().map(key -> new GenericStack(key, 1))
                    .toArray(GenericStack[]::new);
        }

        @Override
        public GenericStack[] getPossibleInputs() {
            return possible;
        }

        @Override
        public long getMultiplier() {
            return 1;
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input instanceof AEItemKey item && item.matches(ingredient);
        }

        /**
         * Asks the recipe, as not every bucket is given back.
         */
        @Nullable
        @Override
        public AEKey getRemainingKey(AEKey template) {
            if (!(template instanceof AEItemKey item)) {
                return null;
            }
            var items = new ArrayList<ItemStack>();
            for (var input : inputs) {
                items.add(input == this ? item.toStack() : ((AEItemKey) input.possible[0].what()).toStack());
            }
            // The grid has no empty rows or columns at its start, so the slots are the same
            var left = recipe.getRemainingItems(createGrid(items));
            return slots[index] < left.size() ? AEItemKey.of(left.get(slots[index])) : null;
        }
    }

    /**
     * Lets a crafting job go on after the world was loaded again.
     */
    public static final class Decoder implements IPatternDetailsDecoder {
        @Override
        public boolean isEncodedPattern(ItemStack stack) {
            return stack.has(OccultismContent.PAIMON_RECIPE);
        }

        @SuppressWarnings("unchecked")
        @Nullable
        @Override
        public IPatternDetails decodePattern(AEItemKey what, Level level) {
            var id = what == null || level == null ? null : what.get(OccultismContent.PAIMON_RECIPE);
            var holder = id == null ? null : level.getRecipeManager().byKey(id).orElse(null);
            return holder == null || !(holder.value() instanceof CraftingRecipe) ? null
                    : of((RecipeHolder<CraftingRecipe>) holder, level);
        }
    }
}
