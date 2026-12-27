package appeng.resourcecells.compat;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import velrondevs.botania.api.mana.ManaCollector;
import velrondevs.botania.api.mana.ManaPool;
import velrondevs.botania.api.mana.ManaReceiver;
import velrondevs.botania.api.mana.spark.ManaSpark;
import velrondevs.botania.api.mana.spark.SparkAttachable;
import velrondevs.botania.common.block.block_entity.AvatarBlockEntity;
import velrondevs.botania.common.block.block_entity.BreweryBlockEntity;
import velrondevs.botania.common.block.block_entity.LifeImbuerBlockEntity;
import velrondevs.botania.common.block.block_entity.ManaEnchanterBlockEntity;
import velrondevs.botania.common.block.block_entity.RunicAltarBlockEntity;
import velrondevs.botania.common.block.block_entity.TerrestrialAgglomerationPlateBlockEntity;
import velrondevs.botania.common.block.block_entity.mana.ManaPoolBlockEntity;
import velrondevs.botania.common.block.block_entity.mana.ManaSplitterBlockEntity;
import velrondevs.botania.common.block.block_entity.mana.ManaSpreaderBlockEntity;
import velrondevs.botania.common.block.block_entity.mana.PowerGeneratorBlockEntity;
import velrondevs.botania.common.block.mana.ManaPoolBlock;
import velrondevs.botania.common.block.mana.ManaVoidBlock;

/**
 * Moves mana in and out of the blocks of Botania without losing any. They are only told to receive an amount, and
 * differ in how much of it they keep, so this goes by the kind of block. Blocks it does not know get no mana.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), which follows the rules of Applied Botanics (LGPL-3.0,
 * ramidzkh).
 */
public final class ManaAccess {
    private ManaAccess() {
    }

    public static boolean canExtract(ManaReceiver receiver) {
        return receiver instanceof ManaPool;
    }

    public static int insert(ManaReceiver receiver, int amount, boolean simulate) {
        if (amount <= 0) {
            return 0;
        }
        if (receiver instanceof ExactManaReceiver exact) {
            return exact.insert(amount, simulate);
        }
        if (receiver instanceof TerrestrialAgglomerationPlateBlockEntity || receiver instanceof ManaPoolBlockEntity) {
            var inserted = Math.min(amount, ((SparkAttachable) receiver).getAvailableSpaceForMana());
            return give(receiver, inserted, simulate);
        }
        if (receiver instanceof ManaPool pool) {
            return give(receiver, Math.min(amount, pool.getMaxMana() - pool.getCurrentMana()), simulate);
        }
        if (keepsWhatFits(receiver)) {
            if (simulate) {
                return Math.min(amount, room(receiver));
            }
            var before = receiver.getCurrentMana();
            receiver.receiveMana(amount);
            return Math.max(0, receiver.getCurrentMana() - before);
        }
        if (passesOnEverything(receiver) && !receiver.isFull()) {
            return give(receiver, Math.min(amount, room(receiver)), simulate);
        }
        return 0;
    }

    public static int extract(ManaReceiver receiver, int amount, boolean simulate) {
        if (amount <= 0 || !canExtract(receiver)) {
            return 0;
        }
        if (receiver instanceof ExactManaReceiver exact) {
            return exact.extract(amount, simulate);
        }
        if (isCreativePool(receiver)) {
            return amount;
        }
        var extracted = Math.max(0, Math.min(amount, receiver.getCurrentMana()));
        if (extracted > 0 && !simulate) {
            receiver.receiveMana(-extracted);
        }
        return extracted;
    }

    /**
     * Finds the spark on top of a block, the way pools do it.
     */
    @Nullable
    public static ManaSpark findSpark(Level level, BlockPos pos) {
        var sparks = level.getEntitiesOfClass(Entity.class, new AABB(pos.above()), ManaSpark.class::isInstance);
        return sparks.size() == 1 ? (ManaSpark) sparks.getFirst() : null;
    }

    private static int give(ManaReceiver receiver, int amount, boolean simulate) {
        if (amount <= 0) {
            return 0;
        }
        if (!simulate) {
            receiver.receiveMana(amount);
        }
        return amount;
    }

    private static int room(ManaReceiver receiver) {
        if (receiver.isFull()) {
            return 0;
        }
        if (receiver instanceof RunicAltarBlockEntity altar) {
            return Math.max(0, altar.getTargetMana() - altar.getCurrentMana());
        }
        // The others don't tell, but report what they really kept afterwards
        return receiver instanceof ManaCollector collector
                ? Math.max(0, collector.getMaxMana() - receiver.getCurrentMana())
                : 1000;
    }

    static boolean isCreativePool(ManaReceiver receiver) {
        return receiver instanceof ManaPoolBlockEntity pool
                && pool.getBlockState().getBlock() instanceof ManaPoolBlock block
                && block.variant == ManaPoolBlock.Variant.CREATIVE;
    }

    private static boolean keepsWhatFits(ManaReceiver receiver) {
        return receiver instanceof ManaSpreaderBlockEntity
                || receiver instanceof PowerGeneratorBlockEntity
                || receiver instanceof LifeImbuerBlockEntity
                || receiver instanceof RunicAltarBlockEntity
                || receiver instanceof AvatarBlockEntity
                || receiver instanceof BreweryBlockEntity
                || receiver instanceof ManaEnchanterBlockEntity;
    }

    private static boolean passesOnEverything(ManaReceiver receiver) {
        return receiver instanceof ManaSplitterBlockEntity || receiver instanceof ManaVoidBlock.ManaReceiverImpl;
    }
}
