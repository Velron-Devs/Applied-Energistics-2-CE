package appeng.api.integrations.botania;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.spark.ManaSpark;
import velrondevs.botania.api.mana.spark.SparkAttachable;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.resourcecells.ResourceType;

/**
 * Lets spreaders, sparks and other Botania devices work with the slots of ME Interfaces and Pattern Providers.
 */
final class GenericInvManaPool implements ManaPool, SparkAttachable {
    private final GenericInternalInventory inv;
    private final Level level;
    private final BlockPos pos;

    GenericInvManaPool(GenericInternalInventory inv, Level level, BlockPos pos) {
        this.inv = inv;
        this.level = level;
        this.pos = pos;
    }

    private int insert(int amount, Actionable mode) {
        long inserted = 0;
        for (var i = 0; i < inv.size() && inserted < amount; i++) {
            inserted += inv.insert(i, ResourceType.MANA.key(), amount - inserted, mode);
        }
        return (int) inserted;
    }

    private int extract(int amount, Actionable mode) {
        long extracted = 0;
        for (var i = 0; i < inv.size() && extracted < amount; i++) {
            extracted += inv.extract(i, ResourceType.MANA.key(), amount - extracted, mode);
        }
        return (int) extracted;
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
        return extract(Integer.MAX_VALUE, Actionable.SIMULATE);
    }

    @Override
    public int getMaxMana() {
        long capacity = (long) getCurrentMana() + getAvailableSpaceForMana();
        return (int) Math.min(Integer.MAX_VALUE, capacity);
    }

    @Override
    public boolean isFull() {
        return insert(1, Actionable.SIMULATE) == 0;
    }

    @Override
    public void receiveMana(int mana) {
        if (mana > 0) {
            insert(mana, Actionable.MODULATE);
        } else if (mana < 0) {
            extract(-mana, Actionable.MODULATE);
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

    @Override
    public int getAvailableSpaceForMana() {
        return insert(Integer.MAX_VALUE, Actionable.SIMULATE);
    }

    @Override
    public ManaSpark getAttachedSpark() {
        var above = Vec3.atLowerCornerOf(pos.above());
        var sparks = level.getEntitiesOfClass(Entity.class, new AABB(above, above.add(1, 1, 1)),
                entity -> entity instanceof ManaSpark);
        return sparks.size() == 1 ? (ManaSpark) sparks.getFirst() : null;
    }

    @Override
    public boolean areIncomingTranfersDone() {
        return isFull();
    }
}
