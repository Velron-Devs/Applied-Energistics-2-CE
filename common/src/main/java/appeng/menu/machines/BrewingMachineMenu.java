package appeng.menu.machines;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.machines.BrewingMachineBlockEntity;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.OutputSlot;

public class BrewingMachineMenu extends ExportingMachineMenu<BrewingMachineBlockEntity> {
    public static final MenuType<BrewingMachineMenu> TYPE = MenuTypeBuilder
            .create(BrewingMachineMenu::new, BrewingMachineBlockEntity.class)
            .build("ae_brewing");

    public BrewingMachineMenu(int id, Inventory playerInventory, BrewingMachineBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        for (var i = 0; i < host.getInput().size(); i++) {
            addSlot(new AppEngSlot(host.getInput(), i), SlotSemantics.MACHINE_INPUT);
        }
        for (var i = 0; i < host.getOutput().size(); i++) {
            addSlot(new OutputSlot(host.getOutput(), i, null), SlotSemantics.MACHINE_OUTPUT);
        }
    }

    @Override
    protected int getMachineProgress() {
        return getHost().getProgress();
    }

    @Override
    protected int getMachineDuration() {
        return getHost().getDuration();
    }
}
