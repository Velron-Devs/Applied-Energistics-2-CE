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

import appeng.api.storage.cells.CellState;
import appeng.client.gui.implementations.DriveTerminalScreen;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;

/**
 * Sends the drives and their cells shown in the drive terminal to the client.
 *
 * @param clear  Remove all previously known drives first.
 * @param drives Drives that are new or have changed.
 */
public record DriveTerminalPacket(boolean clear, List<Drive> drives) implements ClientboundPacket {

    public static final StreamCodec<RegistryFriendlyByteBuf, DriveTerminalPacket> STREAM_CODEC = StreamCodec
            .ofMember(DriveTerminalPacket::write, DriveTerminalPacket::decode);

    public static final Type<DriveTerminalPacket> TYPE = CustomAppEngPayload.createType("drive_terminal");

    /**
     * @param totalBytes 0 if the cell does not expose its usage.
     */
    public record Cell(Item item, Component name, CellState state, long usedBytes, long totalBytes, long usedTypes,
            long totalTypes) {

        private static final StreamCodec<RegistryFriendlyByteBuf, Item> ITEM_CODEC = ByteBufCodecs
                .registry(Registries.ITEM);

        private void write(RegistryFriendlyByteBuf data) {
            ITEM_CODEC.encode(data, item);
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(data, name);
            data.writeEnum(state);
            data.writeVarLong(usedBytes);
            data.writeVarLong(totalBytes);
            data.writeVarLong(usedTypes);
            data.writeVarLong(totalTypes);
        }

        private static Cell read(RegistryFriendlyByteBuf data) {
            return new Cell(ITEM_CODEC.decode(data), ComponentSerialization.TRUSTED_STREAM_CODEC.decode(data),
                    data.readEnum(CellState.class), data.readVarLong(), data.readVarLong(), data.readVarLong(),
                    data.readVarLong());
        }
    }

    /**
     * @param id    Server-side id used to interact with this drive.
     * @param cells One entry per slot, empty slots are null.
     */
    public record Drive(long id, Component name, String position, boolean online, int priority, List<Cell> cells) {

        private void write(RegistryFriendlyByteBuf data) {
            data.writeVarLong(id);
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(data, name);
            data.writeUtf(position);
            data.writeBoolean(online);
            data.writeInt(priority);
            data.writeVarInt(cells.size());
            for (var cell : cells) {
                data.writeBoolean(cell != null);
                if (cell != null) {
                    cell.write(data);
                }
            }
        }

        private static Drive read(RegistryFriendlyByteBuf data) {
            var id = data.readVarLong();
            var name = ComponentSerialization.TRUSTED_STREAM_CODEC.decode(data);
            var position = data.readUtf();
            var online = data.readBoolean();
            var priority = data.readInt();
            var size = data.readVarInt();
            var cells = new ArrayList<Cell>(size);
            for (int i = 0; i < size; i++) {
                cells.add(data.readBoolean() ? Cell.read(data) : null);
            }
            return new Drive(id, name, position, online, priority, cells);
        }
    }

    @Override
    public Type<DriveTerminalPacket> type() {
        return TYPE;
    }

    private static DriveTerminalPacket decode(RegistryFriendlyByteBuf data) {
        var clear = data.readBoolean();
        var size = data.readVarInt();
        var drives = new ArrayList<Drive>(size);
        for (int i = 0; i < size; i++) {
            drives.add(Drive.read(data));
        }
        return new DriveTerminalPacket(clear, drives);
    }

    private void write(RegistryFriendlyByteBuf data) {
        data.writeBoolean(clear);
        data.writeVarInt(drives.size());
        for (var drive : drives) {
            drive.write(data);
        }
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        if (Minecraft.getInstance().screen instanceof DriveTerminalScreen screen) {
            screen.update(clear, drives);
        }
    }
}
