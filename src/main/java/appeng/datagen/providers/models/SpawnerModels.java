package appeng.datagen.providers.models;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.block.spawner.SpawnerMachineBlock;
import appeng.init.client.spawner.SpawnerClient;

/**
 * Block states and models. All textures are placeholders borrowed from AE2.
 */
public class SpawnerModels extends AE2BlockStateProvider {
    public SpawnerModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        machine(SpawnerModule.ME_SPAWNER, "block/fluix_block_empty", "block/fluix_block");
        machine(SpawnerModule.SPAWNER_CONTROLLER, "block/controller", "block/controller_powered");
        machine(SpawnerModule.EXPERIENCE_LIQUEFIER, "block/sky_stone_tank", "block/sky_stone_tank");

        var fluid = models().getBuilder("block/experience_fluid_block")
                .texture("particle", ResourceLocation.withDefaultNamespace("block/water_still"));
        simpleBlock(SpawnerModule.EXPERIENCE_FLUID_BLOCK.get(), fluid);

        flat(SpawnerModule.EXPERIENCE_CRYSTAL.id(), "item/certus_quartz_crystal");
        flat(SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.id(), "item/certus_quartz_crystal_charged");
        flat(SpawnerModule.EXPERIENCE_CONVERSION_CARD.id(), "item/card_void");
        flat(SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD.id(), "item/card_fuzzy");
        flat(SpawnerModule.PROBABILITY_CARD.id(), "item/card_crafting");
        flat(SpawnerModule.LOOTING_CARD.id(), "item/card_capacity");
        flat(SpawnerModule.COMPRESSED_LOOTING_CARD.id(), "item/card_energy");
        flat(SpawnerModule.ULTIMATE_LOOTING_CARD.id(), "item/card_equal_distribution");

        var sizes = SpawnerModule.SIZES;
        for (var i = 0; i < sizes.size(); i++) {
            var size = sizes.get(i);
            flat(SpawnerModule.SPAWNER_CELLS.get(i).id(), "item/cell_component_" + size);

            var texture = "item/item_storage_cell_" + size;
            var id = SpawnerModule.MONSTER_DISKS.get(i).id();
            var disk = flat(id, texture);
            // Separate models per fill state, so that textures can be swapped later
            for (var state = 1; state <= 2; state++) {
                var filled = flat(id.withSuffix("_fill" + state), texture);
                disk.override()
                        .predicate(SpawnerClient.FILL_STATE, state)
                        .model(filled)
                        .end();
            }
        }
    }

    private net.neoforged.neoforge.client.model.generators.ItemModelBuilder flat(ResourceLocation id, String texture) {
        return itemModels()
                .withExistingParent("item/" + id.getPath(), mcLoc("item/generated"))
                .texture("layer0", AppEng.makeId(texture));
    }

    private void machine(BlockDefinition<?> block, String offTexture, String onTexture) {
        var name = block.id().getPath();
        ModelFile off = models().cubeAll("block/" + name, AppEng.makeId(offTexture));
        ModelFile on = models().cubeAll("block/" + name + "_online", AppEng.makeId(onTexture));
        getVariantBuilder(block.block()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(state.getValue(SpawnerMachineBlock.ONLINE) ? on : off)
                .build());
        simpleBlockItem(block.block(), off);
    }

    @Override
    public String getName() {
        return "Spawner models";
    }
}
