package appeng.core.network.clientbound;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import appeng.api.ids.AEComponents;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

/**
 * Tells the client which terminal a universal terminal is about to open.
 */
public record WirelessTerminalModePacket(ItemMenuHostLocator locator, int terminal) implements ClientboundPacket {
    public static final StreamCodec<RegistryFriendlyByteBuf, WirelessTerminalModePacket> STREAM_CODEC = StreamCodec
            .ofMember(
                    WirelessTerminalModePacket::write,
                    WirelessTerminalModePacket::decode);

    public static final Type<WirelessTerminalModePacket> TYPE = CustomAppEngPayload
            .createType("wireless_terminal_mode");

    @Override
    public Type<WirelessTerminalModePacket> type() {
        return TYPE;
    }

    public static WirelessTerminalModePacket decode(RegistryFriendlyByteBuf data) {
        var locator = (ItemMenuHostLocator) MenuLocators.readFromPacket(data);
        return new WirelessTerminalModePacket(locator, data.readVarInt());
    }

    public void write(RegistryFriendlyByteBuf data) {
        MenuLocators.writeToPacket(data, locator);
        data.writeVarInt(terminal);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        var stack = locator.locateItem(player);
        if (stack.getItem() instanceof UniversalTerminalItem) {
            stack.set(AEComponents.WIRELESS_CURRENT_TERMINAL, terminal);
        }
    }
}
