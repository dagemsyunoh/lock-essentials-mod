package com.lockjinns.inventory.client;

import com.lockjinns.core.config.LockConfigRegistry;
import com.lockjinns.inventory.client.config.InventoryConfig;
import com.lockjinns.inventory.client.config.InventoryConfigScreen;
import com.lockjinns.inventory.client.handler.AutoRefillHandler;
import com.lockjinns.inventory.client.handler.ElytraQuickswapHandler;
import com.lockjinns.inventory.client.handler.SlotCyclerHandler;
import com.lockjinns.inventory.client.handler.SlotLockingHandler;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class LockInventoryClient implements ClientModInitializer {
    public static KeyMapping cycleDownKey;
    public static KeyMapping cycleUpKey;
    public static KeyMapping wholeHotbarModifierKey;
    public static KeyMapping elytraQuickswapToggleKey;
    public static KeyMapping sortInventoryKey;
    public static KeyMapping moveMatchingKey;
    public static KeyMapping moveAllKey;
    public static KeyMapping dropAllKey;
    public static KeyMapping searchContainerKey;
    public static KeyMapping lockSlotModifierKey;
    public static KeyMapping includeHotbarModifierKey;
    public static KeyMapping quickMoveStackKey;
    public static KeyMapping quickMoveMatchingKey;
    public static KeyMapping quickMoveAllKey;
    private static boolean initialized = false;

    @Override
    public void onInitializeClient() {
        InventoryConfig.load();
        if (initialized) {
            return;
        }
        initialized = true;

        KeyMapping.Category inventoryCategory =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lock-inventory", "general"));
        LockConfigRegistry.register(InventoryConfigScreen.PROVIDER);

        cycleDownKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.cycle_down",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_J,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Cycle Slot Down Key",
                "Rotate inventory column downward into your active hotbar slot",
                cycleDownKey
        );

        cycleUpKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.cycle_up",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_K,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Cycle Slot Up Key",
                "Rotate inventory column upward into your active hotbar slot",
                cycleUpKey
        );

        wholeHotbarModifierKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.whole_hotbar_modifier",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LALT,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Whole Hotbar Modifier Key",
                "Hold while cycling (Alt+J / Alt+K) to preview and cycle all 9 hotbar columns at once",
                wholeHotbarModifierKey
        );

        elytraQuickswapToggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.elytra_quickswap_toggle",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_N,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Elytra Quickswap Toggle Key",
                "Toggle mid-air Jump (double Space) Chestplate/Elytra quickswapping on or off",
                elytraQuickswapToggleKey
        );

        sortInventoryKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.sort_inventory",
                InputConstants.Type.MOUSE,
                InputConstants.MOUSE_BUTTON_MIDDLE,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Sort Inventory Key",
                "Sort the hovered container or player inventory A -> Z (hold Shift to reverse sort Z -> A)",
                sortInventoryKey
        );

        moveMatchingKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.move_matching",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Move Matching Items Key",
                "Transfer items matching those already in the opposite inventory",
                moveMatchingKey
        );

        moveAllKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.move_all",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Move All Items Key",
                "Transfer all unlocked items to the opposite inventory",
                moveAllKey
        );

        dropAllKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.drop_all",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Drop All Items Key",
                "Drop all unlocked items from the hovered inventory",
                dropAllKey
        );

        searchContainerKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.search_container",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Search Container Key",
                "Focus the container search bar (Ctrl + Key in any container GUI)",
                searchContainerKey
        );

        lockSlotModifierKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.lock_slot_modifier",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LALT,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Slot Lock Modifier Key",
                "Hold (or press in Toggle mode) to lock or unlock player inventory slots",
                lockSlotModifierKey
        );

        includeHotbarModifierKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.include_hotbar_modifier",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LCONTROL,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Include Hotbar Modifier Key",
                "Hold while clicking the Sort (A -> Z) or Sort (Z -> A) buttons to toggle hotbar inclusion",
                includeHotbarModifierKey
        );

        quickMoveStackKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.quick_move_stack",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LCONTROL,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Quick-Move Stack Modifier",
                "Hold + Left Click (and drag) to quick-move the entire stack in each hovered unlocked slot",
                quickMoveStackKey
        );

        quickMoveMatchingKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.quick_move_matching",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LSHIFT,
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Quick-Move Matching Stacks Modifier",
                "Hold + Left Click (and drag) to quick-move all unlocked stacks of the hovered item type",
                quickMoveMatchingKey
        );

        quickMoveAllKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.lock-inventory.quick_move_all",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                inventoryCategory
        ));
        LockConfigRegistry.registerKeybind(
                "Quick-Move Everything Key",
                "Optional dedicated key (+ Left Click) to move all unlocked items (also triggered by holding both Stack + Matching modifiers + Left Click)",
                quickMoveAllKey
        );

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {

            SlotCyclerHandler.tick(mc);
            ElytraQuickswapHandler.tick(mc);
            AutoRefillHandler.tick(mc);
        });
        //~ if <26.4 'original -> graphics -> {' -> 'original -> (graphics, tickCounter) -> {'
        HudElementRegistry.replaceElement(VanillaHudElements.HOTBAR, original -> (graphics, tickCounter) -> {
            float liftY = SlotCyclerHandler.getMainHotbarLiftY();
            if (Math.abs(liftY) > 0.05f) {
                graphics.pose().pushMatrix();
                graphics.pose().translate(0.0f, liftY);
                //~ if <26.4 'original.extractRenderState(graphics);' -> 'original.extractRenderState(graphics, tickCounter);'
                original.extractRenderState(graphics, tickCounter);
                graphics.pose().popMatrix();
            } else {
                //~ if <26.4 'original.extractRenderState(graphics);' -> 'original.extractRenderState(graphics, tickCounter);'
                original.extractRenderState(graphics, tickCounter);
            }
        });

        java.util.List<Identifier> vanillaBars = new java.util.ArrayList<>(java.util.List.of(
                VanillaHudElements.HELD_ITEM_TOOLTIP
        ));
        if (!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("lock-hud")) {
            vanillaBars.add(VanillaHudElements.HEALTH_BAR);
            vanillaBars.add(VanillaHudElements.ARMOR_BAR);
            vanillaBars.add(VanillaHudElements.FOOD_BAR);
            vanillaBars.add(VanillaHudElements.MOUNT_HEALTH);
            vanillaBars.add(VanillaHudElements.AIR_BAR);
            vanillaBars.add(VanillaHudElements.INFO_BAR);
            vanillaBars.add(VanillaHudElements.EXPERIENCE_LEVEL);
        }
        for (Identifier hudElement : vanillaBars) {
            //~ if <26.4 'original -> graphics -> {' -> 'original -> (graphics, tickCounter) -> {'
            HudElementRegistry.replaceElement(hudElement, original -> (graphics, tickCounter) -> {
                int extraLift = SlotCyclerHandler.getWholeHotbarExtraLift();
                if (extraLift > 0) {
                    graphics.pose().pushMatrix();
                    graphics.pose().translate(0.0f, (float) -extraLift);
                    //~ if <26.4 'original.extractRenderState(graphics);' -> 'original.extractRenderState(graphics, tickCounter);'
                    original.extractRenderState(graphics, tickCounter);
                    graphics.pose().popMatrix();
                } else {
                    //~ if <26.4 'original.extractRenderState(graphics);' -> 'original.extractRenderState(graphics, tickCounter);'
                    original.extractRenderState(graphics, tickCounter);
                }
            });
        }

        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                Identifier.fromNamespaceAndPath("lock-inventory", "slot_cycler"),
                //? if >=26.4 {
                /*graphics -> SlotCyclerHandler.renderHud(graphics)
                 *///?} else {
                (graphics, _) -> SlotCyclerHandler.renderHud(graphics)
                //?}
        );
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                Identifier.fromNamespaceAndPath("lock-inventory", "hotbar_locks"),
                //? if >=26.4 {
                /*graphics -> SlotLockingHandler.renderHotbarHudLocks(graphics)
                 *///?} else {
                (graphics, _) -> SlotLockingHandler.renderHotbarHudLocks(graphics)
                //?}
        );
    }
}
