package appeng.integration.modules.occultism.summoner;

import java.util.ArrayList;
import java.util.List;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import it.unimi.dsi.fastutil.objects.Object2LongMap;

import appeng.api.config.FuzzyMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSouls;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.chamber.RitualPattern;

/**
 * What a {@link SummonerBlockEntity} needs for a summon. It also offers it to the network, so that missing ingredients
 * can be crafted.
 */
public final class SummonPattern implements IPatternDetails {
    private final SummonTarget target;
    @Nullable
    private final RitualRecipe ritual;
    private final IInput[] inputs;
    private final AEItemKey definition;
    private final SummonKey output;

    private SummonPattern(SummonTarget target, @Nullable RitualRecipe ritual, List<IInput> inputs) {
        this.target = target;
        this.ritual = ritual;
        this.inputs = inputs.toArray(IInput[]::new);
        this.output = new SummonKey(target);
        // There is no item for these, players never see it
        var stack = OccultismContent.SUMMONER.stack();
        stack.set(OccultismContent.ENCODED_SUMMON, target);
        this.definition = AEItemKey.of(stack);
    }

    /**
     * @return Null if there is no such mob or ritual, or a Summoner can't bring it.
     */
    @Nullable
    public static SummonPattern of(SummonTarget target, Level level) {
        if (target.soul()) {
            var mob = target.getMob();
            return mob == null || !MobSouls.hasSoul(mob) ? null
                    : new SummonPattern(target, null, List.of(new SoulInput(MobSoulKey.of(mob))));
        }
        var ritual = target.getRitual(level);
        return ritual == null || !RitualPattern.isSummon(ritual, level) ? null
                : new SummonPattern(target, ritual, RitualPattern.getSummonInputs(ritual));
    }

    public SummonTarget getTarget() {
        return target;
    }

    /** Null for souls. */
    @Nullable
    public RitualRecipe getRitual() {
        return ritual;
    }

    /**
     * Tamed mobs are for the player who asks for them, which a crafting job doesn't know.
     */
    public boolean needsPlayer() {
        return ritual != null && RitualPattern.summonsTamed(ritual);
    }

    /**
     * Looks for each input in the storage.
     *
     * @return In the order of the inputs, with null for those that are missing.
     */
    List<@Nullable AEKey> findInputs(KeyCounter stored, Level level) {
        var reserved = new KeyCounter();
        var found = new ArrayList<@Nullable AEKey>();
        for (var input : inputs) {
            var key = findInput(input, stored, reserved, level);
            if (key != null) {
                reserved.add(key, 1);
            }
            found.add(key);
        }
        return found;
    }

    @Nullable
    private static AEKey findInput(IInput input, KeyCounter stored, KeyCounter reserved, Level level) {
        for (var possible : input.getPossibleInputs()) {
            for (Object2LongMap.Entry<AEKey> entry : stored.findFuzzy(possible.what(), FuzzyMode.IGNORE_ALL)) {
                if (entry.getLongValue() > reserved.get(entry.getKey()) && input.isValid(entry.getKey(), level)) {
                    return entry.getKey();
                }
            }
        }
        return null;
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
        return List.of(new GenericStack(output, 1));
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SummonPattern pattern && pattern.target.equals(target);
    }

    @Override
    public int hashCode() {
        return target.hashCode();
    }

    private record SoulInput(MobSoulKey soul) implements IInput {
        @Override
        public GenericStack[] getPossibleInputs() {
            return new GenericStack[] { new GenericStack(soul, 1) };
        }

        @Override
        public long getMultiplier() {
            return 1;
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return soul.equals(input);
        }

        @Nullable
        @Override
        public AEKey getRemainingKey(AEKey template) {
            return null;
        }
    }

    public static final class Decoder implements IPatternDetailsDecoder {
        @Override
        public boolean isEncodedPattern(ItemStack stack) {
            return stack.has(OccultismContent.ENCODED_SUMMON);
        }

        @Nullable
        @Override
        public IPatternDetails decodePattern(AEItemKey what, Level level) {
            var target = what == null || level == null ? null : what.get(OccultismContent.ENCODED_SUMMON);
            return target == null ? null : of(target, level);
        }
    }
}
