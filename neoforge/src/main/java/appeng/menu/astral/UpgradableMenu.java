package appeng.menu.astral;

import javax.annotation.Nullable;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import appeng.helpers.astral.MachineUpgrades;

/** Slot order: machine I/O, player, upgrades, then optional ghost markers. */
public abstract class UpgradableMenu extends AbstractContainerMenu {
    private int playerStart, upgradeStart, inputs;
    private MachineUpgrades upgrades;

    protected UpgradableMenu(MenuType<?> type, int id) {
        super(type, id);
    }

    protected final void addInventory(Inventory inventory, int x, int y, int inputSlots,
            @Nullable MachineUpgrades cards, int cardX, int cardY) {
        inputs = inputSlots;
        playerStart = slots.size();
        for (int i = 0; i < 36; i++) {
            addSlot(new Slot(inventory, (i + 9) % 36, x + i % 9 * 18, y + (i < 27 ? i / 9 * 18 : 58)) {
                @Override
                public boolean isActive() {
                    return inventoryVisible();
                }
            });
        }
        upgradeStart = slots.size();
        upgrades = cards != null ? cards : new MachineUpgrades(() -> {
        });
        for (int i = 0; i < MachineUpgrades.SLOTS; i++) {
            addSlot(new Slot(upgrades, i, cardX + i * 20, cardY) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return upgrades.canPlaceItem(getSlotIndex(), stack);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean isActive() {
                    return inventoryVisible();
                }
            });
        }
    }

    protected boolean inventoryVisible() {
        return true;
    }

    protected void machineSlotMoved(int slot) {
    }

    public final int upgradeStart() {
        return upgradeStart;
    }

    public final int speed() {
        return upgrades.speed();
    }

    public final int effectiveTicks(int ticks) {
        return Math.ceilDiv(ticks, speed());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        int end = upgradeStart + MachineUpgrades.SLOTS;
        if (index < 0 || index >= end || !stillValid(player))
            return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.isActive() || !slot.hasItem() || !slot.mayPickup(player))
            return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack before = stack.copy();
        boolean moved;
        if (index < playerStart || index >= upgradeStart) {
            moved = moveItemStackTo(stack, playerStart, upgradeStart, true);
        } else if (upgrades.canPlaceItem(0, stack)) {
            moved = moveItemStackTo(stack, upgradeStart, end, false);
        } else if (inputs > 0) {
            moved = moveItemStackTo(stack, 0, inputs, false);
        } else {
            int hotbar = playerStart + 27;
            moved = index < hotbar ? moveItemStackTo(stack, hotbar, upgradeStart, false)
                    : moveItemStackTo(stack, playerStart, hotbar, false);
        }
        if (!moved)
            return ItemStack.EMPTY;
        if (stack.isEmpty())
            slot.setByPlayer(ItemStack.EMPTY);
        else
            slot.setChanged();
        if (index < playerStart)
            machineSlotMoved(index);
        slot.onTake(player, stack);
        return before;
    }
}
