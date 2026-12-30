/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.integration.modules.oritech;

import net.minecraft.network.chat.Component;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;

/** Inserts items into the input slots of an Oritech machine only. */
public final class OritechMachineStorage implements MEStorage {
    private final OritechMachineLink link;
    private final Component description;

    public OritechMachineStorage(OritechMachineLink link, Component description) {
        this.link = link;
        this.description = description;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (!(what instanceof AEItemKey itemKey) || amount <= 0 || !link.hasInputs()) {
            return 0;
        }

        var inventory = link.inventory();
        long inserted = 0;
        for (var slot : link.inputSlots()) {
            if (inserted >= amount) {
                break;
            }
            var want = (int) Math.min(amount - inserted, Math.max(1, inventory.getSlotLimit(slot)));
            inserted += inventory.insertToSlot(itemKey.toStack(want), slot, mode == Actionable.SIMULATE);
        }

        if (inserted > 0 && mode == Actionable.MODULATE) {
            inventory.update();
        }
        return inserted;
    }

    /** Lists the content of the input slots, which the blocking mode of providers needs. Nothing can be extracted. */
    @Override
    public void getAvailableStacks(KeyCounter out) {
        for (var slot : link.inputSlots()) {
            var stack = link.inventory().getStackInSlot(slot);
            if (!stack.isEmpty()) {
                out.add(AEItemKey.of(stack), stack.getCount());
            }
        }
    }

    @Override
    public Component getDescription() {
        return description;
    }
}
