package appeng.integration.modules.occultism.client;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.NumberEntryType;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.NumberEntryWidget;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.summoner.SoulEmitterMenu;

public class SoulEmitterScreen extends AEBaseScreen<SoulEmitterMenu> {
    private final SettingToggleButton<RedstoneMode> redstoneMode;

    public SoulEmitterScreen(SoulEmitterMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        redstoneMode = addToLeftToolbar(
                new ServerSettingToggleButton<>(Settings.REDSTONE_EMITTER, RedstoneMode.HIGH_SIGNAL));

        NumberEntryWidget level = widgets.addNumberEntryWidget("level", NumberEntryType.UNITLESS);
        level.setTextFieldStyle(style.getWidget("levelInput"));
        level.setLongValue(menu.getThreshold());
        level.setOnChange(() -> level.getLongValue().ifPresent(menu::setThreshold));
        level.setOnConfirm(this::onClose);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        redstoneMode.set(menu.redstoneMode);
        setTextContent("amount", menu.hasMob() ? OccultismText.EmitterAmount.text(menu.amount)
                : OccultismText.EmitterNoMob.text());
    }
}
