package appeng.datagen.providers.models;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.infinity.InfinityCells;
import appeng.items.storage.infinity.InfinityCellType;

/**
 * Item models of the infinity cells and the models showing them inside a drive.
 */
public class InfinityModels extends AE2BlockStateProvider {
    public InfinityModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (var type : InfinityCellType.ALL) {
            itemModels().withExistingParent("item/" + type.id(), mcLoc("item/generated"))
                    .texture("layer0", AppEng.makeId("item/" + type.id()));

            var texture = AppEng.makeId("block/drive/infinity/" + type.name() + "_cell");
            var model = models().getBuilder(InfinityCells.driveModel(type))
                    .ao(false)
                    .texture("cell", texture)
                    .texture("particle", texture);
            var element = model.element().from(0, 0, 0).to(6, 2, 2);
            element.face(Direction.NORTH).texture("#cell").uvs(0, 0, 6, 2).cullface(Direction.NORTH).end();
            element.face(Direction.UP).texture("#cell").uvs(6, 0, 0, 2).cullface(Direction.NORTH).end();
            element.face(Direction.DOWN).texture("#cell").uvs(6, 0, 0, 2).cullface(Direction.NORTH).end();
            element.end();
        }
    }

    @Override
    public String getName() {
        return "Infinity cell models";
    }
}
