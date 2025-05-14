package net.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AccuracyGUI extends Screen {

    private SliderWidget resetSlider;

    public AccuracyGUI() {
        super(Text.literal("Accuracy Settings"));
    }

    @Override
    protected void init() {
        int currentInterval = AccuracyTracker.getResetInterval(); // Get current reset interval from the tracker
        int clampedValue = Math.max(1, Math.min(currentInterval, 200)); // Clamp between 1 and 200

        resetSlider = new SliderWidget(
                this.width / 2 - 100,
                this.height / 2 - 20,
                200,
                20,
                Text.empty(),
                clampedValue / 200.0
        ) {
            {
                updateMessage(); // Show the initial label
            }

            @Override
            protected void updateMessage() {
                int value = (int)(this.value * 200);
                this.setMessage(Text.literal("Reset Interval: " + value + " ticks"));
            }

            @Override
            protected void applyValue() {
                int newValue = (int)(this.value * 200);
                AccuracyTracker.setResetInterval(newValue); // Update tracker interval
            }
        };

        this.addDrawableChild(resetSlider);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), (button) -> {
            assert this.client != null;
            this.client.setScreen(null);
        }).dimensions(this.width / 2 - 100, this.height / 2 + 20, 200, 20).build());
    }

    @SuppressWarnings("SpellCheckingInspection")
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);
        String message = "Mod by horYzonboI";
        int textWidth = this.textRenderer.getWidth(message);

        int x = this.width - textWidth - 5;
        int y = this.height - 10;
        context.drawTextWithShadow(this.textRenderer, Text.literal(message), x, y, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }
}
