package appeng.platform;

import java.util.List;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.entity.player.PlayerDestroyItemEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;

import appeng.core.definitions.AEAttachmentTypes;
import appeng.integration.modules.apotheosis.ApotheosisCompat;
import appeng.integration.modules.curios.CuriosIntegration;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

/**
 * What shared code asks of the loader, or tells it so that other mods hear about it. The other loader has the same
 * methods; what it has no equivalent for does nothing there.
 */
public final class LoaderHooks {
    private LoaderHooks() {
    }

    // Items

    /**
     * What is left of an item after crafting with it. Empty if nothing is.
     */
    public static ItemStack getCraftingRemainder(ItemStack stack) {
        return stack.getCraftingRemainingItem();
    }

    /**
     * How many ticks an item burns for. 0 if it is no fuel.
     */
    public static int getBurnTime(ItemStack stack) {
        return stack.getBurnTime(null);
    }

    public static void onItemCrafted(Player player, ItemStack crafted, Container grid) {
        EventHooks.firePlayerCraftingEvent(player, crafted, grid);
    }

    /**
     * Sets who is crafting, for the items that ask while their recipe runs. Null once it is done.
     */
    public static void setCraftingPlayer(@Nullable Player player) {
        CommonHooks.setCraftingPlayer(player);
    }

    /**
     * Call this when a player's tool broke, with a copy of it from before.
     */
    public static void onToolBroken(Player player, ItemStack before) {
        NeoForge.EVENT_BUS.post(new PlayerDestroyItemEvent(player, before, null));
    }

    // Blocks and fluids

    /**
     * What picking a block gives.
     */
    public static ItemStack getPickedItem(BlockState state, HitResult target, LevelReader level, BlockPos pos,
            Player player) {
        return state.getCloneItemStack(target, level, pos, player);
    }

    public static SoundType getSoundType(BlockState state, LevelReader level, BlockPos pos, @Nullable Player player) {
        return state.getSoundType(level, pos, player);
    }

    /**
     * The sound of a bucket being filled with the fluid. Null if it has none of its own.
     */
    @Nullable
    public static SoundEvent getBucketFillSound(Fluid fluid) {
        return fluid.getFluidType().getSound(SoundActions.BUCKET_FILL);
    }

    /**
     * Lights a block of TNT, once it is removed from the level.
     */
    public static void igniteTnt(Block block, Level level, BlockPos pos, Direction side, @Nullable Player player) {
        block.onCaughtFire(level.getBlockState(pos), level, pos, side, player);
    }

    // Protection mods

    /**
     * @return False if another mod does not let the player start breaking the block.
     */
    public static boolean canStartBreaking(ServerPlayer player, BlockHitResult hit) {
        var event = CommonHooks.onLeftClickBlock(player, hit.getBlockPos(), hit.getDirection(),
                ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK);
        NeoForge.EVENT_BUS.post(event);
        return !event.isCanceled();
    }

    /**
     * @return False if another mod does not let the player break the block.
     */
    public static boolean canBreak(Player player, Level level, BlockPos pos, BlockState state) {
        return !NeoForge.EVENT_BUS.post(new BlockEvent.BreakEvent(level, pos, state, player)).isCanceled();
    }

    /**
     * @return False if another mod does not let the player place a block there.
     */
    public static boolean canPlace(Player player, Level level, BlockPos pos, Direction side) {
        return !EventHooks.onBlockPlace(player, BlockSnapshot.create(level.dimension(), level, pos), side);
    }

    // Players

    public static boolean isFakePlayer(Player player) {
        return player instanceof FakePlayer;
    }

    public static ServerPlayer createFakePlayer(ServerLevel level, GameProfile profile) {
        return new FakePlayer(level, profile);
    }

    public static boolean isHoldingCtrl(Player player) {
        return player.getData(AEAttachmentTypes.HOLDING_CTRL);
    }

    public static void setHoldingCtrl(Player player, boolean holdingCtrl) {
        player.setData(AEAttachmentTypes.HOLDING_CTRL, holdingCtrl);
    }

    /**
     * Adds the wireless terminals that the player wears in Curios slots.
     */
    public static void addWornTerminals(Player player, List<ItemMenuHostLocator> terminals) {
        var curios = player.getCapability(CuriosIntegration.ITEM_HANDLER);
        if (curios != null) {
            for (int i = 0; i < curios.getSlots(); i++) {
                if (curios.getStackInSlot(i).getItem() instanceof WirelessTerminalItem) {
                    terminals.add(MenuLocators.forCurioSlot(i));
                }
            }
        }
    }

    // Game

    /**
     * Call this after adding a level to the server by hand.
     */
    public static void onLevelLoaded(MinecraftServer server, ServerLevel level) {
        NeoForge.EVENT_BUS.post(new LevelEvent.Load(level));
    }

    /**
     * Runs something every time the tags were loaded, on the server and on the client.
     */
    public static void whenTagsLoaded(Runnable action) {
        NeoForge.EVENT_BUS.addListener((TagsUpdatedEvent event) -> action.run());
    }

    public static boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return stack.supportsEnchantment(enchantment);
    }

    /**
     * Adds what a weapon gives in an ME Spawner besides the drops of the mobs, from other mods.
     */
    public static void addSpawnerWeaponDrops(ServerLevel level, ItemStack weapon, Consumer<ItemStack> output) {
        if (ModList.get().isLoaded("apotheosis")) {
            ApotheosisCompat.addWeaponDrops(level, weapon, output);
        }
    }

    /**
     * Whether an item only comes from {@link #addSpawnerWeaponDrops}, and not from the drops that the Probability Card
     * lists.
     */
    public static boolean isSpawnerWeaponDrop(Item item) {
        return ModList.get().isLoaded("apotheosis") && ApotheosisCompat.isGem(item);
    }
}
