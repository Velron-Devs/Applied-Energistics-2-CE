/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.items.spawner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

import appeng.client.gui.spawner.MonsterDiskScreen;
import appeng.core.localization.SpawnerText;

/**
 * Holds several mobs with their kill counts. A mob is formed, and works in the ME Spawner, once its kill count is above
 * 1000 divided by its max health.
 */
public class MonsterDiskItem extends Item {
    private static final Map<EntityType<?>, Integer> FORMED_KILLS = new HashMap<>();

    public enum StoreResult {
        STORED,
        PRESENT,
        FULL
    }

    private final int capacity;

    public MonsterDiskItem(Properties properties, int capacity) {
        super(properties);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public Map<ResourceLocation, Integer> getEntries(ItemStack stack) {
        var result = new TreeMap<ResourceLocation, Integer>();
        var entries = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag()
                .getCompound("entries");
        for (var key : entries.getAllKeys()) {
            result.put(ResourceLocation.parse(key), entries.getInt(key));
        }
        return result;
    }

    private void setEntries(ItemStack stack, Map<ResourceLocation, Integer> entries) {
        var tag = new CompoundTag();
        entries.forEach((key, kills) -> tag.putInt(key.toString(), kills));
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.put("entries", tag));
    }

    public void writeEntry(ItemStack stack, EntityType<?> type, int kills) {
        var entries = getEntries(stack);
        entries.put(BuiltInRegistries.ENTITY_TYPE.getKey(type), kills);
        setEntries(stack, entries);
    }

    public StoreResult tryStoreEntity(ItemStack stack, EntityType<?> type) {
        var entries = getEntries(stack);
        var key = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (entries.containsKey(key)) {
            return StoreResult.PRESENT;
        }
        if (entries.size() >= capacity) {
            return StoreResult.FULL;
        }
        entries.put(key, 0);
        setEntries(stack, entries);
        return StoreResult.STORED;
    }

    public static int getFormedKillCount(EntityType<?> type, Level level) {
        return FORMED_KILLS.computeIfAbsent(type, t -> {
            var health = t.create(level) instanceof LivingEntity living ? living.getMaxHealth() : 20;
            return (int) Math.floor(1000.0 / health);
        });
    }

    public List<EntityType<?>> getFormedEntityTypes(ItemStack stack, Level level) {
        var formed = new ArrayList<EntityType<?>>();
        getEntries(stack).forEach((key, kills) -> BuiltInRegistries.ENTITY_TYPE.getOptional(key).ifPresent(type -> {
            if (kills > getFormedKillCount(type, level)) {
                formed.add(type);
            }
        }));
        return formed;
    }

    /** Copies the player's kill statistics onto the disk, never lowering a value. */
    private void recordKills(ItemStack stack, ServerPlayer player) {
        var entries = getEntries(stack);
        entries.replaceAll((key, kills) -> BuiltInRegistries.ENTITY_TYPE.getOptional(key)
                .map(type -> Math.max(kills, player.getStats().getValue(Stats.ENTITY_KILLED.get(type))))
                .orElse(kills));
        setEntries(stack, entries);
        player.displayClientMessage(SpawnerText.DiskRecorded.text(), true);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            if (player instanceof ServerPlayer serverPlayer) {
                recordKills(stack, serverPlayer);
            }
        } else if (level.isClientSide()) {
            MonsterDiskScreen.open(getEntries(stack), capacity);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    /**
     * Sneak-right-clicking a mob adds its type to the disk. Both loaders call this before the mob reacts to the click.
     */
    public static InteractionResult onEntityInteract(Player player, InteractionHand hand, Entity target) {
        var stack = player.getItemInHand(hand);
        if (!(stack.getItem() instanceof MonsterDiskItem disk) || !player.isShiftKeyDown() || player.isSpectator()
                || !(target instanceof Mob || target instanceof EnderDragonPart)) {
            return InteractionResult.PASS;
        }

        var clientSide = player.level().isClientSide();
        if (!clientSide) {
            var type = target.getType();
            switch (disk.tryStoreEntity(stack, type)) {
                case STORED -> player.displayClientMessage(SpawnerText.DiskStored.text(type.getDescription()), true);
                case FULL -> player.displayClientMessage(SpawnerText.DiskFull.text(), true);
                case PRESENT -> {
                }
            }
        }
        return InteractionResult.sidedSuccess(clientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flags) {
        lines.add(SpawnerText.DiskMobs.text(getEntries(stack).size(), capacity).withStyle(ChatFormatting.GRAY));
    }
}
