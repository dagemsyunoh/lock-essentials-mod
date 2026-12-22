package com.lockjinns.inventory.client.mixin;

//? if >=26.4 {
/*import com.lockjinns.inventory.client.render.ContainerTooltipRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetTooltipMixin extends AbstractWidget {
    @Shadow
    @Final
    private Slot slot;

    @Shadow
    @Final
    private Font font;

    @Shadow
    @Final
    protected Minecraft minecraft;

    @Shadow
    protected abstract boolean showTooltipWithItemInHand();

    protected SlotWidgetTooltipMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "extractTooltipForNextRenderPass", at = @At("HEAD"), cancellable = true)
    private void lockInventory$suppressVanillaSlotTooltip(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (this.slot.isActive() && this.slot.hasItem() && (this.isHovered() || (this.isFocused() && this.minecraft.getLastInputType().isKeyboard()))) {
            if (this.minecraft.player.containerMenu.getCarried().isEmpty() || this.showTooltipWithItemInHand()) {
                if (ContainerTooltipRenderer.shouldRenderTooltip(this.slot.getItem())) {
                    ci.cancel();
                }
            }
        }
    }
}
*///?} else {
@org.spongepowered.asm.mixin.Mixin(net.minecraft.client.gui.screens.inventory.AbstractContainerScreen.class)
public abstract class SlotWidgetTooltipMixin {
}
//?}
