package com.lockjinns.tweaks.client.mixin;

import com.lockjinns.tweaks.client.config.TweaksConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public class PassiveShieldRenderMixin {

    @Inject(method = "submitArmWithItem", at = @At("HEAD"), cancellable = true)
    private void locktweaks$hideIdleOffhandShield(
            PlayerRenderState playerState,
            FirstPersonHandsAndItemsRenderState state,
            float partialTicks,
            float xRot,
            InteractionHand hand,
            float attack,
            ItemStack itemStack,
            float inverseArmHeight,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            CallbackInfo ci
    ) {
        TweaksConfig cfg = TweaksConfig.INSTANCE;
        if (!cfg.shieldTweaksEnabled || !cfg.hideShieldWhenNotInUse) return;
        if (hand != InteractionHand.OFF_HAND) return;
        if (itemStack.isEmpty() || !(itemStack.getItem() instanceof ShieldItem || itemStack.is(Items.SHIELD))) return;

        AvatarRenderState avatarState = playerState.avatarRenderState;
        if (avatarState != null && avatarState.isUsingItem && avatarState.useItemHand == InteractionHand.OFF_HAND) {
            return;
        }

        ci.cancel();
    }
}
