package appeng.platform;

/**
 * What each loader looks up in a block: a BlockCapability on NeoForge, a BlockApiLookup on Fabric. Neither has this
 * name, so common/ can pass one on, but not name its type.
 */
public interface BlockLookup<T, C> {
}
