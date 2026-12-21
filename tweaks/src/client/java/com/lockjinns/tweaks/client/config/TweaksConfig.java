package com.lockjinns.tweaks.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lockjinns.core.config.ScreenAnchor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TweaksConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = com.lockjinns.core.config.LockConfigRegistry.getConfigFile("lock-tweaks.json");
    private static final boolean IRIS_LOADED = net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("iris");
    public static TweaksConfig INSTANCE = new TweaksConfig();
    private static java.lang.reflect.Method irisGetInstanceMethod;
    private static java.lang.reflect.Method irisIsShaderPackInUseMethod;
    private static boolean irisReflectionFailed = false;
    // ==========================================
    // 1. Camera Zoom
    // ==========================================
    public boolean zoomEnabled = true;
    public ZoomLevel zoomDefaultLevel = ZoomLevel.X4;
    public boolean zoomScrollAdjust = true;
    public boolean zoomSmoothCamera = true;
    public boolean zoomShowIndicator = true;
    public int zoomIndicatorScale = 100;
    public ScreenAnchor zoomIndicatorAnchor = ScreenAnchor.BOTTOM_CENTER;
    public int zoomIndicatorOffsetX = 0;
    public int zoomIndicatorOffsetY = 0;
    // ==========================================
    // 2. Fullbright
    // ==========================================
    public boolean fullbrightEnabled = false;
    public boolean fullbrightNightVisionMode = true;
    public int fullbrightGammaPercent = 1000; // 100% - 1500% (1000% = 10.0 gamma)
    // ==========================================
    // 3. Boat Tweaks
    // ==========================================
    public boolean boatHandsFree = true;
    public boolean boatItemView = true;
    public boolean boatView360 = true;
    // ==========================================
    // 4. Freecam
    // ==========================================
    public boolean freecamEnabled = true;
    public int freecamSpeedPercent = 100;
    public int freecamSprintMultiplierPercent = 200;
    public boolean freecamScrollSpeed = true;
    public boolean freecamHorizontalFlight = false;
    public boolean freecamAllowInteraction = false;
    // ==========================================
    // 5. Shield Tweaks
    // ==========================================
    public boolean shieldTweaksEnabled = true;
    public boolean hideShieldWhenNotInUse = true;
    public int passiveShieldDamageNegatedPercent = 33;
    public boolean shieldBorderOverlayEnabled = true;
    public int shieldEnabledBorderColor = 0x3EC954;
    public int shieldCooldownBorderColor = 0xFFBF00;
    public int shieldDisabledBorderColor = 0xE03834;

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                TweaksConfig loaded = GSON.fromJson(Files.readString(CONFIG_PATH), TweaksConfig.class);
                if (loaded != null) {
                    INSTANCE = loaded;
                }
            } catch (Exception ignored) {
            }
        }
        if (INSTANCE.zoomDefaultLevel == null) {
            INSTANCE.zoomDefaultLevel = ZoomLevel.X4;
        }
        INSTANCE.zoomIndicatorScale = INSTANCE.zoomIndicatorScale <= 0
                ? 100
                : Math.clamp(INSTANCE.zoomIndicatorScale, 50, 200);
        if (INSTANCE.zoomIndicatorAnchor == null) {
            INSTANCE.zoomIndicatorAnchor = ScreenAnchor.BOTTOM_CENTER;
        }
        INSTANCE.fullbrightGammaPercent = INSTANCE.fullbrightGammaPercent <= 0
                ? 1000
                : Math.clamp(INSTANCE.fullbrightGammaPercent, 100, 1500);
        INSTANCE.freecamSpeedPercent = INSTANCE.freecamSpeedPercent <= 0
                ? 100
                : Math.clamp(INSTANCE.freecamSpeedPercent, 10, 500);
        INSTANCE.freecamSprintMultiplierPercent = INSTANCE.freecamSprintMultiplierPercent <= 0
                ? 200
                : Math.clamp(INSTANCE.freecamSprintMultiplierPercent, 100, 400);
        INSTANCE.passiveShieldDamageNegatedPercent = Math.clamp(INSTANCE.passiveShieldDamageNegatedPercent, 0, 100);
        INSTANCE.shieldEnabledBorderColor &= 0xFFFFFF;
        if (INSTANCE.shieldCooldownBorderColor == 0) {
            INSTANCE.shieldCooldownBorderColor = 0xFFBF00;
        }
        INSTANCE.shieldCooldownBorderColor &= 0xFFFFFF;
        INSTANCE.shieldDisabledBorderColor &= 0xFFFFFF;
        save();
    }

    public static boolean areShadersActive() {
        if (!IRIS_LOADED || irisReflectionFailed) {
            return false;
        }
        try {
            if (irisGetInstanceMethod == null) {
                Class<?> irisApiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                irisGetInstanceMethod = irisApiClass.getMethod("getInstance");
                irisIsShaderPackInUseMethod = irisApiClass.getMethod("isShaderPackInUse");
            }
            Object apiInstance = irisGetInstanceMethod.invoke(null);
            return apiInstance != null && (boolean) irisIsShaderPackInUseMethod.invoke(apiInstance);
        } catch (Throwable t) {
            irisReflectionFailed = true;
            return false;
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(INSTANCE));
        } catch (IOException ignored) {
        }
    }
}
