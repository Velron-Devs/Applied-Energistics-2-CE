package appeng.client.gui.machines;

import net.minecraft.world.entity.player.Player;

import guideme.GuidesCommon;
import guideme.PageAnchor;

import appeng.core.AppEng;
import appeng.items.tools.GuideItem;

final class MachineGuides {
    private MachineGuides() {
    }

    static void open(Player player) {
        if (player != null) {
            GuidesCommon.openGuide(player, GuideItem.GUIDE_ID,
                    PageAnchor.page(AppEng.makeId("items-blocks-machines/applied_machines.md")));
        }
    }
}
