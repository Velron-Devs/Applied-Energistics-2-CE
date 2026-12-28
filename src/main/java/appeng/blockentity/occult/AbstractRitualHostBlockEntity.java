package appeng.blockentity.occult;

import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.core.definitions.occult.Config;
import appeng.api.integrations.occultism.pattern.RitualCache;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractRitualHostBlockEntity extends AbstractGridBlockEntity implements ICraftingProvider {
   private List<IPatternDetails> patterns = List.of();
   private boolean patternsDirty = true;
   @Nullable
   protected Component lastProblem;

   protected AbstractRitualHostBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Set<Direction> exposedSides, double idlePower) {
      super(type, pos, state, exposedSides, idlePower);
      this.mainNode.addService(ICraftingProvider.class, this);
   }

   protected abstract List<IPatternDetails> computePatterns();

   protected abstract void tickRitual();

   @Override
   protected final void tickWork(int tickCounter) {
      if (this.patternsDirty || tickCounter % (Integer)Config.PATTERN_SCAN_INTERVAL.get() == 0) {
         this.patternsDirty = false;
         List<IPatternDetails> found = this.computePatterns();
         if (!found.equals(this.patterns)) {
            this.patterns = List.copyOf(found);
            ICraftingProvider.requestUpdate(this.mainNode);
         }
      }

      this.tickRitual();
   }

   public List<IPatternDetails> computePatternsNow() {
      return this.computePatterns();
   }

   public List<IPatternDetails> getAvailablePatterns() {
      return this.patterns;
   }

   protected void markPatternsDirty() {
      this.patternsDirty = true;
   }

   protected List<IPatternDetails> ritualPatterns(Predicate<RitualRecipe> filter) {
      List<IPatternDetails> found = new ArrayList<>();
      if (this.level == null) {
         return found;
      }

      for (RecipeHolder<RitualRecipe> holder : RitualCache.chamberRecipes(this.level)) {
         if (filter.test((RitualRecipe)holder.value())) {
            RitualCache.pattern(holder, this.level).ifPresent(found::add);
         }
      }

      return found;
   }

   @Override
   protected void addNetworkStatus(List<Component> lines) {
      super.addNetworkStatus(lines);
      lines.add(Component.translatable("message.ae2.status.patterns", new Object[]{this.patterns.size()}));
   }
}
