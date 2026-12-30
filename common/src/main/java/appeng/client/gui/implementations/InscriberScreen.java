/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.client.gui.implementations;

import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.InscriberInputCapacity;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.blockentity.misc.AdvancedInscriberBlockEntity;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.ProgressBar;
import appeng.client.gui.widgets.ProgressBar.Direction;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.GuiText;
import appeng.menu.implementations.InscriberMenu;

public class InscriberScreen extends UpgradeableScreen<InscriberMenu> {

    private final ProgressBar pb;
    private final SettingToggleButton<YesNo> separateSidesBtn;
    private final SettingToggleButton<YesNo> autoExportBtn;
    private final SettingToggleButton<InscriberInputCapacity> bufferSizeBtn;
    private final ToggleButton topLock;
    private final ToggleButton bottomLock;

    public InscriberScreen(InscriberMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        // All inscribers share this screen
        setTextContent(TEXT_ID_DIALOG_TITLE,
                title.getString().isEmpty() ? menu.getHost().asBlockEntity().getBlockState().getBlock().getName()
                        : title);

        this.pb = new ProgressBar(this.menu, style.getImage("progressBar"), Direction.VERTICAL);
        widgets.add("progressBar", this.pb);

        this.separateSidesBtn = new ServerSettingToggleButton<>(Settings.INSCRIBER_SEPARATE_SIDES, YesNo.NO);
        this.addToLeftToolbar(separateSidesBtn);

        this.autoExportBtn = new ServerSettingToggleButton<>(Settings.AUTO_EXPORT, YesNo.NO);
        this.addToLeftToolbar(autoExportBtn);

        this.bufferSizeBtn = new ServerSettingToggleButton<>(Settings.INSCRIBER_INPUT_CAPACITY,
                InscriberInputCapacity.SIXTY_FOUR);
        this.addToLeftToolbar(bufferSizeBtn);

        // An advanced inscriber also lets automation swap the presses without separate sides
        var unlockedHint = menu.getHost() instanceof AdvancedInscriberBlockEntity ? GuiText.PressUnlockedHint
                : GuiText.PressUnlockedSidesHint;
        this.topLock = lock("topLock", menu::setTopLocked, GuiText.TopPressLocked, GuiText.TopPressUnlocked,
                unlockedHint);
        this.bottomLock = lock("bottomLock", menu::setBottomLocked, GuiText.BottomPressLocked,
                GuiText.BottomPressUnlocked, unlockedHint);
    }

    private ToggleButton lock(String id, ToggleButton.Listener listener, GuiText locked, GuiText unlocked,
            GuiText unlockedHint) {
        var button = new ToggleButton(Icon.LOCKED, Icon.UNLOCKED, listener);
        button.setTooltipOn(List.of(locked.text(), GuiText.PressLockedHint.text()));
        button.setTooltipOff(List.of(unlocked.text(), unlockedHint.text()));
        widgets.add(id, button);
        return button;
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        int progress = this.menu.getCurrentProgress() * 100 / this.menu.getMaxProgress();
        this.pb.setFullMsg(Component.literal(progress + "%"));

        this.separateSidesBtn.set(getMenu().getSeparateSides());
        this.autoExportBtn.set(getMenu().getAutoExport());
        this.bufferSizeBtn.set(getMenu().getBufferSize());
        this.topLock.setState(getMenu().topLocked);
        this.bottomLock.setState(getMenu().bottomLocked);
    }
}
