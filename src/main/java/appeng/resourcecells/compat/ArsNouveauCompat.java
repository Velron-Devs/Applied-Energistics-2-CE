package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;

/**
 * Only load this class if Ars Nouveau is installed.
 */
public final class ArsNouveauCompat {
    private ArsNouveauCompat() {
    }

    public static void init() {
        SingleResourceStrategy.register(ResourceType.SOURCE, CapabilityRegistry.SOURCE_CAPABILITY,
                SourceFacade::new);
    }

    private static class SourceFacade extends SingleResourceFacade {
        private final ISourceCap source;

        SourceFacade(ISourceCap source) {
            super(ResourceType.SOURCE);
            this.source = source;
        }

        @Override
        protected long getStored() {
            return source.getSource();
        }

        @Override
        protected boolean canExtractAny() {
            return source.canExtract();
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            return source.receiveSource(amount, simulate);
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            return source.extractSource(amount, simulate);
        }
    }
}
