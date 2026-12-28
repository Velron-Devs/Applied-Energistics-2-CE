/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.api.integrations.oritech;

import net.minecraft.network.chat.Component;

import dev.architectury.fluid.FluidStack;

import rearth.oritech.api.fluid.FluidApi;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;

/** The fluid storage of an Oritech machine. */
public final class OritechFluidStorage implements MEStorage {
    private final FluidApi.FluidStorage storage;
    private final Component description;

    public OritechFluidStorage(FluidApi.FluidStorage storage, Component description) {
        this.storage = storage;
        this.description = description;
    }

    /** Keeps the data components of the fluid. */
    static FluidStack toStack(AEFluidKey key, long amount) {
        return FluidStack.create(key.getFluid(), amount, key.toStack(1).getComponentsPatch());
    }

    static AEFluidKey toKey(FluidStack stack) {
        return AEFluidKey.of(new net.neoforged.neoforge.fluids.FluidStack(
                stack.getFluid().builtInRegistryHolder(), 1, stack.getPatch()));
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (!(what instanceof AEFluidKey fluid) || amount <= 0) {
            return 0;
        }
        var moved = storage.insert(toStack(fluid, amount), mode == Actionable.SIMULATE);
        if (moved > 0 && mode == Actionable.MODULATE) {
            storage.update();
        }
        return moved;
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        for (var stack : storage.getContent()) {
            if (!stack.isEmpty()) {
                out.add(toKey(stack), stack.getAmount());
            }
        }
    }

    @Override
    public Component getDescription() {
        return description;
    }
}
