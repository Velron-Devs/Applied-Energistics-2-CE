package appeng.client.config;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.platform.config.ModConfigSpec;

/**
 * FABRIC: Stands in for NeoForge's ConfigurationScreen: choose one of the two config files to edit it.
 */
public class ConfigScreen extends Screen {
    @Nullable
    private final Screen parent;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    public ConfigScreen(@Nullable Screen parent) {
        super(Component.translatableWithFallback("ae2.configuration.title", AppEng.MOD_NAME));
        this.parent = parent;
    }

    @Override
    protected void init() {
        layout.addTitleHeader(title, font);
        var buttons = layout.addToContents(LinearLayout.vertical().spacing(8));
        addFile(buttons, "client", "Client", AEConfig.instance().getClientSpec());
        addFile(buttons, "common", "Common", AEConfig.instance().getCommonSpec());
        layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, button -> onClose()).build());
        layout.visitWidgets(this::addRenderableWidget);
        repositionElements();
    }

    private void addFile(LinearLayout buttons, String id, String name, ModConfigSpec spec) {
        var label = Component.translatableWithFallback("ae2.configuration.section.ae2." + id + ".toml", name);
        buttons.addChild(Button.builder(label,
                button -> minecraft.setScreen(new ConfigFileScreen(this, label, spec))).width(200).build());
    }

    @Override
    protected void repositionElements() {
        layout.arrangeElements();
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
