package com.lockjinns.hud.client.mixin;

import com.lockjinns.hud.client.hud.PickupNotifierHud;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerPickupMixin {
    @org.spongepowered.asm.mixin.Unique
    private static int lockhud$lastTakenEntityId = -1;
    @org.spongepowered.asm.mixin.Unique
    private static long lockhud$lastTakenAtMs = 0L;

    @Inject(method = "handleTakeItemEntity", at = @At("HEAD"))
    private void lockhud$onTakeItemEntity(ClientboundTakeItemEntityPacket packet, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        //? if >=26.4 {
        /*int playerId = packet.playerId();
        int itemId = packet.itemId();
        int packetAmount = packet.amount();
        *///?} else {
        int playerId = packet.getPlayerId();
        int itemId = packet.getItemId();
        int packetAmount = packet.getAmount();
        //?}
        if (level == null || mc.player == null || playerId != mc.player.getId()) {
            return;
        }
        long now = System.currentTimeMillis();
        if (itemId == lockhud$lastTakenEntityId && (now - lockhud$lastTakenAtMs) < 250L) {
            return;
        }
        lockhud$lastTakenEntityId = itemId;
        lockhud$lastTakenAtMs = now;

        Entity entity = level.getEntity(itemId);
        if (entity instanceof ItemEntity itemEntity) {
            ItemStack stack = itemEntity.getItem();
            int amount = packetAmount > 0 ? packetAmount : stack.getCount();
            PickupNotifierHud.onGroundItemPickedUp(stack, amount);
        } else if (entity instanceof AbstractArrow arrow) {
            ItemStack pickupStack = arrow.getPickupItemStackOrigin();
            if (!pickupStack.isEmpty()) {
                PickupNotifierHud.onGroundItemPickedUp(pickupStack, 1);
            }
        }
    }
}
