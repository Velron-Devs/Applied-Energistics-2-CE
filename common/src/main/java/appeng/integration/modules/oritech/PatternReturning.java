/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import net.minecraft.nbt.CompoundTag;

import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.AEConfig;
import appeng.helpers.patternprovider.PatternProviderLogic;

/** Moves the results of the machine into the return inventory of a pattern provider. */
public final class PatternReturning {
    private final MachinePushSource host;
    private final PatternProviderLogic logic;
    private final IActionSource actionSource;
    private final Runnable saveChanges;
    private boolean autoReturn = AEConfig.instance().isOritechAutoReturn();

    public PatternReturning(MachinePushSource host, PatternProviderLogic logic, IActionSource actionSource,
            Runnable saveChanges) {
        this.host = host;
        this.logic = logic;
        this.actionSource = actionSource;
        this.saveChanges = saveChanges;
    }

    public boolean isAutoReturn() {
        return autoReturn;
    }

    public void toggleAutoReturn() {
        autoReturn = !autoReturn;
        saveChanges.run();
    }

    public TickRateModulation tick() {
        if (!autoReturn || !host.isNetworkOnline()) {
            return TickRateModulation.IDLE;
        }
        var link = host.getMachineLink();
        if (link == null) {
            return TickRateModulation.IDLE;
        }
        var returns = logic.getReturnInv();
        var moved = OritechOutputTransfer.sweep(link,
                (key, amount, mode) -> returns.insert(key, amount, mode, actionSource),
                () -> host.hasMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer()),
                () -> host.spendMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer()));
        return moved ? TickRateModulation.FASTER : TickRateModulation.SLOWER;
    }

    public void save(CompoundTag data) {
        data.putBoolean("auto_return", autoReturn);
    }

    public void load(CompoundTag data) {
        autoReturn = data.contains("auto_return") ? data.getBoolean("auto_return")
                : AEConfig.instance().isOritechAutoReturn();
    }
}
