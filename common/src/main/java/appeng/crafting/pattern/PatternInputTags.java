package appeng.crafting.pattern;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;

import appeng.api.crafting.PatternDetailsTooltip;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.localization.GuiText;

/**
 * "Craft tags": pattern inputs that accept any key of a chosen tag. Stored as a separate component on the encoded
 * pattern, indexed by the sparse input slot, so that patterns without it keep decoding as before.
 */
public record PatternInputTags(Map<Integer, ResourceLocation> tags) {

    public PatternInputTags {
        tags = Map.copyOf(tags);
    }

    private record Entry(int slot, ResourceLocation tag) {
        static final Codec<Entry> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                Codec.INT.fieldOf("slot").forGetter(Entry::slot),
                ResourceLocation.CODEC.fieldOf("tag").forGetter(Entry::tag))
                .apply(builder, Entry::new));
    }

    public static final Codec<PatternInputTags> CODEC = Entry.CODEC.listOf().xmap(
            entries -> new PatternInputTags(entries.stream()
                    .collect(Collectors.toMap(Entry::slot, Entry::tag, (a, b) -> a))),
            value -> value.tags.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(e -> new Entry(e.getKey(), e.getValue()))
                    .toList());

    private static final StreamCodec<RegistryFriendlyByteBuf, HashMap<Integer, ResourceLocation>> MAP_STREAM_CODEC = ByteBufCodecs
            .map(HashMap::new, ByteBufCodecs.VAR_INT, ResourceLocation.STREAM_CODEC,
                    AEProcessingPattern.MAX_INPUT_SLOTS);

    public static final StreamCodec<RegistryFriendlyByteBuf, PatternInputTags> STREAM_CODEC = StreamCodec.of(
            (buffer, value) -> MAP_STREAM_CODEC.encode(buffer, new HashMap<>(value.tags)),
            buffer -> new PatternInputTags(MAP_STREAM_CODEC.decode(buffer)));

    public static Map<Integer, ResourceLocation> get(AEItemKey definition) {
        var component = definition.get(AEComponents.PATTERN_INPUT_TAGS);
        return component == null ? Map.of() : component.tags();
    }

    public static void apply(ItemStack pattern, Map<Integer, ResourceLocation> tags) {
        if (tags.isEmpty()) {
            pattern.remove(AEComponents.PATTERN_INPUT_TAGS);
        } else {
            pattern.set(AEComponents.PATTERN_INPUT_TAGS, new PatternInputTags(tags));
        }
    }

    /**
     * The tags the given key has, sorted by id. Only items and fluids can have tags here.
     */
    public static List<ResourceLocation> tagsOf(AEKey key) {
        List<ResourceLocation> result = new ArrayList<>();
        if (key instanceof AEItemKey itemKey) {
            itemKey.getItem().builtInRegistryHolder().tags().forEach(t -> result.add(t.location()));
        } else if (key instanceof AEFluidKey fluidKey) {
            fluidKey.getFluid().builtInRegistryHolder().tags().forEach(t -> result.add(t.location()));
        }
        result.sort(Comparator.comparing(ResourceLocation::toString));
        return result;
    }

    public static boolean isTagged(AEKey key, ResourceLocation tag) {
        if (key instanceof AEItemKey) {
            return key.isTagged(TagKey.create(BuiltInRegistries.ITEM.key(), tag));
        } else if (key instanceof AEFluidKey) {
            return key.isTagged(TagKey.create(BuiltInRegistries.FLUID.key(), tag));
        }
        return false;
    }

    /**
     * All keys without components that belong to the tag, using the same key type as the given key.
     */
    public static List<AEKey> members(AEKey sample, ResourceLocation tag) {
        var result = new ArrayList<AEKey>();
        if (sample instanceof AEItemKey) {
            forEachMember(BuiltInRegistries.ITEM, tag, item -> result.add(AEItemKey.of(item)));
        } else if (sample instanceof AEFluidKey) {
            forEachMember(BuiltInRegistries.FLUID, tag, (Fluid fluid) -> {
                if (fluid.defaultFluidState().isSource()) {
                    result.add(AEFluidKey.of(fluid));
                }
            });
        }
        return result;
    }

    private static <T> void forEachMember(Registry<T> registry, ResourceLocation tag,
            java.util.function.Consumer<T> consumer) {
        registry.getTag(TagKey.create(registry.key(), tag))
                .ifPresent(holders -> holders.forEach(holder -> consumer.accept(holder.value())));
    }

    /**
     * The possible inputs of a tag input: the encoded key first, followed by the other members of the tag.
     */
    static GenericStack[] possibleInputs(GenericStack primary, ResourceLocation tag) {
        var result = new ArrayList<GenericStack>();
        result.add(primary);
        for (var member : members(primary.what(), tag)) {
            // Fuzzy searches for the primary input already cover its other variants
            if (!member.getPrimaryKey().equals(primary.what().getPrimaryKey())) {
                result.add(new GenericStack(member, primary.amount()));
            }
        }
        return result.toArray(GenericStack[]::new);
    }

    /**
     * An input of a pattern after merging equal keys that also use the same tag.
     */
    record CondensedInput(GenericStack stack, @Nullable ResourceLocation tag, List<Integer> slots) {
    }

    /**
     * Like {@link AEPatternHelper#condenseStacks}, but keeps tag inputs apart from exact ones. Tag inputs are sorted
     * last, so that they don't consume the ingredients that an exact input needs.
     */
    static List<CondensedInput> condense(List<GenericStack> sparseInputs, Map<Integer, ResourceLocation> tags) {
        record GroupKey(AEKey what, @Nullable ResourceLocation tag) {
        }

        var amounts = new LinkedHashMap<GroupKey, Long>();
        var slots = new HashMap<GroupKey, List<Integer>>();
        for (int i = 0; i < sparseInputs.size(); i++) {
            var input = sparseInputs.get(i);
            if (input != null) {
                var key = new GroupKey(input.what(), tags.get(i));
                amounts.merge(key, input.amount(), Long::sum);
                slots.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
            }
        }

        if (amounts.isEmpty()) {
            throw new IllegalStateException("No pattern here!");
        }

        var result = new ArrayList<CondensedInput>(amounts.size());
        for (var entry : amounts.entrySet()) {
            var key = entry.getKey();
            result.add(new CondensedInput(new GenericStack(key.what(), entry.getValue()), key.tag(), slots.get(key)));
        }
        result.sort(Comparator.comparing(input -> input.tag() != null));
        return result;
    }

    static void addToTooltip(PatternDetailsTooltip tooltip, List<GenericStack> sparseInputs,
            Map<Integer, ResourceLocation> tags) {
        tags.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .filter(e -> e.getKey() >= 0 && e.getKey() < sparseInputs.size()
                        && sparseInputs.get(e.getKey()) != null)
                .map(e -> Map.entry(sparseInputs.get(e.getKey()).what(), e.getValue()))
                .distinct()
                .forEach(e -> tooltip.addProperty(GuiText.PatternTooltipTag.text(),
                        Component.literal("#" + e.getValue() + " (")
                                .append(e.getKey().getDisplayName())
                                .append(")")));
    }
}
