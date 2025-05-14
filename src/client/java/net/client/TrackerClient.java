package net.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class TrackerClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        //keybind handler
        KeyBindManager.registerKeybindings();
        //calls the main thing IDK
        ClientTickEvents.END_CLIENT_TICK.register(AccuracyTracker::OnClientTick);
        //load hud
        HudRenderCallback.EVENT.register(new AccuracyHud());


    }
}
