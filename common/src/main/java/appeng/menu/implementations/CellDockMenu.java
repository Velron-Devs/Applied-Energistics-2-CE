package appeng.menu.implementations;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.parts.storage.CellDockPart;

/**
 * @see appeng.client.gui.implementations.CellDockScreen
 */
public class CellDockMenu extends AEBaseMenu {
    public static final MenuType<CellDockMenu> TYPE = MenuTypeBuilder
            .create(CellDockMenu::new, CellDockPart.class)
            .build("cell_dock");

    public CellDockMenu(int id, Inventory playerInventory, CellDockPart dock) {
        super(TYPE, id, playerInventory, dock);
        addSlot(new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.STORAGE_CELLS, dock.getCellSlot(), 0),
                SlotSemantics.STORAGE_CELL);
        createPlayerInventorySlots(playerInventory);
    }
}
