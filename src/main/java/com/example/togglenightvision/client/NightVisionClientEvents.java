package com.example.togglenightvision.client;

import com.example.togglenightvision.ToggleNightVision;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Client-only implementation. It uses Minecraft's built-in Night Vision effect
 * and does not install shaders or call renderer-specific OpenGL APIs.
 */
@EventBusSubscriber(modid = ToggleNightVision.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class NightVisionClientEvents {
    private static final int EFFECT_REFRESH_TICKS = 220;

    private static boolean enabled = false;
    private static boolean ownsEffect = false;

    private NightVisionClientEvents() { }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        while (NightVisionKeybind.TOGGLE.consumeClick()) {
            enabled = !enabled;
            if (!enabled) {
                removeOwnedEffect(minecraft);
            }
        }

        if (!enabled || minecraft.player == null) {
            return;
        }

        // Do not take ownership of or remove an effect that the player already had.
        if (!ownsEffect && minecraft.player.hasEffect(MobEffects.NIGHT_VISION)) {
            return;
        }

        MobEffectInstance current = minecraft.player.getEffect(MobEffects.NIGHT_VISION);
        if (current == null || current.getDuration() <= 40) {
            minecraft.player.addEffect(new MobEffectInstance(
                    MobEffects.NIGHT_VISION,
                    EFFECT_REFRESH_TICKS,
                    0,
                    true,
                    false,
                    false
            ));
            ownsEffect = true;
        }
    }

    private static void removeOwnedEffect(Minecraft minecraft) {
        if (ownsEffect && minecraft.player != null) {
            minecraft.player.removeEffect(MobEffects.NIGHT_VISION);
        }
        ownsEffect = false;
    }
}
