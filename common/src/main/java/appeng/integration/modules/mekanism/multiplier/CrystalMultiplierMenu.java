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

public class CrystalMultiplierMenu extends PoweredMachineMenu<CrystalMultiplierBlockEntity> {
    public static final MenuType<CrystalMultiplierMenu> TYPE = MenuTypeBuilder
            .create(CrystalMultiplierMenu::new, CrystalMultiplierBlockEntity.class)
            .withMenuTitle(CrystalMultiplierBlockEntity::getName)
            .build("crystal_multiplier");

    @GuiSync(30)
    public int lanes;
    @GuiSync(31)
    public int progress;
    @GuiSync(32)
    public int crystalsPerLane;

    public CrystalMultiplierMenu(int id, Inventory playerInventory, CrystalMultiplierBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }

    @Override
    protected void setupInventorySlots() {
        for (int i = 0; i < getHost().tier().seedSlots; i++) {
            addSlot(new AppEngSlot(getHost().inputs(), i), SlotSemantics.MACHINE_INPUT);
        }
        for (int i = 0; i < getHost().tier().outputSlots; i++) {
            addSlot(new OutputSlot(getHost().outputs(), i, null), SlotSemantics.MACHINE_OUTPUT);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            lanes = getHost().lanes();
            progress = getHost().progressPercent();
            crystalsPerLane = getHost().crystalsPerLane();
        }
        super.broadcastChanges();
    }
}
