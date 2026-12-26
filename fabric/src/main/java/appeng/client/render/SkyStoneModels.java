package appeng.client.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import com.google.common.collect.MapMaker;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.renderer.v1.mesh.MutableQuadView;
import net.fabricmc.fabric.api.renderer.v1.model.SpriteFinder;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

import appeng.core.AppEng;
import appeng.core.definitions.SkyStoneVariants;
import appeng.platform.model.BakedModelWrapper;
import appeng.platform.model.ModelData;

/**
 * Renders the sky stone styled variants of blocks and parts by using the models of their base variant, and replacing
 * each texture <code>ae2:dir/path</code> with <code>ae2:dir/sky_stone/path</code>. If there is no sky stone texture,
 * the regular texture is kept.
 */
public final class SkyStoneModels {
    private static final String FOLDER = "sky_stone/";
    // Layout of a vertex in BakedQuad
    private static final int STRIDE = 8;
    private static final int UV0 = 4;

    /**
     * Quads are remapped often (every frame for items), so the result is cached for quads that are retained by their
     * model. Weak keys make sure that dynamically created quads can be freed.
     */
    private static final Map<BakedQuad, BakedQuad> QUADS = new MapMaker().weakKeys().makeMap();
    private static final Map<BakedModel, BakedModel> MODELS = new ConcurrentHashMap<>();

    private SkyStoneModels() {
    }

    /**
     * Wraps the models of all sky stone block states and items.
     */
    public static void init() {
        ModelLoadingPlugin.register(plugin -> {
            // Models and sprites are recreated by a resource reload
            QUADS.clear();
            MODELS.clear();

            plugin.modifyModelAfterBake().register((model, context) -> {
                var location = context.topLevelId();
                if (model != null && location != null && location.id().getNamespace().equals(AppEng.MOD_ID)
                        && location.id().getPath().startsWith(SkyStoneVariants.ID_PREFIX)
                        && SkyStoneVariants.isSkyStoneVariant(BuiltInRegistries.ITEM.get(location.id()))) {
                    return wrap(model);
                }
                return model;
            });
        });
    }

    public static BakedModel wrap(BakedModel model) {
        if (model instanceof Model) {
            return model;
        }
        return MODELS.computeIfAbsent(model, Model::new);
    }

    public static BakedQuad remap(BakedQuad quad) {
        var result = QUADS.get(quad);
        if (result == null) {
            result = createRemapped(quad);
            // Unchanged quads are not cached, since a value referencing its weak key would never be freed
            if (result != quad) {
                QUADS.put(quad, result);
            }
        }
        return result;
    }

    public static TextureAtlasSprite remap(TextureAtlasSprite sprite) {
        var name = sprite.contents().name();
        var path = name.getPath();
        var slash = path.indexOf('/');
        if (!name.getNamespace().equals(AppEng.MOD_ID) || slash < 0 || path.startsWith(FOLDER, slash + 1)) {
            return sprite;
        }

        var skyStoneName = name.withPath(path.substring(0, slash + 1) + FOLDER + path.substring(slash + 1));
        var skyStone = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(skyStoneName);
        if (skyStone.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
            return sprite;
        }
        return skyStone;
    }

    private static BakedQuad createRemapped(BakedQuad quad) {
        var sprite = quad.getSprite();
        var target = remap(sprite);
        if (target == sprite) {
            return quad;
        }

        var vertices = quad.getVertices().clone();
        for (var i = 0; i < 4; i++) {
            var offset = i * STRIDE + UV0;
            var u = Float.intBitsToFloat(vertices[offset]);
            var v = Float.intBitsToFloat(vertices[offset + 1]);
            u = target.getU0() + (u - sprite.getU0()) / (sprite.getU1() - sprite.getU0())
                    * (target.getU1() - target.getU0());
            v = target.getV0() + (v - sprite.getV0()) / (sprite.getV1() - sprite.getV0())
                    * (target.getV1() - target.getV0());
            vertices[offset] = Float.floatToRawIntBits(u);
            vertices[offset + 1] = Float.floatToRawIntBits(v);
        }
        return new BakedQuad(vertices, quad.getTintIndex(), quad.getDirection(), target, quad.isShade());
    }

    /**
     * FABRIC: The same for quads that are sent through Fabric's renderer.
     */
    private static boolean remap(MutableQuadView quad) {
        var sprite = SpriteFinder.get(Minecraft.getInstance().getModelManager().getAtlas(InventoryMenu.BLOCK_ATLAS))
                .find(quad);
        var target = remap(sprite);
        if (target != sprite) {
            for (var i = 0; i < 4; i++) {
                quad.uv(i,
                        target.getU0() + (quad.u(i) - sprite.getU0()) / (sprite.getU1() - sprite.getU0())
                                * (target.getU1() - target.getU0()),
                        target.getV0() + (quad.v(i) - sprite.getV0()) / (sprite.getV1() - sprite.getV0())
                                * (target.getV1() - target.getV0()));
            }
        }
        return true;
    }

    private static List<BakedQuad> remapAll(List<BakedQuad> quads) {
        var result = new ArrayList<BakedQuad>(quads.size());
        for (var quad : quads) {
            result.add(remap(quad));
        }
        return result;
    }

    private static final class Model extends BakedModelWrapper<BakedModel> {
        private final ItemOverrides overrides;

        Model(BakedModel original) {
            super(original);
            this.overrides = new ItemOverrides() {
                @Nullable
                @Override
                public BakedModel resolve(BakedModel model, ItemStack stack, @Nullable ClientLevel level,
                        @Nullable LivingEntity entity, int seed) {
                    var resolved = originalModel.getOverrides().resolve(originalModel, stack, level, entity, seed);
                    return resolved == null ? null : wrap(resolved);
                }
            };
        }

        @Override
        public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand) {
            return remapAll(originalModel.getQuads(state, side, rand));
        }

        @Override
        public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand,
                ModelData extraData, @Nullable RenderType renderType) {
            return remapAll(super.getQuads(state, side, rand, extraData, renderType));
        }

        @Override
        public TextureAtlasSprite getParticleIcon() {
            return remap(originalModel.getParticleIcon());
        }

        @Override
        public ItemOverrides getOverrides() {
            return overrides;
        }

        @Override
        public void emitBlockQuads(BlockAndTintGetter blockView, BlockState state, BlockPos pos,
                Supplier<RandomSource> randomSupplier, RenderContext context) {
            context.pushTransform(SkyStoneModels::remap);
            try {
                super.emitBlockQuads(blockView, state, pos, randomSupplier, context);
            } finally {
                context.popTransform();
            }
        }

        @Override
        public void emitItemQuads(ItemStack stack, Supplier<RandomSource> randomSupplier, RenderContext context) {
            context.pushTransform(SkyStoneModels::remap);
            try {
                super.emitItemQuads(stack, randomSupplier, context);
            } finally {
                context.popTransform();
            }
        }
    }
}
