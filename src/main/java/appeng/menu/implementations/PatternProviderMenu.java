/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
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

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.AutoReturnHost;
import appeng.api.config.LockCraftingMode;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.stacks.GenericStack;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.helpers.patternprovider.PatternProviderReturnInventory;
import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.RestrictedInputSlot;

/**
 * @see appeng.client.gui.implementations.PatternProviderScreen
 */
public class PatternProviderMenu extends AEBaseMenu {

    public static final MenuType<PatternProviderMenu> TYPE = MenuTypeBuilder
            .create(PatternProviderMenu::new, PatternProviderLogicHost.class)
            .build("pattern_provider");

    public static final String ACTION_TOGGLE_AUTO_RETURN = "toggleAutoReturn";

    /** 1 or 0 for hosts which can return the results of their machine, -1 for every other host. */
    @GuiSync(902)
    public int autoReturn = -1;

    protected final PatternProviderLogic logic;
    private final PatternProviderLogicHost logicHost;

    @GuiSync(3)
    public YesNo blockingMode = YesNo.NO;
    @GuiSync(4)
    public YesNo showInAccessTerminal = YesNo.YES;
    @GuiSync(5)
    public LockCraftingMode lockCraftingMode = LockCraftingMode.NONE;
    @GuiSync(6)
    public LockCraftingMode craftingLockedReason = LockCraftingMode.NONE;
    @GuiSync(7)
    public GenericStack unlockStack = null;
    @GuiSync(900)
    public int soulStatus = -1;
    @GuiSync(901)
    public int soulMultiplier = 1;

    public PatternProviderMenu(MenuType<? extends PatternProviderMenu> menuType, int id, Inventory playerInventory,
            PatternProviderLogicHost host) {
        super(menuType, id, playerInventory, host);
        this.createPlayerInventorySlots(playerInventory);

        this.logicHost = host;
        this.logic = host.getLogic();

        var patternInv = logic.getPatternInv();
        for (int x = 0; x < patternInv.size(); x++) {
            this.addSlot(new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.PROVIDER_PATTERN,
                    patternInv, x),
                    SlotSemantics.ENCODED_PATTERN);
        }

        // Show first few entries of the return inv
        var returnInv = logic.getReturnInv().createMenuWrapper();
        for (int i = 0; i < PatternProviderReturnInventory.NUMBER_OF_SLOTS; i++) {
            if (i < returnInv.size()) {
                this.addSlot(new AppEngSlot(returnInv, i), SlotSemantics.STORAGE);
            }
        }

        if (host instanceof appeng.parts.AEBasePart part && part.getSoulDistributor() != null
                && part.getSoulDistributor().getOwnSlot() != null) {
            this.addSlot(new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.UPGRADES,
                    part.getSoulDistributor().getOwnSlot(), 0), SlotSemantics.UPGRADE);
        }
        registerClientAction(appeng.menu.soul.SoulMenus.ACTION, Integer.class, this::setSoulMultiplier);
        registerClientAction(ACTION_TOGGLE_AUTO_RETURN, this::toggleAutoReturn);
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            blockingMode = logic.getConfigManager().getSetting(Settings.BLOCKING_MODE);
            showInAccessTerminal = logic.getConfigManager().getSetting(Settings.PATTERN_ACCESS_TERMINAL);
            lockCraftingMode = logic.getConfigManager().getSetting(Settings.LOCK_CRAFTING_MODE);
            craftingLockedReason = logic.getCraftingLockedReason();
            unlockStack = logic.getUnlockStack();
            soulStatus = appeng.menu.soul.SoulMenus.status(logicHost);
            soulMultiplier = appeng.menu.soul.SoulMenus.multiplier(logicHost);
        }

        syncAutoReturn();
        super.broadcastChanges();
    }

    public void toggleAutoReturn() {
        if (isClientSide()) {
            sendClientAction(ACTION_TOGGLE_AUTO_RETURN);
        } else if (logicHost instanceof AutoReturnHost autoReturnHost) {
            autoReturnHost.toggleAutoReturn();
        }
    }

    private void syncAutoReturn() {
        if (isServerSide() && logicHost instanceof AutoReturnHost autoReturnHost) {
            autoReturn = autoReturnHost.isAutoReturn() ? 1 : 0;
        }
    }

    public void setSoulMultiplier(int multiplier) {
        if (isClientSide()) {
            sendClientAction(appeng.menu.soul.SoulMenus.ACTION, multiplier);
        } else {
            appeng.menu.soul.SoulMenus.setMultiplier(logicHost, multiplier);
        }
    }

    public GenericStackInv getReturnInv() {
        return logic.getReturnInv();
    }

    public YesNo getBlockingMode() {
        return blockingMode;
    }

    public LockCraftingMode getLockCraftingMode() {
        return lockCraftingMode;
    }

    public LockCraftingMode getCraftingLockedReason() {
        return craftingLockedReason;
    }

    public GenericStack getUnlockStack() {
        return unlockStack;
    }

    public YesNo getShowInAccessTerminal() {
        return showInAccessTerminal;
    }
}
