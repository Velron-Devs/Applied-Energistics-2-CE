package appeng.client.gui.spawner;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;

import appeng.core.localization.SpawnerText;
import appeng.items.spawner.MonsterDiskItem;

/**
 * Lists the mobs of a monster disk with their kills.
 */
public class MonsterDiskScreen extends Screen {
    private record Row(EntityType<?> type, int kills, int needed, float health) {
    }

    private static final int ROW_HEIGHT = 28;

    private final int capacity;
    private final int size;
    private final List<Row> rows = new ArrayList<>();
    private int scroll;

    public MonsterDiskScreen(Map<ResourceLocation, Integer> entries, int capacity) {
        super(SpawnerText.DiskTitle.text());
        this.capacity = capacity;
        this.size = entries.size();
        var level = Minecraft.getInstance().level;
        entries.forEach((key, kills) -> BuiltInRegistries.ENTITY_TYPE.getOptional(key).ifPresent(type -> {
            var health = type.create(level) instanceof LivingEntity living ? living.getMaxHealth() : 20;
            rows.add(new Row(type, kills, MonsterDiskItem.getFormedKillCount(type, level), health));
        }));
    }

    public static void open(Map<ResourceLocation, Integer> entries, int capacity) {
        Minecraft.getInstance().setScreen(new MonsterDiskScreen(entries, capacity));
    }

    private int visibleRows() {
        return Math.max(1, (height - 60) / ROW_HEIGHT);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scroll = (int) Math.max(0, Math.min(scroll - scrollY, rows.size() - visibleRows()));
        return true;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        var center = width / 2;
        graphics.drawCenteredString(font, title, center, 16, 0xFFFFFF);
        graphics.drawCenteredString(font, SpawnerText.DiskMobs.text(size, capacity), center, 30, 0xAAAAAA);

        var y = 50;
        for (var i = scroll; i < Math.min(rows.size(), scroll + visibleRows()); i++) {
            var row = rows.get(i);
            var egg = SpawnEggItem.byId(row.type);
            if (egg != null) {
                graphics.renderItem(new ItemStack(egg), center - 80, y - 4);
            }
            graphics.drawString(font, row.type.getDescription(), center - 58, y, 0xFFFFFF, false);
            graphics.drawString(font, row.kills + "/" + row.needed, center + 60, y,
                    row.kills > row.needed ? 0x55FF55 : 0xFFFF55, false);
            Component health = SpawnerText.DiskHealth.text(row.health);
            graphics.drawString(font, health, center - 58, y + 12, 0xAAAAAA, false);
            y += ROW_HEIGHT;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
