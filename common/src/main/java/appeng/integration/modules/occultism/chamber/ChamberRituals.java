package appeng.integration.modules.occultism.chamber;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.crafting.recipe.SpiritFireRecipe;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;

/**
 * What the recipes that are loaded let a Ritual Chamber and a Summoner do.
 */
public final class ChamberRituals {
    private static final Map<RecipeManager, ChamberRituals> LOADED = new WeakHashMap<>();

    /**
     * @param lamps The items that it repairs
     */
    record Repair(ResourceLocation id, RitualRecipe recipe, Set<Item> lamps) {
    }

    /**
     * A ritual for the Summoner.
     */
    public record Summon(ResourceLocation id, RitualRecipe recipe) {
    }

    // A new one every time that recipes are loaded
    private final Collection<RecipeHolder<?>> recipes;
    private final Map<ResourceLocation, List<RitualPattern>> byPentacle = new HashMap<>();
    private final Map<ResourceLocation, List<Summon>> summons = new HashMap<>();
    private final Map<ResourceLocation, Integer> bowls = new HashMap<>();
    private final List<RitualPattern> spiritFire = new ArrayList<>();
    private final List<Repair> repairs = new ArrayList<>();
    private final Map<ResourceLocation, List<ChamberMaterial>> materials = new HashMap<>();

    private ChamberRituals(Collection<RecipeHolder<?>> recipes, Level level) {
        this.recipes = recipes;
        var manager = level.getRecipeManager();
        for (var holder : manager.getAllRecipesFor(ChamberRituals.<RitualRecipe>getType("ritual"))) {
            var recipe = holder.value();
            bowls.merge(recipe.getPentacleId(), recipe.getIngredients().size(), Math::max);
            if (RitualPattern.isAutomatable(recipe, level)) {
                byPentacle.computeIfAbsent(recipe.getPentacleId(), id -> new ArrayList<>())
                        .add(RitualPattern.ofRitual(holder.id(), recipe, level));
            } else if (RitualPattern.isSummon(recipe, level)) {
                summons.computeIfAbsent(recipe.getPentacleId(), id -> new ArrayList<>())
                        .add(new Summon(holder.id(), recipe));
            } else if (RitualPattern.isRepair(recipe)) {
                var lamps = new HashSet<Item>();
                for (var lamp : recipe.getActivationItem().getItems()) {
                    lamps.add(lamp.getItem());
                }
                repairs.add(new Repair(holder.id(), recipe, lamps));
            }
        }
        for (var holder : manager.getAllRecipesFor(ChamberRituals.<SpiritFireRecipe>getType("spirit_fire"))) {
            var pattern = RitualPattern.ofSpiritFire(holder.id(), holder.value(), level);
            if (pattern != null) {
                spiritFire.add(pattern);
            }
        }
    }

    // The fields of Occultism have other types on Fabric
    @SuppressWarnings("unchecked")
    private static <T extends Recipe<?>> RecipeType<T> getType(String id) {
        return (RecipeType<T>) BuiltInRegistries.RECIPE_TYPE
                .get(ResourceLocation.fromNamespaceAndPath("occultism", id));
    }

    public static ChamberRituals get(Level level) {
        var manager = level.getRecipeManager();
        var recipes = manager.getRecipes();
        // The client asks as well
        synchronized (LOADED) {
            var rituals = LOADED.get(manager);
            if (rituals == null || rituals.recipes != recipes) {
                rituals = new ChamberRituals(recipes, level);
                LOADED.put(manager, rituals);
            }
            return rituals;
        }
    }

    public List<RitualPattern> getRituals(ResourceLocation pentacle) {
        return byPentacle.getOrDefault(pentacle, List.of());
    }

    /**
     * What a Summoner can do once a chamber of its network knows the pentacle.
     */
    public List<Summon> getSummons(ResourceLocation pentacle) {
        return summons.getOrDefault(pentacle, List.of());
    }

    public List<RitualPattern> getSpiritFire() {
        return spiritFire;
    }

    List<Repair> getRepairs() {
        return repairs;
    }

    /**
     * What a chamber needs to learn a pentacle. Empty if the pentacle doesn't exist.
     */
    public synchronized List<ChamberMaterial> getMaterials(ResourceLocation pentacle, Level level) {
        var result = materials.get(pentacle);
        if (result == null) {
            result = ChamberMaterial.collect(pentacle, getRituals(pentacle), bowls.getOrDefault(pentacle, 0), level);
            // The pentacles may still be on their way to the client
            if (!result.isEmpty()) {
                materials.put(pentacle, result);
            }
        }
        return result;
    }

    public boolean isMaterial(ItemStack stack, Level level) {
        for (var line : ChamberLine.values()) {
            for (var step : line.getLevels()) {
                for (var material : getMaterials(step.pentacle(), level)) {
                    if (material.accepts().test(stack)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    RitualPattern decode(RitualPattern.Encoded encoded, Level level) {
        var gem = RitualPattern.decodeSoulGem(encoded);
        if (gem != null) {
            return gem;
        }
        var recipe = level.getRecipeManager().byKey(encoded.recipe()).map(RecipeHolder::value).orElse(null);
        if (recipe instanceof SpiritFireRecipe fire) {
            return RitualPattern.ofSpiritFire(encoded.recipe(), fire, level);
        }
        if (recipe instanceof RitualRecipe ritual) {
            if (encoded.repaired().isPresent()) {
                return RitualPattern.isRepair(ritual) && encoded.repaired().get().what() instanceof AEItemKey lamp
                        ? RitualPattern.ofRepair(encoded.recipe(), ritual, lamp)
                        : null;
            }
            return RitualPattern.isAutomatable(ritual, level)
                    ? RitualPattern.ofRitual(encoded.recipe(), ritual, level)
                    : null;
        }
        return null;
    }
}
