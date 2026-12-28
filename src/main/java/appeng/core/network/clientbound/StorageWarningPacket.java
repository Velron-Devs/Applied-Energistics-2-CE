/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.core.network.clientbound;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import appeng.api.stacks.AEKeyType;
import appeng.client.gui.me.common.StorageWarningScreen;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;
import appeng.helpers.StorageCapacityScanner;

/**
 * The storage of the network of a just opened terminal is running out of space.
 */
public record StorageWarningPacket(int containerId, List<StorageCapacityScanner.Warning> warnings)
        implements ClientboundPacket {

    public static final StreamCodec<RegistryFriendlyByteBuf, StorageWarningPacket> STREAM_CODEC = StreamCodec
            .ofMember(StorageWarningPacket::write, StorageWarningPacket::decode);

    public static final Type<StorageWarningPacket> TYPE = CustomAppEngPayload.createType("storage_warning");

    @Override
    public Type<StorageWarningPacket> type() {
        return TYPE;
    }

    private static StorageWarningPacket decode(RegistryFriendlyByteBuf data) {
        var containerId = data.readVarInt();
        var size = data.readVarInt();
        var warnings = new ArrayList<StorageCapacityScanner.Warning>(size);
        for (int i = 0; i < size; i++) {
            warnings.add(new StorageCapacityScanner.Warning(AEKeyType.fromRawId(data.readVarInt()),
                    data.readBoolean(), data.readVarInt()));
        }
        return new StorageWarningPacket(containerId, warnings);
    }

    private void write(RegistryFriendlyByteBuf data) {
        data.writeVarInt(containerId);
        data.writeVarInt(warnings.size());
        for (var warning : warnings) {
            data.writeVarInt(warning.keyType().getRawId());
            data.writeBoolean(warning.types());
            data.writeVarInt(warning.remainingPercent());
        }
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        if (player.containerMenu.containerId == containerId) {
            StorageWarningScreen.show(warnings);
        }
    }
}
