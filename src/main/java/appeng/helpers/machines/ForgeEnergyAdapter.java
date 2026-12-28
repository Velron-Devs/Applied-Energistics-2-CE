package appeng.helpers.machines;

import net.neoforged.neoforge.energy.IEnergyStorage;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnit;
import appeng.api.networking.energy.IAEPowerStorage;

/** Lets FE cables charge the private AE buffer of a machine. Energy cannot be taken out again. */
public final class ForgeEnergyAdapter implements IEnergyStorage {
    private final IAEPowerStorage buffer;

    public ForgeEnergyAdapter(IAEPowerStorage buffer) {
        this.buffer = buffer;
    }

    @Override
    public int receiveEnergy(int amount, boolean simulate) {
        if (amount <= 0) {
            return 0;
        }
        double offered = PowerUnit.FE.convertTo(PowerUnit.AE, amount);
        double rejected = buffer.injectAEPower(offered, Actionable.SIMULATE);
        int accepted = (int) Math.min(amount,
                Math.floor(PowerUnit.AE.convertTo(PowerUnit.FE, offered - rejected)));
        if (!simulate && accepted > 0) {
            buffer.injectAEPower(PowerUnit.FE.convertTo(PowerUnit.AE, accepted), Actionable.MODULATE);
        }
        return accepted;
    }

    @Override
    public int extractEnergy(int amount, boolean simulate) {
        return 0;
    }

    @Override
    public int getEnergyStored() {
        return toFe(buffer.getAECurrentPower());
    }

    @Override
    public int getMaxEnergyStored() {
        return toFe(buffer.getAEMaxPower());
    }

    private static int toFe(double ae) {
        return (int) Math.min(Integer.MAX_VALUE, PowerUnit.AE.convertTo(PowerUnit.FE, ae));
    }

    @Override
    public boolean canExtract() {
        return false;
    }

    @Override
    public boolean canReceive() {
        return buffer.extractAEPower(0, Actionable.SIMULATE, PowerMultiplier.ONE) == 0;
    }
}
