package appeng.integration.modules.occultism.machine;

/**
 * What the config of Occultism says about a spirit that works.
 *
 * @param tier       For recipes that need a strong spirit
 * @param time       A factor for the time of a recipe, or the ticks per trade
 * @param output     A factor for the results
 * @param operations How many items it processes at once
 */
public record SpiritSettings(int tier, double time, double output, int operations) {
}
