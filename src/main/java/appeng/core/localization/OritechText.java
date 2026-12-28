package appeng.core.localization;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

/** Text of the ME blocks for Oritech machines. */
public enum OritechText implements LocalizationEnum {
    NotAttached("Not attached to a machine."),
    NoDock("No ME Dock on this machine."),
    DockOnline("ME Dock online: %s addons connected."),
    DockOffline("ME Dock offline: check network power and channels."),
    AutoReturn("Automatic Output Return"),
    AutoReturnHint("Move the results of the machine back into the network."),
    AutoReturnState("Return results to network: %s"),
    On("on"),
    Off("off"),
    CoreMachine("Machine: %s (%s, %s, %s)"),
    TooltipDock("Connects the ME addons of an Oritech machine to the network."),
    TooltipPatternAddon("A pattern provider for an Oritech machine."),
    TooltipInterfaceAddon("An interface for an Oritech machine."),
    TooltipCore("A machine core which connects to an ME network.");

    private final String englishText;

    OritechText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.oritech." + name();
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    public MutableComponent text(Object... args) {
        return Component.translatable(getTranslationKey(), args);
    }
}
