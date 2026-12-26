package appeng.core.network.clientbound;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import appeng.api.stacks.GenericStack;
import appeng.client.gui.implementations.FilterTerminalScreen;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;

/**
 * Sends the devices and their filters shown in the filter terminal to the client.
 *
 * @param clear   Remove all previously known devices first.
 * @param devices Devices that are new or have changed.
 */
public record FilterTerminalPacket(boolean clear, List<Device> devices) implements ClientboundPacket {

    public static final StreamCodec<RegistryFriendlyByteBuf, FilterTerminalPacket> STREAM_CODEC = StreamCodec
            .ofMember(FilterTerminalPacket::write, FilterTerminalPacket::decode);

    public static final Type<FilterTerminalPacket> TYPE = CustomAppEngPayload.createType("filter_terminal");

    /**
     * @param id       Server-side id used to interact with this device.
     * @param location Stable description of where the device is, used to remember favorites.
     * @param name     Name of the device.
     * @param icon     Item representing the device.
     * @param target   Item of the block the device is facing.
     * @param filters  The usable filter slots, empty slots are null.
     */
    public record Device(long id, String location, Component name, Item icon, Item target,
            List<GenericStack> filters) {

        private static final StreamCodec<RegistryFriendlyByteBuf, Item> ITEM_CODEC = ByteBufCodecs
                .registry(Registries.ITEM);

        private void write(RegistryFriendlyByteBuf data) {
            data.writeVarLong(id);
            data.writeUtf(location);
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(data, name);
            ITEM_CODEC.encode(data, icon);
            ITEM_CODEC.encode(data, target);
            data.writeVarInt(filters.size());
            for (var filter : filters) {
                GenericStack.writeBuffer(filter, data);
            }
        }

        private static Device read(RegistryFriendlyByteBuf data) {
            var id = data.readVarLong();
            var location = data.readUtf();
            var name = ComponentSerialization.TRUSTED_STREAM_CODEC.decode(data);
            var icon = ITEM_CODEC.decode(data);
            var target = ITEM_CODEC.decode(data);
            var size = data.readVarInt();
            var filters = new ArrayList<GenericStack>(size);
            for (int i = 0; i < size; i++) {
                filters.add(GenericStack.readBuffer(data));
            }
            return new Device(id, location, name, icon, target, filters);
        }
    }

    @Override
    public Type<FilterTerminalPacket> type() {
        return TYPE;
    }

    private static FilterTerminalPacket decode(RegistryFriendlyByteBuf data) {
        var clear = data.readBoolean();
        var size = data.readVarInt();
        var devices = new ArrayList<Device>(size);
        for (int i = 0; i < size; i++) {
            devices.add(Device.read(data));
        }
        return new FilterTerminalPacket(clear, devices);
    }

    private void write(RegistryFriendlyByteBuf data) {
        data.writeBoolean(clear);
        data.writeVarInt(devices.size());
        for (var device : devices) {
            device.write(data);
        }
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        if (Minecraft.getInstance().screen instanceof FilterTerminalScreen screen) {
            screen.update(clear, devices);
        }
    }
}
