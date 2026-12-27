package appeng.recipes.handlers;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import appeng.recipes.AERecipeTypes;

/**
 * What grows in a {@link appeng.blockentity.misc.CrystalGrowthChamberBlockEntity crystal growth chamber} from a budding
 * block, which has up to four stages from best to most worn. A crystal may wear the block down a stage. The last stage
 * breaks, and a flawless block never wears.
 * <p>
 * The optional catalyst renews a worn block a stage, but never up to flawless. The optional base is what the last stage
 * leaves behind when it breaks, and the catalyst renews it into the most worn stage.
 */
public class CrystalGrowthRecipe implements Recipe<RecipeInput> {
    /**
     * The stages, from best to most worn.
     */
    public static final int FLAWLESS = 0;
    public static final int FLAWED = 1;
    public static final int CHIPPED = 2;
    public static final int DAMAGED = 3;
    private static final int STAGES = 4;

    public static final MapCodec<CrystalGrowthRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("flawless").forGetter(r -> r.stage(FLAWLESS)),
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("flawed").forGetter(r -> r.stage(FLAWED)),
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("chipped").forGetter(r -> r.stage(CHIPPED)),
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("damaged").forGetter(r -> r.stage(DAMAGED)),
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("base").forGetter(CrystalGrowthRecipe::base),
            BuiltInRegistries.ITEM
                    .byNameCodec()
                    .optionalFieldOf("catalyst")
                    .forGetter(CrystalGrowthRecipe::catalyst),
            ItemStack.CODEC.fieldOf("result").forGetter(CrystalGrowthRecipe::getResultItem))
            .apply(builder, CrystalGrowthRecipe::new));

    private static final StreamCodec<RegistryFriendlyByteBuf, Optional<Item>> ITEM_STREAM_CODEC = ByteBufCodecs
            .optional(ByteBufCodecs.registry(Registries.ITEM));

    public static final StreamCodec<RegistryFriendlyByteBuf, CrystalGrowthRecipe> STREAM_CODEC = StreamCodec.of(
            (buffer, recipe) -> {
                for (var stage : recipe.stages) {
                    ITEM_STREAM_CODEC.encode(buffer, stage);
                }
                ITEM_STREAM_CODEC.encode(buffer, recipe.base);
                ITEM_STREAM_CODEC.encode(buffer, recipe.catalyst);
                ItemStack.STREAM_CODEC.encode(buffer, recipe.result);
            },
            buffer -> new CrystalGrowthRecipe(
                    ITEM_STREAM_CODEC.decode(buffer),
                    ITEM_STREAM_CODEC.decode(buffer),
                    ITEM_STREAM_CODEC.decode(buffer),
                    ITEM_STREAM_CODEC.decode(buffer),
                    ITEM_STREAM_CODEC.decode(buffer),
                    ITEM_STREAM_CODEC.decode(buffer),
                    ItemStack.STREAM_CODEC.decode(buffer)));

    public static final RecipeSerializer<CrystalGrowthRecipe> SERIALIZER = new RecipeSerializer<>() {
        @Override
        public MapCodec<CrystalGrowthRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CrystalGrowthRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    };

    private final List<Optional<Item>> stages;
    private final Optional<Item> base;
    private final Optional<Item> catalyst;
    private final ItemStack result;

    public CrystalGrowthRecipe(
            Optional<Item> flawless,
            Optional<Item> flawed,
            Optional<Item> chipped,
            Optional<Item> damaged,
            Optional<Item> base,
            Optional<Item> catalyst,
            ItemStack result) {
        this.stages = List.of(flawless, flawed, chipped, damaged);
        this.base = base;
        this.catalyst = catalyst;
        this.result = result;
    }

    /**
     * The recipe that grows from this item at any stage, or that has it as its base, or null.
     */
    @Nullable
    public static CrystalGrowthRecipe find(Level level, ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }
        for (var holder : level.getRecipeManager().byType(AERecipeTypes.CRYSTAL_GROWTH)) {
            if (holder.value().stageOf(stack) >= 0 || holder.value().isBase(stack)) {
                return holder.value();
            }
        }
        return null;
    }

    /**
     * Whether some recipe renews its blocks with this item.
     */
    public static boolean isAnyCatalyst(Level level, ItemStack stack) {
        for (var holder : level.getRecipeManager().byType(AERecipeTypes.CRYSTAL_GROWTH)) {
            if (holder.value().isCatalyst(stack)) {
                return true;
            }
        }
        return false;
    }

    public Optional<Item> stage(int stage) {
        return stages.get(stage);
    }

    public Optional<Item> base() {
        return base;
    }

    public Optional<Item> catalyst() {
        return catalyst;
    }

    public ItemStack getResultItem() {
        return result;
    }

    /**
     * The stage of this item in this recipe, or -1.
     */
    public int stageOf(ItemStack stack) {
        for (var stage = 0; stage < STAGES; stage++) {
            var item = stages.get(stage);
            if (item.isPresent() && stack.is(item.get())) {
                return stage;
            }
        }
        return -1;
    }

    public boolean isBase(ItemStack stack) {
        return base.isPresent() && stack.is(base.get());
    }

    public boolean isCatalyst(ItemStack stack) {
        return catalyst.isPresent() && stack.is(catalyst.get());
    }

    /**
     * What a block of this stage wears down to: the next stage the recipe has, or nothing when it breaks. Never called
     * for a flawless one.
     */
    public Optional<Item> wornStage(int stage) {
        for (var next = stage + 1; next < STAGES; next++) {
            if (stages.get(next).isPresent()) {
                return stages.get(next);
            }
        }
        return Optional.empty();
    }

    /**
     * Whether this stage is the last one, which breaks when it wears.
     */
    public boolean isLastStage(int stage) {
        return stage != FLAWLESS && wornStage(stage).isEmpty();
    }

    /**
     * What the catalyst renews a block of this stage to: the stage before it the recipe has, but never flawless. Empty
     * for flawed and flawless, or without a catalyst.
     */
    public Optional<Item> renewedStage(int stage) {
        if (catalyst.isEmpty()) {
            return Optional.empty();
        }
        for (var previous = stage - 1; previous > FLAWLESS; previous--) {
            if (stages.get(previous).isPresent()) {
                return stages.get(previous);
            }
        }
        return Optional.empty();
    }

    /**
     * What the catalyst turns the base into: the most worn stage the recipe has (not flawless).
     */
    public Optional<Item> renewedBase() {
        if (catalyst.isEmpty() || base.isEmpty()) {
            return Optional.empty();
        }
        return renewedStage(STAGES);
    }

    /**
     * The chamber slot of a row that holds a stage: flawless and flawed share the first.
     */
    public static int slotOf(int stage) {
        return Math.max(0, stage - 1);
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public RecipeSerializer<CrystalGrowthRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public RecipeType<CrystalGrowthRecipe> getType() {
        return AERecipeTypes.CRYSTAL_GROWTH;
    }
}
