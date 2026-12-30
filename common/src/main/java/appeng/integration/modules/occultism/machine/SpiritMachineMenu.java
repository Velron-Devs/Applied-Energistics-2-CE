package appeng.integration.modules.occultism.machine;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.OutputSlot;

public class SpiritMachineMenu extends UpgradeableMenu<SpiritMachineBlockEntity> {
    public static final MenuType<SpiritMachineMenu> TYPE = MenuTypeBuilder
            .create(SpiritMachineMenu::new, SpiritMachineBlockEntity.class)
            .build("spirit_machine");

    private static final String ACTION_SET_ENABLED = "setEnabled";
    private static final String ACTION_SET_OUTPUT = "setOutput";

    @GuiSync(20)
    public boolean enabled = true;
    @GuiSync(21)
    public SpiritMachineBlockEntity.Output output = SpiritMachineBlockEntity.Output.MACHINES;
    @GuiSync(22)
    public SpiritMachineBlockEntity.Status status = SpiritMachineBlockEntity.Status.IDLE;
    @GuiSync(23)
    public int workTicks;
    @GuiSync(24)
    public int workTotal;
    @GuiSync(25)
    public int itemsPerOperation;
    @GuiSync(26)
    public int ticksPerOperation;
    @GuiSync(27)
    public long processed;

    public SpiritMachineMenu(MenuType<SpiritMachineMenu> type, int id, Inventory playerInventory,
            SpiritMachineBlockEntity host) {
        super(type, id, playerInventory, host);
        registerClientAction(ACTION_SET_ENABLED, Boolean.class, this::setEnabled);
        registerClientAction(ACTION_SET_OUTPUT, SpiritMachineBlockEntity.Output.class, this::setOutput);
    }

    @Override
    protected void setupConfig() {
        var filter = getHost().getConfig().createMenuWrapper();
        for (var i = 0; i < filter.size(); i++) {
            addSlot(new FakeSlot(filter, i), SlotSemantics.CONFIG);
        }
        for (var i = 0; i < SpiritMachineBlockEntity.SLOTS; i++) {
            addSlot(new AppEngSlot(getHost().getInput(), i), SlotSemantics.MACHINE_INPUT);
        }
        for (var i = 0; i < SpiritMachineBlockEntity.SLOTS; i++) {
            addSlot(new OutputSlot(getHost().getOutput(), i, null), SlotSemantics.MACHINE_OUTPUT);
        }
    }

    public void setEnabled(boolean enabled) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_ENABLED, enabled);
        } else {
            getHost().setEnabled(enabled);
        }
    }

    public void setOutput(SpiritMachineBlockEntity.Output output) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_OUTPUT, output);
        } else if (output != null) {
            getHost().setOutputMode(output);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var machine = getHost();
            enabled = machine.isEnabled();
            output = machine.getOutputMode();
            status = machine.getStatus();
            workTicks = machine.getWorkTicks();
            workTotal = machine.getWorkTotal();
            itemsPerOperation = machine.getItemsPerOperation();
            ticksPerOperation = machine.getTicksPerOperation();
            processed = machine.getProcessed();
        }
        super.broadcastChanges();
    }
}
