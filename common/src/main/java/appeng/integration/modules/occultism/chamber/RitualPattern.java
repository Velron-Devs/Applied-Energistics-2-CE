package appeng.integration.modules.occultism.chamber;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.klikli_dev.occultism.common.item.spirit.MinerSpiritItem;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.crafting.recipe.SpiritFireRecipe;
import com.klikli_dev.occultism.util.ItemNBTUtil;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSouls;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulMobs;

/**
 * A ritual, a recipe of the spirit fire or a Soul Gem to fill, that a {@link RitualChamberBlockEntity} offers to the
 * network.
 */
public final class RitualPattern implements IPatternDetails {
    private static final Set<ResourceLocation> CRAFT_TYPES = Set.of(id("craft"), id("craft_with_spirit_name"),
            id("craft_miner_spirit"));
    private static final ResourceLocation SUMMON_TYPE = id("summon");
    private static final Set<ResourceLocation> TAMED_TYPES = Set.of(id("summon_tamed"),
            id("summon_with_chance_of_chicken_tamed"));
    private static final Set<ResourceLocation> SUMMON_TYPES = Set.of(SUMMON_TYPE, id("summon_wild"),
            id("summon_spirit_with_job"));
    /** Their spirits have to be fought. */
    private static final Set<ResourceLocation> UNBOUND_PENTACLES = Set.of(id("summon_unbound_afrit"),
            id("summon_unbound_marid"));
    /** Not a recipe: a Soul Gem that is filled with a soul of the network. */
    private static final ResourceLocation FILL_SOUL_GEM = AppEng.makeId("fill_soul_gem");
    private static final ResourceLocation SOUL_GEM = id("soul_gem");
    private static final ResourceLocation REPAIR_TYPE = id("repair");

    private final AEItemKey definition;
    private final Encoded encoded;
    @Nullable
    private final RitualRecipe ritual;
    private final IInput[] inputs;
    private final GenericStack output;

    private RitualPattern(Encoded encoded, @Nullable RitualRecipe ritual, List<IInput> inputs, GenericStack output) {
        this.encoded = encoded;
        this.ritual = ritual;
        this.inputs = inputs.toArray(IInput[]::new);
        this.output = output;
        // There is no item for these, players never see it
        var stack = OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.FOLIOT).stack();
        stack.set(OccultismContent.ENCODED_RITUAL, encoded);
        this.definition = AEItemKey.of(stack);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("occultism", path);
    }

    /**
     * Rituals that craft an item, or summon a mob that is only there to be killed for its drops.
     */
    static boolean isAutomatable(RitualRecipe recipe, Level level) {
        return (CRAFT_TYPES.contains(recipe.getRitualType()) || isLootSummon(recipe, level))
                && hasItems(recipe, level);
    }

    private static boolean hasItems(RitualRecipe recipe, Level level) {
        return !recipe.getResultItem(level.registryAccess()).isEmpty()
                && recipe.getActivationItem().getItems().length > 0
                && recipe.getIngredients().stream().allMatch(i -> i.getItems().length > 0);
    }

    /**
     * Rituals whose mob stays in the world, which are for the Summoner.
     */
    public static boolean isSummon(RitualRecipe recipe, Level level) {
        return (SUMMON_TYPES.contains(recipe.getRitualType()) || summonsTamed(recipe))
                && (recipe.getEntityToSummon() != null || recipe.getEntityTagToSummon() != null)
                && !isLootSummon(recipe, level) && hasItems(recipe, level);
    }

    public static boolean summonsTamed(RitualRecipe recipe) {
        return TAMED_TYPES.contains(recipe.getRitualType());
    }

    /**
     * The first is the item that starts the ritual. What the player would use nearby is given back.
     */
    public static List<IInput> getSummonInputs(RitualRecipe recipe) {
        var inputs = getRitualInputs(recipe);
        if (recipe.requiresItemUse()) {
            inputs.add(new UsedInput(new IngredientInput(recipe.getItemToUse())));
        }
        return inputs;
    }

    private static boolean isLootSummon(RitualRecipe recipe, Level level) {
        if (!SUMMON_TYPE.equals(recipe.getRitualType()) || recipe.getEntityToSummon() == null
                || UNBOUND_PENTACLES.contains(recipe.getPentacleId())) {
            return false;
        }
        // Eggs and icons stand for a mob that stays
        var result = recipe.getResultItem(level.registryAccess()).getItem();
        var path = BuiltInRegistries.ITEM.getKey(result).getPath();
        return !(result instanceof SpawnEggItem) && !path.endsWith("_icon") && !path.startsWith("spawn_egg/");
    }

    /**
     * Rituals that repair the lamps of mining spirits.
     */
    static boolean isRepair(RitualRecipe recipe) {
        var targets = recipe.getActivationItem().getItems();
        return REPAIR_TYPE.equals(recipe.getRitualType()) && targets.length > 0
                && Arrays.stream(targets).allMatch(target -> target.getItem() instanceof MinerSpiritItem)
                && recipe.getIngredients().stream().allMatch(i -> i.getItems().length > 0);
    }

    private static List<IInput> getRitualInputs(RitualRecipe recipe) {
        var inputs = new ArrayList<IInput>();
        inputs.add(new IngredientInput(recipe.getActivationItem()));
        addIngredients(inputs, recipe);
        if (recipe.requiresSacrifice()) {
            inputs.add(new SoulInput(recipe.getEntityToSacrifice()));
        }
        return inputs;
    }

    static RitualPattern ofRitual(ResourceLocation id, RitualRecipe recipe, Level level) {
        var inputs = getRitualInputs(recipe);
        var result = recipe.getResultItem(level.registryAccess()).copy();
        if (isLootSummon(recipe, level)) {
            result = new ItemStack(result.getItem());
        } else if (result.getItem() instanceof MinerSpiritItem) {
            result.getItem().onCraftedBy(result, level, null);
        }
        if (result.getItem() instanceof MinerSpiritItem
                || recipe.getRitualType().equals(id("craft_with_spirit_name"))) {
            ItemNBTUtil.setBoundSpiritName(result, ChamberLine.getSpirit(recipe.getPentacleId()).getSpiritName());
        }
        return new RitualPattern(new Encoded(id, Optional.empty()), recipe, inputs,
                new GenericStack(AEItemKey.of(result), result.getCount()));
    }

    /**
     * @param repaired The lamp without damage, but with everything else that it has.
     */
    static RitualPattern ofRepair(ResourceLocation id, RitualRecipe recipe, AEItemKey repaired) {
        var inputs = new ArrayList<IInput>();
        inputs.add(new WornInput(repaired));
        addIngredients(inputs, recipe);
        return new RitualPattern(new Encoded(id, Optional.of(new GenericStack(repaired, 1))), recipe, inputs,
                new GenericStack(repaired, 1));
    }

    public static AEItemKey withDamage(AEItemKey key, int damage) {
        var stack = key.toStack();
        stack.setDamageValue(damage);
        return AEItemKey.of(stack);
    }

    @Nullable
    static RitualPattern ofSpiritFire(ResourceLocation id, SpiritFireRecipe recipe, Level level) {
        var result = recipe.getResultItem(level.registryAccess());
        var ingredients = recipe.getIngredients();
        if (result.isEmpty() || ingredients.isEmpty() || ingredients.getFirst().getItems().length == 0) {
            return null;
        }
        return new RitualPattern(new Encoded(id, Optional.empty()), null,
                List.of(new IngredientInput(ingredients.getFirst())),
                new GenericStack(AEItemKey.of(result), result.getCount()));
    }

    /**
     * A Soul Gem with the mob inside, which drops nothing as it comes from a soul.
     */
    static AEItemKey getFilledGem(MobSoulKey soul) {
        var mob = soul.toTag(null);
        var tags = new ListTag();
        tags.add(StringTag.valueOf(SoulMobs.FROM_SOUL));
        mob.put("Tags", tags);
        var gem = new ItemStack(BuiltInRegistries.ITEM.get(SOUL_GEM));
        gem.set(DataComponents.ENTITY_DATA, CustomData.of(mob));
        return AEItemKey.of(gem);
    }

    static RitualPattern ofSoulGem(MobSoulKey soul) {
        var filled = new GenericStack(getFilledGem(soul), 1);
        return new RitualPattern(new Encoded(FILL_SOUL_GEM, Optional.of(filled)), null,
                List.of(new ExactInput(AEItemKey.of(BuiltInRegistries.ITEM.get(SOUL_GEM))), new ExactInput(soul)),
                filled);
    }

    /**
     * @return Null if this is not for a Soul Gem.
     */
    @Nullable
    static RitualPattern decodeSoulGem(Encoded encoded) {
        if (!encoded.recipe().equals(FILL_SOUL_GEM) || encoded.repaired().isEmpty()
                || !(encoded.repaired().get().what() instanceof AEItemKey gem)) {
            return null;
        }
        var contents = MobSouls.getContents(gem.toStack());
        return contents == null ? null : ofSoulGem(contents.soul());
    }

    private static void addIngredients(List<IInput> inputs, RitualRecipe recipe) {
        for (var ingredient : recipe.getIngredients()) {
            inputs.add(new IngredientInput(ingredient));
        }
    }

    public ResourceLocation getRecipeId() {
        return encoded.recipe();
    }

    /**
     * Null for the spirit fire and Soul Gems.
     */
    @Nullable
    public RitualRecipe getRitual() {
        return ritual;
    }

    boolean summonsForLoot(Level level) {
        return ritual != null && isLootSummon(ritual, level);
    }

    @Override
    public AEItemKey getDefinition() {
        return definition;
    }

    @Override
    public IInput[] getInputs() {
        return inputs;
    }

    @Override
    public List<GenericStack> getOutputs() {
        return List.of(output);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RitualPattern pattern && pattern.definition.equals(definition);
    }

    @Override
    public int hashCode() {
        return definition.hashCode();
    }

    private interface SingleInput extends IInput {
        @Override
        default long getMultiplier() {
            return 1;
        }

        @Nullable
        @Override
        default AEKey getRemainingKey(AEKey template) {
            return null;
        }
    }

    private record IngredientInput(Ingredient ingredient, GenericStack[] getPossibleInputs) implements SingleInput {
        private IngredientInput(Ingredient ingredient) {
            this(ingredient, Arrays.stream(ingredient.getItems()).filter(stack -> !stack.isEmpty()).map(AEItemKey::of)
                    .distinct().map(key -> new GenericStack(key, 1)).toArray(GenericStack[]::new));
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input instanceof AEItemKey item && item.matches(ingredient);
        }
    }

    private record ExactInput(AEKey key) implements SingleInput {
        @Override
        public GenericStack[] getPossibleInputs() {
            return new GenericStack[] { new GenericStack(key, 1) };
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return key.equals(input);
        }
    }

    private record UsedInput(IngredientInput item) implements SingleInput {
        @Override
        public GenericStack[] getPossibleInputs() {
            return item.getPossibleInputs();
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return item.isValid(input, level);
        }

        @Override
        public AEKey getRemainingKey(AEKey template) {
            return template;
        }
    }

    /**
     * The mob that would be sacrificed.
     */
    private record SoulInput(TagKey<EntityType<?>> tag, GenericStack[] getPossibleInputs) implements SingleInput {
        private SoulInput(TagKey<EntityType<?>> tag) {
            this(tag, BuiltInRegistries.ENTITY_TYPE.stream().filter(type -> type.is(tag) && MobSouls.hasSoul(type))
                    .map(type -> new GenericStack(MobSoulKey.of(type), 1)).toArray(GenericStack[]::new));
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input instanceof MobSoulKey soul && soul.getEntityType().is(tag);
        }
    }

    private record WornInput(AEItemKey repaired, GenericStack[] getPossibleInputs) implements SingleInput {
        private WornInput(AEItemKey repaired) {
            this(repaired, new GenericStack[] { new GenericStack(withDamage(repaired, 1), 1) });
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input instanceof AEItemKey item && item.getItem() == repaired.getItem()
                    && item.getReadOnlyStack().getDamageValue() > 0 && withDamage(item, 0).equals(repaired);
        }
    }

    /**
     * Lets a crafting job go on after the world was loaded again.
     */
    public record Encoded(ResourceLocation recipe, Optional<GenericStack> repaired) {
        public static final Codec<Encoded> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                ResourceLocation.CODEC.fieldOf("recipe").forGetter(Encoded::recipe),
                GenericStack.CODEC.optionalFieldOf("repaired").forGetter(Encoded::repaired))
                .apply(builder, Encoded::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Encoded> STREAM_CODEC = StreamCodec.composite(
                ResourceLocation.STREAM_CODEC, Encoded::recipe,
                ByteBufCodecs.optional(GenericStack.STREAM_CODEC),
                Encoded::repaired,
                Encoded::new);
    }

    public static final class Decoder implements IPatternDetailsDecoder {
        @Override
        public boolean isEncodedPattern(ItemStack stack) {
            return stack.has(OccultismContent.ENCODED_RITUAL);
        }

        @Nullable
        @Override
        public IPatternDetails decodePattern(AEItemKey what, Level level) {
            var encoded = what == null || level == null ? null : what.get(OccultismContent.ENCODED_RITUAL);
            return encoded == null ? null : ChamberRituals.get(level).decode(encoded, level);
        }
    }
}
