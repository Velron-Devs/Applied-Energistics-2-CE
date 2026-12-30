package appeng.integration.modules.occultism.summoner;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;

import appeng.integration.modules.occultism.SoulMobs;

/**
 * Mobs that a Summoner brought into the world, which know where they come from.
 */
final class SummonedMobs {

    private SummonedMobs() {
    }

    static void markOwner(Entity entity, BlockPos summoner) {
        entity.addTag(SoulMobs.getSummonerTag(summoner.asLong()));
    }

    static boolean isOwnedBy(Entity entity, BlockPos summoner) {
        return entity.getTags().contains(SoulMobs.getSummonerTag(summoner.asLong()));
    }

    // Slimes come out small, unlike what their type says about its spawn size
    static boolean hasRoom(Level level, EntityType<?> type, BlockPos pos) {
        return level.noCollision(type.getDimensions().makeBoundingBox(pos.getBottomCenter()));
    }

    /**
     * A mob without drops, as otherwise its soul would be worth them again and again.
     *
     * @return Null if something kept it from appearing.
     */
    @Nullable
    static <T extends Entity> T spawnFromSoul(ServerLevel level, EntityType<T> type, BlockPos pos) {
        var mob = type.spawn(level, spawned -> {
            // Larger ones split into others that would have drops
            if (spawned instanceof Slime slime) {
                slime.setSize(1, true);
            }
            spawned.addTag(SoulMobs.FROM_SOUL);
        }, pos, MobSpawnType.MOB_SUMMONED, false, false);
        if (mob != null) {
            // It may have come with a mount or a rider
            mob.getRootVehicle().getSelfAndPassengers().forEach(other -> other.addTag(SoulMobs.FROM_SOUL));
        }
        return mob;
    }
}
