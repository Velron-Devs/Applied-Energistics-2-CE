package appeng.resourcecells.compat;

import appeng.api.config.Actionable;
import appeng.api.networking.IManagedGridNode;
import appeng.core.AEConfig;

/**
 * Turns source into power for the network.
 */
record SourcePower(IManagedGridNode node) implements SourceSink {
    @Override
    public int receiveSource(int source, boolean simulate) {
        var grid = node.getGrid();
        var energyPerSource = AEConfig.instance().getSourceAcceptorEnergy();
        if (source <= 0 || grid == null || energyPerSource <= 0) {
            return 0;
        }
        var energy = grid.getEnergyService();
        // Never takes source that it can't fully use
        var accepted = (int) Math.min(source, energy.getEnergyDemand(source * energyPerSource) / energyPerSource);
        if (accepted > 0 && !simulate) {
            energy.injectPower(accepted * energyPerSource, Actionable.MODULATE);
        }
        return accepted;
    }
}
