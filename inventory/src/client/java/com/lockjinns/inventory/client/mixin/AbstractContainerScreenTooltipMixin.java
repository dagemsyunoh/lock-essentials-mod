package com.lockjinns.inventory.client.mixin;

import com.lockjinns.inventory.client.render.ContainerTooltipRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotWidget;
 *///?}

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenTooltipMixin<T extends AbstractContainerMenu> extends Screen {
    @Shadow
    @Final
    protected T menu;

    //? if >=26.4 {
    /*@Shadow
    protected abstract @Nullable SlotWidget getHoveredSlot();
    *///?} else {
    @Shadow
    @Nullable
    protected Slot hoveredSlot;
    //?}

    @Shadow
    protected int leftPos;

    @Shadow
    protected int topPos;

    protected AbstractContainerScreenTooltipMixin(Component title) {
        super(title);
    }

    //? if >=26.4 {
    /*@Inject(method = "extractContents", at = @At("TAIL"))
    private void lockInventory$renderContainerPlusBadges(GuiGraphicsExtractor graphics, CallbackInfo ci) {
    *///?} else {
    @Inject(method = "extractContents", at = @At("TAIL"))
    private void lockInventory$renderContainerPlusBadges(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        //?}
        if (this.menu instanceof net.minecraft.world.inventory.ChestMenu chestMenu
                && chestMenu.getRowCount() == 3
                && this.getTitle().getContents() instanceof net.minecraft.network.chat.contents.TranslatableContents tc
                && "container.enderchest".equals(tc.getKey())) {
            ContainerTooltipRenderer.updateEnderChestCache(chestMenu.getContainer());
        }

        ItemStack carried = this.menu.getCarried();
        if (!carried.isEmpty()) {
            graphics.pose().pushMatrix();
            graphics.pose().translate((float) this.leftPos, (float) this.topPos);
            ContainerTooltipRenderer.renderSlotPlusBadges(graphics, this.font, this.menu.slots, carried);
            graphics.pose().popMatrix();
        }
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        //? if >=26.4 {
        /*SlotWidget hoveredWidget = this.getHoveredSlot();
        Slot targetSlot = hoveredWidget != null ? hoveredWidget.slot() : null;
        if (this.menu.getCarried().isEmpty() && ContainerTooltipRenderer.handleContainerScroll(targetSlot, scrollY)) {
        *///?} else {
        if (this.menu.getCarried().isEmpty() && ContainerTooltipRenderer.handleContainerScroll(this.hoveredSlot, scrollY)) {
            //?}
            return true;
        }
        return super.mouseScrolled(x, y, scrollX, scrollY);
    }

    //? if >=26.4 {
    /*@Inject(method = "extractRenderState", at = @At("TAIL"))
    private void lockInventory$renderContainerPreviewTooltip(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        SlotWidget hoveredWidget = this.getHoveredSlot();
        Slot targetSlot = hoveredWidget != null ? hoveredWidget.slot() : null;
        if (targetSlot != null && targetSlot.hasItem() && this.menu.getCarried().isEmpty()) {
            graphics.nextStratum();
            ContainerTooltipRenderer.tryRenderTooltip(graphics, this.font, targetSlot.getItem(), graphics.mouseX(), graphics.mouseY());
        } else {
            ContainerTooltipRenderer.resetContainerSelection();
        }
    }
    *///?} else {
    @Inject(method = "extractTooltip", at = @At("HEAD"), cancellable = true)
    private void lockInventory$renderContainerPreviewTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
            ItemStack stack = this.hoveredSlot.getItem();
            if (ContainerTooltipRenderer.tryRenderTooltip(graphics, this.font, stack, mouseX, mouseY)) {
                ci.cancel();
            }
        } else {
            ContainerTooltipRenderer.resetContainerSelection();
        }
    }
    //?}
}
