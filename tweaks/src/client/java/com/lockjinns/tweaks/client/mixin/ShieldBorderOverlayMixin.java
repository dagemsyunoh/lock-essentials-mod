package com.lockjinns.tweaks.client.mixin;

import com.lockjinns.tweaks.client.config.TweaksConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(ShieldSpecialRenderer.class)
public abstract class ShieldBorderOverlayMixin {

    @Shadow
    @Final
    private SpriteGetter sprites;
    @Shadow
    @Final
    private ShieldModel model;

    @Unique
    private int locktweaks$getShieldBorderColor(@Nullable DataComponentMap components) {
        TweaksConfig cfg = TweaksConfig.INSTANCE;
        if (!cfg.shieldTweaksEnabled || !cfg.shieldBorderOverlayEnabled) {
            return -1;
        }

        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return -1;

        boolean isOnCooldown = player.getCooldowns().isOnCooldown(Items.SHIELD.getDefaultInstance());
        if (isOnCooldown) {
            return 0xFF000000 | (cfg.shieldCooldownBorderColor & 0xFFFFFF);
        }

        ItemStack activeItem = player.getUseItem();
        boolean isThisShieldRaised = player.isUsingItem()
                && (activeItem.getItem() instanceof ShieldItem || activeItem.is(Items.SHIELD))
                && (components == null || Objects.equals(components, activeItem.immutableComponents()));

        int rgb = isThisShieldRaised
                ? cfg.shieldEnabledBorderColor
                : cfg.shieldDisabledBorderColor;

        return 0xFF000000 | (rgb & 0xFFFFFF);
    }

    @Inject(
            method = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void locktweaks$renderTintedShieldBorder(
            @Nullable DataComponentMap components,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            int overlayCoords,
            boolean hasFoil,
            int outlineColor,
            CallbackInfo ci
    ) {
        int borderColor = locktweaks$getShieldBorderColor(components);
        if (borderColor == -1) return;

        BannerPatternLayers patterns = components != null
                ? components.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
                : BannerPatternLayers.EMPTY;
        DyeColor baseColor = components != null ? components.get(DataComponents.BASE_COLOR) : null;
        boolean hasPatterns = !patterns.layers().isEmpty() || baseColor != null;
        SpriteId base = hasPatterns ? Sheets.SHIELD_BASE : Sheets.SHIELD_BASE_NO_PATTERN;

        if (hasFoil && !hasPatterns) {
            submitNodeCollector.submitModelPart(this.model.plate(), poseStack, RenderTypes.entitySolidGlint(base.atlasLocation()), lightCoords, overlayCoords, this.sprites.get(base), borderColor, outlineColor);
            submitNodeCollector.submitModelPart(this.model.handle(), poseStack, RenderTypes.entitySolidGlint(base.atlasLocation()), lightCoords, overlayCoords, this.sprites.get(base), -1, outlineColor);
        } else {
            submitNodeCollector.submitModelPart(this.model.plate(), poseStack, base.renderType(RenderTypes::entitySolid), lightCoords, overlayCoords, this.sprites.get(base), borderColor, outlineColor);
            submitNodeCollector.submitModelPart(this.model.handle(), poseStack, base.renderType(RenderTypes::entitySolid), lightCoords, overlayCoords, this.sprites.get(base), -1, outlineColor);
        }

        poseStack.pushPose();
        if (hasPatterns) {
            poseStack.scale(10.25F / 12.0F, 20.25F / 22.0F, 1.0F);
            poseStack.translate(0.0F, 0.0F, 0.002F);
        } else {
            poseStack.translate(0.0F, 0.0F, -0.09375F);
            poseStack.scale(10.25F / 12.0F, 20.25F / 22.0F, 1.04F);
            poseStack.translate(0.0F, 0.0F, 0.09375F);
        }
        if (hasFoil && !hasPatterns) {
            submitNodeCollector.order(1).submitModelPart(this.model.plate(), poseStack, RenderTypes.entitySolidGlint(base.atlasLocation()), lightCoords, overlayCoords, this.sprites.get(base), -1, 0);
        } else {
            submitNodeCollector.order(1).submitModelPart(this.model.plate(), poseStack, base.renderType(RenderTypes::entitySolid), lightCoords, overlayCoords, this.sprites.get(base), -1, 0);
        }
        poseStack.popPose();

        if (hasPatterns) {
            BannerRenderer.submitPatterns(this.sprites, poseStack, submitNodeCollector, lightCoords, overlayCoords, this.model, Unit.INSTANCE, false, Objects.requireNonNullElse(baseColor, DyeColor.WHITE), patterns);
            if (hasFoil) {
                submitNodeCollector.order(patterns.layers().size() + 2).submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.patternedShieldGlint(), lightCoords, overlayCoords, -1, this.sprites.get(base), 0);
            }
        }

        ci.cancel();
    }
}
