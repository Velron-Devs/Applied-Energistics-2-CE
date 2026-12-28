package appeng.blockentity.occult;

import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings.SimpleWorkerSpiritSettings;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SpiritFurnaceBlockEntity extends SpiritMachineBlockEntity {
   public SpiritFurnaceBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SPIRIT_FURNACE_BE.get(), pos, state);
   }

   private SimpleWorkerSpiritSettings settings() {
      SpiritJobSettings jobs = Occultism.SERVER_CONFIG.spiritJobs;

      return switch (this.ascension()) {
         case FOLIOT, EMPTY -> jobs.smelterFoliot;
         case DJINNI -> jobs.smelterDjinni;
         case AFRIT -> jobs.smelterAfrit;
         case MARID -> jobs.smelterMarid;
      };
   }

   @Nullable
   public AbstractCookingRecipe cookingRecipe(ItemStack stack) {
      if (!stack.isEmpty() && this.level != null && this.spirit() != null) {
         RecipeManager manager = this.level.getRecipeManager();
         SingleRecipeInput single = new SingleRecipeInput(stack);
         Optional<RecipeHolder<SmeltingRecipe>> smelting = manager.getRecipeFor(RecipeType.SMELTING, single, this.level);
         if (smelting.isPresent()) {
            return (AbstractCookingRecipe)smelting.get().value();
         }

         Optional<RecipeHolder<BlastingRecipe>> blasting = manager.getRecipeFor(RecipeType.BLASTING, single, this.level);
         if (blasting.isPresent()) {
            return (AbstractCookingRecipe)blasting.get().value();
         }

         Optional<RecipeHolder<SmokingRecipe>> smoking = manager.getRecipeFor(RecipeType.SMOKING, single, this.level);
         if (smoking.isPresent()) {
            return (AbstractCookingRecipe)smoking.get().value();
         }

         Optional<RecipeHolder<CampfireCookingRecipe>> campfire = manager.getRecipeFor(RecipeType.CAMPFIRE_COOKING, single, this.level);
         return campfire.<AbstractCookingRecipe>map(holder -> (AbstractCookingRecipe)holder.value()).orElse(null);
      } else {
         return null;
      }
   }

   private double spiritTicks(@Nullable AbstractCookingRecipe recipe) {
      int base = recipe == null ? 200 : recipe.getCookingTime();
      return base * ((Double)this.settings().timeMultiplier.get()).floatValue();
   }

   public int smeltTicks(@Nullable AbstractCookingRecipe recipe) {
      return this.ticksFor(this.spiritTicks(recipe));
   }

   @Nullable
   @Override
   protected SpiritMachineBlockEntity.Job jobFor(ItemStack stack) {
      AbstractCookingRecipe recipe = this.cookingRecipe(stack);
      if (recipe == null) {
         return null;
      }

      ItemStack single = stack.copyWithCount(1);
      return new SpiritMachineBlockEntity.Job(this.spiritTicks(recipe), operations -> {
         ItemStack result = recipe.assemble(new SingleRecipeInput(single), this.level.registryAccess());
         result.setCount(result.getCount() * operations);
         return List.of(result);
      });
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
      return 2;
   }

   @Override
   protected int chainPriority() {
      return 1;
   }

   @Override
   protected String titleKey() {
      return "message.ae2.furnace.title";
   }

   @Override
   protected void playEffects(ServerLevel server, int step) {
      if (server.getGameTime() % 10L == 0L) {
         server.sendParticles(
            ParticleTypes.FLAME, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.6, this.worldPosition.getZ() + 0.5, 3, 0.25, 0.2, 0.25, 0.01
         );
      }

      if (step % 40 == 1) {
         server.playSound(null, this.worldPosition, SoundEvents.FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 0.7F, 1.0F);
      }
   }
}
