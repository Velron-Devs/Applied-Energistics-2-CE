/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.core.network.upload;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;
import appeng.client.gui.upload.ProviderSelectScreen;

/**
 * The pattern providers the encoded pattern can be uploaded to.
 */
public record PatternProviderListPacket(int containerId, List<Entry> providers) implements ClientboundPacket {

    public record Entry(Component name, int emptySlots) {
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, PatternProviderListPacket> STREAM_CODEC = StreamCodec
            .ofMember(PatternProviderListPacket::write, PatternProviderListPacket::decode);

    public static final Type<PatternProviderListPacket> TYPE = CustomAppEngPayload
            .createType("pattern_provider_list");

    @Override
    public Type<PatternProviderListPacket> type() {
        return TYPE;
    }

    private static PatternProviderListPacket decode(RegistryFriendlyByteBuf data) {
        var containerId = data.readVarInt();
        var size = data.readVarInt();
        var providers = new ArrayList<Entry>(size);
        for (int i = 0; i < size; i++) {
            providers.add(new Entry(ComponentSerialization.TRUSTED_STREAM_CODEC.decode(data), data.readVarInt()));
        }
        return new PatternProviderListPacket(containerId, providers);
    }

    private void write(RegistryFriendlyByteBuf data) {
        data.writeVarInt(containerId);
        data.writeVarInt(providers.size());
        for (var provider : providers) {
            ComponentSerialization.TRUSTED_STREAM_CODEC.encode(data, provider.name());
            data.writeVarInt(provider.emptySlots());
        }
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void handleOnClient(Player player) {
        ProviderSelectScreen.open(containerId, providers);
    }
}
