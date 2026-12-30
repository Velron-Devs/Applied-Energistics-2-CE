/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import org.jetbrains.annotations.Nullable;

/** A block which moves resources between the network and an Oritech machine. */
public interface MachinePushSource {
    @Nullable
    OritechMachineLink getMachineLink();

    boolean spendMachineEnergy(long cost);

    boolean hasMachineEnergy(long cost);

    boolean isNetworkOnline();
}
