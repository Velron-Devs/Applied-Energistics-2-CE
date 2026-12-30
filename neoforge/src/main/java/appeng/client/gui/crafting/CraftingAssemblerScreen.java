package appeng.client.gui.crafting;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.ProgressBar;
import appeng.core.localization.CraftingAssemblerText;
import appeng.menu.crafting.CraftingAssemblerMenu;

public class CraftingAssemblerScreen extends UpgradeableScreen<CraftingAssemblerMenu> {
    private final ProgressBar progressBar;

    public CraftingAssemblerScreen(CraftingAssemblerMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        setTextContent(TEXT_ID_DIALOG_TITLE, title);
        this.progressBar = new ProgressBar(menu, style.getImage("progressBar"), ProgressBar.Direction.VERTICAL);
        widgets.add("progressBar", progressBar);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        progressBar.setFullMsg(Component.literal(menu.getCurrentProgress() + "%"));
        var hint = menu.getHost().machine().hasCatalyst() ? CraftingAssemblerText.PutCatalyst
                : CraftingAssemblerText.UsePatterns;
        setTextContent("hint", hint.text());
    }
}
