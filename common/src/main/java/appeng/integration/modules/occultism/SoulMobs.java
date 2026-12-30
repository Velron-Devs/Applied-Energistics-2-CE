package appeng.integration.modules.occultism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.Entity;

/**
 * Mobs made from a soul. This must also load without Occultism, as all mobs go through here.
 */
public final class SoulMobs {
    /** They drop nothing, but their soul can be taken again. */
    public static final String FROM_SOUL = "ae2.from_soul";
    /** Followed by the position. */
    private static final String SUMMONER = "ae2.summoner.";

    private SoulMobs() {
    }

    public static boolean isFromSoul(Entity entity) {
        return entity.getTags().contains(FROM_SOUL);
    }

    public static void copyTo(Entity from, @Nullable Entity to) {
        if (to != null) {
            from.getTags().stream().filter(tag -> tag.equals(FROM_SOUL) || tag.startsWith(SUMMONER))
                    .forEach(to::addTag);
        }
    }

    public static String getSummonerTag(long pos) {
        return SUMMONER + pos;
    }
}
