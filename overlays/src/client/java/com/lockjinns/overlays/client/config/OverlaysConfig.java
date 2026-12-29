package com.lockjinns.overlays.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lockjinns.core.config.WarningSoundType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class OverlaysConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = com.lockjinns.core.config.LockConfigRegistry.getConfigFile("lock-overlays.json");

    public static OverlaysConfig INSTANCE = new OverlaysConfig();

    // ==========================================
    // 1. Floating Entity Health Bars
    // ==========================================
    public boolean entityHealthEnabled = true;
    public boolean entityHealthRequireLineOfSight = true;
    public boolean entityHealthFullBright = true;
    public boolean entityHealthUseHearts = false;
    public int entityHealthDividerPercent = 20;
    public boolean entityHealthNumericText = true;
    public boolean entityHealthShowArmor = true;
    public boolean entityHealthHostilityColors = true;
    public int entityHealthFriendlyColor = 0x3EC954;
    public int entityHealthNeutralColor = 0xF2B029;
    public int entityHealthHostileColor = 0xE03834;
    public int entityHealthMaxDistance = 24;
    public int entityHealthScale = 100;
    public int entityHealthOffsetY = 12;

    // ==========================================
    // 2. Light Level Overlay
    // ==========================================
    public boolean lightOverlayEnabled = false;
    public boolean lightOverlayAutoOnLightSource = true;
    public LightOverlayMode lightOverlayMode = LightOverlayMode.NUMBERS;
    public int lightOverlayNumberScale = 100;
    public SafeBlocksMode lightOverlaySafeMode = SafeBlocksMode.SAFE_SPAWNABLE;
    public int lightOverlayOpacity = 50;
    public int lightOverlayRange = 128;

    // ==========================================
    // 3. Redstone Overlay (Redstone Tweaks)
    // ==========================================
    public boolean redstoneOverlayEnabled = false;
    public boolean redstoneKeybindEnabled = true;
    public boolean redstoneOverlayAutoOnRedstoneItem = true;
    public boolean redstoneOverlayShowLeaves = true;
    public int redstoneOverlayOpacity = 85;
    public int redstoneOverlayRange = 32;

    // ==========================================
    // 4. Projectile Trajectory Arc
    // ==========================================
    public boolean projectileTrajectoryEnabled = true;
    public boolean projectileTrajectoryOnlyWhenAiming = true;
    public boolean projectileTrajectoryShowImpactBox = true;
    public boolean projectileTrajectoryShowBlastRadius = true;
    public int projectileTrajectoryBlastOpacity = 35;
    public boolean projectileTrajectoryMultishot = true;
    public TrajectoryStyle projectileTrajectoryStyle = TrajectoryStyle.DASHED;
    public int projectileTrajectoryOpacity = 50;
    public int projectileTrajectoryColor = 0xFFFFFF;
    public int projectileTrajectoryEntityColor = 0xFFFFFF;

    // ==========================================
    // 5. Melee Combat Assist
    // ==========================================
    public boolean meleeCombatAssistAimEnabled = true;
    public boolean meleeCombatAssistShowTargetHighlight = true;
    public boolean meleeReachHitboxEnabled = true;
    public boolean meleeCombatAssistBreachSwap = false;
    public boolean meleeCombatAssistCrosshairBrackets = true;
    public boolean meleeCombatAssistDamageIndicator = true;
    public boolean meleeCombatAssistDamageUseHearts = false;
    public int meleeCombatAssistDamageLingerMs = 2000;
    public boolean meleeCombatAssistDisplayRecords = true;
    public com.lockjinns.core.config.WarningSoundType meleeCombatAssistRecordSound = WarningSoundType.BELL;
    public int meleeCombatAssistRecordNote = 20;
    public int meleeCombatAssistRecordRings = 3;
    public int meleeCombatAssistRecordSpacingMs = 200;
    public int meleeCombatAssistRecordVolume = 85;
    public float meleeCombatAssistBestMaceNonCritDamage = 0.0f;
    public float meleeCombatAssistBestMaceCritDamage = 0.0f;
    public float meleeCombatAssistBestPvpBreachNonCritDamage = 0.0f;
    public float meleeCombatAssistBestPvpBreachCritDamage = 0.0f;
    public float meleeCombatAssistBestSpearDamage = 0.0f;

    public static boolean recordMeleeDamage(MeleeRecordCategory category, float damage) {
        if (damage <= 0.0f) {
            return false;
        }
        damage = (float) Math.max(1, Math.round(damage - 0.001f));
        boolean updated = switch (category) {
            case MACE_NON_CRIT -> {
                if (damage > INSTANCE.meleeCombatAssistBestMaceNonCritDamage) {
                    INSTANCE.meleeCombatAssistBestMaceNonCritDamage = damage;
                    yield true;
                }
                yield false;
            }
            case MACE_CRIT -> {
                if (damage > INSTANCE.meleeCombatAssistBestMaceCritDamage) {
                    INSTANCE.meleeCombatAssistBestMaceCritDamage = damage;
                    yield true;
                }
                yield false;
            }
            case PVP_BREACH_NON_CRIT -> {
                if (damage > INSTANCE.meleeCombatAssistBestPvpBreachNonCritDamage) {
                    INSTANCE.meleeCombatAssistBestPvpBreachNonCritDamage = damage;
                    yield true;
                }
                yield false;
            }
            case PVP_BREACH_CRIT -> {
                if (damage > INSTANCE.meleeCombatAssistBestPvpBreachCritDamage) {
                    INSTANCE.meleeCombatAssistBestPvpBreachCritDamage = damage;
                    yield true;
                }
                yield false;
            }
            case SPEAR_CHARGE -> {
                if (damage > INSTANCE.meleeCombatAssistBestSpearDamage) {
                    INSTANCE.meleeCombatAssistBestSpearDamage = damage;
                    yield true;
                }
                yield false;
            }
        };
        if (updated) {
            save();
        }
        return updated;
    }

    public static void resetMeleeRecord(MeleeRecordCategory category) {
        switch (category) {
            case MACE_NON_CRIT -> INSTANCE.meleeCombatAssistBestMaceNonCritDamage = 0.0f;
            case MACE_CRIT -> INSTANCE.meleeCombatAssistBestMaceCritDamage = 0.0f;
            case PVP_BREACH_NON_CRIT -> INSTANCE.meleeCombatAssistBestPvpBreachNonCritDamage = 0.0f;
            case PVP_BREACH_CRIT -> INSTANCE.meleeCombatAssistBestPvpBreachCritDamage = 0.0f;
            case SPEAR_CHARGE -> INSTANCE.meleeCombatAssistBestSpearDamage = 0.0f;
        }
        save();
    }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String rawJson = Files.readString(CONFIG_PATH);
                OverlaysConfig loaded = GSON.fromJson(rawJson, OverlaysConfig.class);
                if (loaded != null) {
                    if (!rawJson.contains("\"redstoneOverlayShowLeaves\"")) {
                        loaded.redstoneOverlayShowLeaves = true;
                    }
                    if (!rawJson.contains("\"projectileTrajectoryEnabled\"")) {
                        loaded.projectileTrajectoryEnabled = true;
                        loaded.projectileTrajectoryOnlyWhenAiming = true;
                        loaded.projectileTrajectoryShowImpactBox = true;
                        loaded.projectileTrajectoryShowBlastRadius = true;
                        loaded.projectileTrajectoryMultishot = true;
                        loaded.projectileTrajectoryStyle = TrajectoryStyle.DASHED;
                        loaded.projectileTrajectoryOpacity = 90;
                        loaded.projectileTrajectoryColor = 0xFFFFFF;
                        loaded.projectileTrajectoryEntityColor = 0xFFFFFF;
                    } else {
                        if (!rawJson.contains("\"projectileTrajectoryEntityColor\"")) {
                            loaded.projectileTrajectoryEntityColor = 0xFFFFFF;
                        }
                        if (!rawJson.contains("\"projectileTrajectoryShowBlastRadius\"")) {
                            loaded.projectileTrajectoryShowBlastRadius = true;
                        }
                        if (!rawJson.contains("\"projectileTrajectoryBlastOpacity\"")) {
                            loaded.projectileTrajectoryBlastOpacity = 35;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistDamageLingerMs\"")) {
                            loaded.meleeCombatAssistDamageLingerMs = 2000;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistDisplayRecords\"")) {
                            loaded.meleeCombatAssistDisplayRecords = true;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistRecordNote\"")) {
                            loaded.meleeCombatAssistRecordNote = 20;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistRecordRings\"")) {
                            loaded.meleeCombatAssistRecordRings = 3;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistRecordSpacingMs\"")) {
                            loaded.meleeCombatAssistRecordSpacingMs = 200;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistRecordVolume\"")) {
                            loaded.meleeCombatAssistRecordVolume = 85;
                        }
                    }
                    if (!rawJson.contains("\"meleeCombatAssistAimEnabled\"")) {
                        com.google.gson.JsonObject legacy = com.google.gson.JsonParser.parseString(rawJson).getAsJsonObject();
                        if (legacy.has("meleeDiveAimEnabled")) {
                            loaded.meleeCombatAssistAimEnabled = legacy.get("meleeDiveAimEnabled").getAsBoolean();
                            if (legacy.has("meleeDiveShowTargetHighlight"))
                                loaded.meleeCombatAssistShowTargetHighlight = legacy.get("meleeDiveShowTargetHighlight").getAsBoolean();
                            if (legacy.has("meleeDiveCrosshairBrackets"))
                                loaded.meleeCombatAssistCrosshairBrackets = legacy.get("meleeDiveCrosshairBrackets").getAsBoolean();
                            if (legacy.has("meleeDiveDamageIndicator"))
                                loaded.meleeCombatAssistDamageIndicator = legacy.get("meleeDiveDamageIndicator").getAsBoolean();
                            if (legacy.has("meleeDiveDamageUseHearts"))
                                loaded.meleeCombatAssistDamageUseHearts = legacy.get("meleeDiveDamageUseHearts").getAsBoolean();
                            if (legacy.has("meleeDiveDamageLingerMs"))
                                loaded.meleeCombatAssistDamageLingerMs = legacy.get("meleeDiveDamageLingerMs").getAsInt();
                            if (legacy.has("meleeDiveDisplayRecords"))
                                loaded.meleeCombatAssistDisplayRecords = legacy.get("meleeDiveDisplayRecords").getAsBoolean();
                            if (legacy.has("meleeDiveRecordSound"))
                                loaded.meleeCombatAssistRecordSound = GSON.fromJson(legacy.get("meleeDiveRecordSound"), WarningSoundType.class);
                            if (legacy.has("meleeDiveRecordNote"))
                                loaded.meleeCombatAssistRecordNote = legacy.get("meleeDiveRecordNote").getAsInt();
                            if (legacy.has("meleeDiveRecordRings"))
                                loaded.meleeCombatAssistRecordRings = legacy.get("meleeDiveRecordRings").getAsInt();
                            if (legacy.has("meleeDiveRecordSpacingMs"))
                                loaded.meleeCombatAssistRecordSpacingMs = legacy.get("meleeDiveRecordSpacingMs").getAsInt();
                            if (legacy.has("meleeDiveRecordVolume"))
                                loaded.meleeCombatAssistRecordVolume = legacy.get("meleeDiveRecordVolume").getAsInt();
                            if (legacy.has("meleeDiveBestMaceNonCritDamage"))
                                loaded.meleeCombatAssistBestMaceNonCritDamage = legacy.get("meleeDiveBestMaceNonCritDamage").getAsFloat();
                            if (legacy.has("meleeDiveBestMaceCritDamage"))
                                loaded.meleeCombatAssistBestMaceCritDamage = legacy.get("meleeDiveBestMaceCritDamage").getAsFloat();
                            if (legacy.has("meleeDiveBestPvpBreachNonCritDamage"))
                                loaded.meleeCombatAssistBestPvpBreachNonCritDamage = legacy.get("meleeDiveBestPvpBreachNonCritDamage").getAsFloat();
                            if (legacy.has("meleeDiveBestPvpBreachCritDamage"))
                                loaded.meleeCombatAssistBestPvpBreachCritDamage = legacy.get("meleeDiveBestPvpBreachCritDamage").getAsFloat();
                            if (legacy.has("meleeDiveBestSpearDamage"))
                                loaded.meleeCombatAssistBestSpearDamage = legacy.get("meleeDiveBestSpearDamage").getAsFloat();
                        } else {
                            loaded.meleeCombatAssistAimEnabled = true;
                            loaded.meleeCombatAssistShowTargetHighlight = true;
                            loaded.meleeCombatAssistCrosshairBrackets = true;
                            loaded.meleeCombatAssistDamageIndicator = true;
                            loaded.meleeCombatAssistDamageUseHearts = true;
                        }
                        loaded.meleeReachHitboxEnabled = true;
                    } else {
                        if (!rawJson.contains("\"meleeReachHitboxEnabled\"")) {
                            loaded.meleeReachHitboxEnabled = true;
                        }
                        if (!rawJson.contains("\"meleeCombatAssistDamageUseHearts\"")) {
                            loaded.meleeCombatAssistDamageUseHearts = true;
                        }
                    }
                    INSTANCE = loaded;
                }
            } catch (Exception ignored) {
            }
        }
        INSTANCE.entityHealthScale = clampScale(INSTANCE.entityHealthScale);
        if (INSTANCE.projectileTrajectoryStyle == null) {
            INSTANCE.projectileTrajectoryStyle = TrajectoryStyle.DASHED;
        }
        INSTANCE.projectileTrajectoryOpacity = INSTANCE.projectileTrajectoryOpacity <= 0
                ? 90
                : Math.clamp(INSTANCE.projectileTrajectoryOpacity, 10, 100);
        INSTANCE.entityHealthDividerPercent = Math.clamp(INSTANCE.entityHealthDividerPercent, 5, 100);
        if (INSTANCE.lightOverlayMode == null) {
            INSTANCE.lightOverlayMode = LightOverlayMode.NUMBERS;
        }
        INSTANCE.lightOverlayNumberScale = clampScale(INSTANCE.lightOverlayNumberScale);
        if (INSTANCE.lightOverlaySafeMode == null) {
            INSTANCE.lightOverlaySafeMode = SafeBlocksMode.SAFE_SPAWNABLE;
        }
        INSTANCE.lightOverlayOpacity = INSTANCE.lightOverlayOpacity <= 0 ? 50 : Math.clamp(INSTANCE.lightOverlayOpacity, 20, 100);
        INSTANCE.lightOverlayRange = Math.max(24, INSTANCE.lightOverlayRange);
        if (INSTANCE.meleeCombatAssistRecordSound == null) {
            INSTANCE.meleeCombatAssistRecordSound = com.lockjinns.core.config.WarningSoundType.CHIME;
        }
        INSTANCE.meleeCombatAssistDamageLingerMs = Math.clamp(INSTANCE.meleeCombatAssistDamageLingerMs, 250, 5000);
        INSTANCE.meleeCombatAssistRecordNote = Math.clamp(INSTANCE.meleeCombatAssistRecordNote, 0, 24);
        INSTANCE.meleeCombatAssistRecordRings = Math.clamp(INSTANCE.meleeCombatAssistRecordRings, 0, 3);
        INSTANCE.meleeCombatAssistRecordSpacingMs = Math.clamp(INSTANCE.meleeCombatAssistRecordSpacingMs, 50, 1000);
        INSTANCE.meleeCombatAssistRecordVolume = Math.clamp(INSTANCE.meleeCombatAssistRecordVolume, 0, 100);

        save();
    }

    private static int clampScale(int scale) {
        return scale <= 0 ? 100 : Math.clamp(scale, 50, 200);
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(INSTANCE));
        } catch (IOException ignored) {
        }
    }

    public enum MeleeRecordCategory {
        MACE_NON_CRIT,
        MACE_CRIT,
        PVP_BREACH_NON_CRIT,
        PVP_BREACH_CRIT,
        SPEAR_CHARGE
    }
}
