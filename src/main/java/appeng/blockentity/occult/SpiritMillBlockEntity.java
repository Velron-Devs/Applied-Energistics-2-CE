package appeng.blockentity.occult;

import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings.TierSpiritSettings;
import com.klikli_dev.occultism.crafting.recipe.CrushingRecipe;
import com.klikli_dev.occultism.crafting.recipe.TieredSingleRecipeInput;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import com.klikli_dev.occultism.registry.OccultismSounds;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SpiritMillBlockEntity extends SpiritMachineBlockEntity {
   public SpiritMillBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SPIRIT_MILL_BE.get(), pos, state);
   }

   private TierSpiritSettings settings() {
      SpiritJobSettings jobs = Occultism.SERVER_CONFIG.spiritJobs;

      return switch (this.ascension()) {
         case FOLIOT, EMPTY -> jobs.crusherFoliot;
         case DJINNI -> jobs.crusherDjinni;
         case AFRIT -> jobs.crusherAfrit;
         case MARID -> jobs.crusherMarid;
      };
   }

   public int crusherTier() {
      return (Integer)this.settings().tier.get();
   }

   public Optional<RecipeHolder<CrushingRecipe>> recipeFor(ItemStack stack) {
      return !stack.isEmpty() && this.level != null && this.spirit() != null
         ? this.level
            .getRecipeManager()
            .getRecipeFor(OccultismRecipes.CRUSHING_TYPE.get(), new TieredSingleRecipeInput(stack, this.crusherTier()), this.level)
         : Optional.empty();
   }

   public boolean canCrush(ItemStack stack) {
      return this.recipeFor(stack).isPresent();
   }

   private double spiritTicks(@Nullable CrushingRecipe recipe) {
      int base = recipe == null ? CrushingRecipe.DEFAULT_CRUSHING_TIME : recipe.getCrushingTime();
      return base * ((Double)this.settings().timeMultiplier.get()).floatValue();
   }

   public int crushingTicks(@Nullable CrushingRecipe recipe) {
      return this.ticksFor(this.spiritTicks(recipe));
   }

   private ItemStack resultOf(CrushingRecipe recipe, ItemStack stack, int operations) {
      ItemStack result = recipe.assemble(new TieredSingleRecipeInput(stack, this.crusherTier()), this.level.registryAccess());
      float multiplier = recipe.getIgnoreCrushingMultiplier() ? 1.0F : ((Double)this.settings().outputMultiplier.get()).floatValue();
      result.setCount((int)(result.getCount() * operations * multiplier));
      return result;
   }

   @Nullable
   @Override
   protected SpiritMachineBlockEntity.Job jobFor(ItemStack stack) {
      Optional<RecipeHolder<CrushingRecipe>> found = this.recipeFor(stack);
      if (found.isEmpty()) {
         return null;
      }

      CrushingRecipe recipe = (CrushingRecipe)found.get().value();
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
      return 1;
   }

   @Override
   protected int chainPriority() {
      return 2;
   }

   @Override
   protected String titleKey() {
      return "message.ae2.mill.title";
   }

   @Override
   protected void playEffects(ServerLevel server, int step) {
      if (server.getGameTime() % 10L == 0L) {
         server.sendParticles(
            ParticleTypes.CRIT, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.55, this.worldPosition.getZ() + 0.5, 3, 0.3, 0.2, 0.3, 0.02
         );
      }

      if (step % 40 == 1) {
         server.playSound(
            null, this.worldPosition, (SoundEvent)OccultismSounds.CRUNCHING.get(), SoundSource.BLOCKS, 0.6F, 0.9F + server.random.nextFloat() * 0.3F
         );
      }
   }
}
