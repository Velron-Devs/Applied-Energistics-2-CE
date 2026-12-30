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

package appeng.menu.implementations;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.config.Settings;
import appeng.api.util.IConfigManager;
import appeng.client.gui.implementations.InterfaceScreen;
import appeng.helpers.AutoReturnHost;
import appeng.helpers.InterfaceLogicHost;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.FakeSlot;

/**
 * @see InterfaceScreen
 */
public class InterfaceMenu extends UpgradeableMenu<InterfaceLogicHost> {

    public static final String ACTION_OPEN_SET_AMOUNT = "setAmount";
    public static final String ACTION_TOGGLE_AUTO_RETURN = "toggleAutoReturn";

    public static final MenuType<InterfaceMenu> TYPE = MenuTypeBuilder
            .create(InterfaceMenu::new, InterfaceLogicHost.class)
            .build("interface");

    /** The one with pages of slots. */
    public static final MenuType<InterfaceMenu> TIERED_TYPE = MenuTypeBuilder
            .create(InterfaceMenu::new, InterfaceLogicHost.class)
            .build("tiered_interface");

    /** 1 or 0 for a host that can return the results of its machine, -1 for all others. */
    @GuiSync(902)
    public int autoReturn = -1;

    public InterfaceMenu(MenuType<? extends InterfaceMenu> menuType, int id, Inventory ip, InterfaceLogicHost host) {
        super(menuType, id, ip, host);

        registerClientAction(ACTION_OPEN_SET_AMOUNT, Integer.class, this::openSetAmountMenu);
        registerClientAction(ACTION_TOGGLE_AUTO_RETURN, this::toggleAutoReturn);

        var logic = host.getInterfaceLogic();

        var config = logic.getConfig().createMenuWrapper();
        for (int x = 0; x < config.size(); x++) {
            this.addSlot(new FakeSlot(config, x), SlotSemantics.CONFIG);
        }

        var storage = logic.getStorage().createMenuWrapper();
        for (int x = 0; x < storage.size(); x++) {
            this.addSlot(new AppEngSlot(storage, x), SlotSemantics.STORAGE);
        }
    }

    public void toggleAutoReturn() {
        if (isClientSide()) {
            sendClientAction(ACTION_TOGGLE_AUTO_RETURN);
        } else if (getHost() instanceof AutoReturnHost autoReturnHost) {
            autoReturnHost.toggleAutoReturn();
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide() && getHost() instanceof AutoReturnHost autoReturnHost) {
            autoReturn = autoReturnHost.isAutoReturn() ? 1 : 0;
        }
        super.broadcastChanges();
    }

    @Override
    protected void loadSettingsFromHost(IConfigManager cm) {
        this.setFuzzyMode(cm.getSetting(Settings.FUZZY_MODE));
    }

    /**
     * Opens a sub-menu to enter the amount for a config-slot
     *
     * @param configSlot The config slot to enter the amount for.
     */
    public void openSetAmountMenu(int configSlot) {
        if (isClientSide()) {
            sendClientAction(ACTION_OPEN_SET_AMOUNT, configSlot);
        } else {
            var stack = getHost().getConfig().getStack(configSlot);
            if (stack != null) {
                SetStockAmountMenu.open((ServerPlayer) getPlayer(), getLocator(), configSlot,
                        stack.what(), (int) stack.amount());
            }
        }
    }
}
