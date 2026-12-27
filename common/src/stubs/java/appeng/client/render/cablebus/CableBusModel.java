package appeng.client.render.cablebus;

import java.util.Collection;
import java.util.function.Function;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;

import appeng.client.render.BasicUnbakedModel;

public class CableBusModel implements BasicUnbakedModel {

    public Collection<ResourceLocation> getDependencies() {
        throw new AssertionError();
    }

    public void resolveParents(Function<ResourceLocation, UnbakedModel> function) {
    }

    public BakedModel bake(ModelBaker baker, Function<Material, TextureAtlasSprite> spriteGetter,
            ModelState modelState) {
        throw new AssertionError();
    }
}
