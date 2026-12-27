package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;

/**
 * Something that only takes source.
 */
interface SourceSink extends ISourceCap {
    @Override
    default boolean canAcceptSource(int source) {
        return receiveSource(source, true) > 0;
    }

    @Override
    default boolean canProvideSource(int source) {
        return false;
    }

    @Override
    default int getMaxExtract() {
        return 0;
    }

    @Override
    default int getMaxReceive() {
        return getSourceCapacity();
    }

    @Override
    default int getSource() {
        return 0;
    }

    @Override
    default int getSourceCapacity() {
        return receiveSource(Integer.MAX_VALUE, true);
    }

    @Override
    default int extractSource(int source, boolean simulate) {
        return 0;
    }

    @Override
    default void setSource(int source) {
    }

    @Override
    default void setMaxSource(int max) {
    }
}
