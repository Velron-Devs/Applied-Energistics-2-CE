package appeng.wireless;

import java.util.List;
import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodConstants;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ChorusFruitItem;
import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.StorageHelper;
import appeng.core.definitions.AEItems;
import appeng.me.helpers.PlayerSource;
import appeng.menu.locator.ItemMenuHostLocator;

/**
 * The feeding card of wireless terminals: a hungry player eats from the network.
 */
public final class FeedingCard {
    private static final int INTERVAL = 20;
    /** From this many missing food points on, food is eaten even if part of it is wasted. */
    private static final int HUNGRY_POINTS = 6;

    private FeedingCard() {
    }

    /**
     * @return True if the player should be fed in this tick.
     */
    public static boolean isDue(Player player) {
        return player.tickCount % INTERVAL == 0 && !player.isCreative() && !player.isUsingItem()
                && player.getFoodData().needsFood();
    }

    /**
     * Eats one food from the network of the first connected terminal that has the card.
     *
     * @param foodOf Gets the food of an item, which some loaders let depend on the player.
     */
    public static void feed(Player player, List<ItemMenuHostLocator> terminals,
            Function<ItemStack, @Nullable FoodProperties> foodOf) {
        var host = WirelessTerminals.findConnected(player, terminals,
                stack -> WirelessFlag.FEEDING.get(stack) && WirelessTerminals.hasCard(stack, AEItems.FEEDING_CARD));
        if (host == null) {
            return;
        }
        var node = host.getActionableNode();
        if (node == null) {
            return;
        }

        var missing = FoodConstants.MAX_FOOD - player.getFoodData().getFoodLevel();
        var food = choose(node.getGrid().getStorageService().getCachedInventory(), missing, foodOf);
        var source = new PlayerSource(player);
        if (food == null || StorageHelper.poweredExtraction(host, host.getInventory(), food, 1, source) <= 0) {
            return;
        }

        // Such as the bowl of a stew
        var rest = food.toStack().finishUsingItem(player.level(), player);
        if (rest.isEmpty()) {
            return;
        }
        rest.shrink((int) StorageHelper.poweredInsert(host, host.getInventory(), AEItemKey.of(rest), rest.getCount(),
                source));
        if (!rest.isEmpty()) {
            player.getInventory().placeItemBackInInventory(rest);
        }
    }

    /**
     * The most nutritious food that is not wasted. If there is none, the least nutritious one, once the player is
     * really hungry.
     */
    @Nullable
    private static AEItemKey choose(KeyCounter stored, int missing,
            Function<ItemStack, @Nullable FoodProperties> foodOf) {
        AEItemKey fitting = null;
        AEItemKey smallest = null;
        var fittingNutrition = 0;
        var smallestNutrition = Integer.MAX_VALUE;
        for (var entry : stored) {
            if (!(entry.getKey() instanceof AEItemKey key) || entry.getLongValue() <= 0) {
                continue;
            }
            var stack = key.getReadOnlyStack();
            var food = foodOf.apply(stack);
            if (food == null || food.nutrition() <= 0 || hasEffects(stack, food)) {
                continue;
            }
            if (food.nutrition() <= missing && food.nutrition() > fittingNutrition) {
                fitting = key;
                fittingNutrition = food.nutrition();
            }
            if (food.nutrition() < smallestNutrition) {
                smallest = key;
                smallestNutrition = food.nutrition();
            }
        }
        return fitting != null || missing < HUNGRY_POINTS ? fitting : smallest;
    }

    /**
     * Suspicious stews and chorus fruits do not list what they do in their food properties.
     */
    private static boolean hasEffects(ItemStack stack, FoodProperties food) {
        return !food.effects().isEmpty() || stack.has(DataComponents.SUSPICIOUS_STEW_EFFECTS)
                || stack.getItem() instanceof ChorusFruitItem;
    }
}
