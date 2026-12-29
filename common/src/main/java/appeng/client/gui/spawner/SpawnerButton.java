package appeng.client.gui.spawner;

import java.util.List;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;

/**
 * A button whose icon, item and tooltip are asked for every frame.
 */
public class SpawnerButton extends IconButton {
    private final Supplier<Icon> icon;
    private Supplier<@Nullable Item> item = () -> null;
    private Supplier<List<Component>> tooltip = List::of;

    public SpawnerButton(Supplier<Icon> icon, Runnable onPress) {
        super(button -> onPress.run());
        this.icon = icon;
    }

    public SpawnerButton item(Supplier<@Nullable Item> item) {
        this.item = item;
        return this;
    }

    public SpawnerButton tooltip(Supplier<List<Component>> tooltip) {
        this.tooltip = tooltip;
        return this;
    }

    @Override
    protected Icon getIcon() {
        return icon.get();
    }

    @Override
    @Nullable
    protected Item getItemOverlay() {
        return item.get();
    }

    @Override
    public List<Component> getTooltipMessage() {
        return tooltip.get();
    }
}
