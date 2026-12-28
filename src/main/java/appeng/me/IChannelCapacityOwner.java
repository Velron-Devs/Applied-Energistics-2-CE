package appeng.me;

/**
 * Implemented by grid node owners whose channel capacity differs from the default one of normal (8) and dense (32)
 * nodes. The value is enforced by pathfinding.
 */
public interface IChannelCapacityOwner {
    /**
     * @return The number of channels this node can carry before the multiplier of the current
     *         {@link appeng.api.networking.pathing.ChannelMode} is applied.
     */
    int getBaseChannelCapacity();
}
