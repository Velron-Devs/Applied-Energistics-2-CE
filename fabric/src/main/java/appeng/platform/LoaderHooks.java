package appeng.platform;

import java.util.List;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.item.v1.EnchantingContext;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import appeng.api.events.AEEvents;
import appeng.block.misc.TinyTNTBlock;
import appeng.core.definitions.AEAttachmentTypes;
import appeng.hooks.CraftingPlayer;
import appeng.hooks.ICustomPickBlock;
import appeng.integration.modules.accessories.WornItems;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

/**
 * What shared code asks of the loader, or tells it so that other mods hear about it. The other loader has the same
 * methods; what Fabric has no equivalent for does nothing here.
 */
public final class LoaderHooks {
    private LoaderHooks() {
    }

    // Items

    /**
     * What is left of an item after crafting with it. Empty if nothing is.
     */
    public static ItemStack getCraftingRemainder(ItemStack stack) {
        return stack.getRecipeRemainder();
    }

    /**
     * How many ticks an item burns for. 0 if it is no fuel.
     */
    public static int getBurnTime(ItemStack stack) {
        var burnTime = FuelRegistry.INSTANCE.get(stack.getItem());
        return burnTime != null ? burnTime : 0;
    }

    /**
     * Tells other mods that a player crafted something. Fabric has no such event, so this is one of AE2's own.
     */
    public static void onItemCrafted(Player player, ItemStack crafted, Container grid) {
        AEEvents.ITEM_CRAFTED.invoker().onItemCrafted(player, crafted, grid);
    }

    /**
     * Call this around working out what remains in a crafting grid, so that recipes can ask who is crafting.
     */
    public static void setCraftingPlayer(@Nullable Player player) {
        CraftingPlayer.set(player);
    }

    /**
     * Tells other mods that a player's tool broke, with a copy of it from before. Also one of AE2's own.
     */
    public static void onToolBroken(Player player, ItemStack before) {
        AEEvents.TOOL_BROKEN.invoker().onToolBroken(player, before);
    }

    // Blocks and fluids

    /**
     * What picking a block gives.
     */
    public static ItemStack getPickedItem(BlockState state, HitResult target, LevelReader level, BlockPos pos,
            Player player) {
        return ICustomPickBlock.pick(state, target, level, pos, player);
    }

    public static SoundType getSoundType(BlockState state, LevelReader level, BlockPos pos, @Nullable Player player) {
        return state.getSoundType();
    }

    /**
     * The sound of a bucket being filled with the fluid. Null if it has none of its own.
     */
    @Nullable
    public static SoundEvent getBucketFillSound(Fluid fluid) {
        return FluidVariantAttributes.getFillSound(FluidVariant.of(fluid));
    }

    /**
     * Lights a block of TNT, once it is removed from the level.
     */
    public static void igniteTnt(Block block, Level level, BlockPos pos, Direction side, @Nullable Player player) {
        if (block instanceof TinyTNTBlock tinyTnt) {
            tinyTnt.startFuse(level, pos, player);
        } else {
            TntBlock.explode(level, pos);
        }
    }

    // Protection mods

    /**
     * @return False if another mod does not let the player start breaking the block.
     */
    public static boolean canStartBreaking(ServerPlayer player, BlockHitResult hit) {
        return AttackBlockCallback.EVENT.invoker().interact(player, player.level(), InteractionHand.MAIN_HAND,
                hit.getBlockPos(), hit.getDirection()) == InteractionResult.PASS;
    }

    /**
     * @return False if another mod does not let the player break the block.
     */
    public static boolean canBreak(Player player, Level level, BlockPos pos, BlockState state) {
        return PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(level, player, pos, state,
                level.getBlockEntity(pos));
    }

    /**
     * Always true on Fabric: it has no such event.
     */
    public static boolean canPlace(Player player, Level level, BlockPos pos, Direction side) {
        return true;
    }

    // Players

    public static boolean isFakePlayer(Player player) {
        return player instanceof FakePlayer;
    }

    public static ServerPlayer createFakePlayer(ServerLevel level, GameProfile profile) {
        return FakePlayer.get(level, profile);
    }

    public static boolean isHoldingCtrl(Player player) {
        return player.getAttachedOrElse(AEAttachmentTypes.HOLDING_CTRL, false);
    }

    public static void setHoldingCtrl(Player player, boolean holdingCtrl) {
        player.setAttached(AEAttachmentTypes.HOLDING_CTRL, holdingCtrl);
    }

    /**
     * Adds the wireless terminals that the player wears in the slots of Trinkets or Accessories.
     */
    public static void addWornTerminals(Player player, List<ItemMenuHostLocator> terminals) {
        var worn = WornItems.get(player);
        for (int i = 0; i < worn.size(); i++) {
            if (worn.get(i).getItem() instanceof WirelessTerminalItem) {
                terminals.add(MenuLocators.forCurioSlot(i));
            }
        }
    }

    // Game

    /**
     * Call this after adding a level to the server by hand.
     */
    public static void onLevelLoaded(MinecraftServer server, ServerLevel level) {
        ServerWorldEvents.LOAD.invoker().onWorldLoad(server, level);
    }

    /**
     * Runs something every time the tags were loaded, on the server and on the client.
     */
    public static void whenTagsLoaded(Runnable action) {
        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> action.run());
    }

    public static boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return stack.canBeEnchantedWith(enchantment, EnchantingContext.ACCEPTABLE);
    }

    /**
     * Adds what a weapon gives in an ME Spawner besides the drops of the mobs, from other mods.
     */
    public static void addSpawnerWeaponDrops(ServerLevel level, ItemStack weapon, Consumer<ItemStack> output) {
        // Apotheosis is not on Fabric
    }

    /**
     * Whether an item only comes from {@link #addSpawnerWeaponDrops}, and not from the drops that the Probability Card
     * lists.
     */
    public static boolean isSpawnerWeaponDrop(Item item) {
        return false;
    }
}
