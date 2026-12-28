package appeng.init.client.spawner;

import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

import appeng.client.gui.spawner.ExperienceLiquefierScreen;
import appeng.client.gui.spawner.MESpawnerScreen;
import appeng.client.gui.spawner.MonsterDiskScreen;
import appeng.client.gui.spawner.SpawnerControllerScreen;
import appeng.core.AppEng;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.menu.spawner.MESpawnerMenu;
import appeng.menu.spawner.SpawnerControllerMenu;
import appeng.init.client.InitScreens;

public final class SpawnerClient {
    public static final ResourceLocation FILL_STATE = AppEng.makeId("fill_state");

    private SpawnerClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(SpawnerClient::registerScreens);
        modBus.addListener(SpawnerClient::registerFluid);
        modBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(() -> {
            for (var disk : SpawnerModule.MONSTER_DISKS) {
                ItemProperties.register(disk.get(), FILL_STATE,
                        (stack, level, entity, seed) -> disk.get().getFillState(stack));
            }
        }));
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        InitScreens.<MESpawnerMenu, MESpawnerScreen>register(event, MESpawnerMenu.TYPE, MESpawnerScreen::new,
                "/screens/me_spawner.json");
        InitScreens.<SpawnerControllerMenu, SpawnerControllerScreen>register(event, SpawnerControllerMenu.TYPE,
                SpawnerControllerScreen::new, "/screens/spawner_controller.json");
        InitScreens.<ExperienceLiquefierMenu, ExperienceLiquefierScreen>register(event, ExperienceLiquefierMenu.TYPE,
                ExperienceLiquefierScreen::new, "/screens/experience_liquefier.json");
    }

    /** The vanilla water textures, tinted green. */
    private static void registerFluid(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_still");
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_flow");
            }

            @Override
            public int getTintColor() {
                return 0xFF00FF78;
            }
        }, SpawnerModule.EXPERIENCE_TYPE);
    }

    /** Only call on the client. */
    public static void openMonsterDisk(Map<ResourceLocation, Integer> entries, int capacity) {
        Minecraft.getInstance().setScreen(new MonsterDiskScreen(entries, capacity));
    }
}
