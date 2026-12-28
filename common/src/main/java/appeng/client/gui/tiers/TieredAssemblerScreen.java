package appeng.client.gui.tiers;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.Icon;
import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.ProgressBar;
import appeng.core.localization.TierText;
import appeng.menu.tiers.TieredAssemblerMenu;

public class TieredAssemblerScreen extends UpgradeableScreen<TieredAssemblerMenu> {
    private final ProgressBar progressBar;

    public TieredAssemblerScreen(TieredAssemblerMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        this.progressBar = new ProgressBar(menu, style.getImage("progressBar"), ProgressBar.Direction.VERTICAL);
        widgets.add("progressBar", progressBar);
        addToLeftToolbar(
                new JobButton(Icon.ARROW_LEFT, TierText.PreviousJob, () -> menu.selectJob(menu.selectedJob - step())));
        addToLeftToolbar(
                new JobButton(Icon.ARROW_RIGHT, TierText.NextJob, () -> menu.selectJob(menu.selectedJob + step())));
        addToLeftToolbar(new JobButton(Icon.SCHEDULING_ROUND_ROBIN, TierText.NextBusyJob, menu::nextBusyJob));
    }

    private static int step() {
        return hasShiftDown() ? 10 : 1;
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        progressBar.setFullMsg(Component.literal(menu.getCurrentProgress() + "%"));
        setTextContent(TEXT_ID_DIALOG_TITLE, menu.getHost().tier().assemblerTitle().text());
        setTextContent("job", TierText.Job.text(menu.selectedJob + 1, menu.totalJobs()));
        setTextContent("busy", TierText.Busy.text(menu.busyJobs, menu.totalJobs()));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY != 0 && getSlotUnderMouse() == null) {
            menu.selectJob(menu.selectedJob + (scrollY > 0 ? -step() : step()));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    private static final class JobButton extends IconButton {
        private final Icon icon;

        private JobButton(Icon icon, TierText label, Runnable action) {
            super(button -> action.run());
            this.icon = icon;
            setMessage(label.text());
        }

        @Override
        protected Icon getIcon() {
            return icon;
        }
    }
}
