package appeng.resourcecells;

import org.jetbrains.annotations.Nullable;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.ResourceCells;

/**
 * Terminal interaction for a resource. Right-clicking a filter slot with the resource's cell housing selects the
 * resource; subclasses additionally move it in and out of real container items.
 */
public class ResourceContainerStrategy<T extends SimpleKey>
        implements ContainerItemStrategy<T, ResourceContainerStrategy.Context> {
    private final ResourceType resource;

    public ResourceContainerStrategy(ResourceType resource) {
        this.resource = resource;
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var housing = ResourceCells.housing(resource);
        if (housing != null && housing.is(stack)) {
            return new GenericStack(resource.key(), resource.keyType().clickAmount());
        }
        return null;
    }

    @Nullable
    @Override
    public Context findCarriedContext(Player player, AbstractContainerMenu menu) {
        return isContainer(menu.getCarried()) ? new Context(player, menu, -1) : null;
    }

    @Nullable
    @Override
    public Context findPlayerSlotContext(Player player, int slot) {
        return isContainer(player.getInventory().getItem(slot)) ? new Context(player, null, slot) : null;
    }

    @Nullable
    @Override
    public GenericStack getFilterForEmpty(ItemStack stack) {
        return isContainer(stack) ? ResourceIngredients.toStack(resource.key()) : null;
    }

    protected boolean isContainer(ItemStack stack) {
        return false;
    }

    @Override
    public long extract(Context context, T what, long amount, Actionable mode) {
        return 0;
    }

    @Override
    public long insert(Context context, T what, long amount, Actionable mode) {
        return 0;
    }

    @Nullable
    @Override
    public GenericStack getExtractableContent(Context context) {
        var stack = context.getStack();
        return isContainer(stack) ? getContainedStack(stack) : null;
    }

    @Override
    public void playFillSound(Player player, T what) {
        play(player);
    }

    @Override
    public void playEmptySound(Player player, T what) {
        play(player);
    }

    private static void play(Player player) {
        player.playNotifySound(SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.3f, 1.0f);
    }

    /**
     * Either the carried item of a menu, or a slot of the player inventory.
     */
    public record Context(Player player, @Nullable AbstractContainerMenu menu, int slot) {
        public ItemStack getStack() {
            return menu != null ? menu.getCarried() : player.getInventory().getItem(slot);
        }

        /**
         * Replaces one of the held items with the given one.
         */
        public void replaceOne(ItemStack replacement) {
            getStack().shrink(1);
            if (menu != null && menu.getCarried().isEmpty()) {
                menu.setCarried(replacement);
            } else if (menu == null && player.getInventory().getItem(slot).isEmpty()) {
                player.getInventory().setItem(slot, replacement);
            } else {
                player.getInventory().placeItemBackInInventory(replacement);
            }
        }
    }
}
