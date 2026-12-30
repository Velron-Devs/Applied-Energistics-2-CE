package appeng.integration.modules.occultism.machine;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import appeng.integration.modules.occultism.OccultismHooks;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;

/**
 * A tame spirit inside of a machine.
 *
 * @param name Its own name, or empty
 * @param job  The id of the job that it was summoned for, or empty
 * @param data Everything else about it. Not known to clients in the world
 */
public record CapturedSpirit(EntityType<?> type, String name, int skin, String job, CompoundTag data) {

    public static final Codec<CapturedSpirit> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("type").forGetter(CapturedSpirit::type),
            Codec.STRING.optionalFieldOf("name", "").forGetter(CapturedSpirit::name),
            Codec.INT.optionalFieldOf("skin", 0).forGetter(CapturedSpirit::skin),
            Codec.STRING.optionalFieldOf("job", "").forGetter(CapturedSpirit::job),
            CompoundTag.CODEC.optionalFieldOf("data", new CompoundTag()).forGetter(CapturedSpirit::data))
            .apply(builder, CapturedSpirit::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, CapturedSpirit> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.registry(net.minecraft.core.registries.Registries.ENTITY_TYPE), CapturedSpirit::type,
            ByteBufCodecs.STRING_UTF8, CapturedSpirit::name,
            ByteBufCodecs.VAR_INT, CapturedSpirit::skin,
            ByteBufCodecs.STRING_UTF8, CapturedSpirit::job,
            ByteBufCodecs.TRUSTED_COMPOUND_TAG, CapturedSpirit::data,
            CapturedSpirit::new);

    /** What belongs to the place where it was, or must not exist twice. */
    private static final List<String> NOT_KEPT = List.of("UUID", "Pos", "Motion", "Rotation", "Passengers",
            "FallDistance", "leash");

    @Nullable
    private static ChamberTier getTier(EntityType<?> type) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (!id.getNamespace().equals("occultism")) {
            return null;
        }
        return switch (id.getPath()) {
            case "foliot" -> ChamberTier.FOLIOT;
            case "djinni" -> ChamberTier.DJINNI;
            case "afrit" -> ChamberTier.AFRIT;
            case "marid" -> ChamberTier.MARID;
            default -> null;
        };
    }

    public static boolean canCapture(Entity entity) {
        return entity instanceof TamableAnimal && getTier(entity.getType()) != null;
    }

    public static CapturedSpirit of(Entity spirit) {
        var data = spirit.saveWithoutId(new CompoundTag());
        NOT_KEPT.forEach(data::remove);
        var name = spirit.getCustomName();
        return new CapturedSpirit(spirit.getType(), name == null ? "" : name.getString(),
                OccultismHooks.getSkin(spirit), OccultismHooks.getJob(spirit), data);
    }

    /**
     * For tests and the like, a spirit that was never in the world.
     */
    public static CapturedSpirit of(ChamberTier tier, String job) {
        var id = ResourceLocation.fromNamespaceAndPath("occultism", tier.name().toLowerCase(java.util.Locale.ROOT));
        return new CapturedSpirit(BuiltInRegistries.ENTITY_TYPE.get(id), "", 0, job, new CompoundTag());
    }

    public ChamberTier getTier() {
        var tier = getTier(type);
        return tier == null ? ChamberTier.FOLIOT : tier;
    }

    public Component getDisplayName() {
        var kind = getTier().getDisplayName();
        return name.isEmpty() ? kind : OccultismText.MachineSpiritName.text(name, kind);
    }

    /**
     * What a client needs to show it.
     */
    CapturedSpirit withoutData() {
        return new CapturedSpirit(type, name, skin, job, new CompoundTag());
    }

    /**
     * @return The spirit, which is not in the world yet, or null.
     */
    @Nullable
    public Entity create(Level level) {
        var entity = type.create(level);
        if (entity == null || !canCapture(entity)) {
            return null;
        }
        if (!data.isEmpty()) {
            entity.load(data.copy());
        } else {
            if (!name.isEmpty()) {
                entity.setCustomName(Component.literal(name));
            }
            if (level.isClientSide()) {
                OccultismHooks.setJob(entity, job);
            }
        }
        OccultismHooks.setSkin(entity, skin);
        return entity;
    }

    /**
     * Lets it go. It stays with its owner, if that is who does this, or goes with the player.
     */
    public boolean release(Player player, double x, double y, double z) {
        var level = player.level();
        if (!(create(level) instanceof TamableAnimal spirit)) {
            return false;
        }
        spirit.moveTo(x, y, z, level.random.nextFloat() * 360, 0);
        if (!player.getUUID().equals(spirit.getOwnerUUID())) {
            spirit.tame(player);
        }
        return level.addFreshEntity(spirit);
    }
}
