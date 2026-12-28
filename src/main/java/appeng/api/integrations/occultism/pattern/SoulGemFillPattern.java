package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.soul.SoulSummons;
import java.util.List;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class SoulGemFillPattern implements IPatternDetails {
   public static final ResourceLocation SOUL_GEM = ResourceLocation.fromNamespaceAndPath("occultism", "soul_gem");
   private final AEItemKey definition;
   private final EntityType<?> type;
   private final IInput[] inputs;
   private final GenericStack output;

   private SoulGemFillPattern(AEItemKey definition, EntityType<?> type) {
      this.definition = definition;
      this.type = type;
      this.inputs = new IInput[]{new SoulGemFillPattern.EmptyGemInput(emptyGem()), new SoulGemFillPattern.ExactInput(SoulKey.of(type))};
      this.output = new GenericStack(filledGem(type), 1L);
   }

   public static SoulGemFillPattern create(EntityType<?> type) {
      ItemStack definition = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
      definition.set(ModRegistry.SOUL_GEM_FILL.get(), EntityType.getKey(type));
      return new SoulGemFillPattern(AEItemKey.of(definition), type);
   }

   public static Item soulGem() {
      return (Item)BuiltInRegistries.ITEM.get(SOUL_GEM);
   }

   public static AEItemKey emptyGem() {
      return AEItemKey.of(soulGem());
   }

   public static AEItemKey filledGem(EntityType<?> type) {
      CompoundTag entity = new CompoundTag();
      entity.putString("id", EntityType.getKey(type).toString());
      SoulSummons.markSaved(entity);
      ItemStack gem = new ItemStack(soulGem());
      gem.set(DataComponents.ENTITY_DATA, CustomData.of(entity));
      return AEItemKey.of(gem);
   }

   public EntityType<?> entityType() {
      return this.type;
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
      return o instanceof SoulGemFillPattern other && this.definition.equals(other.definition);
   }

   @Override
   public int hashCode() {
      return this.definition.hashCode();
   }

   private record EmptyGemInput(AEItemKey gem, GenericStack[] possibleInputs) implements IInput {
      EmptyGemInput(AEItemKey gem) {
         this(gem, new GenericStack[]{new GenericStack(gem, 1L)});
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         return input instanceof AEItemKey item && item.is(this.gem.getItem()) && !item.getReadOnlyStack().has(DataComponents.ENTITY_DATA);
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }

   record ExactInput(AEKey key, GenericStack[] possibleInputs) implements IInput {
      ExactInput(AEKey key) {
         this(key, 1L);
      }

      ExactInput(AEKey key, long amount) {
         this(key, new GenericStack[]{new GenericStack(key, amount)});
      }

      public GenericStack[] getPossibleInputs() {
         return this.possibleInputs;
      }

      public long getMultiplier() {
         return 1L;
      }

      public boolean isValid(AEKey input, Level level) {
         return this.key.equals(input);
      }

      @Nullable
      public AEKey getRemainingKey(AEKey template) {
         return null;
      }
   }
}
