package com.lockjinns.overlays.client.mixin;

import com.lockjinns.overlays.client.render.LivingEntityRenderStateExt;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

//? if <26.4 {
/*import org.spongepowered.asm.mixin.Unique;

import java.lang.ref.WeakReference;
*///?}

@Mixin(EntityRenderState.class)
public class EntityRenderStateMixin implements LivingEntityRenderStateExt {

    //? if <26.4 {
    /*@Unique
    private @Nullable WeakReference<LivingEntity> lockOverlays$entityRef;
    *///?}

    @Override
    public void lockOverlays$setEntity(@Nullable LivingEntity entity) {
        //? if 26.3 {
        /*
        if (entity != null) {
            this.lockOverlays$entityRef = new WeakReference(entity);
        } else {
            this.lockOverlays$entityRef = null;
        }
        */
        //?}
    }

    //? if <26.4 {
    /*@Override
    public @Nullable LivingEntity lockOverlays$getEntity() {
        return this.lockOverlays$entityRef != null ? this.lockOverlays$entityRef.get() : null;
    }
    *///?}
}