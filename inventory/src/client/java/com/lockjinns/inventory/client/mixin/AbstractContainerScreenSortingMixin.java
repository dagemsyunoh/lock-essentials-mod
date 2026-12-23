package com.lockjinns.inventory.client.mixin;

import com.lockjinns.inventory.client.handler.AbstractContainerScreenQuickCraftAccessor;
import com.lockjinns.inventory.client.handler.InventorySortingHandler;
import com.lockjinns.inventory.client.handler.SlotLockingHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
*///?}

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenSortingMixin<T extends AbstractContainerMenu> extends Screen implements AbstractContainerScreenQuickCraftAccessor {
    @Shadow
    @Final
    protected T menu;

    //? if >=26.4 {
    /*@Shadow
    @Final
    private java.util.List<SlotGroup> slotGroups;

    @Shadow
    protected abstract @Nullable SlotWidget getHoveredSlot();
    *///?} else {
    @Shadow
    @Nullable
    protected Slot hoveredSlot;
    @Shadow
    @Final
    protected java.util.Set<?> quickCraftSlots;
    //?}
    @Shadow
    protected boolean isQuickCrafting;
    @Shadow
    protected int leftPos;
    @Shadow
    protected int topPos;
    @Shadow
    @Final
    protected int imageWidth;
    @Shadow
    @Final
    protected int imageHeight;
    @Shadow
    private int quickCraftingButton;
    @Shadow
    private boolean skipNextRelease;

    protected AbstractContainerScreenSortingMixin(Component title) {
        super(title);
    }

    //? if <26.4 {
    @org.spongepowered.asm.mixin.gen.Invoker("getHoveredSlot")
    protected abstract @Nullable Slot lockInventory$invokeGetHoveredSlot(double x, double y);
    //?}

    @org.spongepowered.asm.mixin.Unique
    private @Nullable Slot lockInventory$findSlotAt(double x, double y) {
        //? if >=26.4 {
        /*return this.lockInventory$resolveCurrentHoveredSlot();
        *///?} else {
        return this.lockInventory$invokeGetHoveredSlot(x, y);
        //?}
    }

    @org.spongepowered.asm.mixin.Unique
    private @Nullable Slot lockInventory$resolveCurrentHoveredSlot() {
        //? if >=26.4 {
        /*SlotWidget widget = this.getHoveredSlot();
        return widget != null ? widget.slot() : null;
        *///?} else {
        return this.hoveredSlot;
        //?}
    }

    @Override
    public void lockInventory$disableQuickCrafting(int button) {
        if (this.isQuickCrafting && this.quickCraftingButton == button) {
            this.isQuickCrafting = false;
            //? if <26.4 {
            this.quickCraftSlots.clear();
            //?}
            this.skipNextRelease = true;
        }
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void lockInventory$onScreenInit(CallbackInfo ci) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        SlotLockingHandler.onScreenOpened();
        InventorySortingHandler.onScreenOpened(screen);
    }

    //? if >=26.4 {
    /*@Inject(method = "extractSlots", at = @At("HEAD"))
    private void lockInventory$renderSlotBackgrounds(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Slot currentHovered = this.lockInventory$resolveCurrentHoveredSlot();
        graphics.pose().pushMatrix();
        graphics.pose().translate((float) this.leftPos, (float) this.topPos);
        SlotLockingHandler.renderSlotBackgrounds(graphics, this.menu, currentHovered, 0, 0);
        InventorySortingHandler.renderSlotBackgrounds(graphics, screen, this.menu, 0, 0);
        graphics.pose().popMatrix();
    }

    @Inject(method = "updateQuickCrafting", at = @At("TAIL"))
    private void lockInventory$renderEvenDistributeSlotPreview(SlotWidget slotWidget, CallbackInfo ci) {
        Slot slot = slotWidget.slot();
        net.minecraft.world.item.ItemStack carried = this.menu.getCarried();
        int previewTotal = InventorySortingHandler.getEvenDistributePreviewTotal(slot, carried);
        if (previewTotal > 0) {
            String displayCount = previewTotal > 1 ? String.valueOf(previewTotal) : "";
            slotWidget.overrideItemToRender(carried.copyWithCount(previewTotal), displayCount);
        }
    }

    @Inject(method = "extractSlots", at = @At("TAIL"))
    private void lockInventory$renderSortingWidgets(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        graphics.pose().pushMatrix();
        graphics.pose().translate((float) this.leftPos, (float) this.topPos);
        SlotLockingHandler.renderSlotForegrounds(graphics, this.menu, 0, 0);
        graphics.pose().popMatrix();
        InventorySortingHandler.renderForeground(
                graphics,
                screen,
                this.menu,
                this.font,
                this.leftPos,
                this.topPos,
                this.imageWidth,
                this.imageHeight,
                graphics.mouseX(),
                graphics.mouseY(),
                0.0f
        );
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void lockInventory$renderSortingTooltips(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        InventorySortingHandler.renderButtonTooltips(graphics, this.menu, this.font, graphics.mouseX(), graphics.mouseY());
    }
    *///?} else {
    @Inject(method = "extractSlots", at = @At("HEAD"))
    private void lockInventory$renderSlotBackgrounds(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Slot currentHovered = this.lockInventory$findSlotAt(mouseX, mouseY);
        SlotLockingHandler.renderSlotBackgrounds(graphics, this.menu, currentHovered, 0, 0);
        InventorySortingHandler.renderSlotBackgrounds(graphics, screen, this.menu, 0, 0);
    }

    @org.spongepowered.asm.mixin.injection.Redirect(
            method = "extractSlot",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"
            )
    )
    private void lockInventory$renderEvenDistributeSlotPreview(
            GuiGraphicsExtractor instance,
            net.minecraft.client.gui.Font font,
            net.minecraft.world.item.ItemStack itemStack,
            int x,
            int y,
            @Nullable String countText,
            GuiGraphicsExtractor graphics,
            Slot slot
    ) {
        int previewTotal = InventorySortingHandler.getEvenDistributePreviewTotal(slot, this.menu.getCarried());
        net.minecraft.world.item.ItemStack displayStack = itemStack;
        String displayCount = countText;
        if (previewTotal > 0) {
            net.minecraft.world.item.ItemStack carried = this.menu.getCarried();
            if (itemStack.isEmpty()) {
                instance.item(carried, x, y);
            }
            displayStack = carried.copyWithCount(previewTotal);
            displayCount = previewTotal > 1 ? String.valueOf(previewTotal) : "";
        }
        instance.itemDecorations(font, displayStack, x, y, displayCount);
    }

    @Inject(method = "extractSlots", at = @At("TAIL"))
    private void lockInventory$renderSortingWidgets(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        SlotLockingHandler.renderSlotForegrounds(graphics, this.menu, 0, 0);
        graphics.pose().pushMatrix();
        graphics.pose().translate(-this.leftPos, -this.topPos);
        InventorySortingHandler.renderForeground(
                graphics,
                screen,
                this.menu,
                this.font,
                this.leftPos,
                this.topPos,
                this.imageWidth,
                this.imageHeight,
                mouseX,
                mouseY,
                0.0f
        );
        graphics.pose().popMatrix();
    }

    @Inject(method = "extractTooltip", at = @At("HEAD"))
    private void lockInventory$renderSortingTooltips(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        InventorySortingHandler.renderButtonTooltips(graphics, this.menu, this.font, mouseX, mouseY);
    }
    //?}

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void lockInventory$onMouseClicked(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Slot liveSlot = this.lockInventory$findSlotAt(event.x(), event.y());
        if (SlotLockingHandler.handleMouseClicked(this.menu, liveSlot, event)
                || InventorySortingHandler.handleMouseClicked(screen, this.menu, liveSlot, event)) {
            this.setDragging(true);
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void lockInventory$onMouseDragged(MouseButtonEvent event, double dx, double dy, CallbackInfoReturnable<Boolean> cir) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Slot liveSlot = this.lockInventory$findSlotAt(event.x(), event.y());
        if (InventorySortingHandler.handleMouseDragged(screen, this.menu, liveSlot)
                || SlotLockingHandler.handleMouseDragged(liveSlot)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void lockInventory$onMouseReleased(MouseButtonEvent event, CallbackInfoReturnable<Boolean> cir) {
        SlotLockingHandler.handleMouseReleased();
        if (InventorySortingHandler.handleMouseReleased()) {
            cir.setReturnValue(true);
        }
    }

    @org.spongepowered.asm.mixin.injection.Redirect(
            method = "extractCarriedItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;getCarried()Lnet/minecraft/world/item/ItemStack;"
            )
    )
    private net.minecraft.world.item.ItemStack lockInventory$previewCarriedCount(AbstractContainerMenu menu) {
        net.minecraft.world.item.ItemStack stack = menu.getCarried();
        int remainder = InventorySortingHandler.getEvenDistributeCursorRemainder(stack);
        if (remainder >= 0 && remainder != stack.getCount()) {
            return remainder == 0 ? net.minecraft.world.item.ItemStack.EMPTY : stack.copyWithCount(remainder);
        }
        return stack;
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        Slot currentHovered = this.lockInventory$findSlotAt(x, y);
        if (this.menu.getCarried().isEmpty()
                && com.lockjinns.inventory.client.render.ContainerTooltipRenderer.handleContainerScroll(currentHovered, scrollY)) {
            return true;
        }
        if (currentHovered != null && currentHovered.hasItem()
                && currentHovered.getItem().getItem() instanceof net.minecraft.world.item.BundleItem) {
            return super.mouseScrolled(x, y, scrollX, scrollY);
        }
        if (InventorySortingHandler.handleMouseScrolled((AbstractContainerScreen<?>) (Object) this, this.menu, currentHovered, scrollY)) {
            return true;
        }
        return super.mouseScrolled(x, y, scrollX, scrollY);
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void lockInventory$onKeyPressed(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Slot currentHovered = this.lockInventory$resolveCurrentHoveredSlot();
        if (SlotLockingHandler.handleKeyPressed(currentHovered, event)
                || InventorySortingHandler.handleKeyPressed(screen, this.menu, currentHovered, event)) {
            cir.setReturnValue(true);
        }
    }

    @Override
    public boolean charTyped(@org.jspecify.annotations.NonNull CharacterEvent event) {
        if (InventorySortingHandler.handleCharTyped((AbstractContainerScreen<?>) (Object) this, event)) {
            return true;
        }
        return super.charTyped(event);
    }
}
