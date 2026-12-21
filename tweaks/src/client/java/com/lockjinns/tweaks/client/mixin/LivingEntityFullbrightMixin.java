package com.lockjinns.tweaks.client.mixin;

import com.lockjinns.tweaks.client.config.TweaksConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityFullbrightMixin extends Entity {
    protected LivingEntityFullbrightMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "hasEffect", at = @At("HEAD"), cancellable = true)
    private void locktweaks$shaderNightVisionHasEffect(Holder<MobEffect> effect, CallbackInfoReturnable<Boolean> cir) {
        TweaksConfig cfg = TweaksConfig.INSTANCE;
        LocalPlayer player = Minecraft.getInstance().player;
        if (cfg.fullbrightEnabled && cfg.fullbrightNightVisionMode
                && effect == MobEffects.NIGHT_VISION
                && player != null && this.getId() == player.getId()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getEffect", at = @At("HEAD"), cancellable = true)
    private void locktweaks$shaderNightVisionGetEffect(Holder<MobEffect> effect, CallbackInfoReturnable<MobEffectInstance> cir) {
        TweaksConfig cfg = TweaksConfig.INSTANCE;
        LocalPlayer player = Minecraft.getInstance().player;
        if (cfg.fullbrightEnabled && cfg.fullbrightNightVisionMode
                && effect == MobEffects.NIGHT_VISION
                && player != null && this.getId() == player.getId()) {
            cir.setReturnValue(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
        }
    }
}
