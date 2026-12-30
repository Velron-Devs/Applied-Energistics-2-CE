package appeng.init.client.astral;

import net.neoforged.bus.api.IEventBus;

import appeng.client.render.astral.MELumenFilamentEffects;

/**
 * Client only registrations.
 */
public final class AstralClient {
    private AstralClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.register(LumenClient.class);
        modBus.register(MELumenFilamentEffects.class);
        modBus.register(MEResonatingWandClient.class);
    }
}
