package appeng.integration.modules.itemlists;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.crafting.Recipe;

import appeng.api.stacks.GenericStack;

/**
 * What recipes of other mods need that recipe viewers don't show as an ingredient, such as mana.
 */
public final class ExtraPatternInputs {
    private static final List<Provider> PROVIDERS = new CopyOnWriteArrayList<>();

    private ExtraPatternInputs() {
    }

    @FunctionalInterface
    public interface Provider {
        /**
         * @param inputs The possible stacks for each input, which can be added to.
         */
        void addTo(Recipe<?> recipe, List<List<GenericStack>> inputs);
    }

    public static void register(Provider provider) {
        PROVIDERS.add(provider);
    }

    public static List<List<GenericStack>> addTo(@Nullable Recipe<?> recipe, List<List<GenericStack>> inputs) {
        if (recipe == null || PROVIDERS.isEmpty()) {
            return inputs;
        }
        var result = new ArrayList<>(inputs);
        for (var provider : PROVIDERS) {
            provider.addTo(recipe, result);
        }
        return result;
    }
}
