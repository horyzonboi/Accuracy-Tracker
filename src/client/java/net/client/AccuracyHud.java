package net.client;

import java.awt.Color;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class AccuracyHud implements HudRenderCallback {
    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player != null) {
            Float currentAccuracy = AccuracyTracker.getAccuracy();
            float lastAccuracy = AccuracyTracker.LastAccuracy();

            String currentText = (currentAccuracy != null && !Float.isNaN(currentAccuracy))
                    ? String.format("Accuracy: %.2f%%", currentAccuracy)
                    : "Accuracy: N/A";

            String lastText;
            if (Float.isNaN(lastAccuracy)) {
                lastText = "Last Accuracy: N/A";
            } else {
                lastText = String.format("Last: %.2f%%", lastAccuracy);
            }

            // Accuracy color: red when low, blue when high
            int red = 255;
            int blue = 255;

            if (currentAccuracy != null && !Float.isNaN(currentAccuracy)) {
                red = (int) (255.0F * (1.0F - currentAccuracy / 100.0F));
                blue = (int) (255.0F * (currentAccuracy / 100.0F));
            }

            int currentColor = new Color(red, 0, blue).getRGB();
            int lastColor = new Color(150, 150, 150).getRGB();

            TextRenderer textRenderer = client.textRenderer;
            int screenWidth = client.getWindow().getScaledWidth();

            int currentTextWidth = textRenderer.getWidth(currentText);
            int lastTextWidth = textRenderer.getWidth(lastText);

            int xCurrent = (screenWidth - currentTextWidth) / 2;
            int xLast = (screenWidth - lastTextWidth) / 2;

            int yCurrent = 10;
            int yLast = 20;

            drawContext.drawText(textRenderer, Text.literal(currentText), xCurrent, yCurrent, currentColor, true);
            drawContext.drawText(textRenderer, Text.literal(lastText), xLast, yLast, lastColor, true);
        }
    }
}
