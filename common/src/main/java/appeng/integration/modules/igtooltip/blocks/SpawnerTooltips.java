package appeng.integration.modules.igtooltip.blocks;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import appeng.api.integrations.igtooltip.TooltipBuilder;
import appeng.api.integrations.igtooltip.TooltipContext;
import appeng.api.integrations.igtooltip.providers.BodyProvider;
import appeng.api.integrations.igtooltip.providers.ServerDataProvider;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.core.localization.SpawnerText;

/**
 * Lines added to Jade, WTHIT and The One Probe.
 */
public final class SpawnerTooltips {
    private SpawnerTooltips() {
    }

    public static class Spawner
            implements BodyProvider<MESpawnerBlockEntity>, ServerDataProvider<MESpawnerBlockEntity> {
        @Override
        public void provideServerData(Player player, MESpawnerBlockEntity object, CompoundTag serverData) {
            var egg = object.getEggSlot().getStackInSlot(0);
            if (!egg.isEmpty()) {
                serverData.putString("spawnerInput",
                        Component.Serializer.toJson(egg.getHoverName(), player.registryAccess()));
            }
        }

        @Override
        public void buildTooltip(MESpawnerBlockEntity object, TooltipContext context, TooltipBuilder tooltip) {
            if (context.serverData().contains("spawnerInput")) {
                var name = Component.Serializer.fromJson(context.serverData().getString("spawnerInput"),
                        context.player().registryAccess());
                if (name != null) {
                    tooltip.addLine(name.withStyle(ChatFormatting.GREEN));
                }
            }
        }
    }

    public static class Controller implements BodyProvider<SpawnerControllerBlockEntity>,
            ServerDataProvider<SpawnerControllerBlockEntity> {
        @Override
        public void provideServerData(Player player, SpawnerControllerBlockEntity object, CompoundTag serverData) {
            serverData.putBoolean("controllerConflict", object.hasConflict());
        }

        @Override
        public void buildTooltip(SpawnerControllerBlockEntity object, TooltipContext context,
                TooltipBuilder tooltip) {
            if (context.serverData().getBoolean("controllerConflict")) {
                tooltip.addLine(SpawnerText.ControllerConflict.text().withStyle(ChatFormatting.RED));
            }
        }
    }
}
