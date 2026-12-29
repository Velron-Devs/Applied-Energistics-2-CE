package appeng.core;

import net.fabricmc.loader.api.FabricLoader;

import appeng.platform.config.ModConfigSpec;

/**
 * Whether the extra machines exist. This decides what gets registered, so it is in a file of its own that is read
 * before that: config/ae2-machines-startup.toml. It needs a restart, and servers and their players the same value.
 */
public final class MachinesConfig {
    private static final ModConfigSpec.BooleanValue ENABLED;

    static {
        var builder = new ModConfigSpec.Builder();
        ENABLED = builder
                .comment("Adds the extra machines: enchanting table, fishing machine, brewing machine and container "
                        + "protection. Requires a restart. Clients and servers must match.")
                .define("enableExtraMachines", false);
        builder.build().load(FabricLoader.getInstance().getConfigDir().resolve("ae2-machines-startup.toml"));
    }

    private MachinesConfig() {
    }

    public static boolean enabled() {
        return Boolean.getBoolean("appeng.extraMachines") || ENABLED.get();
    }
}
