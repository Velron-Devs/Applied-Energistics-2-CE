package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.spirit.SpiritNames;
import com.klikli_dev.occultism.common.item.spirit.MinerSpiritItem;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class RitualPatternDetails implements IPatternDetails {
   private static final Set<ResourceLocation> CRAFT_TYPES = Set.of(
      ResourceLocation.fromNamespaceAndPath("occultism", "craft"),
      ResourceLocation.fromNamespaceAndPath("occultism", "craft_with_spirit_name"),
      ResourceLocation.fromNamespaceAndPath("occultism", "craft_miner_spirit")
   );
   private static final ResourceLocation REPAIR_TYPE = ResourceLocation.fromNamespaceAndPath("occultism", "repair");
   private static final ResourceLocation SUMMON_TYPE = ResourceLocation.fromNamespaceAndPath("occultism", "summon");
   private static final Set<ResourceLocation> ENTITY_SUMMON_TYPES = Set.of(
      SUMMON_TYPE,
      ResourceLocation.fromNamespaceAndPath("occultism", "summon_wild"),
      ResourceLocation.fromNamespaceAndPath("occultism", "summon_spirit_with_job"),
      ResourceLocation.fromNamespaceAndPath("occultism", "summon_tamed"),
      ResourceLocation.fromNamespaceAndPath("occultism", "summon_with_chance_of_chicken_tamed")
   );
   private static final Set<ResourceLocation> PRE_RITUAL_PENTACLES = Set.of(
      ResourceLocation.fromNamespaceAndPath("occultism", "summon_unbound_afrit"), ResourceLocation.fromNamespaceAndPath("occultism", "summon_unbound_marid")
   );
   private final AEItemKey definition;
   private final RecipeHolder<RitualRecipe> recipe;
   private final IInput[] inputs;
   private final GenericStack output;

   private RitualPatternDetails(AEItemKey definition, RecipeHolder<RitualRecipe> recipe, IInput[] inputs, GenericStack output) {
      this.definition = definition;
      this.recipe = recipe;
      this.inputs = inputs;
      this.output = output;
   }

   public static boolean isChamberAutomatable(RitualRecipe r, Level level) {
      if (hasValidItems(r, level) && !isPreRitual(r)) {
         return CRAFT_TYPES.contains(r.getRitualType()) ? true : isLootSummon(r, level);
      } else {
         return false;
      }
   }

   public static boolean isPreRitual(RitualRecipe r) {
      return PRE_RITUAL_PENTACLES.contains(r.getPentacleId());
   }

   public static boolean isEntitySummon(RitualRecipe r, Level level) {
      return ENTITY_SUMMON_TYPES.contains(r.getRitualType()) && hasValidItems(r, level) && !isPreRitual(r) && !isLootSummon(r, level);
   }

   public static boolean isSummonerRitual(RitualRecipe r, Level level) {
      return isEntitySummon(r, level) || isPreRitual(r) && hasValidItems(r, level) && r.getEntityToSummon() != null;
   }

   public static List<IInput> ritualInputs(RitualRecipe r, Level level) {
      List<IInput> inputs = new ArrayList<>();
      inputs.add(new RitualPatternDetails.IngredientInput(r.getActivationItem(), level));

      for (Ingredient ingredient : r.getIngredients()) {
         inputs.add(new RitualPatternDetails.IngredientInput(ingredient, level));
      }

      if (r.requiresSacrifice()) {
         inputs.add(new RitualPatternDetails.SoulInput(r.getEntityToSacrifice()));
      }

      return inputs;
   }

   public static boolean isLootSummon(RitualRecipe r, Level level) {
      if (SUMMON_TYPE.equals(r.getRitualType()) && r.getEntityToSummon() != null) {
         Item result = r.getResultItem(level.registryAccess()).getItem();
         String path = BuiltInRegistries.ITEM.getKey(result).getPath();
         return !(result instanceof SpawnEggItem) && !path.endsWith("_icon") && !path.startsWith("spawn_egg/");
      } else {
         return false;
      }
   }

   private static boolean hasValidItems(RitualRecipe r, Level level) {
      return r.getPentacle() != null
         && !r.getResultItem(level.registryAccess()).isEmpty()
         && r.getActivationItem().getItems().length > 0
         && r.getIngredients().stream().allMatch(i -> i.getItems().length > 0);
   }

   @Nullable
   public static RitualPatternDetails create(RecipeHolder<RitualRecipe> holder, Level level) {
      RitualRecipe r = (RitualRecipe)holder.value();
      if (!isChamberAutomatable(r, level)) {
         return null;
      }

      List<IInput> inputs = ritualInputs(r, level);
      ItemStack result = isLootSummon(r, level)
         ? new ItemStack(r.getResultItem(level.registryAccess()).getItem())
         : SpiritNames.normalize(r.getResultItem(level.registryAccess()).copy(), level);
      return new RitualPatternDetails(
         definitionFor(holder.id()), holder, inputs.toArray(IInput[]::new), new GenericStack(AEItemKey.of(result), result.getCount())
      );
   }

   public static AEItemKey definitionFor(ResourceLocation recipeId) {
      ItemStack stack = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
      stack.set(ModRegistry.RITUAL_RECIPE.get(), recipeId);
      return AEItemKey.of(stack);
   }

   public static boolean isLampRepair(RitualRecipe r) {
      ItemStack[] targets = r.getActivationItem().getItems();
      return REPAIR_TYPE.equals(r.getRitualType())
         && r.getPentacle() != null
         && targets.length > 0
         && Arrays.stream(targets).allMatch(s -> s.getItem() instanceof MinerSpiritItem)
         && r.getIngredients().stream().allMatch(i -> i.getItems().length > 0);
   }

   public static AEItemKey repairedKey(ItemStack worn, Level level) {
      AEItemKey generic = AEItemKey.of(SpiritNames.normalize(new ItemStack(worn.getItem()), level));
      ItemStack repaired = worn.copyWithCount(1);
      repaired.setDamageValue(0);
      return AEItemKey.of(SpiritNames.normalize(repaired.copy(), level)).equals(generic) ? generic : AEItemKey.of(repaired);
   }

   public static boolean needsExactRepair(ItemStack worn, Level level) {
      return !repairedKey(worn, level).equals(AEItemKey.of(SpiritNames.normalize(new ItemStack(worn.getItem()), level)));
   }

   @Nullable
   public static RitualPatternDetails createExactRepair(RecipeHolder<RitualRecipe> holder, Level level, AEItemKey repaired) {
      if (isLampRepair((RitualRecipe)holder.value()) && ((RitualRecipe)holder.value()).getActivationItem().test(repaired.getReadOnlyStack())) {
         List<IInput> inputs = new ArrayList<>();
         inputs.add(new RitualPatternDetails.ExactWornLampInput(repaired));

         for (Ingredient ingredient : ((RitualRecipe)holder.value()).getIngredients()) {
            inputs.add(new RitualPatternDetails.IngredientInput(ingredient, level));
         }

         ItemStack definition = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
         definition.set(ModRegistry.RITUAL_RECIPE.get(), holder.id());
         definition.set(ModRegistry.REPAIR_RESULT.get(), (CompoundTag)repaired.toStack().save(level.registryAccess()));
         return new RitualPatternDetails(AEItemKey.of(definition), holder, inputs.toArray(IInput[]::new), new GenericStack(repaired, 1L));
      } else {
         return null;
      }
   }

   public static List<RitualPatternDetails> createRepairs(RecipeHolder<RitualRecipe> holder, Level level) {
      if (!isLampRepair((RitualRecipe)holder.value())) {
         return List.of();
      }

      List<RitualPatternDetails> repairs = new ArrayList<>();

      for (ItemStack target : ((RitualRecipe)holder.value()).getActivationItem().getItems()) {
         RitualPatternDetails repair = createRepair(holder, level, target.getItem());
         if (repair != null && repairs.stream().noneMatch(r -> r.equals(repair))) {
            repairs.add(repair);
         }
      }

      return repairs;
   }

   @Nullable
   public static RitualPatternDetails createRepair(RecipeHolder<RitualRecipe> holder, Level level, Item lamp) {
      if (isLampRepair((RitualRecipe)holder.value()) && lamp instanceof MinerSpiritItem) {
         AEItemKey fresh = AEItemKey.of(SpiritNames.normalize(new ItemStack(lamp), level));
         List<IInput> inputs = new ArrayList<>();
         inputs.add(new RitualPatternDetails.WornLampInput(fresh));

         for (Ingredient ingredient : ((RitualRecipe)holder.value()).getIngredients()) {
            inputs.add(new RitualPatternDetails.IngredientInput(ingredient, level));
         }

         ItemStack definition = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
         definition.set(ModRegistry.RITUAL_RECIPE.get(), holder.id());
         definition.set(ModRegistry.REPAIR_TARGET.get(), BuiltInRegistries.ITEM.getKey(lamp));
         return new RitualPatternDetails(AEItemKey.of(definition), holder, inputs.toArray(IInput[]::new), new GenericStack(fresh, 1L));
      } else {
         return null;
      }
   }

   public RecipeHolder<RitualRecipe> recipe() {
      return this.recipe;
   }

   public boolean isLootSummon(Level level) {
      return isLootSummon((RitualRecipe)this.recipe.value(), level);
   }

   public AEItemKey outputKey() {
      return (AEItemKey)this.output.what();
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
      return o instanceof RitualPatternDetails other && this.definition.equals(other.definition);
   }

   @Override
   public int hashCode() {
      return this.definition.hashCode();
   }

   private record ExactWornLampInput(AEItemKey repaired, GenericStack[] possibleInputs) implements IInput {
      ExactWornLampInput(AEItemKey repaired) {
         this(repaired, new GenericStack[]{new GenericStack(RitualPatternDetails.WornLampInput.worn(repaired), 1L)});
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         if (input instanceof AEItemKey item && item.is(this.repaired.getItem())) {
            ItemStack stack = item.toStack();
            if (stack.getDamageValue() <= 0) {
               return false;
            }

            stack.setDamageValue(0);
            return AEItemKey.of(stack).equals(this.repaired);
         } else {
            return false;
         }
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }

   private record IngredientInput(Ingredient ingredient, GenericStack[] possibleInputs) implements IInput {
      IngredientInput(Ingredient ingredient, Level level) {
         this(
            ingredient,
            Arrays.stream(ingredient.getItems())
               .filter(s -> !s.isEmpty())
               .map(s -> new GenericStack(AEItemKey.of(SpiritNames.normalize(s.copyWithCount(1), level)), 1L))
               .distinct()
               .toArray(GenericStack[]::new)
         );
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         return input instanceof AEItemKey itemKey && this.ingredient.test(itemKey.getReadOnlyStack());
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }

   private record SoulInput(TagKey<EntityType<?>> tag, GenericStack[] possibleInputs) implements IInput {
      SoulInput(TagKey<EntityType<?>> tag) {
         this(
            tag,
            BuiltInRegistries.ENTITY_TYPE
               .getTag(tag)
               .stream()
               .flatMap(set -> set.stream())
               .map(holder -> (EntityType)holder.value())
               .filter(type -> type != EntityType.PLAYER)
               .map(type -> new GenericStack(SoulKey.of((EntityType<?>)type), 1L))
               .toArray(GenericStack[]::new)
         );
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         return input instanceof SoulKey soul && soul.entityType().is(this.tag);
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }

   private record WornLampInput(AEItemKey fresh, GenericStack[] possibleInputs) implements IInput {
      WornLampInput(AEItemKey fresh) {
         this(fresh, new GenericStack[]{new GenericStack(worn(fresh), 1L)});
      }

      private static AEItemKey worn(AEItemKey fresh) {
         ItemStack stack = fresh.toStack();
         stack.setDamageValue(1);
         return AEItemKey.of(stack);
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         if (input instanceof AEItemKey item && item.is(this.fresh.getItem())) {
            ItemStack stack = item.toStack();
            if (stack.getDamageValue() <= 0) {
               return false;
            }

            stack.setDamageValue(0);
            return AEItemKey.of(SpiritNames.normalize(stack, level)).equals(this.fresh);
         } else {
            return false;
         }
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }
}
