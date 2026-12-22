package net.horyzon.accuracytracker.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.OutgoingChatMessage;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.lang.reflect.MalformedParameterizedTypeException;
import java.util.*;

public class OpportunitySystem {
    public static Set<UUID> inRange = new HashSet<>();

    public static void checkPlayers() {
        inRange.clear();

        Minecraft client = Minecraft.getInstance();
        double reach = client.player.entityInteractionRange();
        Vec3 eyeLevel = client.player.getEyePosition();

        for (Player target : client.level.players()) {
            if (target == client.player || target.isSpectator()) continue;
            if (target.getBoundingBox().distanceToSqr(eyeLevel) > reach * reach) continue;

            inRange.add(target.getUUID());
        }
    }
}