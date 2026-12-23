package net.horyzon.accuracytracker.client;

import net.horyzon.accuracytracker.client.widgets.AlphaFactorSlider;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AccuracyTrackerScreen extends Screen {
    public AccuracyTrackerScreen(Screen screen) {
        super(Component.literal("Tracker screen"));
    }

    @Override
    protected void init() {
        this.addRenderableWidget(new AlphaFactorSlider(this.width / 2 - 100, this.height / 2 - 40, 200, 20));

    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);

        String heading = ("Accuracy Tracker Hud");
        graphics.text(this.font, heading, 90, 30 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
    }
}