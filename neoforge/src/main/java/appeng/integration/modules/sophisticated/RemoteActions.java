package appeng.integration.modules.sophisticated;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;

/**
 * The server side work of the upgrades. The caller has already checked that the network is reachable.
 */
final class RemoteActions {
    private static final double MAGNET_RANGE = 5;
    private static final int FLUID_PER_STEP = 1000;
    private static final int SMELT_TICKS = 200;

    private RemoteActions() {
    }

    static int interval(RemoteKind kind) {
        return switch (kind) {
            case MAGNET, PUMP, XP_PUMP -> 10;
            case SMELTING -> SMELT_TICKS;
            case ALCHEMY, FEEDING -> 40;
            default -> 20;
        };
    }

    static void tick(RemoteUpgradeWrapper upgrade, RemoteNetwork network, Level level, BlockPos pos,
            @Nullable Entity entity, @Nullable ServerPlayer player) {
        switch (upgrade.kind()) {
            case DEPOSIT -> {
                if (upgrade.isAuto()) {
                    deposit(upgrade, network);
                }
            }
            case RESTOCK -> {
                if (upgrade.isAuto()) {
                    restock(upgrade, network);
                }
            }
            case MAGNET -> magnet(upgrade, network, level,
                    entity != null ? entity.getBoundingBox() : new AABB(pos), player);
            case REFILL -> {
                if (player != null) {
                    refill(upgrade, network, player);
                }
            }
            case FEEDING -> {
                if (player != null) {
                    feed(upgrade, network, player);
                }
            }
            case ALCHEMY -> {
                if (player != null) {
                    alchemy(upgrade, network, player);
                }
            }
            case PUMP -> {
                pump(upgrade, network);
                if (upgrade.getSetting("world") != 0 && level instanceof ServerLevel serverLevel) {
                    RemoteFluids.interact(network, serverLevel, entity != null ? entity.blockPosition() : pos,
                            player, listedFluids(upgrade), upgrade.preferStorage());
                }
            }
            case XP_PUMP -> {
                var target = player;
                // A placed storage serves the closest player next to it
                if (target == null && entity == null && level.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5,
                        pos.getZ() + 0.5, RemoteXp.PLAYER_RANGE, false) instanceof ServerPlayer nearby) {
                    target = nearby;
                }
                if (target != null) {
                    RemoteXp.tick(upgrade, network, target);
                }
            }
            case SMELTING -> smelt(upgrade, network, level);
            default -> {
            }
        }
    }

    private static IItemHandler inventory(RemoteUpgradeWrapper upgrade) {
        return upgrade.storage().getInventoryForUpgradeProcessing();
    }

    /** The ghost items of the filter, with their position. Empty slots are empty stacks. */
    private static List<ItemStack> filter(RemoteUpgradeWrapper upgrade) {
        var handler = upgrade.getFilterLogic().getFilterHandler();
        var result = new ArrayList<ItemStack>(handler.getSlots());
        for (int i = 0; i < handler.getSlots(); i++) {
            result.add(handler.getStackInSlot(i));
        }
        return result;
    }

    static void deposit(RemoteUpgradeWrapper upgrade, RemoteNetwork network) {
        var inventory = inventory(upgrade);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            var present = inventory.getStackInSlot(slot);
            if (present.isEmpty() || !upgrade.getFilterLogic().matchesFilter(present)) {
                continue;
            }
            while (true) {
                var available = inventory.extractItem(slot, Integer.MAX_VALUE, true);
                if (available.isEmpty()) {
                    break;
                }
                int accepted = available.getCount() - network.insert(available, true).getCount();
                if (accepted <= 0) {
                    break;
                }
                var taken = inventory.extractItem(slot, accepted, false);
                if (taken.isEmpty()) {
                    break;
                }
                var rest = network.insert(taken, false);
                if (!rest.isEmpty()) {
                    ItemHandlerHelper.insertItem(inventory, rest, false);
                    break;
                }
            }
        }
    }

    private static int count(IItemHandler inventory, ItemStack wanted) {
        int present = 0;
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            var stack = inventory.getStackInSlot(slot);
            if (ItemStack.isSameItemSameComponents(stack, wanted)) {
                present += stack.getCount();
            }
        }
        return present;
    }

    /** Keeps the chosen amount of every listed supply in the storage, one full stack by default. */
    static void restock(RemoteUpgradeWrapper upgrade, RemoteNetwork network) {
        var inventory = inventory(upgrade);
        var supplies = filter(upgrade);
        for (int index = 0; index < supplies.size(); index++) {
            var supply = supplies.get(index);
            if (supply.isEmpty()) {
                continue;
            }
            int amount = upgrade.getSetting("amount" + index);
            int missing = (amount > 0 ? amount : supply.getMaxStackSize()) - count(inventory, supply);
            while (missing > 0) {
                // Only take what fits, so nothing can get lost
                var probe = supply.copyWithCount(Math.min(missing, supply.getMaxStackSize()));
                int fits = probe.getCount() - ItemHandlerHelper.insertItem(inventory, probe, true).getCount();
                var taken = network.extract(supply, fits);
                if (taken.isEmpty()) {
                    break;
                }
                var rest = ItemHandlerHelper.insertItem(inventory, taken, false);
                if (!rest.isEmpty()) {
                    network.insert(rest, false);
                    break;
                }
                missing -= taken.getCount();
            }
        }
    }

    private static void magnet(RemoteUpgradeWrapper upgrade, RemoteNetwork network, Level level, AABB around,
            @Nullable ServerPlayer player) {
        if (player != null && player.isShiftKeyDown()) {
            return;
        }
        var entities = level.getEntitiesOfClass(ItemEntity.class, around.inflate(MAGNET_RANGE),
                EntitySelector.ENTITY_STILL_ALIVE);
        for (var entity : entities) {
            var stack = entity.getItem();
            if (entity.hasPickUpDelay() || entity.getPersistentData().contains("PreventRemoteMovement")
                    || entity.getTarget() != null && (player == null || !entity.getTarget().equals(player.getUUID()))
                    || !upgrade.getFilterLogic().matchesFilter(stack)) {
                continue;
            }
            var rest = stack.copy();
            if (upgrade.preferStorage()) {
                rest = network.insert(ItemHandlerHelper.insertItem(inventory(upgrade), rest, false), false);
            } else {
                rest = ItemHandlerHelper.insertItem(inventory(upgrade), network.insert(rest, false), false);
            }
            if (rest.isEmpty()) {
                entity.discard();
            } else if (rest.getCount() != stack.getCount()) {
                entity.setItem(rest);
            }
        }
    }

    private static ItemStack takeFromStorage(RemoteUpgradeWrapper upgrade, ItemStack wanted, int amount) {
        var inventory = inventory(upgrade);
        var result = ItemStack.EMPTY;
        for (int slot = 0; slot < inventory.getSlots() && amount > 0; slot++) {
            if (!ItemStack.isSameItemSameComponents(inventory.getStackInSlot(slot), wanted)) {
                continue;
            }
            var taken = inventory.extractItem(slot, amount, false);
            if (!taken.isEmpty()) {
                amount -= taken.getCount();
                result = taken.copyWithCount(result.getCount() + taken.getCount());
            }
        }
        return result;
    }

    private static ItemStack take(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ItemStack wanted,
            int amount) {
        var result = upgrade.preferStorage() ? takeFromStorage(upgrade, wanted, amount)
                : network.extract(wanted, amount);
        if (result.getCount() < amount) {
            var more = upgrade.preferStorage() ? network.extract(wanted, amount - result.getCount())
                    : takeFromStorage(upgrade, wanted, amount - result.getCount());
            if (!more.isEmpty()) {
                result = more.copyWithCount(result.getCount() + more.getCount());
            }
        }
        return result;
    }

    /** Filter slot n keeps hotbar slot n stocked, the slot after the hotbar ones is the offhand. */
    private static void refill(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ServerPlayer player) {
        if (player.isCreative() || player.containerMenu != player.inventoryMenu
                || !player.inventoryMenu.getCarried().isEmpty()) {
            return;
        }
        var supplies = filter(upgrade);
        for (int index = 0; index < supplies.size(); index++) {
            var supply = supplies.get(index);
            int slot = index < Inventory.getSelectionSize() ? index : Inventory.SLOT_OFFHAND;
            var present = player.getInventory().getItem(slot);
            if (supply.isEmpty() || !present.isEmpty() && !ItemStack.isSameItemSameComponents(supply, present)) {
                continue;
            }
            var taken = take(upgrade, network, supply, supply.getMaxStackSize() - present.getCount());
            if (!taken.isEmpty()) {
                player.getInventory().setItem(slot,
                        taken.copyWithCount(present.getCount() + taken.getCount()));
            }
        }
    }

    private static boolean isSafeFood(RemoteUpgradeWrapper upgrade, ServerPlayer player, ItemStack stack) {
        var food = stack.getFoodProperties(player);
        if (food == null || !upgrade.getFilterLogic().matchesFilter(stack)) {
            return false;
        }
        // Harmful food and food with side effects like teleporting is only eaten if explicitly listed
        if (upgrade.getFilterLogic().isAllowList()) {
            return true;
        }
        return !stack.is(Items.CHORUS_FRUIT) && food.effects().stream()
                .noneMatch(e -> e.effect().getEffect().value().getCategory() == MobEffectCategory.HARMFUL);
    }

    /**
     * Modes: 0 = when half a haunch is missing, 1 = when the food fits completely, 2 = when three haunches are gone.
     */
    private static boolean isHungryEnough(RemoteUpgradeWrapper upgrade, ServerPlayer player, ItemStack food) {
        int missing = 20 - player.getFoodData().getFoodLevel();
        if (missing <= 0) {
            return false;
        }
        // An injured player is fed right away to keep regenerating
        if (player.getHealth() < player.getMaxHealth()) {
            return true;
        }
        return switch (upgrade.mode()) {
            case 1 -> missing >= food.getFoodProperties(player).nutrition();
            case 2 -> missing >= 6;
            default -> true;
        };
    }

    private static ItemStack findFoodInStorage(RemoteUpgradeWrapper upgrade, ServerPlayer player) {
        var inventory = inventory(upgrade);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            var stack = inventory.getStackInSlot(slot);
            if (isSafeFood(upgrade, player, stack) && isHungryEnough(upgrade, player, stack)) {
                return stack.copyWithCount(1);
            }
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack findFoodInNetwork(RemoteUpgradeWrapper upgrade, RemoteNetwork network,
            ServerPlayer player) {
        for (var entry : network.grid().getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof AEItemKey key) {
                var stack = key.toStack();
                if (isSafeFood(upgrade, player, stack) && isHungryEnough(upgrade, player, stack)) {
                    return stack;
                }
            }
        }
        return ItemStack.EMPTY;
    }

    private static void feed(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ServerPlayer player) {
        if (player.isCreative() || player.getFoodData().getFoodLevel() >= 20) {
            return;
        }
        var food = upgrade.preferStorage() ? findFoodInStorage(upgrade, player)
                : findFoodInNetwork(upgrade, network, player);
        if (food.isEmpty()) {
            food = upgrade.preferStorage() ? findFoodInNetwork(upgrade, network, player)
                    : findFoodInStorage(upgrade, player);
        }
        if (!food.isEmpty()) {
            consume(upgrade, network, player, food);
        }
    }

    private static void consume(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ServerPlayer player,
            ItemStack wanted) {
        var stack = take(upgrade, network, wanted, 1);
        if (stack.isEmpty()) {
            return;
        }
        var result = EventHooks.onItemUseFinish(player, stack.copy(), 0,
                stack.finishUsingItem(player.level(), player));
        if (!result.isEmpty()) {
            var rest = ItemHandlerHelper.insertItem(inventory(upgrade), network.insert(result, false), false);
            if (!rest.isEmpty()) {
                player.drop(rest, false);
            }
        }
    }

    /** Number of values of the condition setting of each filter slot of the alchemy upgrade. */
    static final int CONDITIONS = 6;

    /**
     * Uses the first listed potion or consumable whose condition applies and whose effects the player does not have. By
     * default items with only instant effects, like healing potions, are used while injured.
     */
    private static void alchemy(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ServerPlayer player) {
        if (player.isCreative()) {
            return;
        }
        var supplies = filter(upgrade);
        for (int index = 0; index < supplies.size(); index++) {
            var wanted = supplies.get(index);
            if (!wanted.isEmpty() && needs(player, wanted, upgrade.getSetting("cond" + index))) {
                consume(upgrade, network, player, wanted);
                return;
            }
        }
    }

    /** 0 = automatic, 1 = health below half, 2 = health below a quarter, 3 = on fire, 4 = under water, 5 = hurt. */
    private static boolean applies(ServerPlayer player, int condition) {
        return switch (condition) {
            case 1 -> player.getHealth() <= player.getMaxHealth() / 2;
            case 2 -> player.getHealth() <= player.getMaxHealth() / 4;
            case 3 -> player.isOnFire();
            case 4 -> player.isUnderWater();
            case 5 -> player.getLastHurtByMob() != null && player.tickCount - player.getLastHurtByMobTimestamp() < 100;
            default -> true;
        };
    }

    private static boolean needs(ServerPlayer player, ItemStack stack, int condition) {
        if (!applies(player, condition)) {
            return false;
        }
        var effects = new ArrayList<net.minecraft.world.effect.MobEffectInstance>();
        PotionContents potion = stack.get(DataComponents.POTION_CONTENTS);
        if (potion != null && stack.is(Items.POTION)) {
            potion.getAllEffects().forEach(effects::add);
        } else {
            var food = stack.getFoodProperties(player);
            if (food != null) {
                food.effects().forEach(e -> effects.add(e.effect()));
            }
        }
        boolean lasting = false;
        for (var effect : effects) {
            if (!effect.getEffect().value().isInstantenous()) {
                lasting = true;
                if (player.hasEffect(effect.getEffect())) {
                    return false;
                }
            }
        }
        if (lasting) {
            return true;
        }
        // An explicit condition replaces the health check of instant items
        return !effects.isEmpty() && (condition != 0 || player.getHealth() <= player.getMaxHealth() / 2);
    }

    private static List<FluidStack> listedFluids(RemoteUpgradeWrapper upgrade) {
        var listed = new ArrayList<FluidStack>();
        for (var stack : filter(upgrade)) {
            FluidUtil.getFluidContained(stack).ifPresent(listed::add);
        }
        return listed;
    }

    /**
     * Moves fluids between the tank of the storage and the network. Listed buckets restrict which fluids are moved;
     * filling the tank requires at least one.
     */
    private static void pump(RemoteUpgradeWrapper upgrade, RemoteNetwork network) {
        var tank = upgrade.storage().getFluidHandler().orElse(null);
        if (tank == null) {
            return;
        }
        var listed = listedFluids(upgrade);

        // Default: tank to network
        if (!upgrade.preferStorage()) {
            var fluid = tank.drain(FLUID_PER_STEP, FluidAction.SIMULATE, false);
            if (fluid.isEmpty() || !listed.isEmpty()
                    && listed.stream().noneMatch(f -> FluidStack.isSameFluidSameComponents(f, fluid))) {
                return;
            }
            var key = AEFluidKey.of(fluid);
            long accepted = network.insert(key, fluid.getAmount(), Actionable.SIMULATE);
            if (accepted > 0) {
                var drained = tank.drain(fluid.copyWithAmount((int) accepted), FluidAction.EXECUTE, false);
                long inserted = network.insert(key, drained.getAmount(), Actionable.MODULATE);
                if (inserted < drained.getAmount()) {
                    tank.fill(drained.copyWithAmount(drained.getAmount() - (int) inserted), FluidAction.EXECUTE,
                            false);
                }
            }
        } else {
            for (var fluid : listed) {
                var key = AEFluidKey.of(fluid);
                long available = network.extract(key, FLUID_PER_STEP, Actionable.SIMULATE);
                if (available <= 0) {
                    continue;
                }
                int space = tank.fill(fluid.copyWithAmount((int) available), FluidAction.SIMULATE, false);
                long extracted = space > 0 ? network.extract(key, space, Actionable.MODULATE) : 0;
                if (extracted > 0) {
                    int filled = tank.fill(fluid.copyWithAmount((int) extracted), FluidAction.EXECUTE, false);
                    if (filled < extracted) {
                        network.insert(key, extracted - filled, Actionable.MODULATE);
                    }
                    return;
                }
            }
        }
    }

    private static ItemStack fuel(RemoteUpgradeWrapper upgrade) {
        return new ItemStack(switch (upgrade.mode()) {
            case 1 -> Items.CHARCOAL;
            case 2 -> Items.COAL_BLOCK;
            case 3 -> Items.BLAZE_ROD;
            default -> Items.COAL;
        });
    }

    /**
     * Whether the network and the storage already hold the amount of the result chosen for the filter slot of the
     * input.
     */
    private static boolean reachedLimit(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ItemStack input,
            ItemStack result) {
        var listed = filter(upgrade);
        for (int index = 0; index < listed.size(); index++) {
            if (ItemStack.isSameItem(listed.get(index), input)) {
                int limit = upgrade.getSetting("amount" + index);
                return limit > 0 && network.grid().getStorageService().getCachedInventory()
                        .get(AEItemKey.of(result)) + count(inventory(upgrade), result) >= limit;
            }
        }
        return false;
    }

    /** Smelts one listed item of the storage per furnace cycle, with fuel from the network. */
    private static void smelt(RemoteUpgradeWrapper upgrade, RemoteNetwork network, Level level) {
        var inventory = inventory(upgrade);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            var stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty() || !upgrade.getFilterLogic().matchesFilter(stack)) {
                continue;
            }
            var input = inventory.extractItem(slot, 1, true);
            var recipeInput = new SingleRecipeInput(input);
            var recipe = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, recipeInput, level);
            if (input.isEmpty() || recipe.isEmpty()) {
                continue;
            }
            var result = recipe.get().value().assemble(recipeInput, level.registryAccess());
            if (reachedLimit(upgrade, network, stack, result)) {
                continue;
            }

            int burn = upgrade.getSetting("burn");
            if (burn < SMELT_TICKS) {
                var fuel = network.extract(fuel(upgrade), 1);
                if (fuel.isEmpty()) {
                    return;
                }
                burn += fuel.getBurnTime(RecipeType.SMELTING);
            }
            upgrade.setSetting("burn", Math.max(0, burn - SMELT_TICKS));

            inventory.extractItem(slot, 1, false);
            // Default: into the network
            var rest = upgrade.preferStorage()
                    ? network.insert(ItemHandlerHelper.insertItem(inventory, result, false), false)
                    : ItemHandlerHelper.insertItem(inventory, network.insert(result, false), false);
            if (!rest.isEmpty()) {
                ItemHandlerHelper.insertItem(inventory, input, false);
            }
            return;
        }
    }
}
