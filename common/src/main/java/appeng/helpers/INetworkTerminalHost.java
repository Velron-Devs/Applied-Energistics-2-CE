package appeng.helpers;

import org.jetbrains.annotations.Nullable;

import appeng.api.networking.IGridNode;
import appeng.api.storage.ILinkStatus;

/**
 * Host of a terminal that manages devices of a network, either a terminal part or its wireless version.
 */
public interface INetworkTerminalHost {
    @Nullable
    IGridNode getGridNode();

    ILinkStatus getLinkStatus();
}
