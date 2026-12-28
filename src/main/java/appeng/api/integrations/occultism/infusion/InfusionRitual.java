package appeng.api.integrations.occultism.infusion;

import com.klikli_dev.occultism.common.blockentity.GoldenSacrificialBowlBlockEntity;
import com.klikli_dev.occultism.common.ritual.Ritual;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class InfusionRitual extends Ritual {
   public InfusionRitual(RitualRecipe recipe) {
      super(recipe);
   }

   @Nullable
   public RitualInfusion infusion() {
      return RitualInfusion.of(this.getRecipe().getResultItem(RegistryAccess.EMPTY));
   }

   public boolean isValid(
      Level level,
      BlockPos goldenBowlPosition,
      GoldenSacrificialBowlBlockEntity blockEntity,
      Player castingPlayer,
      ItemStack activationItem,
      List<Ingredient> remainingAdditionalIngredients
   ) {
      return this.infusion() != null
         && RitualInfusion.of(activationItem) == null
         && super.isValid(level, goldenBowlPosition, blockEntity, castingPlayer, activationItem, remainingAdditionalIngredients);
   }

   public void finish(
      Level level, BlockPos goldenBowlPosition, GoldenSacrificialBowlBlockEntity blockEntity, ServerPlayer castingPlayer, ItemStack activationItem
   ) {
      super.finish(level, goldenBowlPosition, blockEntity, castingPlayer, activationItem);
      RitualInfusion infusion = this.infusion();
      if (infusion != null) {
         ItemStack result = infusion.applyTo(activationItem);
         activationItem.shrink(1);
         if (level instanceof ServerLevel server) {
            server.sendParticles(
               ParticleTypes.SOUL_FIRE_FLAME,
               goldenBowlPosition.getX() + 0.5,
               goldenBowlPosition.getY() + 0.8,
               goldenBowlPosition.getZ() + 0.5,
               12,
               0.3,
               0.3,
               0.3,
               0.02
            );
         }

         this.dropResult(level, goldenBowlPosition, blockEntity, castingPlayer, result, true);
      }
   }
}
