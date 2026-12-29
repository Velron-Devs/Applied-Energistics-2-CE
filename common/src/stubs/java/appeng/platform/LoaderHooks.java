package appeng.platform;

import java.util.List;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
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

import appeng.menu.locator.ItemMenuHostLocator;

public final class LoaderHooks {
    public static ItemStack getCraftingRemainder(ItemStack stack) {
        throw new AssertionError();
    }

    public static int getBurnTime(ItemStack stack) {
        throw new AssertionError();
    }

    public static void onItemCrafted(Player player, ItemStack crafted, Container grid) {
    }

    public static void setCraftingPlayer(@Nullable Player player) {
    }

    public static void onToolBroken(Player player, ItemStack before) {
    }

    public static ItemStack getPickedItem(BlockState state, HitResult target, LevelReader level, BlockPos pos,
            Player player) {
        throw new AssertionError();
    }

    public static SoundType getSoundType(BlockState state, LevelReader level, BlockPos pos, @Nullable Player player) {
        throw new AssertionError();
    }

    @Nullable
    public static SoundEvent getBucketFillSound(Fluid fluid) {
        throw new AssertionError();
    }

    public static void igniteTnt(Block block, Level level, BlockPos pos, Direction side, @Nullable Player player) {
    }

    public static boolean canStartBreaking(ServerPlayer player, BlockHitResult hit) {
        throw new AssertionError();
    }

    public static boolean canBreak(Player player, Level level, BlockPos pos, BlockState state) {
        throw new AssertionError();
    }

    public static boolean canPlace(Player player, Level level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }

    public static boolean isFakePlayer(Player player) {
        throw new AssertionError();
    }

    public static ServerPlayer createFakePlayer(ServerLevel level, GameProfile profile) {
        throw new AssertionError();
    }

    public static boolean isHoldingCtrl(Player player) {
        throw new AssertionError();
    }

    public static void setHoldingCtrl(Player player, boolean holdingCtrl) {
    }

    public static void addWornTerminals(Player player, List<ItemMenuHostLocator> terminals) {
    }

    public static void onLevelLoaded(MinecraftServer server, ServerLevel level) {
    }

    public static void whenTagsLoaded(Runnable action) {
    }

    public static boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        throw new AssertionError();
    }

    public static void addSpawnerWeaponDrops(ServerLevel level, ItemStack weapon, Consumer<ItemStack> output) {
    }

    public static boolean isSpawnerWeaponDrop(Item item) {
        throw new AssertionError();
    }
}
