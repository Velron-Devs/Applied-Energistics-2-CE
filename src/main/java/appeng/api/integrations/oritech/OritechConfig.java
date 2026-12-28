/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.api.integrations.oritech;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Settings of the ME blocks for Oritech machines. */
public final class OritechConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.DoubleValue DOCK_IDLE_POWER = BUILDER
            .comment("AE/t drawn by an ME Dock.")
            .defineInRange("power.dockIdleDraw", 1.0, 0.0, 1024.0);
    private static final ModConfigSpec.DoubleValue ADDON_IDLE_POWER = BUILDER
            .comment("AE/t drawn by every ME addon and ME core.")
            .defineInRange("power.addonIdleDraw", 2.0, 0.0, 1024.0);
    private static final ModConfigSpec.LongValue RF_PER_TRANSFER = BUILDER
            .comment("Energy taken from the machine for every stack moved in or out, 0 to make transfers free.")
            .defineInRange("power.rfPerTransfer", 20L, 0L, Long.MAX_VALUE);
    private static final ModConfigSpec.BooleanValue AUTO_RETURN = BUILDER
            .comment("Whether newly placed providers and interfaces move machine results back into the network.",
                    "Can be toggled per block in its screen.")
            .define("behaviour.autoReturnOutputs", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private OritechConfig() {
    }

    public static double dockIdlePower() {
        return DOCK_IDLE_POWER.get();
    }

    public static double addonIdlePower() {
        return ADDON_IDLE_POWER.get();
    }

    public static long rfPerTransfer() {
        return RF_PER_TRANSFER.get();
    }

    public static boolean autoReturnByDefault() {
        // Block entities can be created before the config is loaded
        return !SPEC.isLoaded() || AUTO_RETURN.get();
    }
}
