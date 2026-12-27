package appeng.parts.p2p;

import appeng.api.parts.IPartItem;

public abstract class CapabilityP2PTunnelPart<P extends CapabilityP2PTunnelPart<P, T>, T> extends P2PTunnelPart<P> {
    protected CapabilityP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem);
    }
}
