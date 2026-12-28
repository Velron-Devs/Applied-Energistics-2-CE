package appeng.api.integrations.occultism.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.stacks.AEItemKey;
import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class RitualPatternDecoder implements IPatternDetailsDecoder {
   public static final RitualPatternDecoder INSTANCE = new RitualPatternDecoder();

   private RitualPatternDecoder() {
   }

   public boolean isEncodedPattern(ItemStack stack) {
      return stack.is((Item)ModRegistry.RITUAL_PATTERN.get())
         && (
            stack.has(ModRegistry.RITUAL_RECIPE.get())
               || stack.has(ModRegistry.SOUL_GEM_FILL.get())
               || stack.has(ModRegistry.PAIMON_RECIPE.get())
               || stack.has(ModRegistry.SPIRIT_FIRE_RECIPE.get())
               || stack.has(ModRegistry.SUMMON_REQUEST.get())
         );
   }

   @Nullable
   public IPatternDetails decodePattern(AEItemKey what, Level level) {
      if (what != null && level != null && what.is((ItemLike)ModRegistry.RITUAL_PATTERN.get())) {
         CompoundTag summonRequest = (CompoundTag)what.getReadOnlyStack().get(ModRegistry.SUMMON_REQUEST.get());
         if (summonRequest != null) {
            SummonTarget target = SummonTarget.load(summonRequest);
            return target == null ? null : SummonRequestPattern.create(target);
         }

         ResourceLocation paimon = (ResourceLocation)what.getReadOnlyStack().get(ModRegistry.PAIMON_RECIPE.get());
         if (paimon != null) {
            return PaimonPattern.decode(paimon, level);
         }

         ResourceLocation gemMob = (ResourceLocation)what.getReadOnlyStack().get(ModRegistry.SOUL_GEM_FILL.get());
         if (gemMob != null) {
            return BuiltInRegistries.ENTITY_TYPE.containsKey(gemMob)
               ? SoulGemFillPattern.create((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(gemMob))
               : null;
         }

         ResourceLocation spiritFire = (ResourceLocation)what.getReadOnlyStack().get(ModRegistry.SPIRIT_FIRE_RECIPE.get());
         if (spiritFire != null) {
            return SpiritFirePattern.decode(spiritFire, level);
         }

         ResourceLocation id = (ResourceLocation)what.getReadOnlyStack().get(ModRegistry.RITUAL_RECIPE.get());
         if (id == null) {
            return null;
         }

         ResourceLocation repairTarget = (ResourceLocation)what.getReadOnlyStack().get(ModRegistry.REPAIR_TARGET.get());
         CompoundTag repairResult = (CompoundTag)what.getReadOnlyStack().get(ModRegistry.REPAIR_RESULT.get());
         return repairResult != null
            ? level.getRecipeManager()
               .byKey(id)
               .filter(holder -> holder.value() instanceof RitualRecipe)
               .flatMap(
                  holder -> ItemStack.parse(level.registryAccess(), repairResult)
                     .map(stack -> RitualPatternDetails.createExactRepair((RecipeHolder<RitualRecipe>) (RecipeHolder<?>) holder, level, AEItemKey.of(stack)))
               )
               .orElse(null)
            : level.getRecipeManager()
               .byKey(id)
               .filter(holder -> holder.value() instanceof RitualRecipe)
               .map(
                  holder -> repairTarget != null
                     ? RitualPatternDetails.createRepair((RecipeHolder<RitualRecipe>)(RecipeHolder<?>)holder, level, (Item)BuiltInRegistries.ITEM.get(repairTarget))
                     : RitualPatternDetails.create((RecipeHolder<RitualRecipe>)(RecipeHolder<?>)holder, level)
               )
               .orElse(null);
      } else {
         return null;
      }
   }
}
