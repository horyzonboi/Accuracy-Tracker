package net.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class AccuracyTracker {
    private static int TicksInPeriod = 0;
    private static int RESET_INTERVAL = 100; //by default

    private static int TicksSpentLooking = 0;
    private static int CurrentTotalTicks = 0;

    private static Entity TrackedEntity= null;
    private static Float lastAccuracy = null;

    private static void UpdateTicks(boolean hit) {
        ++TicksInPeriod;
        ++CurrentTotalTicks;
        if (hit) {
            ++TicksSpentLooking;
        }
        if (TicksInPeriod >= RESET_INTERVAL) {
            if (CurrentTotalTicks > 0) {
                lastAccuracy = (TicksSpentLooking /(float) CurrentTotalTicks) * 100.0F;
            }
            CurrentTotalTicks = 0;
            TicksSpentLooking = 0;
            TicksInPeriod = 0;
        }
    }
    public static Float getAccuracy() {
        if (TrackedEntity == null || CurrentTotalTicks == 0) {
            return null;
        }
        float DisplayedOnTopAccuracy = (TicksSpentLooking / (float) CurrentTotalTicks) * 100.0F;
        return DisplayedOnTopAccuracy;
    }
    public static float LastAccuracy() {
        if (lastAccuracy == null) {
            return Float.NaN;
        }
        return lastAccuracy;
    }
    public static void setResetInterval(int interval) {
        RESET_INTERVAL = Math.max(1, interval); // Prevent division by zero or zero interval
    }
    public static int getResetInterval() {
        return RESET_INTERVAL;
    }


    public static void OnClientTick(MinecraftClient client) {
        ClientPlayerEntity Player = client.player;
        ClientWorld world = client.world;
        HitResult hitResult = client.crosshairTarget;

        if (Player !=null && world != null) {
            if(hitResult instanceof EntityHitResult entityHit) {
                Entity GettingTrackedEntity = entityHit.getEntity();
                if(!GettingTrackedEntity.isRemoved()
                        && Player.squaredDistanceTo(GettingTrackedEntity) < 49.0
                        && GettingTrackedEntity instanceof LivingEntity) {
                    if(TrackedEntity == null || TrackedEntity != GettingTrackedEntity) {
                        TrackedEntity = GettingTrackedEntity;
                        TicksSpentLooking = 0;
                        CurrentTotalTicks = 0;
                        TicksInPeriod = 0;
                        lastAccuracy = null;
                    }
                    UpdateTicks(true);
                    return;
                }
            }
            if (TrackedEntity != null) {
                if(Player.squaredDistanceTo(TrackedEntity) > 49.0) {
                    TrackedEntity = null;
                    TicksInPeriod = 0;
                    TicksSpentLooking = 0;
                    lastAccuracy = null;
                } else {
                    UpdateTicks(false);
                }

            }

        }
    }
}