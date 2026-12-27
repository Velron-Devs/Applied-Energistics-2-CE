package appeng.integration.modules.jei;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.TooltipFlag;

import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.IModIngredientRegistration;

import appeng.api.client.AEKeyRendering;
import appeng.api.integrations.jei.IngredientConverter;
import appeng.api.stacks.GenericStack;
import appeng.resourcecells.ResourceIngredients;
import appeng.resourcecells.SimpleKey;

/**
 * Shows resources such as mana in JEI, from where they can be dragged into filters.
 */
final class ResourceIngredient implements IngredientConverter<SimpleKey> {
    static final IIngredientType<SimpleKey> TYPE = () -> SimpleKey.class;

    private static final Codec<SimpleKey> CODEC = ResourceLocation.CODEC.comapFlatMap(id -> {
        var key = ResourceIngredients.get(id);
        return key != null ? DataResult.success(key) : DataResult.error(() -> "Unknown resource: " + id);
    }, SimpleKey::getId);

    static void register(IModIngredientRegistration registration) {
        registration.register(TYPE, ResourceIngredients.getAll(), new Helper(), new Renderer(), CODEC);
    }

    @Override
    public IIngredientType<SimpleKey> getIngredientType() {
        return TYPE;
    }

    @Nullable
    @Override
    public SimpleKey getIngredientFromStack(GenericStack stack) {
        return stack.what() instanceof SimpleKey key ? key : null;
    }

    @Override
    public GenericStack getStackFromIngredient(SimpleKey ingredient) {
        return ResourceIngredients.toStack(ingredient);
    }

    private static final class Helper implements IIngredientHelper<SimpleKey> {
        @Override
        public IIngredientType<SimpleKey> getIngredientType() {
            return TYPE;
        }

        @Override
        public String getDisplayName(SimpleKey ingredient) {
            return ingredient.getDisplayName().getString();
        }

        @SuppressWarnings("removal")
        @Override
        public String getUniqueId(SimpleKey ingredient, UidContext context) {
            return ingredient.getId().toString();
        }

        @Override
        public Object getUid(SimpleKey ingredient, UidContext context) {
            return ingredient.getId();
        }

        @Override
        public String getDisplayModId(SimpleKey ingredient) {
            return ingredient.getModId();
        }

        @Override
        public ResourceLocation getResourceLocation(SimpleKey ingredient) {
            return ingredient.getId();
        }

        @Override
        public SimpleKey copyIngredient(SimpleKey ingredient) {
            return ingredient;
        }

        @Override
        public String getErrorInfo(@Nullable SimpleKey ingredient) {
            return String.valueOf(ingredient);
        }
    }

    private static final class Renderer implements IIngredientRenderer<SimpleKey> {
        @Override
        public void render(GuiGraphics guiGraphics, SimpleKey ingredient) {
            AEKeyRendering.drawInGui(Minecraft.getInstance(), guiGraphics, 0, 0, ingredient);
        }

        @SuppressWarnings("removal")
        @Override
        public List<Component> getTooltip(SimpleKey ingredient, TooltipFlag tooltipFlag) {
            // JEI adds the name of the mod
            return List.of(ingredient.getDisplayName());
        }
    }
}
