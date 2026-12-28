package appeng.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import appeng.core.AEConfig;
import appeng.core.AppEng;

/**
 * The optional resource pack with the textures of AE2 for Minecraft 1.20.1. It can be selected in the resource pack
 * screen or with the classicTextures client option, and both stay in sync.
 */
public final class ClassicTextures {
    private static final String PATH = "resourcepacks/classic_textures";
    private static final String PACK_ID = "mod/" + AppEng.MOD_ID + ":" + PATH;

    private static Boolean lastOption;
    private static boolean lastSelected;

    private ClassicTextures() {
    }

    public static void addPackFinder(AddPackFindersEvent event) {
        event.addPackFinders(AppEng.makeId(PATH), PackType.CLIENT_RESOURCES,
                Component.literal("AE2 Classic Textures (1.20.1)"), PackSource.BUILT_IN, false, Pack.Position.TOP);
    }

    public static void tick() {
        var minecraft = Minecraft.getInstance();
        // Don't touch the pack selection while resources are still loading
        if (minecraft.getOverlay() != null) {
            return;
        }

        var repository = minecraft.getResourcePackRepository();
        var option = AEConfig.instance().isClassicTextures();
        var selected = repository.getSelectedIds().contains(PACK_ID);

        if (lastOption == null || option != lastOption) {
            // The option was just loaded or changed, apply it to the pack selection
            if (option != selected && (option ? repository.addPack(PACK_ID) : repository.removePack(PACK_ID))) {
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
