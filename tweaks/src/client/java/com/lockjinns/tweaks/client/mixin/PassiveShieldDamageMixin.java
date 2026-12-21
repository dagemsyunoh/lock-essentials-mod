package com.lockjinns.tweaks.client.mixin;

import com.lockjinns.tweaks.client.config.TweaksConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerPlayer.class)
public abstract class PassiveShieldDamageMixin {

    @Unique
    private static boolean locktweaks$isUsableShield(ServerPlayer player, ItemStack stack) {
        if (stack.isEmpty()) return false;
        boolean isShield = stack.getItem() instanceof ShieldItem || stack.is(Items.SHIELD);
        return isShield && !player.getCooldowns().isOnCooldown(stack);
    }

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true, name = "damage")
    private float locktweaks$applyPassiveShieldReduction(float damage, ServerLevel level, DamageSource source) {
        TweaksConfig cfg = TweaksConfig.INSTANCE;
        if (!cfg.shieldTweaksEnabled || damage <= 0.0f) return damage;

        int percent = Math.clamp(cfg.passiveShieldDamageNegatedPercent, 0, 100);
        if (percent <= 0) return damage;

        ServerPlayer player = (ServerPlayer) (Object) this;
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || source.is(DamageTypeTags.BYPASSES_SHIELD)) {
            return damage;
        }
        if (player.isBlocking()) {
            return damage;
        }

        boolean holdingIdleShield = locktweaks$isUsableShield(player, player.getMainHandItem())
                || locktweaks$isUsableShield(player, player.getOffhandItem());
        if (holdingIdleShield) {
            return damage * (1.0f - (percent / 100.0f));
        }
        return damage;
    }
}
