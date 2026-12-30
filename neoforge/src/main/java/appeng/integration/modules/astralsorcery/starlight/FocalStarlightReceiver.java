package appeng.integration.modules.astralsorcery.starlight;

import java.util.Optional;

import net.minecraft.server.level.ServerLevel;

import hellfirepvp.astralsorcery.common.starlight.transmission.StarlightTransmissionPacket;

/** Transient, unfocused input for an actual AS focus crystal. Never saved as a focal point. */
public interface FocalStarlightReceiver {
    void appliedas$receiveFocalStarlight(ServerLevel level, StarlightTransmissionPacket packet);

    Optional<StarlightTransmissionPacket> appliedas$produceFocusedStarlight(ServerLevel level);
}
