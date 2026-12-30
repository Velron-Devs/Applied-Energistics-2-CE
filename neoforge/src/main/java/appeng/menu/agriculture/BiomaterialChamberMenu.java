package appeng.menu.agriculture;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.agriculture.BiomaterialChamberBlockEntity;
import appeng.menu.implementations.MenuTypeBuilder;

public class BiomaterialChamberMenu extends ChamberMenu<BiomaterialChamberBlockEntity> {
    public static final MenuType<BiomaterialChamberMenu> TYPE = MenuTypeBuilder
            .create(BiomaterialChamberMenu::new, BiomaterialChamberBlockEntity.class)
            .withMenuTitle(BiomaterialChamberBlockEntity::getName)
            .build("biomaterial_synthesis_chamber");

    public BiomaterialChamberMenu(int id, Inventory playerInventory, BiomaterialChamberBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }
}
