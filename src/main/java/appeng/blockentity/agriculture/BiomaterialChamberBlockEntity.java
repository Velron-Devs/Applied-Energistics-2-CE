package appeng.blockentity.agriculture;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

import appeng.api.integrations.industrialforegoing.IndustrialForegoingCompat;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.items.spawner.MonsterDiskItem;
import appeng.helpers.agriculture.Templates;
import appeng.menu.agriculture.BiomaterialChamberMenu;

/**
 * Makes materials from spawn eggs, monster disks, saplings and mushrooms.
 */
public class BiomaterialChamberBlockEntity extends ChamberBlockEntity {
    public BiomaterialChamberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public MenuType<?> menuType() {
        return BiomaterialChamberMenu.TYPE;
    }

    @Override
    public boolean isValidTemplate(ItemStack stack) {
        return stack.getItem() instanceof SpawnEggItem
                || stack.getItem() instanceof MonsterDiskItem
                || stack.is(ItemTags.SAPLINGS)
                || Templates.MUSHROOMS.contains(stack.getItem());
    }

    @Override
    protected ItemStack amplifierCard() {
        return AgricultureModule.yieldSynthesisCard().stack();
    }

    @Override
    protected List<GenericStack> products(ServerLevel level, ItemStack template) {
        var result = new ArrayList<GenericStack>();
        if (Templates.MUSHROOMS.contains(template.getItem())) {
            add(result, template.getItem(), 3);
        } else if (template.is(ItemTags.SAPLINGS)) {
            var log = Templates.logOf(template.getItem());
            if (log != null) {
                add(result, log, 5);
            }
            add(result, template.getItem(), 1);
            if (template.is(Items.OAK_SAPLING)) {
                add(result, Items.APPLE, 1);
            }
            if (IndustrialForegoingCompat.isLoaded()) {
                addBucket(result, IndustrialForegoingCompat.latex());
            }
        } else {
            entityTypes(level, template).forEach(type -> addEntityProducts(level, type, result));
        }
        return result;
    }

    private static List<EntityType<?>> entityTypes(ServerLevel level, ItemStack template) {
        if (template.getItem() instanceof SpawnEggItem egg) {
            return List.of(egg.getType(template));
        }
        if (template.getItem() instanceof MonsterDiskItem disk) {
            return disk.getFormedEntityTypes(template, level);
        }
        return List.of();
    }

    private static void addEntityProducts(ServerLevel level, EntityType<?> type, List<GenericStack> result) {
        var entity = type.create(level);
        if (entity == null) {
            return;
        }
        boolean handled = true;
        if (entity instanceof Chicken) {
            add(result, Items.EGG, 1);
        } else if (entity instanceof Sheep) {
            add(result, Items.WHITE_WOOL, 1);
        } else if (entity instanceof MushroomCow) {
            add(result, AgricultureModule.milkProtein(), 1);
            add(result, AgricultureModule.fungusMixture(), 1);
        } else if (entity instanceof Cow) {
            add(result, AgricultureModule.milkProtein(), 1);
        } else {
            handled = false;
        }

        if (!IndustrialForegoingCompat.isLoaded()) {
            return;
        }
        var drilled = IndustrialForegoingCompat.laserDrillFluid(level, type);
        if (drilled != null) {
            addBucket(result, drilled);
        } else if (!handled && entity instanceof LivingEntity living) {
            // A bucket of each for 20 health
            long amount = Math.max(1, (long) (living.getMaxHealth() * 50));
            addFluid(result, IndustrialForegoingCompat.pinkSlime(), amount);
            addFluid(result, IndustrialForegoingCompat.liquidMeat(), amount);
        }
    }

    private static void add(List<GenericStack> result, ItemLike item, long amount) {
        result.add(new GenericStack(AEItemKey.of(item), amount));
    }

    private static void addBucket(List<GenericStack> result, Fluid fluid) {
        addFluid(result, fluid, AEFluidKey.AMOUNT_BUCKET);
    }

    private static void addFluid(List<GenericStack> result, Fluid fluid, long amount) {
        if (fluid != null) {
            result.add(new GenericStack(AEFluidKey.of(fluid), amount));
        }
    }
}
