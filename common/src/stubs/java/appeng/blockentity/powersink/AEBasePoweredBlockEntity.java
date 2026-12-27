package appeng.blockentity.powersink;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnit;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.api.networking.events.GridPowerStorageStateChanged.PowerEventType;
import appeng.blockentity.AEBaseInvBlockEntity;

public abstract class AEBasePoweredBlockEntity extends AEBaseInvBlockEntity
        implements IAEPowerStorage, IExternalPowerSink {
    public AEBasePoweredBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    protected final Set<Direction> getPowerSides() {
        throw new AssertionError();
    }

    protected void setPowerSides(Set<Direction> sides) {
    }

    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
    }

    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
    }

    public final double getExternalPowerDemand(PowerUnit externalUnit, double maxPowerRequired) {
        throw new AssertionError();
    }

    protected double getFunnelPowerDemand(double maxRequired) {
        throw new AssertionError();
    }

    public final double injectExternalPower(PowerUnit input, double amt, Actionable mode) {
        throw new AssertionError();
    }

    protected double funnelPowerIntoStorage(double power, Actionable mode) {
        throw new AssertionError();
    }

    public final double injectAEPower(double amt, Actionable mode) {
        throw new AssertionError();
    }

    protected void emitPowerStateEvent(PowerEventType x) {
    }

    public final double getAEMaxPower() {
        throw new AssertionError();
    }

    public final double getAECurrentPower() {
        throw new AssertionError();
    }

    public final boolean isAEPublicPowerStorage() {
        throw new AssertionError();
    }

    public final AccessRestriction getPowerFlow() {
        throw new AssertionError();
    }

    public final double extractAEPower(double amt, Actionable mode, PowerMultiplier multiplier) {
        throw new AssertionError();
    }

    protected double extractAEPower(double amt, Actionable mode) {
        throw new AssertionError();
    }

    public double getInternalCurrentPower() {
        throw new AssertionError();
    }

    public void setInternalCurrentPower(double internalCurrentPower) {
    }

    public double getInternalMaxPower() {
        throw new AssertionError();
    }

    public void setInternalMaxPower(double internalMaxPower) {
    }

    public void setInternalPublicPowerStorage(boolean internalPublicPowerStorage) {
    }

}
