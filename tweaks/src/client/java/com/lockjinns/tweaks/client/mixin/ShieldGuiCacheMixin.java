package com.lockjinns.tweaks.client.mixin;

import com.lockjinns.tweaks.client.config.TweaksConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelResolver.class)
public abstract class ShieldGuiCacheMixin {

    @Inject(method = "updateForTopItem", at = @At("TAIL"))
    private void locktweaks$appendShieldStateToCacheKey(
            ItemStackRenderState output,
            ItemStack item,
            ItemDisplayContext displayContext,
            @Nullable Level level,
            @Nullable ItemOwner owner,
            int seed,
            CallbackInfo ci
    ) {
        if (displayContext != ItemDisplayContext.GUI) return;
        if (!(output instanceof TrackingItemStackRenderState trackingState)) return;

        TweaksConfig cfg = TweaksConfig.INSTANCE;
        if (!cfg.shieldTweaksEnabled || !cfg.shieldBorderOverlayEnabled) return;
        if (item.isEmpty() || !(item.getItem() instanceof ShieldItem || item.is(Items.SHIELD))) return;

        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        boolean isOnCooldown = player.getCooldowns().isOnCooldown(Items.SHIELD.getDefaultInstance());
        boolean isThisShieldRaised = player.isUsingItem()
                && player.getUseItem() == item
                && (item.getItem() instanceof ShieldItem || item.is(Items.SHIELD));

        int stateKey = isOnCooldown ? 1 : (isThisShieldRaised ? 2 : 0);
        int rgb = isOnCooldown
                ? cfg.shieldCooldownBorderColor
                : (isThisShieldRaised ? cfg.shieldEnabledBorderColor : cfg.shieldDisabledBorderColor);
        trackingState.appendModelIdentityElement((stateKey << 24) | (rgb & 0xFFFFFF));
    }
}
