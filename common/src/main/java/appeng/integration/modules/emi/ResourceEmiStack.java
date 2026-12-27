package appeng.integration.modules.emi;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.serializer.EmiStackSerializer;

import appeng.api.client.AEKeyRendering;
import appeng.api.integrations.emi.EmiStackConverter;
import appeng.api.stacks.GenericStack;
import appeng.resourcecells.ResourceIngredients;
import appeng.resourcecells.SimpleKey;

/**
 * Shows resources such as mana in EMI, from where they can be dragged into filters.
 */
class ResourceEmiStack extends EmiStack {
    private final SimpleKey key;

    ResourceEmiStack(SimpleKey key, long amount) {
        this.key = key;
        this.amount = amount;
    }

    @Override
    public EmiStack copy() {
        var copy = new ResourceEmiStack(key, amount);
        copy.setChance(chance);
        copy.setRemainder(getRemainder().copy());
        copy.comparison = comparison;
        return copy;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public DataComponentPatch getComponentChanges() {
        return DataComponentPatch.EMPTY;
    }

    @Override
    public Object getKey() {
        return key;
    }

    @Override
    public ResourceLocation getId() {
        return key.getId();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int x, int y, float delta, int flags) {
        if ((flags & RENDER_ICON) != 0) {
            AEKeyRendering.drawInGui(Minecraft.getInstance(), guiGraphics, x, y, key);
        }
    }

    @Override
    public List<Component> getTooltipText() {
        return AEKeyRendering.getTooltip(key);
    }

    @Override
    public List<ClientTooltipComponent> getTooltip() {
        var lines = new ArrayList<ClientTooltipComponent>();
        for (var line : getTooltipText()) {
            lines.add(ClientTooltipComponent.create(line.getVisualOrderText()));
        }
        lines.addAll(super.getTooltip());
        return lines;
    }

    @Override
    public Component getName() {
        return key.getDisplayName();
    }

    static class Serializer implements EmiStackSerializer<ResourceEmiStack> {
        @Override
        public String getType() {
            return "ae2_resource";
        }

        @Override
        public EmiStack create(ResourceLocation id, DataComponentPatch componentChanges, long amount) {
            var key = ResourceIngredients.get(id);
            return key != null ? new ResourceEmiStack(key, amount) : EmiStack.EMPTY;
        }
    }

    static class Converter implements EmiStackConverter {
        @Override
        public Class<?> getKeyType() {
            return SimpleKey.class;
        }

        @Nullable
        @Override
        public EmiStack toEmiStack(GenericStack stack) {
            return stack.what() instanceof SimpleKey key ? new ResourceEmiStack(key, stack.amount()) : null;
        }

        @Nullable
        @Override
        public GenericStack toGenericStack(EmiStack stack) {
            return stack instanceof ResourceEmiStack resource ? new GenericStack(resource.key, stack.getAmount())
                    : null;
        }
    }
}
