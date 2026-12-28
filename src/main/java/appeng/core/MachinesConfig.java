package appeng.core;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * A startup config, since it decides what gets registered: config/ae2-machines-startup.toml. Changes need a restart, and
 * clients and servers need the same value.
 */
public final class MachinesConfig {
    private static final ModConfigSpec.BooleanValue ENABLED;
    private static final ModConfigSpec SPEC;

    static {
        var builder = new ModConfigSpec.Builder();
        ENABLED = builder
                .comment("Adds the extra machines: enchanting table, fishing machine, brewing machine, container",
                        "protection and the parallel inscribers. Requires a restart. Clients and servers must match.")
                .define("enableExtraMachines", false);
        SPEC = builder.build();
    }

    private MachinesConfig() {
    }

    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.STARTUP, SPEC, "ae2-machines-startup.toml");
    }

    public static boolean enabled() {
        return ENABLED.get();
    }
}
