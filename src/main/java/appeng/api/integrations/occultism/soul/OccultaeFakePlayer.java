package appeng.api.integrations.occultism.soul;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;

public final class OccultaeFakePlayer {
   public static final GameProfile PROFILE = new GameProfile(UUID.nameUUIDFromBytes("ae2:reliquary".getBytes()), "[Occult AE]");

   private OccultaeFakePlayer() {
   }

   public static FakePlayer get(ServerLevel level) {
      return FakePlayerFactory.get(level, PROFILE);
   }

   public static boolean is(Object entity) {
      return entity instanceof FakePlayer player && PROFILE.getId().equals(player.getUUID());
   }
}
