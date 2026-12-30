package appeng.integration.modules.occultism;

import java.util.List;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

/**
 * Like budding amethyst, but it only grows near spirit fire.
 */
public class SpiritGeodeBlock extends Block {
    public static final int FIRE_RADIUS = 3;

    private static final MapCodec<SpiritGeodeBlock> CODEC = simpleCodec(SpiritGeodeBlock::new);
    private static final int GROWTH_CHANCE = 5;
    private static final List<ResourceLocation> FIRES = List.of(
            ResourceLocation.fromNamespaceAndPath("occultism", "spirit_fire"),
            ResourceLocation.fromNamespaceAndPath("occultism", "spirit_campfire"));

    private SpiritGeodeBlock(Properties properties) {
        super(properties);
    }

    public SpiritGeodeBlock() {
        this(BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                .randomTicks().lightLevel(state -> 3));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROWTH_CHANCE) == 0 && isNearFire(level, pos)) {
            grow(level, pos, Direction.getRandom(random));
        }
    }

    public static boolean isNearFire(Level level, BlockPos pos) {
        for (var at : BlockPos.betweenClosed(pos.offset(-FIRE_RADIUS, -FIRE_RADIUS, -FIRE_RADIUS),
                pos.offset(FIRE_RADIUS, FIRE_RADIUS, FIRE_RADIUS))) {
            if (at.distSqr(pos) <= FIRE_RADIUS * FIRE_RADIUS
                    && FIRES.contains(BuiltInRegistries.BLOCK.getKey(level.getBlockState(at).getBlock()))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Lets a bud sprout on that side, or the one there grow.
     */
    public static boolean grow(ServerLevel level, BlockPos pos, Direction side) {
        var at = pos.relative(side);
        var current = level.getBlockState(at);
        var stages = OccultismContent.SPIRIT_QUARTZ_STAGES;
        var next = -1;
        if (BuddingAmethystBlock.canClusterGrowAtState(current)) {
            next = 0;
        } else {
            for (var stage = 0; stage < stages.size() - 1; stage++) {
                if (current.is(stages.get(stage).block()) && current.getValue(AmethystClusterBlock.FACING) == side) {
                    next = stage + 1;
                }
            }
        }
        if (next < 0) {
            return false;
        }
        level.setBlockAndUpdate(at, stages.get(next).block().defaultBlockState()
                .setValue(AmethystClusterBlock.FACING, side)
                .setValue(AmethystClusterBlock.WATERLOGGED, current.getFluidState().is(Fluids.WATER)));
        level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, at.getX() + 0.5, at.getY() + 0.5, at.getZ() + 0.5, 3, 0.2,
                0.2, 0.2, 0.01);
        return true;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(8) == 0) {
            var side = Direction.getRandom(random);
            level.addParticle(ParticleTypes.SOUL, pos.getX() + 0.5 + side.getStepX() * 0.55,
                    pos.getY() + 0.5 + side.getStepY() * 0.55, pos.getZ() + 0.5 + side.getStepZ() * 0.55, 0, 0.01, 0);
        }
    }
}
