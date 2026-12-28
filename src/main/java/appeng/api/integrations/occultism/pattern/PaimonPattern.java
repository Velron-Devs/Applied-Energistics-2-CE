package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.core.definitions.occult.ModRegistry;
import appeng.core.definitions.occult.OccultModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class PaimonPattern implements IPatternDetails {
   private final AEItemKey definition;
   private final RecipeHolder<CraftingRecipe> holder;
   private final int width;
   private final int height;
   private final int[] slots;
   private final IInput[] inputs;
   private final GenericStack output;

   private PaimonPattern(AEItemKey definition, RecipeHolder<CraftingRecipe> holder, int width, int height, int[] slots, IInput[] inputs, GenericStack output) {
      this.definition = definition;
      this.holder = holder;
      this.width = width;
      this.height = height;
      this.slots = slots;
      this.inputs = inputs;
      this.output = output;
   }

   @Nullable
   public static PaimonPattern create(RecipeHolder<CraftingRecipe> holder, Level level) {
      CraftingRecipe recipe = (CraftingRecipe)holder.value();
      if (recipe.isSpecial()) {
         return null;
      }

      ItemStack result;
      try {
         result = recipe.getResultItem(level.registryAccess());
      } catch (RuntimeException e) {
         return null;
      }

      if (result.isEmpty()) {
         return null;
      }

      NonNullList<Ingredient> ingredients = recipe.getIngredients();
      int width = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 3;
      int height = recipe instanceof ShapedRecipe shaped ? shaped.getHeight() : 3;
      if (!ingredients.isEmpty() && ingredients.size() <= width * height) {
         List<Integer> slots = new ArrayList<>();
         List<IInput> inputs = new ArrayList<>();

         for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = (Ingredient)ingredients.get(i);
            if (!ingredient.isEmpty()) {
               GenericStack[] possible = Arrays.stream(ingredient.getItems())
                  .filter(s -> !s.isEmpty())
                  .map(s -> new GenericStack(AEItemKey.of(s.copyWithCount(1)), 1L))
                  .distinct()
                  .toArray(GenericStack[]::new);
               if (possible.length == 0 || ingredient.test(result)) {
                  return null;
               }

               slots.add(i);
               inputs.add(new PaimonPattern.CraftingInputSlot(ingredient, possible));
            }
         }

         if (inputs.isEmpty()) {
            return null;
         }

         ItemStack definition = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
         definition.set(ModRegistry.PAIMON_RECIPE.get(), holder.id());
         return new PaimonPattern(
            AEItemKey.of(definition),
            holder,
            width,
            height,
            slots.stream().mapToInt(Integer::intValue).toArray(),
            inputs.toArray(IInput[]::new),
            GenericStack.fromItemStack(result)
         );
      } else {
         return null;
      }
   }

   @Nullable
   public static PaimonPattern decode(ResourceLocation id, Level level) {
      return level.getRecipeManager()
         .byKey(id)
         .filter(h -> h.value().getType() == RecipeType.CRAFTING && h.value() instanceof CraftingRecipe)
         .map(h -> create((RecipeHolder<CraftingRecipe>)h, level))
         .orElse(null);
   }

   public static List<IPatternDetails> all(Level level) {
      return RitualCache.derived(level, "paimonPatterns", () -> {
         List<IPatternDetails> patterns = new ArrayList<>();

         for (RecipeHolder<CraftingRecipe> holder : level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
            try {
               PaimonPattern pattern = create(holder, level);
               if (pattern != null) {
                  patterns.add(pattern);
               }
            } catch (RuntimeException e) {
               OccultModule.LOGGER.debug("Paimon: receita {} ignorada", holder.id(), e);
            }
         }

         OccultModule.LOGGER.info("Paimon: {} receitas de crafting viraram padrões", patterns.size());
         return List.copyOf(patterns);
      });
   }

   public ResourceLocation recipeId() {
      return this.holder.id();
   }

   @Nullable
   public List<ItemStack> craft(KeyCounter[] inputHolder, Level level) {
      if (inputHolder.length != this.inputs.length) {
         return null;
      }

      List<ItemStack> grid = new ArrayList<>(this.width * this.height);

      for (int i = 0; i < this.width * this.height; i++) {
         grid.add(ItemStack.EMPTY);
      }

      for (int i = 0; i < this.inputs.length; i++) {
         if (!(inputHolder[i].getFirstKey() instanceof AEItemKey item)) {
            return null;
         }

         grid.set(this.slots[i], item.toStack());
      }

      CraftingInput input = CraftingInput.of(this.width, this.height, grid);
      CraftingRecipe recipe = (CraftingRecipe)this.holder.value();
      if (!recipe.matches(input, level)) {
         return null;
      }

      List<ItemStack> out = new ArrayList<>();
      out.add(recipe.assemble(input, level.registryAccess()));

      for (ItemStack remainder : recipe.getRemainingItems(input)) {
         if (!remainder.isEmpty()) {
            out.add(remainder);
         }
      }

      return out;
   }

   public AEItemKey getDefinition() {
      return this.definition;
   }

   public IInput[] getInputs() {
      return this.inputs;
   }

   public List<GenericStack> getOutputs() {
      return List.of(this.output);
   }

   @Override
   public boolean equals(Object o) {
      return o instanceof PaimonPattern other && this.definition.equals(other.definition);
   }

   @Override
   public int hashCode() {
      return this.definition.hashCode();
   }

   @Override
   public String toString() {
      return "PaimonPattern[" + this.holder.id() + " → " + this.output + "]";
   }

   private record CraftingInputSlot(Ingredient ingredient, GenericStack[] possibleInputs) implements IInput {
      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         return input instanceof AEItemKey item && this.ingredient.test(item.getReadOnlyStack());
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         if (template instanceof AEItemKey item) {
            ItemStack remainder = item.getReadOnlyStack().getCraftingRemainingItem();
            return remainder.isEmpty() ? null : AEItemKey.of(remainder);
         } else {
            return null;
         }
      }
   }
}
