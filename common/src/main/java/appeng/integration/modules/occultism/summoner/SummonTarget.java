package appeng.integration.modules.occultism.summoner;

import java.util.Optional;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import io.netty.buffer.ByteBuf;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

/**
 * What a Summoner brings into the world.
 *
 * @param soul Whether the id is of a mob, whose soul is used, instead of that of a ritual.
 */
public record SummonTarget(boolean soul, ResourceLocation id) {
    public static final MapCodec<SummonTarget> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Codec.BOOL.fieldOf("soul").forGetter(SummonTarget::soul),
            ResourceLocation.CODEC.fieldOf("id").forGetter(SummonTarget::id))
            .apply(builder, SummonTarget::new));
    public static final StreamCodec<ByteBuf, SummonTarget> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, SummonTarget::soul,
            ResourceLocation.STREAM_CODEC, SummonTarget::id,
            SummonTarget::new);

    public static SummonTarget ofSoul(EntityType<?> type) {
        return new SummonTarget(true, BuiltInRegistries.ENTITY_TYPE.getKey(type));
    }

    public static SummonTarget ofRitual(ResourceLocation recipe) {
        return new SummonTarget(false, recipe);
    }

    /** Null if this is a ritual, or the mob doesn't exist. */
    @Nullable
    public EntityType<?> getMob() {
        return soul ? BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null) : null;
    }

    @Nullable
    public RitualRecipe getRitual(Level level) {
        return !soul
                && level.getRecipeManager().byKey(id).map(RecipeHolder::value).orElse(null) instanceof RitualRecipe r
                        ? r
                        : null;
    }

    public Component getDisplayName() {
        if (soul) {
            return Optional.<EntityType<?>>ofNullable(getMob()).map(EntityType::getDescription)
                    .orElseGet(() -> Component.literal(id.toString()));
        }
        // The name of the item that stands for the ritual
        var path = id.getPath();
        path = path.startsWith("ritual/") ? path.substring("ritual/".length()) : path;
        return Component.translatableWithFallback("item." + id.getNamespace() + ".ritual_dummy."
                + path.replace('/', '.'), id.toString());
    }

    CompoundTag save() {
        var tag = new CompoundTag();
        tag.putBoolean("soul", soul);
        tag.putString("id", id.toString());
        return tag;
    }

    @Nullable
    static SummonTarget load(CompoundTag tag) {
        var id = ResourceLocation.tryParse(tag.getString("id"));
        return id == null || id.getPath().isEmpty() ? null : new SummonTarget(tag.getBoolean("soul"), id);
    }
}
