package appeng.integration.modules.mekanism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import mekanism.api.Action;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;

/**
 * Filling and emptying chemical containers in terminals.
 */
class ChemicalContainerItemStrategy implements ContainerItemStrategy<ChemicalKey, ItemStack> {

    @Override
    @Nullable
    public GenericStack getContainedStack(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        var handler = stack.getCapability(MekanismCapabilities.CHEMICAL_ITEM);
        if (handler != null) {
            var chemical = handler.extractChemical(Long.MAX_VALUE, Action.SIMULATE);
            var key = ChemicalKey.of(chemical);
            if (key != null) {
                return new GenericStack(key, chemical.getAmount());
            }
        }

        return null;
    }

    // Stacked containers would all be filled or emptied for the amount of a single one
    @Nullable
    private static ItemStack asContext(ItemStack stack) {
        if (stack.getCount() == 1 && stack.getCapability(MekanismCapabilities.CHEMICAL_ITEM) != null) {
            return stack;
        }
        return null;
    }

    @Override
    @Nullable
    public ItemStack findCarriedContext(Player player, AbstractContainerMenu menu) {
        return asContext(menu.getCarried());
    }

    @Override
    @Nullable
    public ItemStack findPlayerSlotContext(Player player, int slot) {
        return asContext(player.getInventory().getItem(slot));
    }

    @Override
    public long extract(ItemStack context, ChemicalKey what, long amount, Actionable mode) {
        var handler = context.getCapability(MekanismCapabilities.CHEMICAL_ITEM);
        if (handler == null || context.getCount() != 1) {
            return 0;
        }

        return handler.extractChemical(what.withAmount(amount), Action.fromFluidAction(mode.getFluidAction()))
                .getAmount();
    }

    @Override
    public long insert(ItemStack context, ChemicalKey what, long amount, Actionable mode) {
        var handler = context.getCapability(MekanismCapabilities.CHEMICAL_ITEM);
        if (handler == null || context.getCount() != 1) {
            return 0;
        }

        return amount - handler.insertChemical(what.withAmount(amount), Action.fromFluidAction(mode.getFluidAction()))
                .getAmount();
    }

    @Override
    public void playFillSound(Player player, ChemicalKey what) {
        player.playNotifySound(SoundEvents.BUCKET_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    @Override
    public void playEmptySound(Player player, ChemicalKey what) {
        player.playNotifySound(SoundEvents.BUCKET_EMPTY, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    @Override
    @Nullable
    public GenericStack getExtractableContent(ItemStack context) {
        return getContainedStack(context);
    }
}
