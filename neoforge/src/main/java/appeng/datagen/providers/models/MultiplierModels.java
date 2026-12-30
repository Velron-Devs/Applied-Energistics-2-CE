/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.datagen.providers.models;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.BlockDefinition;
import appeng.integration.modules.mekanism.multiplier.MachineBlock;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;

public class MultiplierModels extends AE2BlockStateProvider {
    public MultiplierModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        var fronts = new String[] { "basic", "advanced", "elite", "ultimate" };
        for (int i = 0; i < MultiplierModule.multipliers().size(); i++) {
            machine(MultiplierModule.multipliers().get(i), "side_crystal_a", "side_crystal_b", "side_crystal_c",
                    fronts[i] + "_front");
        }
        for (var block : MultiplierModule.processors()) {
            machine(block, "processing_side", "processing_top", "processing_top", "processing_front");
        }
        machine(MultiplierModule.crafter(), "crafting_side", "crafting_top", "crafting_top", "crafting_front");
    }

    private void machine(BlockDefinition<? extends MachineBlock<?>> block, String side, String top, String bottom,
            String front) {
        var name = block.id().getPath();
        var idle = model(name, side, top, bottom, front);
        var active = model(name + "_active", side, top, bottom, front + "_active");
        getVariantBuilder(block.block()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(state.getValue(MachineBlock.ACTIVE) ? active : idle)
                .rotationY(((int) state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + 180) % 360)
                .build());
        simpleBlockItem(block.block(), idle);
    }

    private ModelFile model(String name, String side, String top, String bottom, String front) {
        return models().cube("block/" + name, texture(bottom), texture(top), texture(front), texture(side),
                texture(side), texture(side))
                .texture("particle", texture(side));
    }

    private static ResourceLocation texture(String name) {
        return AppEng.makeId("block/multiplier/" + name);
    }

    @Override
    public String getName() {
        return "Crystal multiplier block states";
    }
}
