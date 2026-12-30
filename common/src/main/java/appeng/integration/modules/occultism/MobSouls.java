package appeng.integration.modules.occultism;

import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;

import appeng.core.AEConfig;
import appeng.core.AppEng;

/**
 * Which mobs have a soul, and which items hold a mob.
 */
public final class MobSouls {
    /** Mobs without a soul, besides players, armor stands and bosses. */
    public static final TagKey<EntityType<?>> SOULLESS = TagKey.create(Registries.ENTITY_TYPE,
            AppEng.makeId("soulless"));

    private static final TagKey<EntityType<?>> BOSSES = TagKey.create(Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath("c", "bosses"));
    // Entity tags are saved with the mob on every loader
    private static final String TAKEN = "ae2.soul_taken";
    private static final double DEFAULT_HEALTH = 20;

    /**
     * @param reusable False if it breaks when the mob gets out.
     */
    private record Container(ResourceLocation item, ResourceLocation component, boolean reusable) {
        Container(String item, String component, boolean reusable) {
            this(ResourceLocation.parse(item), ResourceLocation.parse(component), reusable);
        }
    }

    private static final List<Container> CONTAINERS = List.of(
            new Container("occultism:soul_gem", "minecraft:entity_data", true),
            new Container("occultism:trinity_gem", "minecraft:entity_data", true),
            new Container("occultism:fragile_soul_gem", "minecraft:entity_data", false),
            new Container("enderio:soul_vial", "enderio:soul", true),
            new Container("industrialforegoing:mob_imprisonment_tool", "industrialforegoing:mob_imprisonment", true));

    /**
     * @param empty What is left of the container, which may be nothing.
     */
    public record Contents(MobSoulKey soul, ItemStack empty) {
    }

    private MobSouls() {
    }

    public static boolean hasSoul(EntityType<?> type) {
        return type != EntityType.PLAYER && type != EntityType.ARMOR_STAND && DefaultAttributes.hasSupplier(type)
                && !type.is(BOSSES) && !type.is(SOULLESS);
    }

    /**
     * Each mob only has one soul, even if it dies twice.
     */
    public static boolean canTakeSoul(LivingEntity mob) {
        return hasSoul(mob.getType()) && !mob.getTags().contains(TAKEN);
    }

    public static void markTaken(LivingEntity mob) {
        mob.addTag(TAKEN);
    }

    @SuppressWarnings("unchecked")
    public static double getMaxHealth(EntityType<?> type) {
        if (DefaultAttributes.hasSupplier(type)) {
            var attributes = DefaultAttributes.getSupplier((EntityType<? extends LivingEntity>) type);
            if (attributes.hasAttribute(Attributes.MAX_HEALTH)) {
                return attributes.getBaseValue(Attributes.MAX_HEALTH);
            }
        }
        return DEFAULT_HEALTH;
    }

    /**
     * The energy for one soul of a mob that dies.
     */
    public static double getHarvestCost(EntityType<?> type) {
        var config = AEConfig.instance();
        return config.getSoulAltarEnergyPerMob() + config.getSoulAltarEnergyPerHealth() * getMaxHealth(type);
    }

    /**
     * What a filter is set to with this item: also works with spawn eggs.
     */
    @Nullable
    public static MobSoulKey getFilter(ItemStack stack) {
        if (stack.getItem() instanceof SpawnEggItem egg) {
            return MobSoulKey.of(egg.getType(stack));
        }
        var contents = getContents(stack);
        return contents == null ? null : contents.soul();
    }

    /**
     * @return The soul in one of these items, or null if it holds no mob with a soul.
     */
    @Nullable
    public static Contents getContents(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        for (var container : CONTAINERS) {
            if (!container.item().equals(id)) {
                continue;
            }
            var component = BuiltInRegistries.DATA_COMPONENT_TYPE.get(container.component());
            var value = component == null ? null : stack.getComponents().getTyped(component);
            if (value == null) {
                return null;
            }
            var type = value.encodeValue(NbtOps.INSTANCE).result().flatMap(MobSouls::findEntityType)
                    .filter(MobSouls::hasSoul).orElse(null);
            if (type == null) {
                return null;
            }
            var empty = ItemStack.EMPTY;
            if (container.reusable()) {
                empty = stack.copyWithCount(1);
                empty.remove(component);
            }
            return new Contents(MobSoulKey.of(type), empty);
        }
        return null;
    }

    // Each mod saves the mob in its own way, at some depth.
    private static Optional<EntityType<?>> findEntityType(Tag tag) {
        if (tag instanceof CompoundTag compound) {
            for (var name : List.of("id", "entity")) {
                if (compound.contains(name, Tag.TAG_STRING)) {
                    var type = EntityType.byString(compound.getString(name));
                    if (type.isPresent()) {
                        return type;
                    }
                }
            }
            for (var name : compound.getAllKeys()) {
                var type = findEntityType(compound.get(name));
                if (type.isPresent()) {
                    return type;
                }
            }
        }
        return Optional.empty();
    }
}
