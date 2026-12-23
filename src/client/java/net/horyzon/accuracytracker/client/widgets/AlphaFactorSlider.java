package net.horyzon.accuracytracker.client.widgets;

import com.mojang.brigadier.Message;
import net.horyzon.accuracytracker.client.AccuracytrackerClient;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class AlphaFactorSlider extends AbstractSliderButton {

    public AlphaFactorSlider(int x, int y, int width, int height) {
        super(x, y, width, height, Component.empty(), AccuracytrackerClient.ALPHA * 10);
        this.updateMessage();
    }

    @Override
    protected void updateMessage() {
        this.setMessage(Component.literal("Boost per tick: " + String.format("%.1f", this.value * 10) + "%"));

    }



    @Override
    protected void applyValue() {
        AccuracytrackerClient.ALPHA = Math.max(0.01, this.value / 10);
    }
}