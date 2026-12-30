package appeng.client.gui.agriculture;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.stacks.AEFluidKey;
import appeng.blockentity.agriculture.ChamberBlockEntity;
import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.localization.AgricultureText;
import appeng.menu.agriculture.ChamberMenu;

public class ChamberScreen<M extends ChamberMenu<?>> extends UpgradeableScreen<M> {
    private final ToggleButton storageMode;
    private final IconButton outputSides;

    public ChamberScreen(M menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        setTextContent(TEXT_ID_DIALOG_TITLE, title);

        this.storageMode = new ToggleButton(Icon.AUTO_EXPORT_ON, Icon.AUTO_EXPORT_OFF,
                state -> menu.toggleStorageMode());
        this.storageMode.setTooltipOn(List.of(AgricultureText.StorageMode.text(), AgricultureText.PushToSides.text()));
        this.storageMode
                .setTooltipOff(List.of(AgricultureText.StorageMode.text(), AgricultureText.StoreInNetwork.text()));
        addToLeftToolbar(this.storageMode);

        this.outputSides = new IconButton(button -> switchToScreen(new OutputSideScreen<>(this))) {
            @Override
            protected Icon getIcon() {
                return Icon.COG;
            }
        };
        this.outputSides.setMessage(AgricultureText.OpenOutputSides.text());
        addToLeftToolbar(this.outputSides);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        setTextContent("status", switch (menu.status) {
            case ChamberBlockEntity.STATUS_WORKING -> AgricultureText.StatusWorking.text()
                    .withStyle(ChatFormatting.DARK_BLUE);
            case ChamberBlockEntity.STATUS_MISSING -> AgricultureText.StatusMissing.text()
                    .withStyle(ChatFormatting.DARK_RED);
            default -> AgricultureText.StatusIdle.text().withStyle(ChatFormatting.DARK_GREEN);
        });
        if (menu.getHost() instanceof CropChamberBlockEntity) {
            setTextContent("water_tank", AgricultureText.WaterTank.text(menu.water / AEFluidKey.AMOUNT_BUCKET));
        }

        this.storageMode.setState(menu.pushesToSides);
        this.outputSides.setVisibility(menu.pushesToSides);
    }
}
