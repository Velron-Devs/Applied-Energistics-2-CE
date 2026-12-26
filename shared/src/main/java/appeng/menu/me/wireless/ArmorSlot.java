/*
 * Based on the armor slot of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.menu.me.wireless;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import appeng.api.inventories.InternalInventory;
import appeng.menu.slot.AppEngSlot;
import appeng.util.Platform;

/**
 * Gives access to an armor or offhand slot of the player from within a terminal.
 */
public class ArmorSlot extends AppEngSlot {
    private final Player player;
    private final EquipmentSlot equipmentSlot;
    private final boolean locked;

    public ArmorSlot(Inventory inventory, EquipmentSlot equipmentSlot, boolean locked) {
        super(new SingleSlot(inventory, inventoryIndex(equipmentSlot)), 0);
        this.player = inventory.player;
        this.equipmentSlot = equipmentSlot;
        this.locked = locked;
    }

    private static int inventoryIndex(EquipmentSlot slot) {
        return slot == EquipmentSlot.OFFHAND ? Inventory.SLOT_OFFHAND : Inventory.INVENTORY_SIZE + slot.getIndex();
    }

    public EquipmentSlot getEquipmentSlot() {
        return equipmentSlot;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return !locked && (equipmentSlot == EquipmentSlot.OFFHAND || Platform.canEquip(stack, equipmentSlot, player));
    }

    @Override
    public int getMaxStackSize() {
        return equipmentSlot == EquipmentSlot.OFFHAND ? 64 : 1;
    }

    @Override
    public boolean mayPickup(Player player) {
        return !locked && super.mayPickup(player) && (player.isCreative()
                || !EnchantmentHelper.has(getItem(), EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE));
    }

    private record SingleSlot(Inventory inventory, int index) implements InternalInventory {
        @Override
        public int size() {
            return 1;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return inventory.getItem(index);
        }

        @Override
        public void setItemDirect(int slot, ItemStack stack) {
            inventory.setItem(index, stack);
        }
    }
}
