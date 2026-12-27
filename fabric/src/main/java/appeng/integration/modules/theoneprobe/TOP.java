package appeng.integration.modules.theoneprobe;

import mcjty.theoneprobe.api.ITheOneProbe;
import mcjty.theoneprobe.api.TheOneProbePlugin;

/**
 * FABRIC: The One Probe looks for the "theoneprobe" entrypoint, instead of NeoForge's messages between mods.
 */
public class TOP implements TheOneProbePlugin {
    @Override
    public void register(ITheOneProbe probe) {
        new TheOneProbeModule().apply(probe);
    }
}
