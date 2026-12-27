package appeng.parts.p2p;

import java.util.List;
import java.util.function.ToIntFunction;

import com.google.common.primitives.Ints;
import com.hollingsworth.arsnouveau.api.source.ISourceCap;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;
import appeng.resourcecells.ResourceType;

/**
 * Carries source: what is put into the input goes to the outputs, and what is taken from an output comes from the
 * input.
 * <p>
 * The idea and texture are from Ars Énergistique (LGPL-3.0, 62832).
 */
public class SourceP2PTunnelPart extends CapabilityP2PTunnelPart<SourceP2PTunnelPart, ISourceCap> {
    private static final P2PModels MODELS = new P2PModels(AppEng.makeId("part/p2p/p2p_tunnel_source"));

    public SourceP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem, CapabilityRegistry.SOURCE_CAPABILITY);
        inputHandler = new InputHandler();
        outputHandler = new OutputHandler();
        emptyHandler = new EmptyHandler();
    }

    @PartModels
    public static List<IPartModel> getModels() {
        return MODELS.getModels();
    }

    @Override
    public IPartModel getStaticModels() {
        return MODELS.getModel(this.isPowered(), this.isActive());
    }

    private class InputHandler extends EmptyHandler {
        private int sum(ToIntFunction<ISourceCap> value) {
            long total = 0;
            for (var output : getOutputs()) {
                try (var guard = output.getAdjacentCapability()) {
                    total += value.applyAsInt(guard.get());
                }
            }
            return Ints.saturatedCast(total);
        }

        @Override
        public boolean canAcceptSource(int source) {
            return receiveSource(source, true) > 0;
        }

        @Override
        public int getMaxReceive() {
            return sum(ISourceCap::getMaxReceive);
        }

        @Override
        public int getSource() {
            return sum(ISourceCap::getSource);
        }

        @Override
        public int getSourceCapacity() {
            return sum(ISourceCap::getSourceCapacity);
        }

        @Override
        public int receiveSource(int source, boolean simulate) {
            var outputs = getOutputs();
            int total = 0;
            int remaining = outputs.size();
            for (var output : outputs) {
                // What does not fit is shared among the remaining ones
                int share = Math.ceilDiv(source - total, remaining--);
                try (var guard = output.getAdjacentCapability()) {
                    total += share > 0 ? guard.get().receiveSource(share, simulate) : 0;
                }
            }
            if (!simulate && total > 0) {
                deductTransportCost(total, ResourceType.SOURCE.keyType());
            }
            return total;
        }
    }

    private class OutputHandler extends EmptyHandler {
        @Override
        public boolean canProvideSource(int source) {
            return extractSource(source, true) > 0;
        }

        @Override
        public int getMaxExtract() {
            try (var input = getInputCapability()) {
                return input.get().getMaxExtract();
            }
        }

        @Override
        public int getSource() {
            try (var input = getInputCapability()) {
                return input.get().getSource();
            }
        }

        @Override
        public int getSourceCapacity() {
            try (var input = getInputCapability()) {
                return input.get().getSourceCapacity();
            }
        }

        @Override
        public int extractSource(int source, boolean simulate) {
            try (var input = getInputCapability()) {
                var extracted = input.get().extractSource(source, simulate);
                if (!simulate && extracted > 0) {
                    deductTransportCost(extracted, ResourceType.SOURCE.keyType());
                }
                return extracted;
            }
        }
    }

    private static class EmptyHandler implements ISourceCap {
        @Override
        public boolean canAcceptSource(int source) {
            return false;
        }

        @Override
        public boolean canProvideSource(int source) {
            return false;
        }

        @Override
        public int getMaxExtract() {
            return 0;
        }

        @Override
        public int getMaxReceive() {
            return 0;
        }

        @Override
        public int getSource() {
            return 0;
        }

        @Override
        public int getSourceCapacity() {
            return 0;
        }

        @Override
        public void setSource(int source) {
        }

        @Override
        public void setMaxSource(int max) {
        }

        @Override
        public int receiveSource(int source, boolean simulate) {
            return 0;
        }

        @Override
        public int extractSource(int source, boolean simulate) {
            return 0;
        }
    }
}
