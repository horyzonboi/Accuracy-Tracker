package net.horyzon.accuracytracker.client;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.mojang.datafixers.kinds.IdF;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.horyzon.accuracytracker.Accuracytracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class AccuracytrackerClient implements ClientModInitializer {
    //Exponential smoothing Average for the calculations
    //allow for multiple options later for the users to select themselves
    public static Map<Player, HitResult> playerHitResultMap = new HashMap<>();
    public static Set<UUID> inRange = OpportunitySystem.inRange;
    public static Integer missedTicks = 0;
    public static Integer hitTicks = 0;
    public static double accuracyExpoCalculated;
    public static final double ALPHA = 0.02;
    public static double accuracyExpo = 1.0;

    @Override
    public void onInitializeClient() {

        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.fromNamespaceAndPath(Accuracytracker.MOD_ID, "before_chat"), AccuracytrackerClient::extract);


        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.level == null || client.player == null) return;
            OpportunitySystem.checkPlayers();

            if (inRange.isEmpty()) return;
            if (client.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof Player) {
                hitTicks++;
                accuracyExpoCalculated += ALPHA * (1.0 - accuracyExpoCalculated);
            } else {
                missedTicks++;
                accuracyExpoCalculated += ALPHA * (0.0 - accuracyExpoCalculated);
            }
            accuracyExpo = 100 * accuracyExpoCalculated;
            System.out.println(accuracyExpo + "% Expo");
        });
    }


    public static void extract(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        if (inRange.isEmpty()) return;

        int width = 182; // same width as a vanilla boss bar
        int x = (graphics.guiWidth() - width) / 2;
        int y = 12;      // vanilla boss bars start at y=12

        graphics.fill(x, y, x + width, y + 5, 0xFF000000); // background
        graphics.fill(x, y, x + (int) (width * accuracyExpoCalculated), y + 5, 0xFF55FF55); // fill
    }
}