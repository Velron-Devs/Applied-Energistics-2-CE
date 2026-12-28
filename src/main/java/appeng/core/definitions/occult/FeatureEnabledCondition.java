package appeng.core.definitions.occult;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ICondition.IContext;

public record FeatureEnabledCondition(String feature) implements ICondition {
   public static final MapCodec<FeatureEnabledCondition> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(Codec.STRING.fieldOf("feature").forGetter(FeatureEnabledCondition::feature)).apply(instance, FeatureEnabledCondition::new)
   );

   public boolean test(IContext context) {
      Feature found = Feature.byKey(this.feature);
      return found == null || found.enabled();
   }

   public MapCodec<? extends ICondition> codec() {
      return CODEC;
   }
}
