package appeng.datagen.providers.models;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.block.agriculture.ChamberBlock;
import appeng.core.AppEng;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.agriculture.AgricultureModule;

/**
 * The chambers have the shape and lights of the molecular assembler.
 */
public class AgricultureModels extends AE2BlockStateProvider {
    public AgricultureModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        var texture = AppEng.makeId("block/molecular_assembler_lights");
        var lights = models().getBuilder("block/agriculture_chamber_lights")
                .renderType("translucent")
                .texture("all", texture)
                .texture("particle", texture);
        var element = lights.element().from(1.99F, 1.99F, 1.99F).to(14.01F, 14.01F, 14.01F);
        element.allFaces((direction, face) -> face.texture("#all").uvs(2.6F, 2.6F, 13.4F, 13.4F).emissivity(15, 15));
        element.end();

        chamber(AgricultureModule.cropChamber(), lights);
        chamber(AgricultureModule.biomaterialChamber(), lights);

        itemModels().basicItem(AgricultureModule.amplificationCard().asItem());
        itemModels().basicItem(AgricultureModule.yieldSynthesisCard().asItem());
        // Placeholders: vanilla textures
        placeholder(AgricultureModule.milkProtein().id().getPath(), "item/sugar");
        placeholder(AgricultureModule.fungusMixture().id().getPath(), "item/suspicious_stew");
    }

    private void chamber(BlockDefinition<? extends ChamberBlock<?>> block, ModelFile lights) {
        var name = block.id().getPath();
        var texture = AppEng.makeId("block/agriculture/" + name);
        var base = models().getBuilder("block/" + name)
                .parent(new ModelFile.UncheckedModelFile(AppEng.makeId("block/molecular_assembler")))
                .texture("particle", texture)
                .texture("base", texture);
        getMultipartBuilder(block.block())
                .part().modelFile(base).addModel().end()
                .part().modelFile(lights).addModel().condition(ChamberBlock.POWERED, true).end();
        simpleBlockItem(block.block(), base);
    }

    private void placeholder(String name, String vanillaTexture) {
        itemModels().getBuilder(name)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", mcLoc(vanillaTexture));
    }

    @Override
    public String getName() {
        return "Agriculture block states";
    }
}
