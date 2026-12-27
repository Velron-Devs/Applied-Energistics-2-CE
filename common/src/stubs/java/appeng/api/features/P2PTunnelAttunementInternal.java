package appeng.api.features;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class P2PTunnelAttunementInternal {

    public static List<Resultant> getApiTunnels() {
        throw new AssertionError();
    }

    public static Map<TagKey<Item>, Item> getTagTunnels() {
        throw new AssertionError();
    }

    public record Resultant(Component description, Item tunnelType, Predicate<ItemStack> stackPredicate) {
    }
}
