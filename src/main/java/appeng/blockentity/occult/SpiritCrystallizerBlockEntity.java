package appeng.blockentity.occult;

import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings.TierSpiritSettings;
import com.klikli_dev.occultism.crafting.recipe.CrystallizeRecipe;
import com.klikli_dev.occultism.crafting.recipe.TieredSingleRecipeInput;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SpiritCrystallizerBlockEntity extends SpiritMachineBlockEntity {
   public SpiritCrystallizerBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SPIRIT_CRYSTALLIZER_BE.get(), pos, state);
   }

   private TierSpiritSettings settings() {
      SpiritJobSettings jobs = Occultism.SERVER_CONFIG.spiritJobs;

      return switch (this.ascension()) {
         case FOLIOT, EMPTY -> jobs.crystallizerFoliot;
         case DJINNI -> jobs.crystallizerDjinni;
         case AFRIT -> jobs.crystallizerAfrit;
         case MARID -> jobs.crystallizerMarid;
      };
   }

   private int occultismTier() {
      return (Integer)this.settings().tier.get();
   }

   public Optional<RecipeHolder<CrystallizeRecipe>> recipeFor(ItemStack stack) {
      return !stack.isEmpty() && this.level != null && this.spirit() != null
         ? this.level
            .getRecipeManager()
            .getRecipeFor(OccultismRecipes.CRYSTALLIZE_TYPE.get(), new TieredSingleRecipeInput(stack, this.occultismTier()), this.level)
         : Optional.empty();
   }

   private double spiritTicks(@Nullable CrystallizeRecipe recipe) {
      int base = recipe == null ? CrystallizeRecipe.DEFAULT_CRYSTALLIZE_TIME : recipe.getCrystallizeTime();
      return base * ((Double)this.settings().timeMultiplier.get()).floatValue();
   }

   public int crystallizeTicks(@Nullable CrystallizeRecipe recipe) {
      return this.ticksFor(this.spiritTicks(recipe));
   }

   private ItemStack resultOf(CrystallizeRecipe recipe, ItemStack stack, int operations) {
      ItemStack result = recipe.assemble(new TieredSingleRecipeInput(stack, this.occultismTier()), this.level.registryAccess());
      float multiplier = recipe.getIgnoreCrystallizeMultiplier() ? 1.0F : ((Double)this.settings().outputMultiplier.get()).floatValue();
      result.setCount((int)(result.getCount() * operations * multiplier));
      return result;
   }

   @Nullable
   @Override
   protected SpiritMachineBlockEntity.Job jobFor(ItemStack stack) {
      Optional<RecipeHolder<CrystallizeRecipe>> found = this.recipeFor(stack);
      if (found.isEmpty()) {
         return null;
      }

      CrystallizeRecipe recipe = (CrystallizeRecipe)found.get().value();
      return new SpiritMachineBlockEntity.Job(this.spiritTicks(recipe), operations -> List.of(this.resultOf(recipe, stack, operations)));
   }

   @Override
   protected int operationCount() {
      return (Integer)this.settings().operationCount.get();
   }

   @Override
   protected double defaultSpiritTicks() {
      return this.spiritTicks(null);
   }

   @Override
   public int chainBit() {
      return 4;
   }

   @Override
   protected int chainPriority() {
      return 0;
   }

   @Override
   protected String titleKey() {
      return "message.ae2.crystallizer.title";
   }

   @Override
   protected void playEffects(ServerLevel server, int step) {
      if (server.getGameTime() % 10L == 0L) {
         server.sendParticles(
            ParticleTypes.END_ROD, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.55, this.worldPosition.getZ() + 0.5, 2, 0.25, 0.2, 0.25, 0.01
         );
      }

      if (step % 30 == 1) {
         server.playSound(null, this.worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 0.7F, 0.8F + server.random.nextFloat() * 0.4F);
      }
   }
}
