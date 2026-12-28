/*
 * Ported from Wireless Terminal Color! by Fooba, LGPL-3.0-only.
 */
package appeng.helpers.color;

import java.util.List;

import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import appeng.core.definitions.AEItems;
import appeng.core.network.color.RenameTerminalPayload;
import appeng.core.network.color.ToggleRainbowPayload;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.AEBaseMenu;

/**
 * Dyeing and renaming of wireless terminals. A terminal that has been dyed with all 16 colors turns rainbow when named
 * {@code jeb_}, and can be switched back from its settings.
 */
public final class TerminalColor {
    public static final int MAX_NAME_LENGTH = 50;
    private static final String DYES_USED = "terminal_dyes_used";
    private static final String RAINBOW = "terminal_rainbow";
    private static final int ALL_DYES = 0xFFFF;

    private TerminalColor() {
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(TerminalColor::commonSetup);
        modBus.addListener(TerminalColor::registerPayloads);
    }

    public static List<Item> terminals() {
        return List.of(
                AEItems.WIRELESS_TERMINAL.asItem(),
                AEItems.WIRELESS_CRAFTING_TERMINAL.asItem(),
                AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL.asItem(),
                AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL.asItem(),
                AEItems.WIRELESS_FILTER_TERMINAL.asItem(),
                AEItems.WIRELESS_DRIVE_TERMINAL.asItem(),
                AEItems.WIRELESS_UNIVERSAL_TERMINAL.asItem());
    }

    private static void commonSetup(FMLCommonSetupEvent event) {
        // A water cauldron washes the color off, like leather armor
        event.enqueueWork(() -> terminals()
                .forEach(item -> CauldronInteraction.WATER.map().put(item, CauldronInteraction.DYED_ITEM)));
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        registrar.playToServer(RenameTerminalPayload.TYPE, RenameTerminalPayload.STREAM_CODEC, TerminalColor::rename);
        registrar.playToServer(ToggleRainbowPayload.TYPE, ToggleRainbowPayload.STREAM_CODEC,
                TerminalColor::toggleRainbow);
    }

    /**
     * The terminal the menu was opened from, or an empty stack.
     */
    public static ItemStack openTerminal(Object menu) {
        if (menu instanceof AEBaseMenu aeMenu && aeMenu.getTarget() instanceof WirelessTerminalMenuHost<?> host) {
            return host.getItemStack();
        }
        return ItemStack.EMPTY;
    }

    private static void rename(RenameTerminalPayload payload, IPayloadContext context) {
        var terminal = openTerminal(context.player().containerMenu);
        if (terminal.isEmpty()) {
            return;
        }
        var name = payload.name().strip();
        if (name.isEmpty()) {
            terminal.remove(DataComponents.CUSTOM_NAME);
        } else {
            name = name.substring(0, Math.min(name.length(), MAX_NAME_LENGTH));
            terminal.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        }
    }

    private static void toggleRainbow(ToggleRainbowPayload payload, IPayloadContext context) {
        var terminal = openTerminal(context.player().containerMenu);
        if (hasAllDyes(terminal)) {
            var enabled = !isRainbow(terminal);
            CustomData.update(DataComponents.CUSTOM_DATA, terminal, tag -> tag.putBoolean(RAINBOW, enabled));
        }
    }

    /**
     * Remembers which dyes went into a terminal, for the rainbow mode.
     */
    public static void trackDyes(ItemStack result, CraftingInput input) {
        if (result.isEmpty() || !terminals().contains(result.getItem())) {
            return;
        }
        var previous = data(result).getInt(DYES_USED);
        var used = previous;
        for (int i = 0; i < input.size(); i++) {
            if (input.getItem(i).getItem() instanceof DyeItem dye) {
                used |= 1 << dye.getDyeColor().getId();
            }
        }
        if (used != previous) {
            var mask = used;
            CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> tag.putInt(DYES_USED, mask));
        }
    }

    public static boolean hasAllDyes(ItemStack stack) {
        return !stack.isEmpty() && data(stack).getInt(DYES_USED) == ALL_DYES;
    }

    public static boolean isRainbow(ItemStack stack) {
        if (!hasAllDyes(stack)) {
            return false;
        }
        var tag = data(stack);
        if (tag.contains(RAINBOW)) {
            return tag.getBoolean(RAINBOW);
        }
        var name = stack.get(DataComponents.CUSTOM_NAME);
        return name != null && name.getString().equals("jeb_");
    }

    /**
     * @return The RGB color of the terminal, or -1 if it has none.
     */
    public static int color(ItemStack stack) {
        if (isRainbow(stack)) {
            var hue = System.currentTimeMillis() % 8000L / 8000f;
            return Mth.hsvToRgb(hue, 1, 1) & 0xFFFFFF;
        }
        var dyed = stack.get(DataComponents.DYED_COLOR);
        return dyed == null ? -1 : dyed.rgb() & 0xFFFFFF;
    }

    private static CompoundTag data(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }
}
