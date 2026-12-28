package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.crafting.recipe.SpiritFireRecipe;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class SpiritFirePattern implements IPatternDetails {
   private final AEItemKey definition;
   private final ResourceLocation recipeId;
   private final IInput[] inputs;
   private final GenericStack output;

   private SpiritFirePattern(ResourceLocation recipeId, Ingredient ingredient, ItemStack result) {
      ItemStack definition = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
      definition.set(ModRegistry.SPIRIT_FIRE_RECIPE.get(), recipeId);
      this.definition = AEItemKey.of(definition);
      this.recipeId = recipeId;
      this.inputs = new IInput[]{new SpiritFirePattern.IngredientInput(ingredient)};
      this.output = new GenericStack(AEItemKey.of(result), result.getCount());
   }

   @Nullable
   public static SpiritFirePattern create(RecipeHolder<SpiritFireRecipe> holder) {
      List<Ingredient> ingredients = ((SpiritFireRecipe)holder.value()).getIngredients();
      if (ingredients.isEmpty()) {
         return null;
      }

      Ingredient ingredient = ingredients.getFirst();
      ItemStack[] accepted = ingredient.getItems();
      if (accepted.length == 0) {
         return null;
      }

      ItemStack result = ((SpiritFireRecipe)holder.value()).assemble(new SingleRecipeInput(accepted[0]), RegistryAccess.EMPTY);
      return result.isEmpty() ? null : new SpiritFirePattern(holder.id(), ingredient, result);
   }

   @Nullable
   public static SpiritFirePattern decode(ResourceLocation recipeId, Level level) {
      return level.getRecipeManager()
         .byKey(recipeId)
         .filter(holder -> holder.value() instanceof SpiritFireRecipe)
         .map(holder -> create((RecipeHolder<SpiritFireRecipe>)holder))
         .orElse(null);
   }

   public static List<SpiritFirePattern> all(Level level) {
      return RitualCache.derived(
         level,
         "spiritFirePatterns",
         () -> level.getRecipeManager()
            .getAllRecipesFor(OccultismRecipes.SPIRIT_FIRE_TYPE.get())
            .stream()
            .map(SpiritFirePattern::create)
            .filter(pattern -> pattern != null)
            .toList()
      );
   }

   public ResourceLocation recipeId() {
      return this.recipeId;
   }

   public AEItemKey outputKey() {
      return (AEItemKey)this.output.what();
   }

   public long outputAmount() {
      return this.output.amount();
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
      return o instanceof SpiritFirePattern other && this.definition.equals(other.definition);
   }

   @Override
   public int hashCode() {
      return this.definition.hashCode();
   }

   private record IngredientInput(Ingredient ingredient, GenericStack[] possibleInputs) implements IInput {
      IngredientInput(Ingredient ingredient) {
         this(ingredient, Arrays.stream(ingredient.getItems()).map(stack -> new GenericStack(AEItemKey.of(stack), 1L)).toArray(GenericStack[]::new));
      }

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
         return null;
      }
   }
}
