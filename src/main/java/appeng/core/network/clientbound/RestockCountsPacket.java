/*
 * Based on the restock counter of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.core.network.clientbound;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import appeng.api.stacks.GenericStack;
import appeng.client.RestockCounterOverlay;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;

/**
 * How much the network still has of the items on the hotbar, while restocking is enabled.
 *
 * @param hotbar One entry per hotbar slot, null if nothing is shown for it.
 */
public record RestockCountsPacket(List<@Nullable GenericStack> hotbar) implements ClientboundPacket {

    public static final StreamCodec<RegistryFriendlyByteBuf, RestockCountsPacket> STREAM_CODEC = StreamCodec
            .ofMember(RestockCountsPacket::write, RestockCountsPacket::decode);

    public static final Type<RestockCountsPacket> TYPE = CustomAppEngPayload.createType("restock_counts");

    @Override
    public Type<RestockCountsPacket> type() {
        return TYPE;
    }

    private static RestockCountsPacket decode(RegistryFriendlyByteBuf data) {
        var size = data.readVarInt();
        var hotbar = new ArrayList<@Nullable GenericStack>(size);
        for (int i = 0; i < size; i++) {
            hotbar.add(GenericStack.readBuffer(data));
        }
        return new RestockCountsPacket(hotbar);
    }

    private void write(RegistryFriendlyByteBuf data) {
        data.writeVarInt(hotbar.size());
        for (var entry : hotbar) {
            GenericStack.writeBuffer(entry, data);
        }
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        RestockCounterOverlay.update(hotbar);
    }
}
