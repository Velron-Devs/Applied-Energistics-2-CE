package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.summoner.SummonRequestKey;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import java.util.List;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public final class SummonRequestPattern implements IPatternDetails {
   private final AEItemKey definition;
   private final SummonTarget target;
   private final GenericStack output;

   private SummonRequestPattern(AEItemKey definition, SummonTarget target) {
      this.definition = definition;
      this.target = target;
      this.output = new GenericStack(SummonRequestKey.of(target), 1L);
   }

   public static SummonRequestPattern create(SummonTarget target) {
      ItemStack stack = new ItemStack((ItemLike)ModRegistry.RITUAL_PATTERN.get());
      stack.set(ModRegistry.SUMMON_REQUEST.get(), target.save());
      return new SummonRequestPattern(AEItemKey.of(stack), target);
   }

   public SummonTarget target() {
      return this.target;
   }

   public SummonRequestKey outputKey() {
      return (SummonRequestKey)this.output.what();
   }

   public AEItemKey getDefinition() {
      return this.definition;
   }

   public IInput[] getInputs() {
      return new IInput[0];
   }

   public List<GenericStack> getOutputs() {
      return List.of(this.output);
   }

   @Override
   public boolean equals(Object o) {
      return o instanceof SummonRequestPattern other && this.definition.equals(other.definition);
   }

   @Override
   public int hashCode() {
      return this.definition.hashCode();
   }
}
