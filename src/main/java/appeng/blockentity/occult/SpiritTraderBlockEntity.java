package appeng.blockentity.occult;

import appeng.core.definitions.occult.ModRegistry;
import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings;
import com.klikli_dev.occultism.config.OccultismServerConfig.SpiritJobSettings.TraderSpiritSettings;
import com.klikli_dev.occultism.crafting.recipe.SpiritTradeRecipe;
import com.klikli_dev.occultism.crafting.recipe.TraderRecipeInput;
import com.klikli_dev.occultism.crafting.recipe.result.WeightedRecipeResult;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.random.WeightedRandom;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SpiritTraderBlockEntity extends SpiritMachineBlockEntity {
   public SpiritTraderBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SPIRIT_TRADER_BE.get(), pos, state);
   }

   public String traderId() {
      return this.spirit() == null ? "" : this.spirit().job();
   }

   @Nullable
   private TraderSpiritSettings settings() {
      SpiritJobSettings jobs = Occultism.SERVER_CONFIG.spiritJobs;
      String id = this.traderId();
      if (id.endsWith("trader_otherstone")) {
         return jobs.traderOtherstone;
      } else if (id.endsWith("trader_otherrock")) {
         return jobs.traderOtherrock;
      } else if (id.contains("sapling")) {
         return jobs.traderSapling;
      } else {
         return id.endsWith("gambler") ? jobs.traderGem : null;
      }
   }

   public List<RecipeHolder<SpiritTradeRecipe>> tradesFor(ItemStack stack) {
      if (!stack.isEmpty() && this.level != null && this.settings() != null) {
         TraderRecipeInput input = new TraderRecipeInput(stack.copyWithCount(1), this.traderId());
         return this.level
            .getRecipeManager()
            .getAllRecipesFor(OccultismRecipes.SPIRIT_TRADE_TYPE.get())
            .stream()
            .filter(holder -> ((SpiritTradeRecipe)holder.value()).matches(input, this.level))
            .toList();
      } else {
         return List.of();
      }
   }

   public boolean canTrade(ItemStack stack) {
      return !this.tradesFor(stack).isEmpty();
   }

   private List<ItemStack> roll(List<WeightedRecipeResult> results, int operations) {
      List<ItemStack> rolled = new ArrayList<>();

      for (int i = 0; i < operations; i++) {
         Optional<WeightedRecipeResult> pick = WeightedRandom.getRandomItem(this.level.getRandom(), results);
         if (!pick.isEmpty() && !pick.get().getStack().isEmpty()) {
            ItemStack stack = pick.get().getStack().copy();
            boolean merged = false;

            for (ItemStack existing : rolled) {
               if (ItemStack.isSameItemSameComponents(existing, stack)) {
                  existing.grow(stack.getCount());
                  merged = true;
                  break;
               }
            }

            if (!merged) {
               rolled.add(stack);
            }
         }
      }

      return rolled;
   }

   @Nullable
   @Override
   protected SpiritMachineBlockEntity.Job jobFor(ItemStack stack) {
      List<RecipeHolder<SpiritTradeRecipe>> trades = this.tradesFor(stack);
      TraderSpiritSettings settings = this.settings();
      if (!trades.isEmpty() && settings != null) {
         List<WeightedRecipeResult> results = trades.stream().map(holder -> ((SpiritTradeRecipe)holder.value()).getWeightedResult()).toList();
         return new SpiritMachineBlockEntity.Job(((Integer)settings.operationTimer.get()).intValue(), operations -> this.roll(results, operations));
      } else {
         return null;
      }
   }

   @Override
   protected boolean spiritSuits() {
      return this.settings() != null;
   }

   @Override
   protected int operationCount() {
      TraderSpiritSettings settings = this.settings();
      return settings == null ? 1 : (Integer)settings.operationCount.get();
   }

   @Override
   protected double defaultSpiritTicks() {
      TraderSpiritSettings settings = this.settings();
      return settings == null ? 200.0 : ((Integer)settings.operationTimer.get()).intValue();
   }

   @Override
   public int chainBit() {
      return 8;
   }

   @Override
   protected int chainPriority() {
      return 3;
   }

   @Override
   protected String titleKey() {
      return "message.ae2.trader.title";
   }

   @Override
   protected void playEffects(ServerLevel server, int step) {
      if (server.getGameTime() % 10L == 0L) {
         server.sendParticles(
            ParticleTypes.HAPPY_VILLAGER,
            this.worldPosition.getX() + 0.5,
            this.worldPosition.getY() + 0.6,
            this.worldPosition.getZ() + 0.5,
            2,
            0.25,
            0.2,
            0.25,
            0.01
         );
      }

      if (step % 40 == 1) {
         server.playSound(null, this.worldPosition, SoundEvents.VILLAGER_TRADE, SoundSource.BLOCKS, 0.7F, 1.0F);
      }
   }
}
