package appeng.datagen.providers.models;

import java.util.List;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.block.spawner.SpawnerMachineBlock;
import appeng.core.AppEng;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.spawner.SpawnerModule;

/**
 * Block states and models. All textures are placeholders borrowed from AE2.
 */
public class SpawnerModels extends AE2BlockStateProvider {
    public SpawnerModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        machine(SpawnerModule.ME_SPAWNER, "");
        machine(SpawnerModule.SPAWNER_CONTROLLER, "");
        machine(SpawnerModule.EXPERIENCE_LIQUEFIER, "_top");

        var fluid = models().getBuilder("block/experience_fluid_block")
                .texture("particle", ResourceLocation.withDefaultNamespace("block/water_still"));
        simpleBlock(SpawnerModule.EXPERIENCE_FLUID_BLOCK.get(), fluid);

        for (var item : List.of(SpawnerModule.EXPERIENCE_CRYSTAL, SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK,
                SpawnerModule.EXPERIENCE_CONVERSION_CARD, SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD,
                SpawnerModule.PROBABILITY_CARD, SpawnerModule.LOOTING_CARD, SpawnerModule.COMPRESSED_LOOTING_CARD,
                SpawnerModule.ULTIMATE_LOOTING_CARD)) {
            flat(item.id());
        }
        SpawnerModule.SPAWNER_CELLS.forEach(cell -> flat(cell.id()));
        SpawnerModule.MONSTER_DISKS.forEach(disk -> flat(disk.id()));
    }

    private void flat(ResourceLocation id) {
        itemModels()
                .withExistingParent("item/" + id.getPath(), mcLoc("item/generated"))
                .texture("layer0", AppEng.makeId("item/" + id.getPath()));
    }

    private void machine(BlockDefinition<?> block, String top) {
        var name = block.id().getPath();
        ModelFile off = models().cubeColumn("block/" + name, AppEng.makeId("block/" + name),
                AppEng.makeId("block/" + name + top));
        ModelFile on = models().cubeColumn("block/" + name + "_online",
                AppEng.makeId("block/" + name + "_online"), AppEng.makeId("block/" + name + top + "_online"));
        getVariantBuilder(block.block()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(state.getValue(SpawnerMachineBlock.ONLINE) ? on : off)
                .build());
        // Switched off they look alike
        simpleBlockItem(block.block(), on);
    }

    @Override
    public String getName() {
        return "Spawner models";
    }
}
