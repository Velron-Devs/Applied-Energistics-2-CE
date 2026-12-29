package appeng.menu.machines;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.machines.FishingMachineBlockEntity;
import appeng.helpers.machines.FishingLoot;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.OutputSlot;

public class FishingMachineMenu extends ExportingMachineMenu<FishingMachineBlockEntity> {
    private static final String SET_MODE = "fishingSetMode";
    private static final String TOGGLE_UNSTACKABLE = "fishingToggleUnstackable";

    public static final MenuType<FishingMachineMenu> TYPE = MenuTypeBuilder
            .create(FishingMachineMenu::new, FishingMachineBlockEntity.class)
            .build("ae_fish");

    @GuiSync(30)
    public FishingLoot.Mode mode = FishingLoot.Mode.ALL;
    @GuiSync(31)
    public boolean skipUnstackable;

    public FishingMachineMenu(int id, Inventory playerInventory, FishingMachineBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        addSlot(new AppEngSlot(host.getRod(), 0), SlotSemantics.MACHINE_INPUT);
        for (var i = 0; i < host.getOutput().size(); i++) {
            addSlot(new OutputSlot(host.getOutput(), i, null), SlotSemantics.MACHINE_OUTPUT);
        }
        registerClientAction(SET_MODE, FishingLoot.Mode.class, this::setMode);
        registerClientAction(TOGGLE_UNSTACKABLE, this::toggleUnstackable);
    }

    public void setMode(FishingLoot.Mode mode) {
        if (isClientSide()) {
            sendClientAction(SET_MODE, mode);
        } else if (mode != null) {
            getHost().setMode(mode);
        }
    }

    public void toggleUnstackable() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_UNSTACKABLE);
        } else {
            getHost().setSkipUnstackable(!getHost().isSkipUnstackable());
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

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            mode = getHost().getMode();
            skipUnstackable = getHost().isSkipUnstackable();
        }
        super.broadcastChanges();
    }
}
