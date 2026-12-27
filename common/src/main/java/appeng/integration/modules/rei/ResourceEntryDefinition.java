package appeng.integration.modules.rei;

import java.util.stream.Stream;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.entry.renderer.EntryRenderer;
import me.shedaniel.rei.api.client.gui.widgets.Tooltip;
import me.shedaniel.rei.api.client.gui.widgets.TooltipContext;
import me.shedaniel.rei.api.common.entry.EntrySerializer;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.comparison.ComparisonContext;
import me.shedaniel.rei.api.common.entry.type.EntryDefinition;
import me.shedaniel.rei.api.common.entry.type.EntryType;

import appeng.api.client.AEKeyRendering;
import appeng.api.integrations.rei.IngredientConverter;
import appeng.api.stacks.GenericStack;
import appeng.core.AppEng;
import appeng.resourcecells.ResourceIngredients;
import appeng.resourcecells.SimpleKey;

/**
 * Shows resources such as mana in REI, from where they can be dragged into filters.
 */
public class ResourceEntryDefinition implements EntryDefinition<SimpleKey> {
    public static final EntryType<SimpleKey> TYPE = EntryType.deferred(AppEng.makeId("resource"));

    private final EntryRenderer<SimpleKey> renderer = new Renderer();
    private final EntrySerializer<SimpleKey> serializer = new Serializer();

    @Override
    public Class<SimpleKey> getValueType() {
        return SimpleKey.class;
    }

    @Override
    public EntryType<SimpleKey> getType() {
        return TYPE;
    }

    @Override
    public EntryRenderer<SimpleKey> getRenderer() {
        return renderer;
    }

    @Override
    public ResourceLocation getIdentifier(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value.getId();
    }

    @Override
    public String getContainingNamespace(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value.getModId();
    }

    @Override
    public boolean isEmpty(EntryStack<SimpleKey> entry, SimpleKey value) {
        return false;
    }

    @Override
    public SimpleKey copy(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value;
    }

    @Override
    public SimpleKey normalize(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value;
    }

    @Override
    public SimpleKey wildcard(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value;
    }

    @Override
    public long hash(EntryStack<SimpleKey> entry, SimpleKey value, ComparisonContext context) {
        return value.getId().hashCode();
    }

    @Override
    public boolean equals(SimpleKey first, SimpleKey second, ComparisonContext context) {
        return first == second;
    }

    @Override
    public EntrySerializer<SimpleKey> getSerializer() {
        return serializer;
    }

    @Override
    public Component asFormattedText(EntryStack<SimpleKey> entry, SimpleKey value) {
        return value.getDisplayName();
    }

    @Override
    public Stream<? extends TagKey<?>> getTagsFor(EntryStack<SimpleKey> entry, SimpleKey value) {
        return Stream.empty();
    }

    private static class Renderer implements EntryRenderer<SimpleKey> {
        @Override
        public void render(EntryStack<SimpleKey> entry, GuiGraphics guiGraphics, Rectangle bounds, int mouseX,
                int mouseY, float delta) {
            var pose = guiGraphics.pose();
            pose.pushPose();
            pose.translate(bounds.getX(), bounds.getY(), 0);
            pose.scale(bounds.getWidth() / 16f, bounds.getHeight() / 16f, 1);
            AEKeyRendering.drawInGui(Minecraft.getInstance(), guiGraphics, 0, 0, entry.getValue());
            pose.popPose();
        }

        @Nullable
        @Override
        public Tooltip getTooltip(EntryStack<SimpleKey> entry, TooltipContext context) {
            // REI adds the name of the mod
            return Tooltip.create(context.getPoint(), entry.getValue().getDisplayName());
        }
    }

    private static class Serializer implements EntrySerializer<SimpleKey> {
        @Override
        public boolean supportSaving() {
            return true;
        }

        @Override
        public boolean supportReading() {
            return true;
        }

        @Override
        public CompoundTag save(EntryStack<SimpleKey> entry, SimpleKey value) {
            var tag = new CompoundTag();
            tag.putString("resource", value.getId().toString());
            return tag;
        }

        @Override
        public SimpleKey read(CompoundTag tag) {
            var id = ResourceLocation.tryParse(tag.getString("resource"));
            var key = id == null ? null : ResourceIngredients.get(id);
            if (key == null) {
                throw new IllegalArgumentException("Unknown resource: " + tag);
            }
            return key;
        }
    }

    public static class Converter implements IngredientConverter<SimpleKey> {
        @Override
        public EntryType<SimpleKey> getIngredientType() {
            return TYPE;
        }

        @Nullable
        @Override
        public EntryStack<SimpleKey> getIngredientFromStack(GenericStack stack) {
            return stack.what() instanceof SimpleKey key ? EntryStack.of(TYPE, key) : null;
        }

        @Nullable
        @Override
        public GenericStack getStackFromIngredient(EntryStack<SimpleKey> ingredient) {
            return ingredient.getType() == TYPE ? ResourceIngredients.toStack(ingredient.getValue()) : null;
        }
    }
}
