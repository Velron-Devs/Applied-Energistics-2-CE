package appeng.platform.model;

import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;

/**
 * Names the models that belong to no block state or item, which each loader does its own way.
 */
public final class ModelLocations {
    private ModelLocations() {
    }

    public static ModelResourceLocation standalone(ResourceLocation id) {
        return ModelResourceLocation.standalone(id);
    }
}
