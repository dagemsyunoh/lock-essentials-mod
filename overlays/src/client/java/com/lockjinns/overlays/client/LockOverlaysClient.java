package com.lockjinns.overlays.client;

import com.lockjinns.core.config.LockConfigRegistry;
import com.lockjinns.overlays.client.config.OverlaysConfig;
import com.lockjinns.overlays.client.config.OverlaysConfigScreen;
import com.lockjinns.overlays.client.render.*;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;

public class LockOverlaysClient implements ClientModInitializer {
    public static KeyMapping toggleBreachSwapModeKey;
    public static KeyMapping toggleLightOverlayKey;
    public static KeyMapping toggleRedstoneOverlayKey;
    private static boolean initialized = false;

    @Override
    public void onInitializeClient() {
        OverlaysConfig.load();
        if (initialized) {
            return;
        }
        initialized = true;

        KeyMapping.Category overlaysCategory =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lock-overlays", "general"));
        LockConfigRegistry.register(OverlaysConfigScreen.PROVIDER);

        LevelRenderEvents.COLLECT_SUBMITS.register(context -> {
            LightLevelRenderer.render(context);
            RedstoneOverlayRenderer.render(context);
            EntityHealthRenderer.render(context);
            ProjectileTrajectoryRenderer.render(context);
            MeleeCombatAssistRenderer.renderWorld(context);
        });

        net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry.addLast(
                net.minecraft.resources.Identifier.fromNamespaceAndPath("lock-overlays", "melee_dive_aim"),
                //? if >=26.4 {
                /*graphics -> MeleeCombatAssistRenderer.renderHud(graphics)
                 *///?} else {
                (graphics, _) -> MeleeCombatAssistRenderer.renderHud(graphics)
                //?}
        );

        AttackBlockCallback.EVENT.register((_, world, _, pos, _) -> {
            if (world.isClientSide()) {
                LightLevelRenderer.invalidateAt(pos);
                RedstoneOverlayRenderer.invalidateAt(pos);
            }
            return InteractionResult.PASS;
        });

        AttackEntityCallback.EVENT.register((player, world, _, entity, _) -> {
            if (world.isClientSide() && player instanceof LocalPlayer localPlayer) {
                MeleeCombatAssistRenderer.onPlayerAttackEntity(localPlayer, entity);
            }
            return InteractionResult.PASS;
        });

        UseBlockCallback.EVENT.register((_, world, _, hitResult) -> {
            if (world.isClientSide()) {
                LightLevelRenderer.invalidateAt(hitResult.getBlockPos());
                LightLevelRenderer.invalidateAt(hitResult.getBlockPos().relative(hitResult.getDirection()));
                RedstoneOverlayRenderer.invalidateAt(hitResult.getBlockPos());
                RedstoneOverlayRenderer.invalidateAt(hitResult.getBlockPos().relative(hitResult.getDirection()));
            }
            return InteractionResult.PASS;
        });

        toggleLightOverlayKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-overlays.toggle_light_overlay",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F6,
                overlaysCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Toggle Light Overlay Key",
                "Hotkey to toggle the Light Level Overlay on or off in-game",
                toggleLightOverlayKey
        );

        toggleRedstoneOverlayKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-overlays.toggle_redstone_overlay",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F7,
                overlaysCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Toggle Redstone Overlay Key",
                "Hotkey to toggle the Redstone Overlay on or off in-game",
                toggleRedstoneOverlayKey
        );

        toggleBreachSwapModeKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-overlays.toggle_breach_swap_mode",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_P,
                overlaysCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Breach Swap Mode Key",
                "Toggles Breach Swap mode for Mace-to-Sword/Axe swapping",
                toggleBreachSwapModeKey
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleLightOverlayKey.consumeClick()) {
                OverlaysConfig.INSTANCE.lightOverlayEnabled = !OverlaysConfig.INSTANCE.lightOverlayEnabled;
                OverlaysConfig.save();
                if (client.player != null) {
                    boolean on = OverlaysConfig.INSTANCE.lightOverlayEnabled;
                    client.player.sendOverlayMessage(
                            Component.literal("Light Overlay: ")
                                    .withStyle(ChatFormatting.WHITE)
                                    .append(Component.literal(on ? "ON" : "OFF")
                                            .withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD))
                    );
                }
            }
            while (toggleRedstoneOverlayKey.consumeClick()) {
                if (!OverlaysConfig.INSTANCE.redstoneKeybindEnabled) continue;
                OverlaysConfig.INSTANCE.redstoneOverlayEnabled = !OverlaysConfig.INSTANCE.redstoneOverlayEnabled;
                OverlaysConfig.save();
                if (client.player != null) {
                    boolean on = OverlaysConfig.INSTANCE.redstoneOverlayEnabled;
                    client.player.sendOverlayMessage(
                            Component.literal("Redstone Overlay: ")
                                    .withStyle(ChatFormatting.WHITE)
                                    .append(Component.literal(on ? "ON" : "OFF")
                                            .withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD))
                    );
                }
            }
            while (toggleBreachSwapModeKey.consumeClick()) {
                MeleeCombatAssistRenderer.toggleBreachSwapMode(client);
            }
        });
    }
}
