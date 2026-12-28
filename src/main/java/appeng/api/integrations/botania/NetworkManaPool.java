package appeng.api.integrations.botania;

/**
 * A mana pool that shows the mana of an ME network instead of holding its own. Buses must not treat it as storage, or
 * the network would count its own mana again.
 */
public interface NetworkManaPool {
}
