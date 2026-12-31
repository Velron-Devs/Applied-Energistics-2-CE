package appeng.parts.p2p;

import net.minecraft.core.Direction;

import appeng.api.parts.IPartItem;
import appeng.platform.BlockLookup;

public abstract class CapabilityP2PTunnelPart<P extends CapabilityP2PTunnelPart<P, T>, T> extends P2PTunnelPart<P> {
    protected T inputHandler;
    protected T outputHandler;
    protected T emptyHandler;

    protected CapabilityP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem);
    }

    public CapabilityP2PTunnelPart(IPartItem<?> partItem, BlockLookup<T, Direction> capability) {
        super(partItem);
    }

    public T getExposedApi() {
        throw new AssertionError();
    }

    protected final CapabilityGuard getAdjacentCapability() {
        throw new AssertionError();
    }

    protected final CapabilityGuard getInputCapability() {
        throw new AssertionError();
    }

    protected class CapabilityGuard implements AutoCloseable {
        public T get() {
            throw new AssertionError();
        }

        @Override
        public void close() {
        }
    }
}
