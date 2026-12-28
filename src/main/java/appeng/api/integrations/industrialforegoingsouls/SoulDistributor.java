/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.api.integrations.industrialforegoingsouls;

import org.jetbrains.annotations.Nullable;

import com.buuz135.industrialforegoingsouls.config.ConfigSoulSurge;
import com.buuz135.soulplied_energistics.applied.SoulKey;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;

import appeng.api.config.Actionable;
import appeng.api.networking.IGridNodeService;
import appeng.api.networking.security.IActionSource;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.core.definitions.soul.SoulCardModule;
import appeng.helpers.soul.AccelerationStatus;
import appeng.me.helpers.MachineSource;
import appeng.me.service.soul.SoulAccelerationLocks;
import appeng.parts.AEBasePart;

/** The soul card logic of one cable part. */
public class SoulDistributor implements IGridNodeService {
    public static final int MAX_MULTIPLIER = 6;

    private static final String NBT_KEY = "soulCard";
    private static final String NBT_SLOT = "soulCardSlot";

    private final AEBasePart part;
    private final IActionSource actionSource;
    @Nullable
    private final IUpgradeInventory ownSlot;

    private AccelerationStatus status = AccelerationStatus.IDLE;
    private int multiplier = 1;
    /** Ticks of acceleration paid for and not used yet. */
    private long credits;
    @Nullable
    private BlockPos lockedPos;

    public SoulDistributor(AEBasePart part, boolean needsSlot) {
        this.part = part;
        this.actionSource = new MachineSource(part);
        this.ownSlot = needsSlot
                ? UpgradeInventories.forMachine(part.getPartItem().asItem(), 1, this::markForSave)
                : null;
    }

    /** The upgrade slot added for this card, for parts without upgrades of their own. */
    @Nullable
    public IUpgradeInventory getOwnSlot() {
        return ownSlot;
    }

    public boolean hasCard() {
        var card = SoulCardModule.card();
        if (card == null) {
            return false;
        }
        if (ownSlot != null) {
            return ownSlot.isInstalled(card);
        }
        return part instanceof IUpgradeableObject upgradeable && upgradeable.isUpgradedWith(card);
    }

    public int getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(int multiplier) {
        this.multiplier = normalize(multiplier);
        markForSave();
    }

    public AccelerationStatus getStatus() {
        return part.getMainNode().isActive() ? status : AccelerationStatus.OFFLINE;
    }

    public void tick() {
        status = AccelerationStatus.IDLE;
        if (!hasCard()) {
            release();
            if (credits > 0) {
                credits = 0;
                markForSave();
            }
            return;
        }
        if (!part.getMainNode().isActive() || part.getBlockEntity() == null || part.getSide() == null) {
            release();
            return;
        }

        var level = part.getLevel();
        if (level == null || level.isClientSide()) {
            return;
        }
        var pos = part.getBlockEntity().getBlockPos().relative(part.getSide());
        if (!level.isLoaded(pos)) {
            release();
            return;
        }
        var state = level.getBlockState(pos);
        if (!SoulAccelerator.canAccelerate(level, pos, state)) {
            status = AccelerationStatus.INVALID_TARGET;
            release();
            return;
        }

        if (!SoulAccelerationLocks.tryAcquire(level, pos, getLockId(level))) {
            status = AccelerationStatus.OCCUPIED;
            return;
        }
        lockedPos = pos;

        if (credits < multiplier) {
            refill();
            if (credits < multiplier) {
                status = AccelerationStatus.NO_SOULS;
                release();
                return;
            }
        }

        if (!SoulAccelerator.accelerate(level, pos, state, multiplier)) {
            status = AccelerationStatus.INVALID_TARGET;
            release();
            return;
        }

        credits -= multiplier;
        status = AccelerationStatus.ACTIVE;
        markForSave();
    }

    private void refill() {
        var grid = part.getMainNode().getGrid();
        if (grid == null || ConfigSoulSurge.SOUL_TIME <= 0) {
            return;
        }

        var inventory = grid.getStorageService().getInventory();
        if (inventory.extract(SoulKey.INSTANCE, multiplier, Actionable.SIMULATE, actionSource) < multiplier) {
            return;
        }
        var extracted = inventory.extract(SoulKey.INSTANCE, multiplier, Actionable.MODULATE, actionSource);
        if (extracted > 0) {
            credits += extracted * ConfigSoulSurge.SOUL_TIME;
            markForSave();
        }
    }

    private String getLockId(Level level) {
        return level.dimension().location() + " " + part.getBlockEntity().getBlockPos().asLong() + " "
                + part.getSide();
    }

    public void release() {
        var level = part.getBlockEntity() != null ? part.getLevel() : null;
        if (lockedPos != null && level != null && !level.isClientSide()) {
            SoulAccelerationLocks.release(level, lockedPos, getLockId(level));
            lockedPos = null;
        }
    }

    private void markForSave() {
        if (part.getHost() != null) {
            part.getHost().markForSave();
        }
    }

    private static int normalize(int multiplier) {
        return multiplier >= 1 && multiplier <= MAX_MULTIPLIER ? multiplier : 1;
    }

    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        var tag = new CompoundTag();
        tag.putInt("multiplier", multiplier);
        tag.putLong("credits", credits);
        data.put(NBT_KEY, tag);
        if (ownSlot != null) {
            ownSlot.writeToNBT(data, NBT_SLOT, registries);
        }
    }

    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        var tag = data.getCompound(NBT_KEY);
        multiplier = normalize(tag.getInt("multiplier"));
        credits = Math.max(0, tag.getLong("credits"));
        if (ownSlot != null) {
            ownSlot.readFromNBT(data, NBT_SLOT, registries);
        }
    }
}
