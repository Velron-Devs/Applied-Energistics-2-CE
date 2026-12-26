/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.items.tools.powered;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.config.Actionable;
import appeng.api.config.ShowPatternProviders;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.ViewItems;
import appeng.api.ids.AEComponents;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.upgrades.Upgrades;
import appeng.api.util.IConfigManager;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.core.network.clientbound.WirelessTerminalModePacket;
import appeng.helpers.WirelessCraftingTerminalMenuHost;
import appeng.helpers.WirelessDriveTerminalMenuHost;
import appeng.helpers.WirelessFilterTerminalMenuHost;
import appeng.helpers.WirelessPatternAccessTerminalMenuHost;
import appeng.helpers.WirelessPatternEncodingTerminalMenuHost;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.me.items.WirelessCraftingTermMenu;
import appeng.menu.me.wireless.WirelessDriveTermMenu;
import appeng.menu.me.wireless.WirelessFilterTermMenu;
import appeng.menu.me.wireless.WirelessPatternAccessTermMenu;
import appeng.menu.me.wireless.WirelessPatternEncodingTermMenu;
import appeng.platform.network.PacketDistributor;
import appeng.wireless.WirelessTerminalKind;

/**
 * A single wireless terminal that contains several terminal types and switches between them.
 */
public class UniversalTerminalItem extends WirelessTerminalItem {
    public static final int UPGRADE_SLOTS = 8;

    public UniversalTerminalItem(DoubleSupplier powerCapacity, Properties props) {
        super(powerCapacity, props);
    }

    public static int getTerminalMask(ItemStack stack) {
        int mask = stack.getOrDefault(AEComponents.WIRELESS_UNIVERSAL_TERMINALS, WirelessTerminalKind.ALL_MASK)
                & WirelessTerminalKind.ALL_MASK;
        return mask == 0 ? WirelessTerminalKind.ALL_MASK : mask;
    }

    public static boolean hasTerminal(ItemStack stack, WirelessTerminalKind kind) {
        return (getTerminalMask(stack) & kind.bit()) != 0;
    }

    public static List<WirelessTerminalKind> getTerminals(ItemStack stack) {
        var result = new ArrayList<WirelessTerminalKind>();
        for (var kind : WirelessTerminalKind.values()) {
            if (hasTerminal(stack, kind)) {
                result.add(kind);
            }
        }
        return result;
    }

    public static WirelessTerminalKind getCurrentTerminal(ItemStack stack) {
        var kinds = WirelessTerminalKind.values();
        int current = stack.getOrDefault(AEComponents.WIRELESS_CURRENT_TERMINAL, 0);
        if (current >= 0 && current < kinds.length && hasTerminal(stack, kinds[current])) {
            return kinds[current];
        }
        return getTerminals(stack).getFirst();
    }

    public static void setCurrentTerminal(ItemStack stack, WirelessTerminalKind kind) {
        if (hasTerminal(stack, kind)) {
            stack.set(AEComponents.WIRELESS_CURRENT_TERMINAL, kind.ordinal());
        }
    }

    public static WirelessTerminalKind nextTerminal(ItemStack stack, boolean reverse) {
        var kinds = getTerminals(stack);
        int index = kinds.indexOf(getCurrentTerminal(stack));
        return kinds.get(Math.floorMod(index + (reverse ? -1 : 1), kinds.size()));
    }

    public static Component getTerminalName(WirelessTerminalKind kind) {
        return getSingleTerminal(kind).getDescription();
    }

    public static WirelessTerminalItem getSingleTerminal(WirelessTerminalKind kind) {
        return switch (kind) {
            case CRAFTING -> AEItems.WIRELESS_CRAFTING_TERMINAL.get();
            case PATTERN_ENCODING -> AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL.get();
            case PATTERN_ACCESS -> AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL.get();
            case FILTER -> AEItems.WIRELESS_FILTER_TERMINAL.get();
            case DRIVE -> AEItems.WIRELESS_DRIVE_TERMINAL.get();
        };
    }

    @Override
    public MenuType<?> getMenuType() {
        return WirelessCraftingTermMenu.TYPE;
    }

    @Override
    public MenuType<?> getMenuType(ItemStack stack) {
        return switch (getCurrentTerminal(stack)) {
            case CRAFTING -> WirelessCraftingTermMenu.TYPE;
            case PATTERN_ENCODING -> WirelessPatternEncodingTermMenu.TYPE;
            case PATTERN_ACCESS -> WirelessPatternAccessTermMenu.TYPE;
            case FILTER -> WirelessFilterTermMenu.TYPE;
            case DRIVE -> WirelessDriveTermMenu.TYPE;
        };
    }

    @Override
    public String getHotkeyId(ItemStack stack) {
        return getSingleTerminal(getCurrentTerminal(stack)).getHotkeyId(stack);
    }

    @Override
    protected boolean openFromInventory(Player player, ItemMenuHostLocator locator, boolean returningFromSubmenu) {
        // The client creates its menu host from the current mode, so it has to know it before the menu opens
        var stack = locator.locateItem(player);
        if (player instanceof ServerPlayer serverPlayer && checkPreconditions(stack)) {
            PacketDistributor.sendToPlayer(serverPlayer,
                    new WirelessTerminalModePacket(locator, getCurrentTerminal(stack).ordinal()));
        }
        return super.openFromInventory(player, locator, returningFromSubmenu);
    }

    @Nullable
    @Override
    public WirelessTerminalMenuHost<?> getMenuHost(Player player, ItemMenuHostLocator locator,
            @Nullable BlockHitResult hitResult) {
        return switch (getCurrentTerminal(locator.locateItem(player))) {
            case CRAFTING -> new WirelessCraftingTerminalMenuHost<>(this, player, locator,
                    (p, sm) -> openFromInventory(p, locator, true));
            case PATTERN_ENCODING -> new WirelessPatternEncodingTerminalMenuHost<>(this, player, locator,
                    (p, sm) -> openFromInventory(p, locator, true));
            case PATTERN_ACCESS -> new WirelessPatternAccessTerminalMenuHost<>(this, player, locator,
                    (p, sm) -> openFromInventory(p, locator, true));
            case FILTER -> new WirelessFilterTerminalMenuHost<>(this, player, locator,
                    (p, sm) -> openFromInventory(p, locator, true));
            case DRIVE -> new WirelessDriveTerminalMenuHost<>(this, player, locator,
                    (p, sm) -> openFromInventory(p, locator, true));
        };
    }

    @Override
    public IConfigManager getConfigManager(Supplier<ItemStack> target) {
        return IConfigManager.builder(target)
                .registerSetting(appeng.api.config.Settings.SORT_BY, SortOrder.NAME)
                .registerSetting(appeng.api.config.Settings.VIEW_MODE, ViewItems.ALL)
                .registerSetting(appeng.api.config.Settings.SORT_DIRECTION, SortDir.ASCENDING)
                .registerSetting(appeng.api.config.Settings.TERMINAL_SHOW_PATTERN_PROVIDERS,
                        ShowPatternProviders.VISIBLE)
                .build();
    }

    @Override
    public IUpgradeInventory getUpgrades(ItemStack stack) {
        return UpgradeInventories.forItem(stack, UPGRADE_SLOTS, this::onUpgradesChanged);
    }

    @Override
    protected void onUpgradesChanged(ItemStack stack, IUpgradeInventory upgrades) {
        setAEMaxPowerMultiplier(stack, getTerminals(stack).size() + Upgrades.getEnergyCardMultiplier(upgrades));
    }

    @Override
    public void addToMainCreativeTab(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        var empty = new ItemStack(this);
        onUpgradesChanged(empty, getUpgrades(empty));
        output.accept(empty);

        var charged = empty.copy();
        injectAEPower(charged, getAEMaxPower(charged), Actionable.MODULATE);
        output.accept(charged);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        lines.add(GuiText.WirelessCurrentTerminal.text(getTerminalName(getCurrentTerminal(stack))));
        for (var kind : getTerminals(stack)) {
            lines.add(Component.literal("- ").append(getTerminalName(kind)));
        }
        super.appendHoverText(stack, context, lines, advancedTooltips);
    }

    /**
     * Result of merging several wireless terminals into a universal terminal.
     *
     * @param result   the universal terminal
     * @param leftover upgrade cards and other items that did not fit into the result
     */
    public record Merged(ItemStack result, List<ItemStack> leftover) {
    }

    public Merged merge(List<ItemStack> inputs, int mask) {
        var result = new ItemStack(this);
        var leftover = new ArrayList<ItemStack>();
        var cards = new ArrayList<ItemStack>();
        var settings = new HashMap<String, String>();
        double power = 0;

        for (int i = inputs.size() - 1; i >= 0; i--) {
            var input = inputs.get(i);
            var item = (WirelessTerminalItem) input.getItem();
            for (var card : item.getUpgrades(input)) {
                cards.add(card.copy());
            }
            power += item.getAECurrentPower(input);
            settings.putAll(input.getOrDefault(AEComponents.EXPORTED_SETTINGS, java.util.Map.of()));

            var singularity = result.get(AEComponents.WIRELESS_SINGULARITY);
            var otherSingularity = input.get(AEComponents.WIRELESS_SINGULARITY);
            if (singularity != null && otherSingularity != null) {
                singularity.nonEmptyItems().forEach(s -> leftover.add(s.copy()));
            }
            var viewCells = result.get(AEComponents.WIRELESS_VIEW_CELLS);
            if (viewCells != null && input.has(AEComponents.WIRELESS_VIEW_CELLS)) {
                viewCells.nonEmptyItems().forEach(s -> leftover.add(s.copy()));
            }

            result.applyComponents(input.getComponentsPatch());
        }

        result.remove(AEComponents.UPGRADES);
        result.remove(AEComponents.STORED_ENERGY);
        result.remove(AEComponents.ENERGY_CAPACITY);
        result.remove(AEComponents.WIRELESS_CURRENT_TERMINAL);
        result.set(AEComponents.WIRELESS_UNIVERSAL_TERMINALS, mask);
        if (!settings.isEmpty()) {
            result.set(AEComponents.EXPORTED_SETTINGS, settings);
        }

        var upgrades = getUpgrades(result);
        for (var card : cards) {
            if (!card.isEmpty()) {
                var overflow = upgrades.addItems(card);
                if (!overflow.isEmpty()) {
                    leftover.add(overflow);
                }
            }
        }
        onUpgradesChanged(result, getUpgrades(result));
        injectAEPower(result, power, Actionable.MODULATE);
        return new Merged(result, leftover);
    }
}
