/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.OutputSlot;

public class CrystalCraftingMenu extends AEBaseMenu {
    public static final MenuType<CrystalCraftingMenu> TYPE = MenuTypeBuilder
            .create(CrystalCraftingMenu::new, CrystalCraftingBlockEntity.class)
            .withMenuTitle(CrystalCraftingBlockEntity::getName)
            .build("crystal_crafting_machine");

    private static final String TOGGLE_LOCK = "toggleLock";
    private static final String TOGGLE_INPUT = "toggleAutoInput";
    private static final String CYCLE_LIMIT = "cycleSlotLimit";

    private final CrystalCraftingBlockEntity host;

    @GuiSync(20)
    public boolean locked;
    @GuiSync(21)
    public boolean autoInput;
    @GuiSync(22)
    public int slotLimit = 64;

    public CrystalCraftingMenu(int id, Inventory playerInventory, CrystalCraftingBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        this.host = host;
        for (int i = 0; i < CrystalCraftingBlockEntity.GRID_SIZE; i++) {
            addSlot(new AppEngSlot(host.grid(), i), SlotSemantics.MACHINE_CRAFTING_GRID);
        }
        addSlot(new OutputSlot(host.output(), 0, null), SlotSemantics.MACHINE_OUTPUT);
        createPlayerInventorySlots(playerInventory);
        registerClientAction(TOGGLE_LOCK, this::toggleLock);
        registerClientAction(TOGGLE_INPUT, this::toggleAutoInput);
        registerClientAction(CYCLE_LIMIT, this::cycleSlotLimit);
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            locked = host.isLocked();
            autoInput = host.isAutoInput();
            slotLimit = host.slotLimit();
        }
        super.broadcastChanges();
    }

    public void toggleLock() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_LOCK);
        } else {
            host.toggleLocked();
        }
    }

    public void toggleAutoInput() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_INPUT);
        } else {
            host.toggleAutoInput();
        }
    }

    public void cycleSlotLimit() {
        if (isClientSide()) {
            sendClientAction(CYCLE_LIMIT);
        } else {
            host.cycleSlotLimit();
        }
    }
}
