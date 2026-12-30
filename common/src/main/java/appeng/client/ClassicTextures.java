package appeng.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import appeng.core.AEConfig;

/**
 * The optional resource pack with the textures of AE2 for Minecraft 1.20.1. It can be selected in the resource pack
 * screen or with the classicTextures client option, and both stay in sync.
 */
public final class ClassicTextures {
    /** The pack is in resourcepacks/ under this name, where both loaders look for it. */
    public static final String NAME = "classic_textures";
    public static final Component TITLE = Component.literal("AE2 Classic Textures (1.20.1)");

    private static Boolean lastOption;
    private static boolean lastSelected;

    private ClassicTextures() {
    }

    /**
     * @param packId The id the loader gives to the pack.
     */
    public static void tick(String packId) {
        var minecraft = Minecraft.getInstance();
        // Don't touch the pack selection while resources are still loading
        if (minecraft.getOverlay() != null) {
            return;
        }

        var repository = minecraft.getResourcePackRepository();
        var option = AEConfig.instance().isClassicTextures();
        var selected = repository.getSelectedIds().contains(packId);

        if (lastOption == null || option != lastOption) {
            // The option was just loaded or changed, apply it to the pack selection
            if (option != selected && (option ? repository.addPack(packId) : repository.removePack(packId))) {
                selected = option;
                minecraft.options.updateResourcePacks(repository);
            }
        } else if (selected != lastSelected) {
            // The pack was toggled in the resource pack screen
            AEConfig.instance().setClassicTextures(selected);
            option = selected;
        }

        lastOption = option;
        lastSelected = selected;
    }
}
