package appeng.integration.modules.astralsorcery.crystal;

import java.util.stream.Stream;

import javax.annotation.Nonnull;

import com.mojang.serialization.MapCodec;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import hellfirepvp.astralsorcery.common.item.LumenCrystalItem;
import hellfirepvp.astralsorcery.common.lib.DataComponentsAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.lib.LumenAS;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;

import appeng.core.definitions.astral.AstralContent;

public final class LumenCrystalIngredient implements ICustomIngredient {
    public static final LumenCrystalIngredient INSTANCE = new LumenCrystalIngredient();
    public static final MapCodec<LumenCrystalIngredient> CODEC = MapCodec.unit(INSTANCE);

    private LumenCrystalIngredient() {
    }

    @Override
    public boolean test(ItemStack stack) {
        if (!stack.is(ItemsAS.LUMEN_CRYSTAL))
            return false;
        var component = stack.get(DataComponentsAS.LUMEN);
        return component != null && component.lumen().value() != LumenAS.NONE.get();
    }

    @Override
    @Nonnull
    public Stream<ItemStack> getItems() {
        return RegistriesAS.REGISTRY_LUMEN.holders()
                .filter(lumen -> !lumen.is(LumenAS.NONE))
                .map(LumenCrystalItem::getCrystal);
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    @Nonnull
    public IngredientType<?> getType() {
        return AstralContent.LUMEN_CRYSTAL_INGREDIENT.get();
    }
}
