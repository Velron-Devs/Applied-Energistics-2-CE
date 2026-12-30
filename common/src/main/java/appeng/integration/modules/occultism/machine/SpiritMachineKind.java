package appeng.integration.modules.occultism.machine;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;

import com.klikli_dev.occultism.crafting.recipe.CrushingRecipe;
import com.klikli_dev.occultism.crafting.recipe.CrystallizeRecipe;
import com.klikli_dev.occultism.crafting.recipe.TieredSingleRecipeInput;
import com.klikli_dev.occultism.crafting.recipe.TraderRecipeInput;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.random.WeightedRandom;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import appeng.integration.modules.occultism.OccultismHooks;

/**
 * What the spirit in a machine does. The order is that of the bits of a chain, see {@link SpiritMachineBlockEntity}.
 */
public enum SpiritMachineKind {
    MILL("spirit_mill", 2, ParticleTypes.CRIT, SoundEvents.GRAVEL_BREAK) {
        @Override
        public SpiritSettings getSettings(CapturedSpirit spirit) {
            return OccultismHooks.getCrusherSettings(spirit.getTier());
        }

        @Override
        public double getDefaultTicks(SpiritSettings settings) {
            return CrushingRecipe.DEFAULT_CRUSHING_TIME * settings.time();
        }

        @Override
        protected Job findJob(ItemStack stack, CapturedSpirit spirit, SpiritSettings settings, Level level) {
            var input = new TieredSingleRecipeInput(stack, settings.tier());
            return level.getRecipeManager().getRecipeFor(OccultismHooks.getCrushingType(), input, level)
                    .map(RecipeHolder::value)
                    .map(recipe -> createJob(recipe.getCrushingTime() * settings.time(),
                            recipe.assemble(input, level.registryAccess()),
                            recipe.getIgnoreCrushingMultiplier() ? 1 : settings.output()))
                    .orElse(null);
        }
    },
    FURNACE("spirit_furnace", 1, ParticleTypes.FLAME, SoundEvents.FURNACE_FIRE_CRACKLE) {
        @Override
        public SpiritSettings getSettings(CapturedSpirit spirit) {
            return OccultismHooks.getSmelterSettings(spirit.getTier());
        }

        @Override
        public double getDefaultTicks(SpiritSettings settings) {
            return 200 * settings.time();
        }

        @Override
        protected Job findJob(ItemStack stack, CapturedSpirit spirit, SpiritSettings settings, Level level) {
            var input = new SingleRecipeInput(stack);
            var recipe = findCooking(RecipeType.SMELTING, input, level)
                    .or(() -> findCooking(RecipeType.BLASTING, input, level))
                    .or(() -> findCooking(RecipeType.SMOKING, input, level))
                    .or(() -> findCooking(RecipeType.CAMPFIRE_COOKING, input, level));
            return recipe.map(found -> createJob(found.getCookingTime() * settings.time(),
                    found.assemble(input, level.registryAccess()), 1)).orElse(null);
        }
    },
    CRYSTALLIZER("spirit_crystallizer", 0, ParticleTypes.END_ROD, SoundEvents.AMETHYST_BLOCK_CHIME) {
        @Override
        public SpiritSettings getSettings(CapturedSpirit spirit) {
            return OccultismHooks.getCrystallizerSettings(spirit.getTier());
        }

        @Override
        public double getDefaultTicks(SpiritSettings settings) {
            return CrystallizeRecipe.DEFAULT_CRYSTALLIZE_TIME * settings.time();
        }

        @Override
        protected Job findJob(ItemStack stack, CapturedSpirit spirit, SpiritSettings settings, Level level) {
            var input = new TieredSingleRecipeInput(stack, settings.tier());
            return level.getRecipeManager().getRecipeFor(OccultismHooks.getCrystallizeType(), input, level)
                    .map(RecipeHolder::value)
                    .map(recipe -> createJob(recipe.getCrystallizeTime() * settings.time(),
                            recipe.assemble(input, level.registryAccess()),
                            recipe.getIgnoreCrystallizeMultiplier() ? 1 : settings.output()))
                    .orElse(null);
        }
    },
    TRADER("spirit_trader", 3, ParticleTypes.HAPPY_VILLAGER, SoundEvents.VILLAGER_TRADE) {
        @Override
        public SpiritSettings getSettings(CapturedSpirit spirit) {
            return OccultismHooks.getTraderSettings(spirit.job());
        }

        @Override
        public double getDefaultTicks(SpiritSettings settings) {
            return settings.time();
        }

        @Override
        public boolean suits(CapturedSpirit spirit, Level level) {
            return level.getRecipeManager().getAllRecipesFor(OccultismHooks.getTradeType()).stream()
                    .anyMatch(trade -> trade.value().getTrader().equals(spirit.job()));
        }

        @Override
        protected Job findJob(ItemStack stack, CapturedSpirit spirit, SpiritSettings settings, Level level) {
            var trades = level.getRecipeManager().getRecipesFor(OccultismHooks.getTradeType(),
                    new TraderRecipeInput(stack, spirit.job()), level);
            if (trades.isEmpty()) {
                return null;
            }
            var results = trades.stream().map(trade -> trade.value().getWeightedResult()).toList();
            return new Job(settings.time(), operations -> {
                var rolled = new ArrayList<ItemStack>();
                for (var i = 0; i < operations; i++) {
                    WeightedRandom.getRandomItem(level.getRandom(), results)
                            .ifPresent(result -> rolled.add(result.getStack().copy()));
                }
                return rolled;
            });
        }
    };

    /**
     * @param ticks   How long the spirit itself would take
     * @param results What comes out of that many items
     */
    public record Job(double ticks, IntFunction<List<ItemStack>> results) {
    }

    private final String id;
    private final int chainOrder;
    private final ParticleOptions particle;
    private final SoundEvent sound;

    SpiritMachineKind(String id, int chainOrder, ParticleOptions particle, SoundEvent sound) {
        this.id = id;
        this.chainOrder = chainOrder;
        this.particle = particle;
        this.sound = sound;
    }

    public String getId() {
        return id;
    }

    /** Which of the machines around another gets an item first. */
    int getChainOrder() {
        return chainOrder;
    }

    int getChainBit() {
        return 1 << ordinal();
    }

    ParticleOptions getParticle() {
        return particle;
    }

    SoundEvent getSound() {
        return sound;
    }

    public abstract SpiritSettings getSettings(CapturedSpirit spirit);

    /** How long the spirit takes for a usual item. */
    public abstract double getDefaultTicks(SpiritSettings settings);

    public boolean suits(CapturedSpirit spirit, Level level) {
        return true;
    }

    @Nullable
    protected abstract Job findJob(ItemStack stack, CapturedSpirit spirit, SpiritSettings settings, Level level);

    /**
     * @return Null if the spirit can't do anything with it.
     */
    @Nullable
    public Job findJob(ItemStack stack, CapturedSpirit spirit, Level level) {
        if (stack.isEmpty()) {
            return null;
        }
        return findJob(stack.copyWithCount(1), spirit, getSettings(spirit), level);
    }

    private static <T extends AbstractCookingRecipe> Optional<AbstractCookingRecipe> findCooking(RecipeType<T> type,
            SingleRecipeInput input, Level level) {
        return level.getRecipeManager().getRecipeFor(type, input, level).map(RecipeHolder::value);
    }

    @Nullable
    private static Job createJob(double ticks, ItemStack result, double factor) {
        return result.isEmpty() ? null
                : new Job(ticks, operations -> List.of(result
                        .copyWithCount(Math.max(1, (int) (result.getCount() * operations * factor)))));
    }
}
