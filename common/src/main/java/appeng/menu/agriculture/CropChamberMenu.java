package appeng.menu.agriculture;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.menu.implementations.MenuTypeBuilder;

public class CropChamberMenu extends ChamberMenu<CropChamberBlockEntity> {
    public static final MenuType<CropChamberMenu> TYPE = MenuTypeBuilder
            .create(CropChamberMenu::new, CropChamberBlockEntity.class)
            .withMenuTitle(CropChamberBlockEntity::getName)
            .build("crop_assembly_chamber");

    public CropChamberMenu(int id, Inventory playerInventory, CropChamberBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }
}
