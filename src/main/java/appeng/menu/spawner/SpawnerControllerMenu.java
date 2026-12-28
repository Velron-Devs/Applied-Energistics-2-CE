package appeng.menu.spawner;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.core.definitions.AEItems;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;

public class SpawnerControllerMenu extends SpawnerMachineMenu<SpawnerControllerBlockEntity> {
    private static final String CLEAR = "spawnerClearMarks";

    public static final MenuType<SpawnerControllerMenu> TYPE = MenuTypeBuilder
            .create(SpawnerControllerMenu::new, SpawnerControllerBlockEntity.class)
            .build("spawner_controller");

    @GuiSync(23)
    public boolean hasConflict;

    public SpawnerControllerMenu(int id, Inventory playerInventory, SpawnerControllerBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        registerClientAction(CLEAR, this::clear);
    }

    @Override
    protected void setupConfig() {
        addExpandableConfigSlots(getHost().getConfig(), 2, 9, 5);
    }

    @Override
    public boolean isSlotEnabled(int index) {
        // One capacity card unlocks every row
        return getUpgrades().getInstalledUpgrades(AEItems.CAPACITY_CARD) > 0;
    }

    public void clear() {
        if (isClientSide()) {
            sendClientAction(CLEAR);
            return;
        }
        getHost().getConfig().clear();
        broadcastChanges();
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            hasConflict = getHost().hasConflict();
        }
        super.broadcastChanges();
    }
}
