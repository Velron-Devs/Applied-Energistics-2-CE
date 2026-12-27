package appeng.recipes.mattercannon;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class MatterCannonAmmo implements Recipe<RecipeInput> {

    public static MapCodec<MatterCannonAmmo> CODEC;
    public static StreamCodec<RegistryFriendlyByteBuf, MatterCannonAmmo> STREAM_CODEC;

    public MatterCannonAmmo(Ingredient ammo, float weight) {
    }

    public boolean matches(RecipeInput inv, Level level) {
        throw new AssertionError();
    }

    public ItemStack assemble(RecipeInput inv, HolderLookup.Provider registryAccess) {
        throw new AssertionError();
    }

    public boolean canCraftInDimensions(int width, int height) {
        throw new AssertionError();
    }

    public ItemStack getResultItem(HolderLookup.Provider registryAccess) {
        throw new AssertionError();
    }

    public RecipeSerializer<?> getSerializer() {
        throw new AssertionError();
    }

    public RecipeType<?> getType() {
        throw new AssertionError();
    }

    public Ingredient getAmmo() {
        throw new AssertionError();
    }

    public float getWeight() {
        throw new AssertionError();
    }
}
