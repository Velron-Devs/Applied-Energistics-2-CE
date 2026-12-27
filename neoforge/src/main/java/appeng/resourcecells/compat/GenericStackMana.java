package appeng.resourcecells.compat;

import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.spark.ManaSpark;
import velrondevs.botania.api.mana.spark.SparkAttachable;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.resourcecells.ResourceType;

/**
 * Shows the mana in an interface or pattern provider as a mana pool: spreaders can shoot at it, and a spark can sit on
 * top of it.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
record GenericStackMana(GenericInternalInventory inventory, Level level,
        BlockPos pos) implements ManaPool, SparkAttachable, ExactManaReceiver {

    private static AEKey key() {
        return ResourceType.MANA.key();
    }

    @Override
    public int insert(int amount, boolean simulate) {
        return GenericStackAmounts.insert(inventory, key(), amount, Actionable.ofSimulate(simulate));
    }

    @Override
    public int extract(int amount, boolean simulate) {
        return GenericStackAmounts.extract(inventory, key(), amount, Actionable.ofSimulate(simulate));
    }

    @Override
    public Level getManaReceiverLevel() {
        return level;
    }

    @Override
    public BlockPos getManaReceiverPos() {
        return pos;
    }

    @Override
    public int getCurrentMana() {
        return extract(Integer.MAX_VALUE, true);
    }

    @Override
    public int getMaxMana() {
        return GenericStackAmounts.capacity(inventory, key());
    }

    @Override
    public boolean isFull() {
        return insert(1, true) == 0;
    }

    @Override
    public void receiveMana(int mana) {
        if (mana > 0) {
            insert(mana, false);
        } else if (mana < 0) {
            extract(-mana, false);
        }
    }

    @Override
    public boolean canReceiveManaFromBursts() {
        return !isFull();
    }

    @Override
    public boolean isOutputtingPower() {
        return false;
    }

    @Override
    public Optional<DyeColor> getColor() {
        return Optional.empty();
    }

    @Override
    public void setColor(Optional<DyeColor> color) {
    }

    @Override
    public boolean canAttachSpark(ItemStack stack) {
        return true;
    }

    @Nullable
    @Override
    public ManaSpark getAttachedSpark() {
        return ManaAccess.findSpark(level, pos);
    }

    @Override
    public int getAvailableSpaceForMana() {
        return insert(Integer.MAX_VALUE, true);
    }

    @Override
    public boolean areIncomingTranfersDone() {
        return isFull();
    }
}
