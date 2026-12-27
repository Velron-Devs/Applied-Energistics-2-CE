package appeng.parts.networking;

import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnit;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.util.AECableType;
import appeng.blockentity.powersink.IExternalPowerSink;
import appeng.parts.AEBasePart;

public class EnergyAcceptorPart extends AEBasePart implements IExternalPowerSink {
    public EnergyAcceptorPart(IPartItem<?> partItem) {
        super(partItem);
    }

    public void getBoxes(IPartCollisionHelper bch) {
    }

    public float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public final double getExternalPowerDemand(PowerUnit externalUnit, double maxPowerRequired) {
        throw new AssertionError();
    }

    public final double injectExternalPower(PowerUnit input, double amt, Actionable mode) {
        throw new AssertionError();
    }

    public final double injectAEPower(double amt, Actionable mode) {
        throw new AssertionError();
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
}
