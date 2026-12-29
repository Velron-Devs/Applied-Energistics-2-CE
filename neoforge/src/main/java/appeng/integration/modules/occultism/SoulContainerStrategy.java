package appeng.integration.modules.occultism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;

/**
 * Lets terminals take the soul out of Soul Gems and the like, and filters be set with them. Souls don't go back in,
 * since that would bring the mob back for free.
 */
class SoulContainerStrategy implements ContainerItemStrategy<MobSoulKey, SoulContainerStrategy.Carried> {
    record Carried(Player player, AbstractContainerMenu menu) {
    }

    @Nullable
    @Override
    public GenericStack getContainedStack(ItemStack stack) {
        var contents = MobSouls.getContents(stack);
        return contents == null ? null : new GenericStack(contents.soul(), 1);
    }

    @Nullable
    @Override
    public Carried findCarriedContext(Player player, AbstractContainerMenu menu) {
        return MobSouls.getContents(menu.getCarried()) == null ? null : new Carried(player, menu);
    }

    @Override
    public long extract(Carried context, MobSoulKey what, long amount, Actionable mode) {
        var carried = context.menu().getCarried();
        var contents = MobSouls.getContents(carried);
        if (amount < 1 || contents == null || contents.soul() != what) {
            return 0;
        }
        if (mode == Actionable.MODULATE) {
            if (carried.getCount() == 1) {
                context.menu().setCarried(contents.empty());
            } else {
                carried.shrink(1);
                context.player().getInventory().placeItemBackInInventory(contents.empty());
            }
        }
        return 1;
    }

    @Override
    public long insert(Carried context, MobSoulKey what, long amount, Actionable mode) {
        return 0;
    }

    @Override
    public void playFillSound(Player player, MobSoulKey what) {
    }

    @Override
    public void playEmptySound(Player player, MobSoulKey what) {
        player.playNotifySound(SoundEvents.SOUL_ESCAPE.value(), player.getSoundSource(), 1.0F, 1.0F);
    }

    @Nullable
    @Override
    public GenericStack getExtractableContent(Carried context) {
        return getContainedStack(context.menu().getCarried());
    }
}
