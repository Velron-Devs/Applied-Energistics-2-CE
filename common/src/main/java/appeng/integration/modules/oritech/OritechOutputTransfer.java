/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import java.util.List;
import java.util.function.BooleanSupplier;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;

/** Moves the item and fluid results of a machine, paying machine energy for every stack. */
public final class OritechOutputTransfer {
    @FunctionalInterface
    public interface Insert {
        long insert(AEKey key, long amount, Actionable mode);
    }

    private OritechOutputTransfer() {
    }

    /** @return true when anything was moved */
    public static boolean sweep(OritechMachineLink link, Insert target, BooleanSupplier hasEnergy,
            Runnable spendEnergy) {
        var moved = false;
        var inventory = link.inventory();
        for (var slot : link.outputSlots()) {
            var stack = inventory.getStackInSlot(slot).copy();
            if (stack.isEmpty()) {
                continue;
            }
            var key = AEItemKey.of(stack);
            var accepted = target.insert(key, stack.getCount(), Actionable.SIMULATE);
            if (accepted <= 0) {
                continue;
            }
            if (!hasEnergy.getAsBoolean()) {
                return moved;
            }
            var taken = inventory.extractFromSlot(key.toStack((int) accepted), slot, false);
            if (taken <= 0) {
                continue;
            }
            var stored = target.insert(key, taken, Actionable.MODULATE);
            if (stored < taken) {
                // Put back what is left of the extracted amount
                inventory.setStackInSlot(slot, stack.copyWithCount(stack.getCount() - (int) stored));
            }
            inventory.update();
            if (stored > 0) {
                spendEnergy.run();
                moved = true;
            }
        }

        for (var fluids : link.fluidOutputs()) {
            if (!fluids.supportsExtraction()) {
                continue;
            }
            for (var stack : List.copyOf(fluids.getContent())) {
                if (stack.isEmpty()) {
                    continue;
                }
                var key = OritechFluidStorage.toKey(stack);
                var accepted = target.insert(key, stack.getAmount(), Actionable.SIMULATE);
                if (accepted <= 0) {
                    continue;
                }
                if (!hasEnergy.getAsBoolean()) {
                    return moved;
                }
                // Extract first, so that the network never gets more than the tank gave up
                var taken = fluids.extract(OritechFluidStorage.toStack(key, accepted), false);
                if (taken <= 0) {
                    continue;
                }
                var stored = target.insert(key, taken, Actionable.MODULATE);
                if (stored < taken) {
                    fluids.insert(OritechFluidStorage.toStack(key, taken - stored), false);
                }
                fluids.update();
                if (stored > 0) {
                    spendEnergy.run();
                    moved = true;
                }
            }
        }
        return moved;
    }
}
