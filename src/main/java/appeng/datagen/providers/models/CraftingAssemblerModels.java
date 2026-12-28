package appeng.datagen.providers.models;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.CraftingAssemblers;
import appeng.block.crafting.CraftingAssemblerBlock;

/**
 * Block states and models of the assemblers for other mods, using the models and textures of the molecular assembler.
 */
public class CraftingAssemblerModels extends AE2BlockStateProvider {
    public CraftingAssemblerModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        var texture = AppEng.makeId("block/molecular_assembler_lights");
        // Own lights model: translucent and without cullfaces, as the lights sit inside the block
        BlockModelBuilder lights = models().getBuilder("block/crafting_assembler_lights")
                .renderType("translucent")
                .texture("all", texture)
                .texture("particle", texture);
        var element = lights.element().from(1.99F, 1.99F, 1.99F).to(14.01F, 14.01F, 14.01F);
        element.allFaces((direction, face) -> face.texture("#all").uvs(2.6F, 2.6F, 13.4F, 13.4F).emissivity(15, 15));
        element.end();

        var base = new ModelFile.UncheckedModelFile(AppEng.makeId("block/molecular_assembler"));
        CraftingAssemblers.blocks().forEach((type, block) -> {
            getMultipartBuilder(block.block())
                    .part().modelFile(base).addModel().end()
                    .part().modelFile(lights).addModel().condition(CraftingAssemblerBlock.POWERED, true).end();
            itemModels().getBuilder(type.id()).parent(base);
        });
    }

    @Override
    public String getName() {
        return "Crafting assembler block states";
    }
}
