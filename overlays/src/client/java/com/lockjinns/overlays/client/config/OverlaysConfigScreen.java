package com.lockjinns.overlays.client.config;

import com.google.gson.Gson;
import com.lockjinns.core.config.BaseConfigScreen;
import com.lockjinns.core.config.LockConfigRegistry;
import com.lockjinns.overlays.client.LockOverlaysClient;
import com.lockjinns.overlays.client.render.MeleeCombatAssistRenderer;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class OverlaysConfigScreen extends BaseConfigScreen {
    public static final LockConfigRegistry.ModuleConfigProvider PROVIDER = new LockConfigRegistry.ModuleConfigProvider() {
        @Override
        public String getModuleName() {
            return "Lock's Overlays";
        }

        @Override
        public void buildGroups(BaseConfigScreen screen, List<ConfigGroup> outGroups) {
            appendGroups(screen, outGroups);
        }

        @Override
        public void onSave() {
            OverlaysConfig.save();
        }

        @Override
        public void onResetAll() {
            float savedMaceNonCrit = OverlaysConfig.INSTANCE.meleeCombatAssistBestMaceNonCritDamage;
            float savedMaceCrit = OverlaysConfig.INSTANCE.meleeCombatAssistBestMaceCritDamage;
            float savedPvpBreachNonCrit = OverlaysConfig.INSTANCE.meleeCombatAssistBestPvpBreachNonCritDamage;
            float savedPvpBreachCrit = OverlaysConfig.INSTANCE.meleeCombatAssistBestPvpBreachCritDamage;
            float savedSpear = OverlaysConfig.INSTANCE.meleeCombatAssistBestSpearDamage;
            OverlaysConfig.INSTANCE = new OverlaysConfig();
            OverlaysConfig.INSTANCE.meleeCombatAssistBestMaceNonCritDamage = savedMaceNonCrit;
            OverlaysConfig.INSTANCE.meleeCombatAssistBestMaceCritDamage = savedMaceCrit;
            OverlaysConfig.INSTANCE.meleeCombatAssistBestPvpBreachNonCritDamage = savedPvpBreachNonCrit;
            OverlaysConfig.INSTANCE.meleeCombatAssistBestPvpBreachCritDamage = savedPvpBreachCrit;
            OverlaysConfig.INSTANCE.meleeCombatAssistBestSpearDamage = savedSpear;
            boolean changed = false;
            if (LockOverlaysClient.toggleLightOverlayKey != null) {
                LockOverlaysClient.toggleLightOverlayKey.setKey(LockOverlaysClient.toggleLightOverlayKey.getDefaultKey());
                changed = true;
            }
            if (LockOverlaysClient.toggleRedstoneOverlayKey != null) {
                LockOverlaysClient.toggleRedstoneOverlayKey.setKey(LockOverlaysClient.toggleRedstoneOverlayKey.getDefaultKey());
                changed = true;
            }
            if (LockOverlaysClient.toggleBreachSwapModeKey != null) {
                LockOverlaysClient.toggleBreachSwapModeKey.setKey(LockOverlaysClient.toggleBreachSwapModeKey.getDefaultKey());
                changed = true;
            }
            if (changed) {
                KeyMapping.resetMapping();
                Minecraft.getInstance().options.save();
            }
        }

        @Override
        public String createSnapshot() {
            String lightKey = LockOverlaysClient.toggleLightOverlayKey != null
                    ? LockOverlaysClient.toggleLightOverlayKey.saveString()
                    : "";
            String redstoneKey = LockOverlaysClient.toggleRedstoneOverlayKey != null
                    ? LockOverlaysClient.toggleRedstoneOverlayKey.saveString()
                    : "";
            String swordKey = LockOverlaysClient.toggleBreachSwapModeKey != null
                    ? LockOverlaysClient.toggleBreachSwapModeKey.saveString()
                    : "";
            return lightKey + "|" + redstoneKey + "|" + swordKey + "\n" + SNAPSHOT_GSON.toJson(OverlaysConfig.INSTANCE);
        }

        @Override
        public void restoreSnapshot(String snapshot) {
            if (snapshot == null) return;
            int nl = snapshot.indexOf('\n');
            String keysPart = nl >= 0 ? snapshot.substring(0, nl) : "";
            String json = nl >= 0 ? snapshot.substring(nl + 1) : snapshot;
            try {
                OverlaysConfig restored = SNAPSHOT_GSON.fromJson(json, OverlaysConfig.class);
                if (restored != null) {
                    OverlaysConfig.INSTANCE = restored;
                }
            } catch (Exception ignored) {
            }
            String[] keys = keysPart.split("\\|", -1);
            boolean changed = false;
            if (LockOverlaysClient.toggleLightOverlayKey != null && keys.length > 0 && !keys[0].isEmpty()) {
                try {
                    LockOverlaysClient.toggleLightOverlayKey.setKey(InputConstants.getKey(keys[0]));
                    changed = true;
                } catch (Exception ignored) {
                }
            }
            if (LockOverlaysClient.toggleRedstoneOverlayKey != null && keys.length > 1 && !keys[1].isEmpty()) {
                try {
                    LockOverlaysClient.toggleRedstoneOverlayKey.setKey(InputConstants.getKey(keys[1]));
                    changed = true;
                } catch (Exception ignored) {
                }
            }
            if (LockOverlaysClient.toggleBreachSwapModeKey != null && keys.length > 2 && !keys[2].isEmpty()) {
                try {
                    LockOverlaysClient.toggleBreachSwapModeKey.setKey(InputConstants.getKey(keys[2]));
                    changed = true;
                } catch (Exception ignored) {
                }
            }
            if (changed) {
                KeyMapping.resetMapping();
                Minecraft.getInstance().options.save();
            }
        }
    };
    private static final Gson SNAPSHOT_GSON = new Gson();
    private static final OverlaysConfig DEFAULTS = new OverlaysConfig();
    private final String initialSnapshotJson;

    public OverlaysConfigScreen(Screen parent) {
        super(Component.literal("Lock's Overlays Settings"), parent);
        this.initialSnapshotJson = PROVIDER.createSnapshot();
    }

    public static void appendGroups(BaseConfigScreen screen, List<ConfigGroup> outGroups) {
        OverlaysConfig cfg = OverlaysConfig.INSTANCE;

        // 1. Floating Entity Health Bars
        ConfigGroup entityHealth = new ConfigGroup("Floating Entity Health Bars");
        entityHealth.add(screen.toggle("Floating Entity Bars", "Shows name and health bar/hearts above nearby entities", () -> cfg.entityHealthEnabled, v -> cfg.entityHealthEnabled = v, () -> DEFAULTS.entityHealthEnabled));
        entityHealth.add(screen.toggle("Only Physically Visible", "Hides plates when the entity is blocked by walls or invisible", () -> cfg.entityHealthRequireLineOfSight, v -> cfg.entityHealthRequireLineOfSight = v, () -> DEFAULTS.entityHealthRequireLineOfSight).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.toggle("Full Bright Health Bar", "Renders health bars and text at full brightness in dark caves", () -> cfg.entityHealthFullBright, v -> cfg.entityHealthFullBright = v, () -> DEFAULTS.entityHealthFullBright).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.modeSwitch("Entity Health Style", "Switch between a segmented Health Bar and single-row Hearts", "Hearts", "Health Bar", () -> cfg.entityHealthUseHearts, v -> cfg.entityHealthUseHearts = v, () -> DEFAULTS.entityHealthUseHearts).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.scaleSlider("Health Bar Dividers", "Percentage of max HP marked by each health bar divider (100% = off)", 5, 100, () -> cfg.entityHealthDividerPercent, v -> cfg.entityHealthDividerPercent = v, () -> DEFAULTS.entityHealthDividerPercent).dependsOn(() -> cfg.entityHealthEnabled && !cfg.entityHealthUseHearts));
        entityHealth.add(screen.toggle("Numeric Health Points", "Displays exact HP/MaxHP fraction on the health bar or beside hearts", () -> cfg.entityHealthNumericText, v -> cfg.entityHealthNumericText = v, () -> DEFAULTS.entityHealthNumericText).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.toggle("Show Entity Armor", "Displays the entity's armor icon and value beside its name", () -> cfg.entityHealthShowArmor, v -> cfg.entityHealthShowArmor = v, () -> DEFAULTS.entityHealthShowArmor).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.toggle("Hostility Bar Colors", "ON: Color bar by Friendly/Neutral/Hostile | OFF: Color by HP%", () -> cfg.entityHealthHostilityColors, v -> cfg.entityHealthHostilityColors = v, () -> DEFAULTS.entityHealthHostilityColors).dependsOn(() -> cfg.entityHealthEnabled && !cfg.entityHealthUseHearts));
        entityHealth.add(screen.barColorOption("Friendly Bar Color", "Health bar color for passive and tamed mobs", () -> cfg.entityHealthFriendlyColor, v -> cfg.entityHealthFriendlyColor = v, () -> DEFAULTS.entityHealthFriendlyColor).dependsOn(() -> cfg.entityHealthEnabled && !cfg.entityHealthUseHearts && cfg.entityHealthHostilityColors));
        entityHealth.add(screen.barColorOption("Neutral Bar Color", "Health bar color for neutral/provokable mobs", () -> cfg.entityHealthNeutralColor, v -> cfg.entityHealthNeutralColor = v, () -> DEFAULTS.entityHealthNeutralColor).dependsOn(() -> cfg.entityHealthEnabled && !cfg.entityHealthUseHearts && cfg.entityHealthHostilityColors));
        entityHealth.add(screen.barColorOption("Hostile Bar Color", "Health bar color for hostile and aggroed mobs", () -> cfg.entityHealthHostileColor, v -> cfg.entityHealthHostileColor = v, () -> DEFAULTS.entityHealthHostileColor).dependsOn(() -> cfg.entityHealthEnabled && !cfg.entityHealthUseHearts && cfg.entityHealthHostilityColors));
        entityHealth.add(screen.intSlider("Max Distance", "Maximum block range to display entity plates", 4, () -> 64, "m", () -> cfg.entityHealthMaxDistance, v -> cfg.entityHealthMaxDistance = v, () -> DEFAULTS.entityHealthMaxDistance).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.scaleSlider("Size Scale", "Scales floating entity plates from 50% to 200%", 50, 200, () -> cfg.entityHealthScale, v -> cfg.entityHealthScale = v, () -> DEFAULTS.entityHealthScale).dependsOn(() -> cfg.entityHealthEnabled));
        entityHealth.add(screen.offset("Height Offset", "Vertical pixel offset above the mob's head", () -> cfg.entityHealthOffsetY, v -> cfg.entityHealthOffsetY = v, () -> DEFAULTS.entityHealthOffsetY).dependsOn(() -> cfg.entityHealthEnabled));
        outGroups.add(entityHealth);

        // 2. Light Level Overlay
        ConfigGroup lightOverlay = new ConfigGroup("Light Level Overlay");
        lightOverlay.add(screen.toggle("Light Level Overlay", "Shows mob spawn light levels on nearby block surfaces (Red = anytime, Orange = night)", () -> cfg.lightOverlayEnabled, v -> cfg.lightOverlayEnabled = v, () -> DEFAULTS.lightOverlayEnabled));
        lightOverlay.add(screen.toggle("Auto-Show on Light Source", "Automatically shows the overlay whenever holding a torch, lantern, or other light source", () -> cfg.lightOverlayAutoOnLightSource, v -> cfg.lightOverlayAutoOnLightSource = v, () -> DEFAULTS.lightOverlayAutoOnLightSource));
        lightOverlay.add(screen.enumCycle("Display Mode", "Switch between Numbers (0-15), Crosses (X), or colored Carpet tiles", LightOverlayMode.values(), LightOverlayMode::getDisplayName, () -> cfg.lightOverlayMode, v -> cfg.lightOverlayMode = v, () -> DEFAULTS.lightOverlayMode));
        lightOverlay.add(screen.scaleSlider("Number Scale", "Scales the rendered light numbers in Numbers mode from 50% to 200%", 50, 200, () -> cfg.lightOverlayNumberScale, v -> cfg.lightOverlayNumberScale = v, () -> DEFAULTS.lightOverlayNumberScale).dependsOn(() -> cfg.lightOverlayMode == LightOverlayMode.NUMBERS));
        lightOverlay.add(screen.enumCycle("Safe Blocks", "Off = spawnable dark blocks only | Safe Spawnable = all spawnable blocks | All Safe = every exposed block", SafeBlocksMode.values(), SafeBlocksMode::getDisplayName, () -> cfg.lightOverlaySafeMode, v -> cfg.lightOverlaySafeMode = v, () -> DEFAULTS.lightOverlaySafeMode));
        lightOverlay.add(screen.scaleSlider("Overlay Opacity", "Adjusts translucency of the light level overlay from 20% to 100%", 20, 100, () -> cfg.lightOverlayOpacity, v -> cfg.lightOverlayOpacity = v, () -> DEFAULTS.lightOverlayOpacity));
        lightOverlay.add(screen.intInput("Scan Radius", "Spherical scan radius (min = 24m spawn min, default = 128m max spawn, max = Render Distance)", 24, () -> {
            int chunks = Minecraft.getInstance().options.getEffectiveRenderDistance();
            return Math.max(24, chunks * 16);
        }, "m", () -> cfg.lightOverlayRange, v -> cfg.lightOverlayRange = v, () -> DEFAULTS.lightOverlayRange));
        outGroups.add(lightOverlay);

        // 3. Redstone Overlay
        ConfigGroup redstoneOverlay = new ConfigGroup("Redstone Overlay");
        redstoneOverlay.add(screen.toggle("Redstone Overlay", "Shows power levels, delays, lock states, and facing arrows on redstone blocks", () -> cfg.redstoneOverlayEnabled, v -> cfg.redstoneOverlayEnabled = v, () -> DEFAULTS.redstoneOverlayEnabled));
        redstoneOverlay.add(screen.toggle("Allow Keybind Toggle", "Allows the Toggle Redstone Overlay keybind to switch the overlay on and off", () -> cfg.redstoneKeybindEnabled, v -> cfg.redstoneKeybindEnabled = v, () -> DEFAULTS.redstoneKeybindEnabled));
        redstoneOverlay.add(screen.toggle("Auto-Show on Redstone Item", "Automatically shows the overlay whenever holding redstone dust, repeaters, observers, pistons, or hoppers", () -> cfg.redstoneOverlayAutoOnRedstoneItem, v -> cfg.redstoneOverlayAutoOnRedstoneItem = v, () -> DEFAULTS.redstoneOverlayAutoOnRedstoneItem));
        redstoneOverlay.add(screen.toggle("Show Leaves", "Displays redstone distance and persistence overlays on Leaves blocks", () -> cfg.redstoneOverlayShowLeaves, v -> cfg.redstoneOverlayShowLeaves = v, () -> DEFAULTS.redstoneOverlayShowLeaves));
        redstoneOverlay.add(screen.scaleSlider("Overlay Opacity", "Adjusts translucency of the redstone overlay from 20% to 100%", 20, 100, () -> cfg.redstoneOverlayOpacity, v -> cfg.redstoneOverlayOpacity = v, () -> DEFAULTS.redstoneOverlayOpacity));
        redstoneOverlay.add(screen.intInput("Scan Radius", "Spherical scan radius for redstone components (8m to 96m)", 8, () -> 96, "m", () -> cfg.redstoneOverlayRange, v -> cfg.redstoneOverlayRange = v, () -> DEFAULTS.redstoneOverlayRange));
        outGroups.add(redstoneOverlay);

        // 4. Projectile Trajectory Arc
        ConfigGroup trajectory = new ConfigGroup("Projectile Trajectory");
        trajectory.add(screen.toggle("Projectile Trajectory Arc", "Predicts and renders the flight arc and landing target for bows, crossbows, tridents, ender pearls, potions, snowballs, wind charges, and fishing rods (Note: predictions are estimates and not 100% accurate due to random launch spread and fuse timing)", () -> cfg.projectileTrajectoryEnabled, v -> cfg.projectileTrajectoryEnabled = v, () -> DEFAULTS.projectileTrajectoryEnabled));
        trajectory.add(screen.toggle("Only When Aiming / Charging", "Shows bow/trident/fishing rod arcs only while aiming or charging (instant throwables and loaded crossbows always display)", () -> cfg.projectileTrajectoryOnlyWhenAiming, v -> cfg.projectileTrajectoryOnlyWhenAiming = v, () -> DEFAULTS.projectileTrajectoryOnlyWhenAiming).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.toggle("Show Impact Highlight Box", "Highlights the target block or entity bounding box where the projectile will land", () -> cfg.projectileTrajectoryShowImpactBox, v -> cfg.projectileTrajectoryShowImpactBox = v, () -> DEFAULTS.projectileTrajectoryShowImpactBox).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.toggle("Show Blast Radius", "Displays the 3D AoE blast sphere and affected entity hitboxes for wind charges, splash/lingering potions, and star fireworks", () -> cfg.projectileTrajectoryShowBlastRadius, v -> cfg.projectileTrajectoryShowBlastRadius = v, () -> DEFAULTS.projectileTrajectoryShowBlastRadius).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.scaleSlider("Blast Sphere Opacity", "Controls the transparency of the 3D AoE blast radius sphere from 5% to 100%", 5, 100, () -> cfg.projectileTrajectoryBlastOpacity, v -> cfg.projectileTrajectoryBlastOpacity = v, () -> DEFAULTS.projectileTrajectoryBlastOpacity).dependsOn(() -> cfg.projectileTrajectoryEnabled && cfg.projectileTrajectoryShowBlastRadius));
        trajectory.add(screen.toggle("Show Multishot Arcs", "Displays all three projectile trajectories when holding a Multishot-enchanted crossbow", () -> cfg.projectileTrajectoryMultishot, v -> cfg.projectileTrajectoryMultishot = v, () -> DEFAULTS.projectileTrajectoryMultishot).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.enumCycle("Line Style", "Switch between Dashed, Dotted, or Solid trajectory line rendering", TrajectoryStyle.values(), TrajectoryStyle::getDisplayName, () -> cfg.projectileTrajectoryStyle, v -> cfg.projectileTrajectoryStyle = v, () -> DEFAULTS.projectileTrajectoryStyle).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.scaleSlider("Trajectory Opacity", "Adjusts transparency of the trajectory arc and impact highlight from 10% to 100%", 10, 100, () -> cfg.projectileTrajectoryOpacity, v -> cfg.projectileTrajectoryOpacity = v, () -> DEFAULTS.projectileTrajectoryOpacity).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.enumCycle("Trajectory Color", "Color of the predicted projectile path and block landing indicator", TrajectoryColor.values(), TrajectoryColor::getDisplayName, () -> TrajectoryColor.fromRgb(cfg.projectileTrajectoryColor), v -> cfg.projectileTrajectoryColor = v.getRgb(), () -> TrajectoryColor.fromRgb(DEFAULTS.projectileTrajectoryColor)).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        trajectory.add(screen.enumCycle("Entity Target Color", "Color of the trajectory path and hitbox highlight when aiming at a mob or player", TrajectoryColor.values(), TrajectoryColor::getDisplayName, () -> TrajectoryColor.fromRgb(cfg.projectileTrajectoryEntityColor), v -> cfg.projectileTrajectoryEntityColor = v.getRgb(), () -> TrajectoryColor.fromRgb(DEFAULTS.projectileTrajectoryEntityColor)).dependsOn(() -> cfg.projectileTrajectoryEnabled));
        outGroups.add(trajectory);

        // 5. Melee Combat Assist
        ConfigGroup meleeCombatAssist = new ConfigGroup("Melee Combat Assist");
        meleeCombatAssist.add(screen.toggle("Melee Combat Assist", "Provides dive/charge aim highlights, hostile melee reach hitboxes, crosshair brackets, and live smash/charge damage", () -> cfg.meleeCombatAssistAimEnabled, v -> cfg.meleeCombatAssistAimEnabled = v, () -> DEFAULTS.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.toggle("Dive & Charge Target Highlight", "Highlights the predicted landing block face or target hitbox during Mace dives, Spear charges, Riptide launches, and Breach swaps", () -> cfg.meleeCombatAssistShowTargetHighlight, v -> cfg.meleeCombatAssistShowTargetHighlight = v, () -> DEFAULTS.meleeCombatAssistShowTargetHighlight).dependsOn(() -> cfg.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.toggle("Melee Reach Hostile Hitbox", "Highlights hostile entities and players within direct melee reach when holding any melee weapon", () -> cfg.meleeReachHitboxEnabled, v -> cfg.meleeReachHitboxEnabled = v, () -> DEFAULTS.meleeReachHitboxEnabled).dependsOn(() -> cfg.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.toggle("Breach Swap Mode", "Enables Mace aim brackets and damage previews on Swords and Axes when a Breach-enchanted Mace is in your offhand or hotbar", () -> cfg.meleeCombatAssistBreachSwap, v -> cfg.meleeCombatAssistBreachSwap = v, () -> DEFAULTS.meleeCombatAssistBreachSwap).dependsOn(() -> cfg.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.toggle("Combat Aim Crosshair", "Colors crosshair brackets Red (<3m), Yellow (3-7m), Green (8m+), and Flashing Cyan when locked onto a ready target", () -> cfg.meleeCombatAssistCrosshairBrackets, v -> cfg.meleeCombatAssistCrosshairBrackets = v, () -> DEFAULTS.meleeCombatAssistCrosshairBrackets).dependsOn(() -> cfg.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.toggle("Live Damage Indicator", "Displays live Mace smash or Spear charge damage under the crosshair", () -> cfg.meleeCombatAssistDamageIndicator, v -> cfg.meleeCombatAssistDamageIndicator = v, () -> DEFAULTS.meleeCombatAssistDamageIndicator).dependsOn(() -> cfg.meleeCombatAssistAimEnabled));
        meleeCombatAssist.add(screen.modeSwitch("Damage Display Unit", "Switch between Hearts (1 heart = 2 HP) and actual Health Points (HP)", "Hearts", "HP", () -> cfg.meleeCombatAssistDamageUseHearts, v -> cfg.meleeCombatAssistDamageUseHearts = v, () -> DEFAULTS.meleeCombatAssistDamageUseHearts).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator));
        meleeCombatAssist.add(screen.intSlider("Damage Linger Duration", "How long post-hit damage stays visible under the crosshair in milliseconds (250ms to 5000ms; default 2000ms)", 250, () -> 5000, "ms", () -> cfg.meleeCombatAssistDamageLingerMs, v -> cfg.meleeCombatAssistDamageLingerMs = v, () -> DEFAULTS.meleeCombatAssistDamageLingerMs).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator));
        Runnable previewRecordChime = () -> MeleeCombatAssistRenderer.previewRecordSound(
                cfg.meleeCombatAssistRecordSound,
                cfg.meleeCombatAssistRecordNote,
                cfg.meleeCombatAssistRecordRings,
                cfg.meleeCombatAssistRecordSpacingMs,
                cfg.meleeCombatAssistRecordVolume
        );
        meleeCombatAssist.add(screen.toggle("Display Records", "Shows personal damage records in the config screen and plays the gold NEW RECORD! HUD alert & chime in-game (highest damage still records silently when off)", () -> cfg.meleeCombatAssistDisplayRecords, v -> {
            cfg.meleeCombatAssistDisplayRecords = v;
            if (v) {
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistDisplayRecords).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator));
        meleeCombatAssist.add(screen.intSlider("Record Sound Rings", "Number of note-block rings for new damage record alerts (0 = Off, 1–3 = Rings)", 0, () -> 3, " rings", () -> cfg.meleeCombatAssistRecordRings, v -> {
            if (cfg.meleeCombatAssistRecordRings != v) {
                cfg.meleeCombatAssistRecordRings = v;
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistRecordRings).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords));
        meleeCombatAssist.add(screen.intSlider("Record Ring Spacing", "Delay in milliseconds between each alert ring (50ms to 1000ms; default 200ms)", 50, () -> 1000, "ms", () -> cfg.meleeCombatAssistRecordSpacingMs, v -> {
            if (cfg.meleeCombatAssistRecordSpacingMs != v) {
                cfg.meleeCombatAssistRecordSpacingMs = v;
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistRecordSpacingMs).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords && cfg.meleeCombatAssistRecordRings != 0));
        meleeCombatAssist.add(screen.enumCycle("Record Instrument", "Note-block instrument played for new damage record alerts", com.lockjinns.core.config.WarningSoundType.values(), com.lockjinns.core.config.WarningSoundType::getDisplayName, () -> cfg.meleeCombatAssistRecordSound, v -> {
            if (cfg.meleeCombatAssistRecordSound != v) {
                cfg.meleeCombatAssistRecordSound = v;
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistRecordSound).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords && cfg.meleeCombatAssistRecordRings != 0));
        meleeCombatAssist.add(screen.intSlider("Record Note", "Note-block pitch clicks (0–24, identical to right-clicking a Note Block)", 0, () -> 24, " note", () -> cfg.meleeCombatAssistRecordNote, v -> {
            if (cfg.meleeCombatAssistRecordNote != v) {
                cfg.meleeCombatAssistRecordNote = v;
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistRecordNote).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords && cfg.meleeCombatAssistRecordRings != 0));
        meleeCombatAssist.add(screen.scaleSlider("Record Alert Volume", "Volume of the new damage record alert sound from 0% to 100%", 0, 100, () -> cfg.meleeCombatAssistRecordVolume, v -> {
            if (cfg.meleeCombatAssistRecordVolume != v) {
                cfg.meleeCombatAssistRecordVolume = v;
                previewRecordChime.run();
            }
        }, () -> DEFAULTS.meleeCombatAssistRecordVolume).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords && cfg.meleeCombatAssistRecordRings != 0));
        meleeCombatAssist.add(createRecordRow(screen, cfg, "Best Non-Crit Mace", cfg.meleeCombatAssistBestMaceNonCritDamage, OverlaysConfig.MeleeRecordCategory.MACE_NON_CRIT));
        meleeCombatAssist.add(createRecordRow(screen, cfg, "Best Crit Mace", cfg.meleeCombatAssistBestMaceCritDamage, OverlaysConfig.MeleeRecordCategory.MACE_CRIT));
        meleeCombatAssist.add(createRecordRow(screen, cfg, "Best PvP / Breach (Non-Crit)", cfg.meleeCombatAssistBestPvpBreachNonCritDamage, OverlaysConfig.MeleeRecordCategory.PVP_BREACH_NON_CRIT));
        meleeCombatAssist.add(createRecordRow(screen, cfg, "Best PvP / Breach (Crit)", cfg.meleeCombatAssistBestPvpBreachCritDamage, OverlaysConfig.MeleeRecordCategory.PVP_BREACH_CRIT));
        meleeCombatAssist.add(createRecordRow(screen, cfg, "Best Spear Charge", cfg.meleeCombatAssistBestSpearDamage, OverlaysConfig.MeleeRecordCategory.SPEAR_CHARGE));
        outGroups.add(meleeCombatAssist);
    }

    private static ConfigEntry createRecordRow(
            BaseConfigScreen screen,
            OverlaysConfig cfg,
            String label,
            float currentHp,
            OverlaysConfig.MeleeRecordCategory category
    ) {
        int wholeHp = Math.max(0, Math.round(currentHp - 0.001f));
        String summary = String.format(java.util.Locale.ROOT, "Personal Best: %d HP (%.1f Hearts)", wholeHp, wholeHp * 0.5f);
        return screen.action(label, summary, "Reset...", () -> {
            Minecraft mc = Minecraft.getInstance();
            Screen previousScreen = mc.gui.screen();
            mc.gui.setScreen(new ConfirmScreen(
                    confirmed -> {
                        if (confirmed) {
                            OverlaysConfig.resetMeleeRecord(category);
                        }
                        mc.gui.setScreen(previousScreen);
                    },
                    Component.literal("Reset " + label + "?").withStyle(ChatFormatting.RED, ChatFormatting.BOLD),
                    Component.literal(String.format(
                            java.util.Locale.ROOT,
                            "Are you sure you want to permanently reset your %s damage record (%d HP) to 0?",
                            label,
                            wholeHp
                    )),
                    Component.literal("Yes, Reset").withStyle(ChatFormatting.RED),
                    Component.literal("Cancel")
            ));
        }).dependsOn(() -> cfg.meleeCombatAssistAimEnabled && cfg.meleeCombatAssistDamageIndicator && cfg.meleeCombatAssistDisplayRecords);
    }

    @Override
    protected void buildGroups() {
        this.groups.clear();
        appendGroups(this, this.groups);
    }

    @Override
    protected void onCancel() {
        PROVIDER.restoreSnapshot(this.initialSnapshotJson);
    }

    @Override
    protected void onResetAll() {
        PROVIDER.onResetAll();
    }

    @Override
    protected void onSave() {
        PROVIDER.onSave();
    }
}