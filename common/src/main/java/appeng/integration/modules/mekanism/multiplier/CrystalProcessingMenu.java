/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.integration.modules.mekanism.multiplier;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.OutputSlot;

public class CrystalProcessingMenu extends PoweredMachineMenu<CrystalProcessingBlockEntity> {
    public static final MenuType<CrystalProcessingMenu> TYPE = MenuTypeBuilder
            .create(CrystalProcessingMenu::new, CrystalProcessingBlockEntity.class)
            .withMenuTitle(CrystalProcessingBlockEntity::getName)
            .build("crystal_processing_machine");

    @GuiSync(30)
    public long progress;

    public CrystalProcessingMenu(int id, Inventory playerInventory, CrystalProcessingBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }

    @Override
    protected void setupInventorySlots() {
        for (int i = 0; i < getHost().tier().columns; i++) {
            addSlot(new AppEngSlot(getHost().inputs(), i), SlotSemantics.MACHINE_INPUT);
        }
        for (int i = 0; i < getHost().tier().columns; i++) {
            addSlot(new OutputSlot(getHost().outputs(), i, null), SlotSemantics.MACHINE_OUTPUT);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            progress = getHost().packedProgress();
        }
        super.broadcastChanges();
    }
}
