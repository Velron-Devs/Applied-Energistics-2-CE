/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;

import appeng.api.config.Actionable;
import appeng.api.config.Settings;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.helpers.InterfaceLogic;

/**
 * Pushes the stock of an interface into the machine, since Oritech machines never pull, and returns their results.
 */
public final class InterfaceStocking {
    private final MachinePushSource host;
    private final InterfaceLogic logic;
    private final IManagedGridNode node;
    private final IActionSource actionSource;
    private final Runnable saveChanges;
    private boolean autoReturn = AEConfig.instance().isOritechAutoReturn();

    public InterfaceStocking(MachinePushSource host, InterfaceLogic logic, IManagedGridNode node,
            IActionSource actionSource, Runnable saveChanges) {
        this.host = host;
        this.logic = logic;
        this.node = node;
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
        if (!host.isNetworkOnline()) {
            return TickRateModulation.IDLE;
        }
        var link = host.getMachineLink();
        if (link == null) {
            return TickRateModulation.IDLE;
        }
        var moved = autoReturn && returnOutputs(link);
        moved |= stockMachine(link);
        return moved ? TickRateModulation.FASTER : TickRateModulation.SLOWER;
    }

    private boolean stockMachine(OritechMachineLink link) {
        var moved = false;
        var stocked = logic.getStorage();
        var description = Component.empty();
        for (int slot = 0; slot < stocked.size(); slot++) {
            var entry = stocked.getStack(slot);
            var configured = logic.getConfig().getStack(slot);
            if (entry == null || configured == null || configured.amount() <= 0) {
                continue;
            }
            var key = entry.what();
            var matches = key.equals(configured.what())
                    || logic.getUpgrades().isInstalled(AEItems.FUZZY_CARD) && configured.what()
                            .fuzzyEquals(key, logic.getConfigManager().getSetting(Settings.FUZZY_MODE));
            if (!matches) {
                continue;
            }

            MEStorage machine;
            if (key instanceof AEFluidKey) {
                if (!link.hasFluids()) {
                    continue;
                }
                machine = new OritechFluidStorage(link.fluidStorage(), description);
            } else {
                machine = new OritechMachineStorage(link, description);
            }

            var acceptable = machine.insert(key, entry.amount(), Actionable.SIMULATE, actionSource);
            if (acceptable <= 0) {
                continue;
            }
            if (!host.hasMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer())) {
                break;
            }
            var taken = stocked.extract(slot, key, acceptable, Actionable.MODULATE);
            if (taken <= 0) {
                continue;
            }
            var inserted = machine.insert(key, taken, Actionable.MODULATE, actionSource);
            if (inserted > 0) {
                host.spendMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer());
                moved = true;
            }
            if (inserted < taken) {
                stocked.setStack(slot, new GenericStack(key, entry.amount() - inserted));
            }
        }
        return moved;
    }

    private boolean returnOutputs(OritechMachineLink link) {
        var grid = node.getGrid();
        if (grid == null) {
            return false;
        }
        return OritechOutputTransfer.sweep(link,
                (key, amount, mode) -> StorageHelper.poweredInsert(grid.getEnergyService(),
                        grid.getStorageService().getInventory(), key, amount, actionSource, mode),
                () -> host.hasMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer()),
                () -> host.spendMachineEnergy(AEConfig.instance().getOritechEnergyPerTransfer()));
    }

    public void save(CompoundTag data) {
        data.putBoolean("auto_return", autoReturn);
    }

    public void load(CompoundTag data) {
        autoReturn = data.contains("auto_return") ? data.getBoolean("auto_return")
                : AEConfig.instance().isOritechAutoReturn();
    }
}
