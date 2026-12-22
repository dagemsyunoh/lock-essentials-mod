package com.lockjinns.inventory.client.mixin;

//? if >=26.4 {
/*import com.lockjinns.inventory.client.render.ContainerTooltipRenderer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Screen.class, priority = 1500)
public abstract class ScreenTooltipMixin {
    @Shadow
    protected Font font;

    @Inject(method = "extractRenderStateWithTooltipAndSubtitles", at = @At("TAIL"))
    private void lockInventory$renderContainerPreviewTooltipAfterScreen(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!((Object) this instanceof AbstractContainerScreen<?>)) {
            return;
        }
        Slot targetSlot = ContainerTooltipRenderer.trackedHoveredSlot26_4;
        ContainerTooltipRenderer.trackedHoveredSlot26_4 = null;
        if (targetSlot != null && targetSlot.hasItem()) {
            graphics.nextStratum();
            ContainerTooltipRenderer.tryRenderTooltip(graphics, this.font, targetSlot.getItem(), graphics.mouseX(), graphics.mouseY());
        } else {
            ContainerTooltipRenderer.resetContainerSelection();
        }
    }
}
*///?} else {
@org.spongepowered.asm.mixin.Mixin(net.minecraft.client.gui.screens.Screen.class)
public abstract class ScreenTooltipMixin {
}
//?}
