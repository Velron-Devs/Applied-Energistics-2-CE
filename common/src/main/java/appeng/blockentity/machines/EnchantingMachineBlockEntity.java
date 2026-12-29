/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.blockentity.machines;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.blockentity.ClientTickingBlockEntity;
import appeng.helpers.machines.EnchantingRules;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Adds the chosen enchantments to an item for energy. What costs more than the buffer holds is paid in parts.
 */
public class EnchantingMachineBlockEntity extends MachineBlockEntity implements ClientTickingBlockEntity {
    private final AppEngInternalInventory input = new AppEngInternalInventory(this, 1, 1, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return !working && EnchantingRules.accepts(stack);
        }

        @Override
        public boolean allowExtract(InternalInventory inv, int slot, int amount) {
            return !working;
        }
    });
    /** The level that each enchantment should have in the end. */
    private final Map<ResourceLocation, Integer> targets = new LinkedHashMap<>();
    private boolean working;
    private double paid;

    /** The book, on the client. */
    private int time;
    private float open;
    private float lastOpen;
    private float rotation;
    private float lastRotation;

    public EnchantingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, BUFFER);
    }

    public AppEngInternalInventory getInput() {
        return input;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return input;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return InternalInventory.empty();
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        targets.clear();
        super.onChangeInventory(inv, slot);
    }

    public Map<ResourceLocation, Integer> getTargets() {
        return Collections.unmodifiableMap(targets);
    }

    public boolean isWorking() {
        return working;
    }

    public double getPaid() {
        return paid;
    }

    /**
     * @param target The level the enchantment should have. Not more than the item already has takes the choice back.
     */
    public void setTarget(ResourceLocation id, int target) {
        var registries = level.registryAccess();
        var stack = input.getStackInSlot(0);
        var enchantment = EnchantingRules.get(registries, id);
        if (working || enchantment == null) {
            return;
        }
        if (target <= EnchantingRules.getLevel(stack, enchantment)) {
            targets.remove(id);
        } else if (EnchantingRules.getOptions(registries, stack).contains(enchantment)
                && !EnchantingRules.isBlocked(registries, stack, enchantment, targets)) {
            targets.put(id, Math.min(target, enchantment.value().getMaxLevel()));
        }
        saveChanges();
    }

    public long getCost() {
        return EnchantingRules.getCost(level.registryAccess(), input.getStackInSlot(0), targets);
    }

    public void start() {
        if (!working && isOnline() && getCost() > 0) {
            working = true;
            paid = 0;
            saveChanges();
            wake();
        }
    }

    @Override
    protected boolean serverTick(ServerLevel level) {
        if (!working || !isOnline()) {
            return false;
        }
        var cost = getCost();
        if (cost <= 0) {
            // A data pack changed the enchantments since
            working = false;
        } else {
            paid += extractAEPower(cost - paid, Actionable.MODULATE, PowerMultiplier.ONE);
            // Not exactly the cost, since these are fractions
            if (cost - paid < 0.01) {
                working = false;
                var result = EnchantingRules.enchant(level.registryAccess(), input.getStackInSlot(0), targets);
                input.setItemDirect(0, result);
                level.playSound(null, worldPosition, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS, 1, 1);
            }
        }
        saveChanges();
        return working;
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        var targetsTag = new CompoundTag();
        targets.forEach((id, target) -> targetsTag.putInt(id.toString(), target));
        data.put("targets", targetsTag);
        data.putBoolean("working", working);
        data.putDouble("paid", paid);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        targets.clear();
        var targetsTag = data.getCompound("targets");
        for (var key : targetsTag.getAllKeys()) {
            var id = ResourceLocation.tryParse(key);
            if (id != null) {
                targets.put(id, targetsTag.getInt(key));
            }
        }
        working = data.getBoolean("working");
        paid = data.getDouble("paid");
    }

    /** Opens the book and turns it to a player who is close, like the vanilla enchanting table. */
    @Override
    public void clientTick() {
        time++;
        lastOpen = open;
        lastRotation = rotation;
        var center = worldPosition.getCenter();
        var player = level.getNearestPlayer(center.x, center.y, center.z, 3, false);
        open = Mth.clamp(open + (player != null ? 0.1f : -0.1f), 0, 1);
        var target = player != null ? (float) Mth.atan2(player.getZ() - center.z, player.getX() - center.x)
                : rotation + 0.02f;
        rotation += wrap(target - rotation) * (player != null ? 0.4f : 1);
    }

    private static float wrap(float radians) {
        return (float) Math.toRadians(Mth.wrapDegrees(Math.toDegrees(radians)));
    }

    public float getTime(float partialTick) {
        return time + partialTick;
    }

    public float getOpen(float partialTick) {
        return Mth.lerp(partialTick, lastOpen, open);
    }

    public float getRotation(float partialTick) {
        return Mth.lerp(partialTick, lastRotation, rotation);
    }
}
