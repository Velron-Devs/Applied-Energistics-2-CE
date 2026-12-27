package appeng.util;

import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.material.Fluid;

import appeng.api.config.SortOrder;
import appeng.api.util.DimensionalBlockPos;
import appeng.util.helpers.P2PHelper;

public class Platform {
    public static Direction[] DIRECTIONS_WITH_NULL;

    public static P2PHelper p2p() {
        throw new AssertionError();
    }

    public static String formatPowerLong(long n, boolean isRate) {
        throw new AssertionError();
    }

    public static String formatPower(double p, boolean isRate) {
        throw new AssertionError();
    }

    public static String formatTimeMeasurement(long nanos) {
        throw new AssertionError();
    }

    public static Direction crossProduct(Direction forward, Direction up) {
        throw new AssertionError();
    }

    public static boolean isClient() {
        throw new AssertionError();
    }

    public static boolean hasPermissions(DimensionalBlockPos dc, Player player) {
        throw new AssertionError();
    }

    public static void spawnDrops(Level level, BlockPos pos, List<ItemStack> drops) {
    }

    public static boolean isServer() {
        throw new AssertionError();
    }

    public static String formatModName(String modId) {
        throw new AssertionError();
    }

    @Nullable
    public static String getModName(String modId) {
        throw new AssertionError();
    }

    public static Component getFluidDisplayName(Fluid fluid) {
        throw new AssertionError();
    }

    public static boolean isChargeable(ItemStack i) {
        throw new AssertionError();
    }

    public static boolean canEquip(ItemStack stack, EquipmentSlot slot, Player player) {
        throw new AssertionError();
    }

    public static Player getFakePlayer(ServerLevel level, @Nullable UUID playerUuid) {
        throw new AssertionError();
    }

    public static Direction rotateAround(Direction forward, Direction axis) {
        throw new AssertionError();
    }

    public static void configurePlayer(Player player, Direction side, BlockEntity blockEntity) {
    }

    public static void notifyBlocksOfNeighbors(Level level, BlockPos pos) {
    }

    public static boolean isSortOrderAvailable(SortOrder order) {
        throw new AssertionError();
    }

    @Nullable
    public static BlockEntity getTickingBlockEntity(@Nullable Level level, BlockPos pos) {
        throw new AssertionError();
    }

    public static boolean areBlockEntitiesTicking(@Nullable Level level, BlockPos pos) {
        throw new AssertionError();
    }

    public static Packet<?> getFullChunkPacket(LevelChunk c) {
        throw new AssertionError();
    }

    public static ItemStack getInsertionRemainder(ItemStack original, long inserted) {
        throw new AssertionError();
    }

    public static void sendImmediateBlockEntityUpdate(Player player, BlockPos pos) {
    }

    public static boolean isPonderLevel(Level level) {
        throw new AssertionError();
    }

}
