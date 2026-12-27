package appeng.client.gui.implementations;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.InscriberInputCapacity;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.client.gui.Icon;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.PageButton;
import appeng.client.gui.widgets.ProgressBar;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.GuiText;
import appeng.menu.implementations.MultiInscriberMenu;

/**
 * Shows one job at a time with buttons to go through them, and a lock beside each press.
 */
public class MultiInscriberScreen extends UpgradeableScreen<MultiInscriberMenu> {
    private final ProgressBar progressBar;
    private final SettingToggleButton<YesNo> separateSides;
    private final SettingToggleButton<YesNo> autoExport;
    private final SettingToggleButton<InscriberInputCapacity> bufferSize;
    private final ToggleButton topLock;
    private final ToggleButton bottomLock;
    private final PageButton previous;
    private final PageButton next;

    public MultiInscriberScreen(MultiInscriberMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        progressBar = new ProgressBar(menu, style.getImage("progressBar"), ProgressBar.Direction.VERTICAL);
        widgets.add("progressBar", progressBar);

        separateSides = addToLeftToolbar(new ServerSettingToggleButton<>(Settings.INSCRIBER_SEPARATE_SIDES, YesNo.NO));
        autoExport = addToLeftToolbar(new ServerSettingToggleButton<>(Settings.AUTO_EXPORT, YesNo.NO));
        bufferSize = addToLeftToolbar(new ServerSettingToggleButton<>(
                Settings.INSCRIBER_INPUT_CAPACITY, InscriberInputCapacity.SIXTY_FOUR));

        topLock = new ToggleButton(Icon.LOCKED, Icon.UNLOCKED, menu::setTopLocked);
        topLock.setTooltipOn(List.of(GuiText.TopPressLocked.text(), GuiText.PressLockedHint.text()));
        topLock.setTooltipOff(
                List.of(GuiText.TopPressUnlocked.text(), GuiText.PressUnlockedHint.text()));
        widgets.add("topLock", topLock);
        bottomLock = new ToggleButton(Icon.LOCKED, Icon.UNLOCKED, menu::setBottomLocked);
        bottomLock.setTooltipOn(
                List.of(GuiText.BottomPressLocked.text(), GuiText.PressLockedHint.text()));
        bottomLock.setTooltipOff(
                List.of(GuiText.BottomPressUnlocked.text(), GuiText.PressUnlockedHint.text()));
        widgets.add("bottomLock", bottomLock);

        previous = new PageButton(
                Icon.ARROW_LEFT, GuiText.PreviousInscribingJob.text(), () -> menu.setPage(menu.page - 1));
        next = new PageButton(
                Icon.ARROW_RIGHT, GuiText.NextInscribingJob.text(), () -> menu.setPage(menu.page + 1));
        // Next above previous, as in ExtendedAE's screens.
        addToLeftToolbar(next);
        addToLeftToolbar(previous);
    }

    @Override
    protected void init() {
        super.init();

        // Every job's slots sit where the first job's do; only the current page's are enabled. The style can only lay
        // a semantic's slots out as a grid, which would put the jobs side by side.
        for (var semantic : MultiInscriberMenu.JOB_SEMANTICS) {
            var slots = menu.getSlots(semantic);
            for (var i = 1; i < slots.size(); i++) {
                slots.get(i).x = slots.get(0).x;
                slots.get(i).y = slots.get(0).y;
            }
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        var max = Math.max(1, menu.getMaxProgress());
        progressBar.setFullMsg(Component.literal(menu.getCurrentProgress() * 100 / max + "%"));

        separateSides.set(menu.getSeparateSides());
        autoExport.set(menu.getAutoExport());
        bufferSize.set(menu.getBufferSize());
        topLock.setState(menu.topLocked);
        bottomLock.setState(menu.bottomLocked);

        var paged = menu.getJobCount() > 1;
        previous.setVisibility(paged && menu.page > 0);
        next.setVisibility(paged && menu.page < menu.getJobCount() - 1);
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        super.drawFG(guiGraphics, offsetX, offsetY, mouseX, mouseY);
        if (menu.getJobCount() > 1) {
            guiGraphics.drawString(
                    font,
                    GuiText.InscribingJob.text(menu.page + 1, menu.getJobCount()),
                    8,
                    18,
                    style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB(),
                    false);
        }
    }
}
