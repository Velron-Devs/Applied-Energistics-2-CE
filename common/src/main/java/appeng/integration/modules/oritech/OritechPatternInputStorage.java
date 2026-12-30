/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.core.AEConfig;

/**
 * Where a pattern provider pushes to. AE2 caches it, so the machine is looked up again for every operation, and every
 * push costs machine energy.
 */
public final class OritechPatternInputStorage implements MEStorage {
    private final Supplier<? extends MachinePushSource> source;
    private final Component description;

    public OritechPatternInputStorage(Supplier<? extends MachinePushSource> source, Component description) {
        this.source = source;
        this.description = description;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource actionSource) {
        var provider = source.get();
        var cost = AEConfig.instance().getOritechEnergyPerTransfer();
        if (provider == null || !provider.isNetworkOnline() || !provider.hasMachineEnergy(cost)) {
            return 0;
        }
        var target = target(provider, what);
        if (target == null) {
            return 0;
        }
        var accepted = target.insert(what, amount, Actionable.SIMULATE, actionSource);
        if (mode == Actionable.SIMULATE || accepted <= 0) {
            return accepted;
        }
        if (!provider.spendMachineEnergy(cost)) {
            return 0;
        }
        return target.insert(what, accepted, Actionable.MODULATE, actionSource);
    }

    @Nullable
    private MEStorage target(MachinePushSource provider, AEKey what) {
        var link = provider.getMachineLink();
        if (link == null) {
            return null;
        }
        if (what instanceof AEFluidKey) {
            return link.hasFluids() ? new OritechFluidStorage(link.fluidStorage(), description) : null;
        }
        return new OritechMachineStorage(link, description);
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        var provider = source.get();
        if (provider == null || !provider.isNetworkOnline()) {
            return;
        }
        var link = provider.getMachineLink();
        if (link != null) {
            new OritechMachineStorage(link, description).getAvailableStacks(out);
        }
    }

    @Override
    public Component getDescription() {
        return description;
    }
}
