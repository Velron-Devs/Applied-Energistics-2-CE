package appeng.compattest;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import com.klikli_dev.occultism.registry.OccultismDataComponents;
import com.klikli_dev.occultism.registry.OccultismDataStorage;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

import mekanism.common.registries.MekanismAttachmentTypes;
import mekanism.common.registries.MekanismDataComponents;

import appeng.core.definitions.AEBlocks;
import appeng.server.testplots.TestPlot;
import appeng.server.testplots.TestPlotClass;
import appeng.server.testworld.PlotBuilder;

/**
 * What {@code mixins.mekanismoccultism} adds so that Mekanism Fabricated and Occultism for Fabric work together. Only
 * with {@code -Pstoragetest_occultism=true}.
 */
@TestPlotClass
public final class MekanismOccultismTestPlots {
    private MekanismOccultismTestPlots() {
    }

    /** The class itself must have each method: one of both interfaces would crash the game when called. */
    @TestPlot("mekanism_occultism_methods")
    public static void methods(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            try {
                for (var holder : List.of(net.minecraft.world.entity.Entity.class, BlockEntity.class)) {
                    holder.getDeclaredMethod("getData", Supplier.class);
                    holder.getDeclaredMethod("hasData", Supplier.class);
                    holder.getDeclaredMethod("setData", Supplier.class, Object.class);
                }
                Player.class.getDeclaredMethod("openMenu", MenuProvider.class, Consumer.class);
                Item.Properties.class.getDeclaredMethod("component", Supplier.class, Object.class);
                DataComponentMap.Builder.class.getDeclaredMethod("set", Supplier.class, Object.class);
                // Not by its name, which is another one outside of development
                var input = Arrays.stream(BlockEntity.class.getDeclaredClasses()).filter(Class::isInterface).findFirst()
                        .orElseThrow();
                input.getDeclaredMethod("get", Supplier.class);
                input.getDeclaredMethod("getOrDefault", Supplier.class, Object.class);

                var values = (Object[]) Ingredient.class.getDeclaredMethod("getValues")
                        .invoke(Ingredient.of(Items.STICK));
                helper.check(values.length == 1, "getValues");
                helper.check((boolean) Ingredient.class.getDeclaredMethod("hasNoItems").invoke(Ingredient.EMPTY),
                        "hasNoItems");

                var stack = new ItemStack(Items.IRON_SWORD);
                var type = MekanismDataComponents.SCUBA_TANK_MODE;
                var c = ItemStack.class;
                c.getDeclaredMethod("set", Supplier.class, Object.class).invoke(stack, type, true);
                c.getDeclaredMethod("set", Supplier.class, Object.class)
                        .invoke(stack, OccultismDataComponents.SPIRIT_NAME, "Marid");
                helper.check((boolean) c.getDeclaredMethod("get", Supplier.class).invoke(stack, type), "get");
                helper.check((boolean) c.getDeclaredMethod("has", Supplier.class).invoke(stack, type), "has");
                helper.check("Marid".equals(stack.get(OccultismDataComponents.SPIRIT_NAME.get())), "name");
                helper.check(!(boolean) c.getDeclaredMethod("isComponentsPatchEmpty").invoke(stack), "patch");
                c.getDeclaredMethod("update", Supplier.class, Object.class, UnaryOperator.class)
                        .invoke(stack, type, true, (UnaryOperator<Boolean>) old -> !old);
                helper.check(!stack.get(type.get()), "update");
                c.getDeclaredMethod("update", Supplier.class, Object.class, Object.class, BiFunction.class)
                        .invoke(stack, type, false, true, (BiFunction<Boolean, Boolean, Boolean>) (old, now) -> now);
                helper.check(stack.get(type.get()), "update with a context");
                c.getDeclaredMethod("remove", Supplier.class).invoke(stack, type);
                helper.check((boolean) c.getDeclaredMethod("getOrDefault", Supplier.class, Object.class)
                        .invoke(stack, type, true), "getOrDefault");
                helper.check(!stack.has(type.get()), "remove");

                var repairable = c.getDeclaredMethod("isRepairable");
                helper.check((boolean) repairable.invoke(stack), "sword not repairable");
                helper.check(!(boolean) repairable.invoke(new ItemStack(Items.STICK)), "stick repairable");
                var enchantments = helper.getLevel().registryAccess().registryOrThrow(Registries.ENCHANTMENT);
                var supports = c.getDeclaredMethod("supportsEnchantment", net.minecraft.core.Holder.class);
                helper.check((boolean) supports.invoke(stack, enchantments.getHolderOrThrow(Enchantments.SHARPNESS)),
                        "sword without sharpness");
                helper.check(!(boolean) supports.invoke(stack, enchantments.getHolderOrThrow(Enchantments.EFFICIENCY)),
                        "sword with efficiency");
                helper.check((boolean) c.getDeclaredMethod("isBookEnchantable", ItemStack.class)
                        .invoke(stack, new ItemStack(Items.ENCHANTED_BOOK)), "book");

                var properties = Item.Properties.class.getDeclaredMethod("component", Supplier.class, Object.class);
                properties.invoke(new Item.Properties(), type, true);
                var map = DataComponentMap.builder();
                DataComponentMap.Builder.class.getDeclaredMethod("set", Supplier.class, Object.class)
                        .invoke(map, (Supplier<?>) () -> DataComponents.MAX_STACK_SIZE, 7);
                helper.check(map.build().get(DataComponents.MAX_STACK_SIZE) == 7, "component map");
            } catch (ReflectiveOperationException e) {
                helper.fail(e + " " + e.getCause());
            }
            helper.succeed();
        });
    }

    /** What both mods attach to the same thing, before and after it is saved. */
    @TestPlot("mekanism_occultism_data")
    public static void data(PlotBuilder plot) {
        plot.block(BlockPos.ZERO, AEBlocks.FLUIX_BLOCK);
        plot.test(helper -> {
            var level = helper.getLevel();
            var cow = EntityType.COW.create(level);
            helper.check(!mekanism(cow).hasData(MekanismAttachmentTypes.RADIATION), "radiation of a new cow");
            mekanism(cow).setData(MekanismAttachmentTypes.RADIATION, 2.5);
            helper.check(!((com.klikli_dev.occultism.fabric.attachment.IAttachmentHolder) cow)
                    .hasData(OccultismDataStorage.DOUBLE_JUMP), "the data of one mod seen as that of the other");
            occultism(cow).setData(OccultismDataStorage.DOUBLE_JUMP, 3);

            var copy = EntityType.COW.create(level);
            copy.load(cow.saveWithoutId(new net.minecraft.nbt.CompoundTag()));
            for (var entity : List.of(cow, copy)) {
                helper.check(mekanism(entity).getData(MekanismAttachmentTypes.RADIATION) == 2.5, "radiation");
            }
            helper.check(occultism(cow).getData(OccultismDataStorage.DOUBLE_JUMP) == 3, "jumps");
            // As without Mekanism, whatever Occultism says about saving it
            helper.check(occultism(copy).hasData(
                    OccultismDataStorage.DOUBLE_JUMP) == ((net.fabricmc.fabric.api.attachment.v1.AttachmentTarget) copy)
                            .hasAttached(OccultismDataStorage.DOUBLE_JUMP.get().fabric()),
                    "saved jumps");

            var chest = new ChestBlockEntity(BlockPos.ZERO, net.minecraft.world.level.block.Blocks.CHEST
                    .defaultBlockState());
            mekanism(chest).setData(MekanismAttachmentTypes.RADIATION, 1.5);
            occultism(chest).setData(OccultismDataStorage.DOUBLE_JUMP, 4);
            helper.check(mekanism(chest).getData(MekanismAttachmentTypes.RADIATION) == 1.5, "chest radiation");
            helper.check(occultism(chest).getData(OccultismDataStorage.DOUBLE_JUMP) == 4, "chest jumps");
            helper.succeed();
        });
    }

    private static mekanism.neoshim.neoforge.attachment.IAttachmentHolder mekanism(Object holder) {
        return (mekanism.neoshim.neoforge.attachment.IAttachmentHolder) holder;
    }

    private static com.klikli_dev.occultism.fabric.attachment.IAttachmentHolder occultism(Object holder) {
        return (com.klikli_dev.occultism.fabric.attachment.IAttachmentHolder) holder;
    }
}
