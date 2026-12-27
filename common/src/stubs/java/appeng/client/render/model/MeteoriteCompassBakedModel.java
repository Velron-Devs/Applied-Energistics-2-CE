package appeng.client.render.model;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

import appeng.platform.model.IDynamicBakedModel;
import appeng.platform.model.ModelData;

public class MeteoriteCompassBakedModel implements IDynamicBakedModel {

    public MeteoriteCompassBakedModel(BakedModel base, BakedModel pointer) {
    }

    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand,
            ModelData extraData, RenderType renderType) {
        throw new AssertionError();
    }

    public boolean useAmbientOcclusion() {
        throw new AssertionError();
    }

    public boolean isGui3d() {
        throw new AssertionError();
    }

    public boolean usesBlockLight() {
        throw new AssertionError();
    }

    public boolean isCustomRenderer() {
        throw new AssertionError();
    }

    public TextureAtlasSprite getParticleIcon() {
        throw new AssertionError();
    }

    public ItemTransforms getTransforms() {
        throw new AssertionError();
    }

    public ItemOverrides getOverrides() {
        throw new AssertionError();
    }

}
