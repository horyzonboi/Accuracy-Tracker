package net.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class KeyBindManager {
    public static final KeyBinding OPEN_SETTINGS_KEYBIND = new KeyBinding(
            "key.tracker.openSettings",
            GLFW.GLFW_KEY_J,
            "key.category.tracker"
    );
    public static void registerKeybindings() {

        KeyBindingHelper.registerKeyBinding(OPEN_SETTINGS_KEYBIND);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (OPEN_SETTINGS_KEYBIND.wasPressed()) {
                // When the key is pressed, open the GUI
                MinecraftClient.getInstance().setScreen(new AccuracyGUI());
            }
        });
    }
}