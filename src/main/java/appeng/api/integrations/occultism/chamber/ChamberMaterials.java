package appeng.api.integrations.occultism.chamber;

import appeng.core.definitions.occult.OccultModule;
import appeng.api.integrations.occultism.pattern.RitualCache;
import appeng.api.integrations.occultism.pattern.RitualPatternDetails;
import appeng.helpers.occult.ChamberTier;
import com.klikli_dev.modonomicon.api.ModonomiconAPI;
import com.klikli_dev.modonomicon.api.multiblock.Multiblock;
import com.klikli_dev.modonomicon.api.multiblock.StateMatcher;
import com.klikli_dev.modonomicon.api.multiblock.Multiblock.SimulateResult;
import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.klikli_dev.occultism.common.block.GoldenSacrificialBowlBlock;
import com.klikli_dev.occultism.common.block.SacrificialBowlBlock;
import com.klikli_dev.occultism.common.item.tool.ChalkItem;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class ChamberMaterials {
   public static final ResourceLocation BOWLS_KEY = ResourceLocation.fromNamespaceAndPath("ae2", "sacrificial_bowls");
   private static final ResourceLocation DISPLAY_ONLY = ResourceLocation.fromNamespaceAndPath("modonomicon", "display");
   @Nullable
   private static Map<Block, Item> chalkByGlyph;
   private static final Map<ResourceLocation, List<ChamberMaterials.Material>> CACHE = new ConcurrentHashMap<>();

   private ChamberMaterials() {
   }

   public static List<ChamberMaterials.Material> forTier(ChamberTier tier, Level level) {
      return tier.pentacle() == null ? List.of() : forPentacle(tier.pentacle(), level, maxIngredients(tier.unlockedPentacles(), level), List.of());
   }

   public static List<ChamberMaterials.Material> forTrackLevel(ResourceLocation pentacle, Level level) {
      List<Ingredient> catalysts = new ArrayList<>();

      for (RitualRecipe recipe : chamberRecipes(level)) {
         if (recipe.getPentacleId().equals(pentacle) && recipe.requiresItemUse() && RitualPatternDetails.isChamberAutomatable(recipe, level)) {
            catalysts.add(recipe.getItemToUse());
         }
      }

      return forPentacle(pentacle, level, maxIngredients(Set.of(pentacle), level), catalysts);
   }

   public static void clearCache() {
      CACHE.clear();
   }

   private static List<ChamberMaterials.Material> forPentacle(ResourceLocation pentacleId, Level level, int bowls, List<Ingredient> catalysts) {
      List<ChamberMaterials.Material> cached = CACHE.get(pentacleId);
      if (cached != null) {
         return cached;
      }

      Multiblock pentacle = ModonomiconAPI.get().getMultiblock(pentacleId);
      if (pentacle == null) {
         OccultModule.LOGGER.warn("Pentáculo {} não encontrado", pentacleId);
         return List.of();
      }

      Map<StateMatcher, List<SimulateResult>> groups = new IdentityHashMap<>();

      for (SimulateResult part : pentacle.simulate(level, BlockPos.ZERO, Rotation.NONE, false, false).getSecond()) {
         groups.computeIfAbsent(part.getStateMatcher(), m -> new ArrayList<>()).add(part);
      }

      Map<ResourceLocation, ChamberMaterials.Material> materials = new LinkedHashMap<>();

      for (List<SimulateResult> group : groups.values()) {
         StateMatcher matcher = group.getFirst().getStateMatcher();
         BlockState shown = matcher.getDisplayedState(0L);
         if (!DISPLAY_ONLY.equals(matcher.getType()) && !shown.isAir()) {
            ResourceLocation key = BuiltInRegistries.BLOCK.getKey(shown.getBlock());
            boolean chalk = shown.getBlock() instanceof ChalkGlyphBlock;
            Predicate<ItemStack> accepts = stack -> {
               BlockState placed = placedState(stack);
               return placed != null && matcher.getStatePredicate().test(EmptyBlockGetter.INSTANCE, BlockPos.ZERO, placed);
            };
            ItemStack icon = new ItemStack(chalk ? chalkFor(shown.getBlock()) : shown.getBlock().asItem());
            materials.merge(
               key,
               new ChamberMaterials.Material(key, icon, group.size(), accepts, chalk),
               (a, b) -> new ChamberMaterials.Material(a.key(), a.icon(), a.required() + b.required(), a.accepts(), a.chalk())
            );
         }
      }

      if (bowls > 0) {
         materials.put(
            BOWLS_KEY,
            new ChamberMaterials.Material(
               BOWLS_KEY,
               new ItemStack((ItemLike)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("occultism", "sacrificial_bowl"))),
               bowls,
               ChamberMaterials::isIngredientBowl,
               false
            )
         );
      }

      for (Ingredient catalyst : catalysts) {
         ItemStack icon = catalyst.getItems()[0].copyWithCount(1);
         ResourceLocation key = BuiltInRegistries.ITEM.getKey(icon.getItem());
         materials.putIfAbsent(key, new ChamberMaterials.Material(key, icon, 1, catalyst, false));
      }

      List<ChamberMaterials.Material> result = List.copyOf(materials.values());
      CACHE.put(pentacleId, result);
      return result;
   }

   static List<RitualRecipe> chamberRecipes(Level level) {
      return RitualCache.derived(
         level,
         "chamberMaterialRecipes",
         () -> Stream.concat(
               RitualCache.chamberRecipes(level).stream().map(RecipeHolder::value).filter(recipe -> RitualPatternDetails.isChamberAutomatable(recipe, level)),
               RitualCache.summonerRecipes(level).stream().map(RecipeHolder::value)
            )
            .toList()
      );
   }

   @Nullable
   public static ResourceLocation exactKey(ItemStack stack) {
      if (isIngredientBowl(stack)) {
         return BOWLS_KEY;
      }

      BlockState placed = placedState(stack);
      return placed == null ? null : BuiltInRegistries.BLOCK.getKey(placed.getBlock());
   }

   public static int chalkUses(ItemStack stack) {
      return stack.isDamageableItem() ? stack.getMaxDamage() - stack.getDamageValue() : 1;
   }

   private static int maxIngredients(Set<ResourceLocation> pentacles, Level level) {
      int max = 0;

      for (RitualRecipe recipe : chamberRecipes(level)) {
         if (pentacles.contains(recipe.getPentacleId())) {
            max = Math.max(max, recipe.getIngredients().size());
         }
      }

      return max;
   }

   private static boolean isIngredientBowl(ItemStack stack) {
      return stack.getItem() instanceof BlockItem item
         && item.getBlock() instanceof SacrificialBowlBlock
         && !(item.getBlock() instanceof GoldenSacrificialBowlBlock);
   }

   @Nullable
   private static BlockState placedState(ItemStack stack) {
      Block block = null;
      if (stack.getItem() instanceof ChalkItem chalk) {
         block = chalk.getGlyphBlock();
      } else if (stack.getItem() instanceof BlockItem item) {
         block = item.getBlock();
      }

      return block == null ? null : block.defaultBlockState();
   }

   private static Item chalkFor(Block glyph) {
      if (chalkByGlyph == null) {
         Map<Block, Item> map = new HashMap<>();

         for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof ChalkItem chalk && chalk.getGlyphBlock() != null) {
               map.putIfAbsent(chalk.getGlyphBlock(), item);
            }
         }

         chalkByGlyph = map;
      }

      return chalkByGlyph.getOrDefault(glyph, glyph.asItem());
   }

   public record Material(ResourceLocation key, ItemStack icon, int required, Predicate<ItemStack> accepts, boolean chalk) {
   }
}
