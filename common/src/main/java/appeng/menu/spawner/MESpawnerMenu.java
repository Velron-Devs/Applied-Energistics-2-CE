package appeng.menu.spawner;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;

public class MESpawnerMenu extends SpawnerMachineMenu<MESpawnerBlockEntity> {
    public static final SlotSemantic WEAPON = SlotSemantics.register("SPAWNER_WEAPON", false);

    public static final MenuType<MESpawnerMenu> TYPE = MenuTypeBuilder
            .create(MESpawnerMenu::new, MESpawnerBlockEntity.class)
            .build("me_spawner");

    @GuiSync(23)
    public long powerUsage;

    public MESpawnerMenu(int id, Inventory playerInventory, MESpawnerBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }

    @Override
    protected void setupInventorySlots() {
        addSlot(new AppEngSlot(getHost().getEggSlot(), 0), SlotSemantics.STORAGE);
        addSlot(new AppEngSlot(getHost().getWeaponSlot(), 0), WEAPON);
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            status = getHost().getStatus();
            powerUsage = getHost().getPowerUsagePerTick();
        }
        super.broadcastChanges();
    }
}
