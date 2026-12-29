## v0.8.7-alpha

### Added

* **Redstone Overlay Show Leaves Toggle:** Added a `Show Leaves` config option (`redstoneOverlayShowLeaves`, enabled by
  default) in `OverlaysConfig` and `OverlaysConfigScreen` so Leaves block distance and persistence overlays can be
  toggled off in `RedstoneOverlayRenderer` with immediate section cache refresh (`OverlaysConfig.java`,
  `OverlaysConfigScreen.java`, `RedstoneOverlayRenderer.java`).
* **Equipment Durability Line in Tooltips:** Added a color-coded `Durability: remaining / max` line for damageable
  equipment in `ItemTooltipRenderer.buildTooltipData` (shared across both inventory tooltips and held-item tooltips)
  while deduplicating vanilla's `F3 + H` durability line (`ItemTooltipRenderer.java`).

### Fixed

* **Villager Inventory Keybind & Jade Entity Sync in Freecam:** Switched `TargetInfoHud.tickVillagerInventoryKeybind` to
  direct `InputConstants.isKeyDown` rising-edge polling so Toggle and Hold keybinds work while Freecam's input freeze is
  active, and updated `JadeCompat` to prioritize active entity `item_storage` responses and skip frozen-player block
  raycasts while targeting entities (`TargetInfoHud.java`, `JadeCompat.java`).
* **Floor-Rounded Durability Percentages:** Replaced `Math.round` with floor rounding (`toFloorDurabilityPercent`)
  across
  `EquipmentDurabilityHud` and `SlotCyclerHandler` so slightly damaged armor and tools display `99%` instead of
  rounding up to `100%` (`EquipmentDurabilityHud.java`, `SlotCyclerHandler.java`).
* **Hardcore Status Heart Sprite Paths:** Fixed `CustomHealthHud.HeartKind.getSprite` and
  `CustomHungerHud.resolvePreviewHeartSprite` to format status heart sprite paths as `<status>_hardcore_<full|half>`
  (e.g., `withered_hardcore_full`, `poisoned_hardcore_full`, `absorbing_hardcore_full`, `frozen_hardcore_full`) instead
  of `hardcore_<status>_<full|half>` so hardcore status hearts and health gain previews no longer render as missing
  textures (`CustomHealthHud.java`, `CustomHungerHud.java`).

---

## v0.8.6-alpha

### Added

* **Villager Inventory Target HUD & Keybind:** Added live internal inventory slot rendering for Villagers
  (`AbstractVillager`) in `TargetInfoHud` (supporting both singleplayer integrated servers and Jade's
  `minecraft:item_storage` entity provider), along with a `Villager Inventory` toggle, a `Toggle` / `Hold` keybind mode
  setting, and a configurable keybind (` ` ` by default) (`HudConfig.java`, `HudConfigScreen.java`, `LockHudClient.java
  `, `TargetInfoHud.java`, `JadeCompat.java`).
* **Container Entity, Furnace Minecart & Chested Mount Previews:** Added stored contents, fuel previews, and a matching
  16×16 left item icon layout in `TargetInfoHud` for `MinecartChest`, `MinecartHopper` (with exact 5-slot layout when
  `Exact GUI Slots` is enabled), `ChestBoat`/`ChestRaft`, `MinecartFurnace` (remaining fuel timer/active status),
  non-living entities (`ItemFrame`, `Painting`, `PrimedTnt`, `EndCrystal`, `ItemEntity`), and chested mounts (`Donkey`,
  `Mule`, `Llama` via `AbstractChestedHorse`) (`TargetInfoHud.java`, `JadeCompat.java`).

### Fixed

* **Villager Breeding Cooldown HUD Display:** Moved breeding cooldown resolution in `TargetInfoHud.getAnimalStatusLines`
  from `Animal` to `AgeableMob` so Villager breeding cooldowns render properly in both singleplayer (via integrated
  server entity age) and multiplayer servers with Jade (`minecraft:mob_breeding`) (`TargetInfoHud.java`).
* **Inventory-to-Container Quick-Move Matching:** Copied the anchor `ItemStack` before iterating over slots in
  `InventorySortingHandler.quickMoveMatchingStacks` and aligned `matchesQuickMoveStack` component checks so
  Shift-clicking moves all matching stacks from player inventory to containers at once (`InventorySortingHandler.java`).

## v0.8.5-alpha

### Changed

* **Smart Shift-Click Routing in Player Inventory & Crafting Tables:** Routed Shift + Left-Click on regular items in the
  standalone player inventory (`InventoryMenu`) into the 2×2 crafting grid (`CraftingContainer`, slots 1–4), while
  equipping armor into empty armor slots first and moving already-equipped armor, enchanted books, and tools/weapons
  directly between the main inventory and hotbar in both `InventoryMenu` and `CraftingMenu`
  (`InventorySortingHandler.java`).
* **Tooltips While Carrying Items:** Enabled item, container preview, and inventory action button tooltips to remain
  visible even while holding an item on the cursor (`AbstractContainerScreenTooltipMixin.java`,
  `SlotWidgetTooltipMixin.java`, `InventorySortingHandler.java`, `AbstractContainerScreenSortingMixin.java`).
* **Enchantment-Aware Quick-Move Matching:** Updated Shift + Left-Click matching stack transfers so enchanted books
  (`STORED_ENCHANTMENTS`) and enchanted armor, tools, and weapons (`ENCHANTMENTS`) only move items with identical
  enchantments (`InventorySortingHandler.java`).

### Fixed

* **Hardcore & Tiered Health Gain Preview Sprites:** Updated `CustomHungerHud.renderHealthGainPreview` to render
  Hardcore hearts (`hardcore_full` / `hardcore_half`), custom `lock-core` heart sprites, active status-effect variants
  (Poison, Wither, Frozen), multi-tier overflow hearts (`> 20 HP`) across 20 HP tier boundaries, and dynamic
  `HudBarState.getExtraBarLift()` vertical positioning (`CustomHungerHud.java`).
* **Non-Interactive Container `+` Badges & Vanilla Bundle Drag/Sort Protection:** Restored `+` insertion badges on
  interactive containers (such as Bundles) when holding non-interactive containers like Chests or Barrels, preserved
  vanilla Bundle single-click interactions alongside immediate starting-slot LMB drag-insert and RMB drag-extract, and
  prevented inventory sorting from inserting items into Bundles or Easy Shulker Boxes containers
  (`ContainerTooltipRenderer.java`, `InventorySortingHandler.java`).
* **Anvil Button Placement & Output Shift-Click:** Moved inventory action buttons to the top-right header of `AnvilMenu`
  so they no longer overlap the enchantment XP cost text, prevented Shift-clicking workstation input slots from sweeping
  multiple inputs, and exempted `ResultSlot` from locked-slot quick-move blocking (`InventorySortingHandler.java`,
  `SlotLockingHandler.java`).

---

## v0.8.4-alpha

### Changed

* **Container Insertion `+` Badge Filtering:** Restricted container `+` slot badges to interactive containers (Bundles,
  plus Shulker Boxes and Ender Chests only when Easy Shulker Boxes is active), hid yellow `+` indicators when holding a
  container over non-matching inventory items while keeping yellow `+` badges when holding a compatible regular item
  over a container, and filtered out non-interactive containers (`ContainerTooltipRenderer.java`).

### Fixed

* **Bundle Scroll & Click/Drag Interaction (MC 26.4):** Merged `AbstractContainerScreenTooltipMixin.mouseScrolled` into
  `AbstractContainerScreenSortingMixin.mouseScrolled` to eliminate a Mixin method-overwrite conflict, prioritized Bundle
  scroll selection over inventory scroll transfers, resolved 26.4 `SlotWidget` hover lookups via
  `lockInventory$resolveCurrentHoveredSlot()`, and handled Bundle LMB/RMB slot clicks and deferred multi-slot drag
  activation directly in `InventorySortingHandler` (`AbstractContainerScreenSortingMixin.java`,
  `AbstractContainerScreenTooltipMixin.java`, `InventorySortingHandler.java`).

---

## v0.8.3-alpha

### Changed

* **Forced Multi-Module JAR Repackaging:** Added `outputs.upToDateWhen { false }` to `jar` and `copyJarsToOut` and wired
  root `jar` dependencies to all sub-module `jar` tasks so `lock-essentials` and every sub-module JAR always rebuild and
  update in `out/<version>/` (`build.gradle.kts`).
* **Features Overview Summary Cleanup:** Trimmed overly specific implementation details from Target Block/Entity
  Information, Inventory Sorting & Search, Mouse Tweaks, Melee Combat Assist, and Projectile Trajectory Arc so each
  bullet reads as a concise high-level summary (`README.md`).

### Fixed

* **Low Durability Warning Continuous Ringing:** Added `LAST_DURABILITY_ALERT_REMAINING` tracking alongside
  `LAST_DURABILITY_ALERT_PCT` so the `remaining <= 3` critical durability check compares raw durability points instead
  of comparing percentage values against durability points, preventing infinite per-tick chime loops on low-durability
  items (`NotificationWarningHud.java`).

---

## v0.8.2-alpha

### Changed

* **Independent Multi-Version Build Configuration:** Updated `targetLibsDir` to `layout.buildDirectory.dir("libs")` and
  removed `outputs.upToDateWhen { false }` from `copyJarsToOut` so Minecraft 26.3 and 26.4 builds compile into isolated
  directories and only copy modified JARs (`build.gradle.kts`).
* **Documentation & Controls Table:** Updated documentation for Minecraft 26.3 & 26.4 support, unified config/cache
  paths under `config/Lock's Configs/`, multi-version build tasks (`:26.3:build` and `:26.4:build`), and reformatted
  default keybinds into a table (`README.md`).

### Fixed

* **Tooltip Stratum Z-Order & Post-Screen Render:** Added `graphics.nextStratum()` calls so held-item HUD popups render
  above mod overlays like Immersive Hotbar, and added `ScreenTooltipMixin` (priority 1500) using
  `trackedHoveredSlot26_4` so enhanced container/item tooltips render after JEI and all screen widgets on Minecraft 26.4
  (`HeldItemTooltipHud.java`, `ContainerTooltipRenderer.java`, `AbstractContainerScreenTooltipMixin.java`,
  `ScreenTooltipMixin.java`, `lock-inventory.client.mixins.json`).

### Removed

* Removed obsolete `build-all.bat` script in favor of direct Stonecutter Gradle build tasks (`build-all.bat`).

---

## v0.8.1-alpha

### Changed

* **Unified Mod Config & Cache Directory:** Updated container and Ender Chest caches (`lock-hud-containers` and
  `lock-inventory-enderchest`) to store inside `config/Lock's Configs/` (`TargetInfoHud.java`,
  `ContainerTooltipRenderer.java`).
* **Consolidated Food Tooltip Row:** Merged the separate hunger drumstick row into the combined hunger and saturation
  row to eliminate redundant food icons (`ItemTooltipRenderer.java`).

### Fixed

* **3D Health Bar Occlusion & Depth Culling:** Switched `getXrayTextRenderType` to `RenderTypes.text` and entity header
  text to `Font.DisplayMode.NORMAL` so 3D health bars and text write depth, preventing clouds and water from bleeding
  through while hiding behind transparent blocks (`EntityHealthRenderer.java`).
* **Stonecutter 26.4 Quick-Craft Mixin Guard:** Wrapped `lockInventory$invokeGetHoveredSlot` and
  `quickCraftSlots.clear()` in `//? if <26.4` preprocessor blocks for clean 26.4 compilation
  (`AbstractContainerScreenSortingMixin.java`).
* **Target Info HUD 26.4 Portrait & Seated Placement:** Added `extractPortraitEntityFixedLook` for Minecraft 26.4 and
  detached vehicle references during portrait extraction so entities in boats or minecarts keep standard placement while
  tameable animals retain their seated pose (`TargetInfoHud.java`).
* **Inventory & Container Tooltip Z-Order (26.4):** Added `SlotWidgetTooltipMixin` and deferred
  `ContainerTooltipRenderer` to `AbstractContainerScreen.extractRenderState` TAIL with `nextStratum()` so custom
  tooltips render cleanly above all inventory and hotbar slots (`SlotWidgetTooltipMixin.java`,
  `AbstractContainerScreenTooltipMixin.java`, `ContainerTooltipRenderer.java`, `lock-inventory.client.mixins.json`).

### Removed

* Removed obsolete `LivingEntityRenderStateExt` and `EntityRenderStateMixin` and simplified vanilla nametag suppression
  (`LivingEntityRenderStateExt.java`, `EntityRenderStateMixin.java`, `EntityRendererMixin.java`,
  `lock-overlays.client.mixins.json`).

---

## v0.8.0-alpha

### Added

* **Multi-Version Stonecutter Port (MC 26.3 & 26.4):** Initialized the Stonecutter template repository and ported all
  five sub-modules (`core`, `hud`, `inventory`, `overlays`, `tweaks`) to support simultaneous Minecraft 26.3 and 26.4
  builds (`README.md`, `build.gradle.kts`, `gradle.properties`, `gradle-wrapper.jar`, `gradle-wrapper.properties`,
  `gradlew`, `gradlew.bat`, `settings.gradle.kts`, `stonecutter.gradle.kts`, `stonecutter.properties.toml`,
  `LockEssentialsClient.java`, `icon.png`, `fabric.mod.json`, `core/`, `hud/`, `inventory/`, `overlays/`, `tweaks/`).

### Removed

* Removed template placeholder files from the initial Stonecutter setup (`TemplateMod.java`, `ExampleMixin.java`,
  `src/main/resources/assets/template/`, `template.ct`, `template.mixins.json`).

---

## v0.7.1-alpha

### Added

* **Dynamic Minecraft Version Dependency:** Configured `allprojects` `processResources` to inject
  `~${minecraft_version}` into `fabric.mod.json` across the root project and all sub-modules (`build.gradle`,
  `fabric.mod.json`).
* **Expanded Jade Entity & Beehive Providers:** Added follow-up syncing for `zombie_villager`, `animal_owner`,
  `mob_breeding`, `mob_growth`, `next_entity_drop`, and `minecraft:beehive` / `jade:beehive` occupant counts
  (`JadeCompat.java`, `TargetInfoHud.java`).
* **Documentation:** Documented Shield Tweaks and added a Mod Compatibility section (`README.md`).

### Fixed

* **Jade v9 Wire Codec & Hotwire Compatibility:** Fixed `RequestEntityPayload` / `EntitySyncData` wire codec to match
  Jade v9, delegated encoding/decoding to static methods for Hotwire hot-reload compatibility, cleared expired entity
  effects immediately on empty payloads, and rendered active effects as formatted countdown text lines
  (`JadeCompat.java`, `TargetInfoHud.java`).

---

## v0.7.0-alpha

### Added

* **Jade Entity Potion Effects Sync:** Added Jade `request_entity` payload registration, handshake matching for
  `potion_effects`/`effects` providers, periodic entity data requests, and `applyJadeServerEntityData` decoding for
  `CompoundTag` and `ByteArrayTag` payloads (`JadeCompat.java`, `TargetInfoHud.java`).
* **Shield Tweaks & 3D Status Border:** Added configurable passive shield damage reduction, first-person offhand shield
  hiding when lowered, and a 3-state 3D shield rim overlay (Raised, Cooldown, Lowered) that preserves banner patterns
  and invalidates GUI item atlas caching on state/color changes (`LockTweaksClient.java`, `TweaksConfig.java`,
  `TweaksConfigScreen.java`, `PassiveShieldDamageMixin.java`, `PassiveShieldRenderMixin.java`,
  `ShieldBorderOverlayMixin.java`, `ShieldGuiCacheMixin.java`, `lock-tweaks.client.mixins.json`, `README.md`).

---

## v0.6.1-alpha

### Added

* **Damage Linger Duration & Melee Reach Hitbox:** Added configurable Damage Linger Duration slider (250ms–5000ms),
  Melee Reach Hostile Hitbox toggle, and shader Night Vision spoofing (`LivingEntityFullbrightMixin`) with automatic
  Iris shader detection (`OverlaysConfig.java`, `OverlaysConfigScreen.java`, `MeleeCombatAssistRenderer.java`,
  `TweaksConfig.java`, `TweaksConfigScreen.java`, `LockTweaksClient.java`, `LivingEntityFullbrightMixin.java`,
  `lock-tweaks.client.mixins.json`).
* **Hotwire Reload Guards & Hotbar Padlock Icons:** Added idempotent `initialized` guards and local
  `KeyMapping.Category` registrations across all 5 client initializers, and rendered locked slot padlock icons directly
  on the main HUD hotbar (`LockCoreClient.java`, `LockHudClient.java`, `LockInventoryClient.java`,
  `LockOverlaysClient.java`, `LockTweaksClient.java`, `SlotLockingHandler.java`).

### Changed

* **Melee Combat Assist Refactor:** Refactored Melee Dive Aim to Melee Combat Assist, restricted Breach Swap to active
  sword/mace holds with a Breach-enchanted Mace, and updated documentation (`MeleeDiveAimRenderer.java`,
  `MeleeCombatAssistRenderer.java`, `OverlaysConfig.java`, `OverlaysConfigScreen.java`, `LockOverlaysClient.java`,
  `README.md`).

### Fixed

* **Spear Charge & Overkill Lingering Fixes:** Prioritized post-hit lingering damage over live estimates on lethal
  overkill hits, standardized half-down `.5` record rounding, and fixed Elytra Spear kinetic charge detection
  (`MeleeCombatAssistRenderer.java`, `OverlaysConfig.java`, `ClientPacketListenerMixin.java`).
* **Jade Loot & Container Safeguards:** Added unpositioned Jade `item_storage` workstation stack splitting, nested Jade
  Loot flag detection, Waystone/warp GUI exclusion, Shulker/Bundle scroll-transfer blocking, and dynamic modded toolbelt
  tooltip capacity (`TargetInfoHud.java`, `InventorySortingHandler.java`, `ContainerTooltipRenderer.java`,
  `LightmapFullbrightMixin.java`).

---

## v0.6.0-alpha

### Added

* **Melee Dive & Smash Aim & Projectile Trajectory Arc:** Added predicted landing block face and target entity hitbox
  highlights, distance/lock-on crosshair brackets, Breach-swap sword toggle (`B`), sub-tick cooldown-accurate live
  smash/charge damage with outlined `CRIT` readouts, server-confirmed post-hit damage lingering, 5 separate personal
  damage records with Note Block alerts, and real-time 3D `ProjectileTrajectoryRenderer` (`MeleeDiveAimRenderer.java`,
  `ProjectileTrajectoryRenderer.java`, `OverlayRenderUtils.java`, `TrajectoryColor.java`, `TrajectoryStyle.java`,
  `ClientPacketListenerMixin.java`, `LockOverlaysClient.java`, `OverlaysConfig.java`, `OverlaysConfigScreen.java`,
  `lock-overlays.client.mixins.json`).
* **Inventory Sorting, Search, Mouse Tweaks & Slot Locking:** Added native container/player action buttons
  (`Sort A -> Z`, `Sort Z -> A`, `Move Matching`, `Move All`, `Drop All`), `Ctrl + F` container search bar,
  even-split/overflow pickup drags, quick-move drags, Bundle drag insertion/emptying, `Left Alt + LMB` slot locking
  (`SlotLockingHandler`), ground pickup suppression (`PickupSuppressionBridge`), and custom button/filter/slot sprites
  (`InventorySortingHandler.java`, `SlotLockingHandler.java`, `AbstractContainerScreenQuickCraftAccessor.java`,
  `AbstractContainerScreenSortingMixin.java`, `ClientPacketListenerMixin.java`, `LocalPlayerDropMixin.java`,
  `PickupSuppressionBridge.java`, `LockInventoryClient.java`, `InventoryConfig.java`, `InventoryConfigScreen.java`,
  `lock-inventory.client.mixins.json`, `inventory/src/main/resources/assets/lock-inventory/textures/gui/sprites/`).
* **Notification Sound Controls & Shared Helpers:** Added ring spacing (50ms–1000ms) and alert volume (0%–100%) sliders
  to Notification Warnings, moved `WarningSoundType` into `lock-core`, added whole-integer helpers to `NumberRenderer`,
  snapped `BaseConfigScreen` sliders rigidly to discrete steps, deduplicated Multishot tooltip entries, and expanded
  `ContainerTooltipRenderer` mod detection (`WarningSoundType.java`, `NumberRenderer.java`, `BaseConfigScreen.java`,
  `ItemTooltipRenderer.java`, `HudConfig.java`, `HudConfigScreen.java`, `NotificationWarningHud.java`,
  `PickupNotifierHud.java`, `SlotCyclerHandler.java`, `ContainerTooltipRenderer.java`, `README.md`).

---

## v0.5.1-alpha

### Changed

* **Enhanced Item Tooltips & Container Previews Extraction:** Extracted shared `ItemTooltipRenderer` into `lock-core`
  for identical inventory, held-item, and container selection popups, added Top Center horizontal and Bottom Center
  split-wing `EquipmentDurabilityHud` layouts, and added On-Hand `SlotCyclerHandler` durability readouts
  (`ItemTooltipRenderer.java`, `ScreenAnchor.java`, `EquipmentDurabilityHud.java`, `HeldItemTooltipHud.java`,
  `SlotCyclerHandler.java`, `ContainerTooltipRenderer.java`, `HudMixin.java`, `InventoryConfig.java`,
  `InventoryConfigScreen.java`, `README.md`).

### Fixed

* **Slot Cycler, Durability & Pickup Notifier Layout Polish:** Synchronized Slot Cycler on-hand durability formatting
  with Equipment Durability's display mode, refined Bottom Center wing spacing around ranged ammo and XP readouts, added
  corner-column overlap clearance above Slot Cyclers, hid durability/offhand overlays while GUIs are open, fixed
  double-counted offhand totems, and switched `PickupNotifierHud` to `ClientboundTakeItemEntityPacket` with entity-ID
  deduplication (`SlotCyclerHandler.java`, `EquipmentDurabilityHud.java`, `HudLayoutManager.java`,
  `PickupNotifierHud.java`, `ClientPacketListenerPickupMixin.java`, `lock-hud.client.mixins.json`).
* **Target Info Live Container Sync & Portrait Framing:** Extracted Shulker Box contents immediately upon placement,
  fixed `minecraft:item_storage` decoding, upgraded background container batch pre-syncing, grouped damageable gear by
  item type and enchantments, centered passenger and upside-down entity portraits, resolved Tall Seagrass icons,
  isolated GUI rendering from world/underwater fog (`GuiRendererFogMixin`), and preserved Ominous Bottle tooltip lines
  (`TargetInfoHud.java`, `JadeCompat.java`, `LockHudClient.java`, `GuiRendererFogMixin.java`,
  `ItemTooltipRenderer.java`, `lock-hud.client.mixins.json`).
* **3D Health Plates & Hostility Detection:** Moved 3D health plate rendering into `LevelRenderEvents.COLLECT_SUBMITS`
  with Freecam-aware transparent-block line-of-sight checks and updated neutral mob hostility detection so Iron Golems
  only register as hostile when angry at the player (`EntityHealthRenderer.java`, `EntityRendererMixin.java`,
  `LockOverlaysClient.java`, `RenderUtils.java`).

### Removed

* Removed `MIDDLE_CENTER` anchor option from `ScreenAnchor` (`ScreenAnchor.java`).

---

## v0.5.0-alpha

### Added

* **Hotbar, Offhand & Armor Auto Refill System:** Added `AutoRefillHandler` to replenish depleted or low-count hotbar
  and offhand slots from main inventory, replace low-durability armor/tools/weapons before breaking (Durability Points
  or `%`) with Curse of Binding and Loyalty protections, support Any-Food fallback refill priority, and filter via
  `namespace:item`, `#namespace:tag`, and `item[component=value]` blacklists (`AutoRefillHandler.java`,
  `LockInventoryClient.java`, `InventoryConfig.java`, `InventoryConfigScreen.java`, `README.md`).
* **Config UI Tag/NBT List Widget & Search Collapsing:** Added `TagListEntry` and `BlacklistChipEntry` rows with strict
  validation and scrollable autosuggest overlays, and enabled collapsing/expanding category headers while searching
  (`BaseConfigScreen.java`).
* **Fullbright Gamma/Night Vision Modes & 1-Block Light Scanning:** Added selectable Gamma vs. Night Vision Fullbright
  modes (preventing 3D item icon bleaching) and 1-block-high spider/small-mob spawn surface scanning
  (`TweaksConfig.java`, `TweaksConfigScreen.java`, `LightmapFullbrightMixin.java`, `LightLevelRenderer.java`,
  `README.md`).

---

## v0.4.1-alpha

### Added

* **Jade Live Cooking/Brewing Bars, Fluids & Pre-Sync Radius:** Added Double Chest 54-slot splitting, render-frame
  queries, live Furnace/Brewing Stand progress bars, 0–10 block container pre-sync radius slider, Show Liquids toggle,
  detached Freecam camera targeting, and smooth vertical Y-morphing (`JadeCompat.java`, `LockHudClient.java`,
  `TargetInfoHud.java`, `WorldInfoHud.java`, `HudConfig.java`, `HudConfigScreen.java`, `README.md`).

### Fixed

* **Shulker Box Hover Selection & Nested Popup Sizing:** Fixed Shulker Box hover popups to appear only after scrolling
  and tightened nested container popup sizing (`ContainerTooltipRenderer.java`).

---

## v0.4.0-alpha

### Added

* **Armor / Elytra Quickswap:** Added configurable toggle keybind (default `N`) to automatically equip your
  highest-ranked Elytra and start flight when pressing Jump mid-air, and re-equip your best Chestplate upon landing or
  entering liquid (`ElytraQuickswapHandler.java`, `LockInventoryClient.java`, `InventoryConfig.java`,
  `InventoryConfigScreen.java`, `README.md`).
* **Jade & Bookshelf Inspector Server Sync:** Added native `CustomPacketPayload` network bridges (`JadeCompat` and
  `BookshelfInspectorCompat`) so containers, Furnaces, Chiseled Bookshelves, Lecterns, and Wooden Shelves live-sync on
  multiplayer servers without requiring the client mods (`JadeCompat.java`, `BookshelfInspectorCompat.java`,
  `LockHudClient.java`, `TargetInfoHud.java`, `README.md`).
* **Freecam Mode:** Added toggleable Freecam (default `F4`) with 3D directional or horizontal-plane flight, scroll-wheel
  speed adjustment, optional interaction lock, auto-exit on taking damage, and Spectator-style HUD/hand hiding
  (`FreecamHandler.java`, `CameraFreecamMixin.java`, `FreecamInputFreezeMixin.java`, `FreecamInteractionMixin.java`,
  `FreecamPlayerControlMixin.java`, `GameRendererFreecamMixin.java`, `GuiFreecamHudMixin.java`,
  `MouseHandlerZoomMixin.java`, `TweaksConfig.java`, `TweaksConfigScreen.java`, `LockTweaksClient.java`,
  `lock-tweaks.client.mixins.json`, `README.md`).
* **Target Info HUD & Multiplayer Container Caching:** Added asynchronous per-server/per-world opened-container NBT
  caching, `"What could it be?"` loot indicators, 4-slot alloy smelter layouts, modded GUI slot capture, Trial
  Spawner/Spawner/Command Block/Pet/Mount/Villager/Item Frame/Painting/Creeper/TNT readouts, Easy Shulker Boxes
  selection sync, and async Ender Chest cache writes (`TargetInfoHud.java`, `ContainerTooltipRenderer.java`,
  `README.md`).

---

## v0.3.0-alpha

### Added

* **Whole Hotbar Cycling & Core Config Categories:** Added `Left Alt` 3-row pop-up preview, `Alt + Scroll` cycling,
  seamless cross-slot glide animations, separate collapsible General and Keybinds categories, reset confirmation popups,
  and EXP Level Style (Custom vs. Vanilla) (`SlotCyclerHandler.java`, `MouseHandlerMixin.java`,
  `LockInventoryClient.java`, `InventoryConfig.java`, `InventoryConfigScreen.java`, `BaseConfigScreen.java`,
  `CoreConfig.java`, `LockCoreClient.java`, `LockUnifiedConfigScreen.java`, `HudBarState.java`, `HudConfig.java`,
  `HudConfigScreen.java`, `HudMixin.java`, `LockHudClient.java`, `lock-inventory.client.mixins.json`, `fabric.mod.json`,
  `README.md`).
* **Target Block Info & Contents Preview:** Added configurable Block Contents Display modes, Chiseled Bookshelf 6-slot
  grids with hovered enchantment labels, exact small-GUI slot layouts (`<= 9` slots) with live fuel/cook/brew gauges,
  Large Chest stack merging, and Lectern/Jukebox/Pot/Redstone state readouts (`TargetInfoHud.java`,
  `BlockContentsDisplayMode.java`, `ChiseledBookshelfDisplayMode.java`, `HudConfig.java`, `HudConfigScreen.java`,
  `build.gradle`, `README.md`).
* **Boat Tweaks & Notification Audio:** Added Boat Hands Free, Boat Item View, and Boat View 360; added Note Block
  instrument pickers, 0–24 pitch sliders, and 0–3 ring count sliders with live previews and unified card scaling for
  `NotificationWarningHud` and `PickupNotifierHud` (`BoatItemInteractionsMixin.java`, `BoatView360Mixin.java`,
  `TweaksConfig.java`, `TweaksConfigScreen.java`, `WarningSoundType.java`, `NotificationWarningHud.java`,
  `PickupNotifierHud.java`, `HudLayoutManager.java`, `HudMixin.java`, `LocatorBarMixin.java`, `LockHudClient.java`,
  `lock-tweaks.client.mixins.json`, `README.md`).
* **Container Tooltip Previews & Extra Equipment Support:** Added 9-column beveled container-tinted grids and capacity
  fill bars for Shulker Boxes, Bundles, Ender Chests, and modded NBT containers, 64-slot scroll selection, persistent
  Ender Chest caching, universal extra equipment slot support (`ExtraEquipmentCompat` for Trinkets/Accessories/Curios),
  and `out/` JAR build outputs (`ContainerTooltipRenderer.java`, `AbstractContainerScreenTooltipMixin.java`,
  `ExtraEquipmentCompat.java`, `EquipmentDurabilityHud.java`, `HeldItemTooltipHud.java`, `HudLayoutManager.java`,
  `NotificationWarningHud.java`, `HudConfigScreen.java`, `InventoryConfig.java`, `InventoryConfigScreen.java`,
  `lock-inventory.client.mixins.json`, `build.gradle`, `README.md`).

### Removed

* Removed Reverse on Sneak from Slot Cycler (`SlotCyclerHandler.java`, `InventoryConfig.java`,
  `InventoryConfigScreen.java`).

---

## v0.2.1-alpha

### Changed

* **Documentation & Config Screen Polish:** Updated the Config Screen and `README.md` to reflect the new module names
  and features (`BaseConfigScreen.java`, `LockUnifiedConfigScreen.java`, `README.md`).

### Fixed

* **Compiler & Build Warnings Cleanup:** Resolved compiler and build warnings across core utilities, overlay renderers,
  and Gradle wrapper properties (`RenderUtils.java`, `EntityHealthRenderer.java`, `LightLevelRenderer.java`,
  `gradle-wrapper.properties`).
* **Mount Health Visual Fixes:** Fixed minor visual bugs related to Mount Health (`CustomMountHealthHud.java`,
  `EntityHealthRenderer.java`).

---

## v0.2.0-alpha

### Added

* **Multi-Module Architecture Restructuring:** Split the standalone Lock's HUD repository into the five-module
  `Lock's Essentials` architecture (`core`, `hud`, `inventory`, `overlays`, `tweaks`), introducing
  `LockEssentialsClient`, unified config screens (`BaseConfigScreen`, `LockUnifiedConfigScreen`), and world overlay
  renderers (`EntityHealthRenderer`, `LightLevelRenderer`, `RedstoneOverlayRenderer`) (`build.gradle`,
  `gradle.properties`, `settings.gradle`, `LockEssentialsClient.java`, `icon.png`, `fabric.mod.json`, `core/`, `hud/`,
  `inventory/`, `overlays/`, `tweaks/`).
* **Zoom, Fullbright & Slot Cycler:** Added configurable Zoom (`ZoomHandler`, `ZoomLevel`, `HudClearanceRegistry`),
  Fullbright (`LightmapFullbrightMixin`, `vehicle_half_mirrored.png`), and initial Slot Cycler (`SlotCyclerHandler`,
  `InventoryConfig`, `InventoryConfigScreen`) (`ZoomHandler.java`, `ZoomLevel.java`, `GameRendererZoomMixin.java`,
  `MouseHandlerZoomMixin.java`, `HudClearanceRegistry.java`, `LightmapFullbrightMixin.java`,
  `vehicle_half_mirrored.png`, `SlotCyclerHandler.java`, `InventoryConfig.java`, `InventoryConfigScreen.java`,
  `TweaksConfig.java`, `TweaksConfigScreen.java`, `LockTweaksClient.java`, `LockInventoryClient.java`,
  `lock-tweaks.client.mixins.json`, `README.md`).

### Removed

* Removed legacy single-module Lock's HUD entrypoints and mixin configs (`LockSHUDClient.java`, `HudConfigScreen.java`,
  `DurabilityWarningHud.java`, `lock-hud.mixins.json`).

---

## v0.1.2-alpha

### Changed

* **Held Item Tooltip & Custom Hunger HUD Updates:** Updated Held Item Tooltip HUD rendering and configuration options,
  refined Custom Hunger HUD behavior, and updated the build script and documentation (`HudConfig.java`,
  `HudConfigScreen.java`, `HeldItemTooltipHud.java`, `CustomHungerHud.java`, `build.gradle`, `README.md`).

---

## v0.1.1-alpha

### Changed

* **Codebase Cleanup:** Cleaned up HUD client classes, configs, and mixins across the original standalone `LockSHUD`
  repository (`LockSHUDClient.java`, `EntityPortraitConfig.java`, `EntityPortraitConfigScreen.java`, `HudAnchor.java`,
  `HudConfigScreen.java`, `CustomArmorHud.java`, `CustomHealthHud.java`, `CustomHungerHud.java`,
  `CustomMountHealthHud.java`, `DurabilityWarningHud.java`, `EquipmentDurabilityHud.java`, `HeldItemTooltipHud.java`,
  `HudLayoutManager.java`, `NumberRenderer.java`, `PaperdollHud.java`, `PickupNotifierHud.java`,
  `StatusEffectBarsHud.java`, `TargetInfoHud.java`, `WorldInfoHud.java`, `FoodDataMixin.java`, `HudMixin.java`,
  `LocatorBarMixin.java`, `fabric.mod.json`).

### Removed

* Removed obsolete `LockSHUD.java` entrypoint (`LockSHUD.java`).

---

## v0.1.0-alpha

### Added

* **Initial Lock's HUD Repository:** Initialized the original standalone `LockSHUD` mod repository with Gradle wrapper,
  custom HUD renderers (`CustomHealthHud`, `CustomArmorHud`, `CustomHungerHud`, `CustomMountHealthHud`,
  `DurabilityWarningHud`, `EquipmentDurabilityHud`, `HeldItemTooltipHud`, `PaperdollHud`, `PickupNotifierHud`,
  `StatusEffectBarsHud`, `TargetInfoHud`, `WorldInfoHud`), configuration screens, mixins, and GUI sprite assets
  (`README.md`, `build.gradle`, `gradle.properties`, `gradle-wrapper.jar`, `gradle-wrapper.properties`, `gradlew`,
  `gradlew.bat`, `settings.gradle`, `LockSHUDClient.java`, `LockSHUD.java`, `fabric.mod.json`, `lock-hud.mixins.json`,
  `lock-hud.client.mixins.json`, `src/client/java/com/lockjinns/client/access/`,
  `src/client/java/com/lockjinns/client/config/`, `src/client/java/com/lockjinns/client/hud/`,
  `src/client/java/com/lockjinns/client/mixin/`, `icon.png`, `src/main/resources/assets/lock-hud/textures/gui/`).
