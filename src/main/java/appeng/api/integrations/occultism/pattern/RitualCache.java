package appeng.api.integrations.occultism.pattern;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public final class RitualCache {
   private static final Map<Boolean, RitualCache.Side> SIDES = new ConcurrentHashMap<>();

   private RitualCache() {
   }

   public static void clear() {
      SIDES.clear();
   }

   private static RitualCache.Side side(Level level) {
      return SIDES.computeIfAbsent(
         level.isClientSide(),
         client -> {
            List<RecipeHolder<RitualRecipe>> recipes = new ArrayList<>();

            for (RecipeHolder<RitualRecipe> holder : level.getRecipeManager().getAllRecipesFor(OccultismRecipes.RITUAL_TYPE.get())) {
               if (RitualPatternDetails.isChamberAutomatable((RitualRecipe)holder.value(), level)
                  || RitualPatternDetails.isLampRepair((RitualRecipe)holder.value())) {
                  recipes.add(holder);
               }
            }

            return new RitualCache.Side(List.copyOf(recipes), new ConcurrentHashMap<>(), new ConcurrentHashMap<>(), new ConcurrentHashMap<>());
         }
      );
   }

   public static List<RecipeHolder<RitualRecipe>> chamberRecipes(Level level) {
      return side(level).chamberRecipes();
   }

   public static Optional<RitualPatternDetails> pattern(RecipeHolder<RitualRecipe> holder, Level level) {
      return side(level).patterns().computeIfAbsent(holder.id(), id -> Optional.ofNullable(RitualPatternDetails.create(holder, level)));
   }

   public static <T> T derived(Level level, String name, Supplier<T> compute) {
      Map<String, Object> derived = side(level).derived();
      Object value = derived.get(name);
      if (value == null) {
         value = compute.get();
         Object previous = derived.putIfAbsent(name, value);
         if (previous != null) {
            value = previous;
         }
      }

      return (T)value;
   }

   public static List<RecipeHolder<RitualRecipe>> summonerRecipes(Level level) {
      return derived(
         level,
         "summonerRecipes",
         () -> level.getRecipeManager()
            .getAllRecipesFor(OccultismRecipes.RITUAL_TYPE.get())
            .stream()
            .filter(holder -> RitualPatternDetails.isSummonerRitual((RitualRecipe)holder.value(), level))
            .toList()
      );
   }

   public static List<RecipeHolder<RitualRecipe>> preRituals(Level level) {
      return derived(
         level,
         "preRituals",
         () -> level.getRecipeManager()
            .getAllRecipesFor(OccultismRecipes.RITUAL_TYPE.get())
            .stream()
            .filter(holder -> RitualPatternDetails.isPreRitual((RitualRecipe)holder.value()))
            .toList()
      );
   }

   public static List<Item> repairableLampTypes(Level level) {
      return derived(
         level,
         "repairableLampTypes",
         () -> chamberRecipes(level)
            .stream()
            .filter(holder -> RitualPatternDetails.isLampRepair((RitualRecipe)holder.value()))
            .flatMap(holder -> Arrays.stream(((RitualRecipe)holder.value()).getActivationItem().getItems()))
            .<Item>map(ItemStack::getItem)
            .distinct()
            .toList()
      );
   }

   public static List<RitualPatternDetails> repairs(RecipeHolder<RitualRecipe> holder, Level level) {
      return side(level).repairs().computeIfAbsent(holder.id(), id -> RitualPatternDetails.createRepairs(holder, level));
   }

   private record Side(
      List<RecipeHolder<RitualRecipe>> chamberRecipes,
      Map<ResourceLocation, Optional<RitualPatternDetails>> patterns,
      Map<ResourceLocation, List<RitualPatternDetails>> repairs,
      Map<String, Object> derived
   ) {
   }
}
