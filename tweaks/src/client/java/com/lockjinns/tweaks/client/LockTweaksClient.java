package com.lockjinns.tweaks.client;

import com.lockjinns.core.config.LockConfigRegistry;
import com.lockjinns.tweaks.client.config.TweaksConfig;
import com.lockjinns.tweaks.client.config.TweaksConfigScreen;
import com.lockjinns.tweaks.client.handler.FreecamHandler;
import com.lockjinns.tweaks.client.handler.ZoomHandler;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class LockTweaksClient implements ClientModInitializer {
    public static KeyMapping zoomKey;
    public static KeyMapping zoomOutKey;
    public static KeyMapping zoomInKey;
    public static KeyMapping fullbrightKey;
    public static KeyMapping freecamKey;
    public static KeyMapping shieldOverlayKey;
    private static boolean initialized = false;

    @Override
    public void onInitializeClient() {
        TweaksConfig.load();
        if (initialized) {
            return;
        }
        initialized = true;

        KeyMapping.Category tweaksCategory =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lock-tweaks", "general"));
        LockConfigRegistry.register(TweaksConfigScreen.PROVIDER);

        zoomKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.zoom",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_Z,
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Zoom Key",
                "Hold to zoom in your camera view",
                zoomKey
        );

        zoomOutKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.zoom_out",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_X,
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Zoom Out Key",
                "Decrease zoom level while zooming (x2, x4, x8, x16)",
                zoomOutKey
        );

        zoomInKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.zoom_in",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_C,
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Zoom In Key",
                "Increase zoom level while zooming (x2, x4, x8, x16)",
                zoomInKey
        );

        fullbrightKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.fullbright",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_V,
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Toggle Fullbright Key",
                "Toggle Fullbright brightness boost on or off",
                fullbrightKey
        );

        freecamKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.freecam",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F4,
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Toggle Freecam Key",
                "Toggle Freecam free-flight camera on or off",
                freecamKey
        );

        shieldOverlayKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-tweaks.shield_overlay",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                tweaksCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Toggle Shield Status Border Key",
                "Toggle the shield cooldown status border overlay on or off",
                shieldOverlayKey
        );

        net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.DISCONNECT.register((_, client) ->
                FreecamHandler.disable(client)
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ZoomHandler.tick(client);
            FreecamHandler.tick(client);
            if (TweaksConfig.areShadersActive() && !TweaksConfig.INSTANCE.fullbrightNightVisionMode) {
                TweaksConfig.INSTANCE.fullbrightNightVisionMode = true;
                TweaksConfig.save();
            }
            if (fullbrightKey != null) {
                while (fullbrightKey.consumeClick()) {
                    TweaksConfig.INSTANCE.fullbrightEnabled = !TweaksConfig.INSTANCE.fullbrightEnabled;
                    if (TweaksConfig.areShadersActive()) {
                        TweaksConfig.INSTANCE.fullbrightNightVisionMode = true;
                    }
                    TweaksConfig.save();
                }
            }
            if (shieldOverlayKey != null) {
                while (shieldOverlayKey.consumeClick()) {
                    TweaksConfig.INSTANCE.shieldBorderOverlayEnabled = !TweaksConfig.INSTANCE.shieldBorderOverlayEnabled;
                    TweaksConfig.save();
                }
            }
        });

        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                Identifier.fromNamespaceAndPath("lock-tweaks", "zoom_hud"),
                //? if >=26.4 {
                /*ZoomHandler::renderHud
                 *///?} else {
                (graphics, _) -> ZoomHandler.renderHud(graphics)
                //?}
        );
    }
}
