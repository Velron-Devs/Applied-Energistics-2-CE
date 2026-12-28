/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.client.gui.multiplier;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.MultiplierText;
import appeng.blockentity.multiplier.PoweredMachineBlockEntity;
import appeng.menu.multiplier.CrystalMultiplierMenu;

public class CrystalMultiplierScreen extends PoweredMachineScreen<CrystalMultiplierMenu> {
    public CrystalMultiplierScreen(CrystalMultiplierMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent("lanes", MultiplierText.Lanes.text(menu.lanes));
        setTextContent("progress", MultiplierText.Progress.text(menu.progress));
    }

    @Override
    protected Component statusText() {
        if (menu.status == PoweredMachineBlockEntity.STATUS_NEED_SEEDS) {
            return MultiplierText.StatusNeedSeeds.text(menu.crystalsPerLane).withStyle(ChatFormatting.DARK_RED);
        }
        return super.statusText();
    }
}
