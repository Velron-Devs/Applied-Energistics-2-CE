package appeng.resourcecells;

import java.util.Arrays;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;

import appeng.api.stacks.GenericStack;

/**
 * The resources, such as mana, as the item lists of JEI, EMI and REI show them.
 */
public final class ResourceIngredients {
    private ResourceIngredients() {
    }

    /**
     * @return The resources whose mod is installed.
     */
    public static List<SimpleKey> getAll() {
        return Arrays.stream(ResourceType.values())
                .filter(ResourceType::isAvailable)
                .map(ResourceType::key)
                .toList();
    }

    @Nullable
    public static SimpleKey get(ResourceLocation id) {
        for (var key : getAll()) {
            if (key.getId().equals(id)) {
                return key;
            }
        }
        return null;
    }

    /**
     * What dragging the resource into a slot gives: as much as a click in a terminal.
     */
    public static GenericStack toStack(SimpleKey key) {
        return new GenericStack(key, SimpleKeyType.clickAmount(key));
    }
}
