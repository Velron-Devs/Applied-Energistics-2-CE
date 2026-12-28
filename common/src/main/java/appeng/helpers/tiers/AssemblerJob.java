package appeng.helpers.tiers;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;

import appeng.blockentity.crafting.IMolecularAssemblerSupportedPattern;

public final class AssemblerJob {
    public final NonNullList<ItemStack> grid = NonNullList.withSize(9, ItemStack.EMPTY);
    public final List<ItemStack> pending = new ArrayList<>(1);
    public final Direction pushDirection;
    public IMolecularAssemblerSupportedPattern plan;
    public ItemStack savedPattern = ItemStack.EMPTY;
    public double progress;

    public AssemblerJob(Direction pushDirection) {
        this.pushDirection = pushDirection;
    }

    public boolean isCrafting() {
        return plan != null;
    }

    public ItemStack patternStack() {
        return plan != null ? plan.getDefinition().toStack() : savedPattern;
    }

    public void addIngredients(List<ItemStack> target) {
        for (ItemStack stack : grid) {
            if (!stack.isEmpty()) {
                target.add(stack.copy());
            }
        }
    }

    public void addDrops(List<ItemStack> drops) {
        addIngredients(drops);
        for (ItemStack stack : pending) {
            drops.add(stack.copy());
        }
    }

    public CompoundTag save(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.putByte("dir", (byte) pushDirection.get3DDataValue());
        tag.putDouble("progress", progress);
        ItemStack pattern = patternStack();
        if (!pattern.isEmpty()) {
            tag.put("pattern", pattern.save(registries));
        }
        ContainerHelper.saveAllItems(tag, grid, registries);
        ListTag list = new ListTag();
        for (ItemStack stack : pending) {
            list.add(stack.save(registries));
        }
        tag.put("pending", list);
        return tag;
    }

    public static AssemblerJob load(CompoundTag tag, HolderLookup.Provider registries) {
        AssemblerJob job = new AssemblerJob(Direction.from3DDataValue(tag.getByte("dir")));
        job.progress = tag.getDouble("progress");
        job.savedPattern = ItemStack.parseOptional(registries, tag.getCompound("pattern"));
        ContainerHelper.loadAllItems(tag, job.grid, registries);
        for (Tag entry : tag.getList("pending", Tag.TAG_COMPOUND)) {
            ItemStack stack = ItemStack.parseOptional(registries, (CompoundTag) entry);
            if (!stack.isEmpty()) {
                job.pending.add(stack);
            }
        }
        if (job.savedPattern.isEmpty()) {
            job.addIngredients(job.pending);
            job.grid.clear();
        }
        return job;
    }
}
