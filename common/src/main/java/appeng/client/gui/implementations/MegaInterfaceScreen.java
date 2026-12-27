package appeng.client.gui.implementations;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.style.ScreenStyle;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.InterfaceMenu;

/**
 * Each row of configured stacks sits right above its row of storage. A style can only lay out the slots of a semantic
 * as one grid, so the second row of each grid is moved down here.
 */
public class MegaInterfaceScreen extends InterfaceScreen<InterfaceMenu> {
    private static final int SLOTS_PER_ROW = 9;
    private static final int SECOND_PAIR_OFFSET = 38;

    public MegaInterfaceScreen(InterfaceMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
    }

    @Override
    protected void init() {
        super.init();
        moveSecondRow(SlotSemantics.CONFIG);
        moveSecondRow(SlotSemantics.STORAGE);
    }

    private void moveSecondRow(SlotSemantic semantic) {
        var slots = menu.getSlots(semantic);
        for (int i = SLOTS_PER_ROW; i < slots.size(); i++) {
            slots.get(i).y += SECOND_PAIR_OFFSET;
        }
    }
}
