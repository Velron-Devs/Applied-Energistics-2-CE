package appeng.client.gui.machines;

import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import appeng.client.gui.style.ScreenStyle;
import appeng.core.definitions.AEItems;
import appeng.core.localization.MachinesText;
import appeng.helpers.machines.FishingLoot;
import appeng.menu.machines.FishingMachineMenu;

public class FishingMachineScreen extends ExportingMachineScreen<FishingMachineMenu> {
    public FishingMachineScreen(FishingMachineMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style, new ItemStack(Items.FISHING_ROD), 76, 78);

        addMode("fish", Items.COD, FishingLoot.Mode.FISH, MachinesText.FishingFish);
        addMode("treasure", Items.NAUTILUS_SHELL, FishingLoot.Mode.TREASURE, MachinesText.FishingTreasure);
        addMode("modded", AEItems.FLUIX_CRYSTAL, FishingLoot.Mode.MODDED, MachinesText.FishingModded);
        widgets.add("skipUnstackable", new MachineButton(Items.BOW, () -> menu.skipUnstackable,
                () -> List.of(MachinesText.FishingSkipUnstackable.text(), click(menu.skipUnstackable)),
                menu::toggleUnstackable));
    }

    private void addMode(String id, ItemLike item, FishingLoot.Mode mode, MachinesText name) {
        widgets.add(id, new MachineButton(item, () -> menu.mode == mode,
                () -> List.of(MachinesText.FishingFilter.text(), name.text(), click(menu.mode == mode)),
                () -> menu.setMode(menu.mode == mode ? FishingLoot.Mode.ALL : mode)));
    }

    private static Component click(boolean on) {
        return (on ? MachinesText.ClickToTurnOff : MachinesText.ClickToTurnOn).text();
    }
}
