package appeng.core;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

/**
 * Whether the extra machines exist. This decides what gets registered, so it is in a file of its own that is read
 * before that: config/ae2-machines-startup.toml. It needs a restart, and servers and their players the same value.
 */
public final class MachinesConfig {
    private static final ModConfigSpec.BooleanValue ENABLED;
    private static final ModConfigSpec SPEC;

    static {
        var builder = new ModConfigSpec.Builder();
        ENABLED = builder
                .comment("Adds the extra machines: enchanting table, fishing machine, brewing machine and container",
                        "protection. Requires a restart. Clients and servers must match.")
                .define("enableExtraMachines", false);
        SPEC = builder.build();
    }

    private MachinesConfig() {
    }

    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.STARTUP, SPEC, "ae2-machines-startup.toml");
    }

    public static boolean enabled() {
        return DatagenModLoader.isRunningDataGen() || Boolean.getBoolean("appeng.extraMachines") || ENABLED.get();
    }
}
