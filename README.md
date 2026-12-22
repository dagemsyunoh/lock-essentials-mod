# Lock's Essentials (`lock-essentials`)

A modular, client-side quality-of-life suite for **Minecraft 26.3 & 26.4 (Fabric)** combining a customizable HUD
overhaul, 3D
world overlays, camera zoom and fullbright tweaks, inventory sorting, slot locking, mouse tweaks, hotbar/inventory slot
cycling, Armor/Elytra quickswapping, and a unified in-game configuration menu into a single bundled mod.

---

## Included Modules

All module configurations and local caches are stored inside `config/Lock's Configs/`.

| Module               | ID               | Status | Config & Cache File(s)                                                                                    |
|:---------------------|:-----------------|:-------|:----------------------------------------------------------------------------------------------------------|
| **Lock's Core**      | `lock-core`      | Active | `lock-core.json`                                                                                          |
| **Lock's HUD**       | `lock-hud`       | Active | `lock-hud.json`<br>`lock-hud-portraits.json`<br>`lock-hud-portrait-groups.json`<br>`lock-hud-containers/` |
| **Lock's Inventory** | `lock-inventory` | Active | `lock-inventory.json`<br>`lock-inventory-enderchest/`                                                     |
| **Lock's Overlays**  | `lock-overlays`  | Active | `lock-overlays.json`                                                                                      |
| **Lock's Tweaks**    | `lock-tweaks`    | Active | `lock-tweaks.json`                                                                                        |

---

## Features Overview

### Lock's Core (`lock-core`)

* **Unified Settings Menu:** Collapsible configuration screen with real-time search, global and per-module reset
  controls, inactive sub-option visibility modes, and automatic HUD anchor spacing.
* **Keybind Management:** Centralized hotkey configuration across all installed modules.

### Lock's HUD (`lock-hud`)

All HUD elements support customizable scaling, screen anchors, X/Y offsets, and automatic collision-free stacking:

* **Armor & Toughness:** Tiered single-row armor and toughness shields with material coloring, overflow badges, and
  numeric values.
* **Bedrock Paperdoll:** Live 3D player model widget with action-only visibility (sprinting, sneaking, swimming,
  gliding).
* **Equipment & Durability:** Live durability, ammo, and totem tracker for armor, held items, and modded equipment slots
  with configurable display modes and color-coded status.
* **Experience & Locator Bar:** Persistent XP bar and level display with player-head waypoint icons and freezing/burning
  hazard outlines.
* **Health Points:** Tiered single-row health hearts with overflow multipliers, absorption overlays, status-effect heart
  coloring, and numeric HP readouts.
* **Held Item Tooltip:** Hotbar item popups with container icon grids, capacity fill bars, and combined
  hunger/saturation
  and effect summaries.
* **Hunger & Saturation:** Custom hunger bar with saturation overlays, held food restoration previews, and numeric
  readouts.
* **Item Pickup Notifier:** Compact HUD feed of recently collected items with duplicate count stacking.
* **Mount Health:** Custom right-to-left mount hearts supporting single-row stacking or multi-row display with numeric
  HP readouts.
* **Notification Warnings:** Configurable low-durability and full-inventory alerts with customizable Note Block chimes.
* **Status Effects:** Active status effect cards featuring shrinking timer bars, `MM:SS` countdowns, or both.
* **Target Block/Entity Information:** Jade-style block, container, machine, and entity inspection with live 3D entity
  portraits (maintaining consistent placement even when riding boats or minecarts), container slot previews, loot-chest
  indicators, and multiplayer server protocol sync (**Jade** & **Bookshelf Inspector**) backed by local container
  caching.
* **World Info Panel:** Displays block coordinates, biome, cardinal direction, world day counter, and 24-hour clock.

### Lock's Inventory (`lock-inventory`)

* **Armor / Elytra Quickswap (`N` / Mid-Air `Space`):** Press **Jump** while airborne to automatically equip your best
  **Elytra** and glide, then re-equip your best **Chestplate** upon landing or entering liquid.
* **Auto Refill:** Replenishes depleted hotbar/offhand items from your inventory, swaps low-durability tools and armor
  before breaking, and supports food fallback and a searchable blacklist.
* **Inventory Sorting & Search (`Middle Click` / `Ctrl + F`):** Native-styled action buttons and hotkeys to sort
  containers or player inventory (`A -> Z` / `Z -> A`), move matching/all items, or drop unlocked items, paired with a
  real-time container search bar.
* **Mouse Tweaks:** Smart LMB even-split distribution and full-stack pickup drags, `Ctrl`/`Shift` quick-move drags,
  scroll-wheel single-item transfers, and Bundle drag insertion/emptying.
* **Slot Cycler (`J` / `K` / `Left Alt`):** Rotates items between inventory columns and your hotbar with smooth
  animations, single-slot or full-hotbar cycling, an expandable 3-row preview, and a side HUD indicator.
* **Slot Locking (`Left Alt + LMB`):** Locks player inventory and hotbar slots with customizable highlights, padlock
  icons (in GUIs and on the hotbar HUD), memorized item templates, and pickup protection against sorting, quick-moving,
  and dropping.
* **Tooltip Previews:** Enhanced item tooltips with combined hunger/saturation and heart stats alongside interactive
  9-column grid previews for Shulker Boxes, Bundles, Ender Chests, toolbelts, and custom NBT containers.

### Lock's Overlays (`lock-overlays`)

* **Floating Entity Health Bars:** 3D world-space entity nameplates with segmented bars or hearts, hostility coloring,
  armor readouts, and line-of-sight checks.
* **Light Level Overlay (`F6`):** Spawn-risk surface indicators (Numbers, Crosses, or Carpet tiles) with auto-show on
  light sources and safe-block filtering.
* **Melee Combat Assist:** Dive and charge landing highlights, hostile melee reach hitboxes, crosshair aim brackets,
  **Breach Swap Mode** (`P`, supporting Swords and Axes with a Breach Mace in your offhand/hotbar), live smash/charge
  damage readouts, and personal damage records with Note Block alerts.
* **Projectile Trajectory Arc:** Real-time 3D flight path and impact/blast-radius prediction for bows, crossbows
  (including Multishot), tridents, throwables, and fishing rods.
* **Redstone Overlay (`F7`):** 3D power levels, repeater delays, lock states, and directional arrows on redstone
  components with auto-show when holding redstone items.

### Lock's Tweaks (`lock-tweaks`)

* **Boat Tweaks:** Client-side boat enhancements allowing hands-free actions/interactions, visible held items while
  rowing, and 360-degree horizontal camera rotation.
* **Camera Zoom (`Z`):** Smooth camera zoom with `x2`–`x16` presets, `X`/`C` and scroll-wheel magnification controls,
  and an optional HUD multiplier badge.
* **Freecam (`F4`):** Smooth 3D or horizontal free-flight camera with speed controls, clean Spectator-style HUD, and
  automatic exit on taking damage.
* **Fullbright (`V`):** Cave and night brightness boost with selectable **Gamma** (`100%–1500%`) and **Night Vision**
  modes, including automatic Night Vision enforcement when shaders are active.
* **Shield Tweaks:** Hides unraised offhand shields to keep your first-person view clear, configures passive shield
  damage negation (`0%–100%`), and tints the 3D shield border with customizable colors for **Raised**, **Cooldown**, and
  **Lowered** states.

---

## Mod Compatibility

* **Jade** *(by Snownee)*: Syncs server-side block data, container contents, machine info, and living entity potion
  effects into **Target Block/Entity Information** (`lock-hud`).
* **Bookshelf Inspector** *(by lukasabbe)*: Syncs individual Chiseled Bookshelf slot contents when looking at
  bookshelves on multiplayer servers (`lock-hud`).
* **Easy Shulker Boxes** *(by Fuzs)*: Compatible with inventory Shulker Box and container interactions alongside
  **Tooltip Previews** (`lock-inventory`).
* **Passive Shield** *(by Serilum)*: Compatible with passive offhand shield hiding and idle damage mitigation
  alongside **Shield Tweaks** (`lock-tweaks`).
* **Iris Shaders** *(by coderbot & IMS212)*: Detects active shader packs via the Iris API so **Fullbright**
  automatically switches to Night Vision mode when shaders are enabled (`lock-tweaks`).
* **Mod Menu** *(by Prospector & TerraformersMC)*: Provides direct access to the **Unified Settings Menu** from the
  in-game mods list (`lock-core`).

> **Note on Hotwire Mod Reloading:** If you use **Hotwire** to hot-reload mod updates while the game is running and
> encounter crashes, server disconnects (such as packet codec mismatches), or broken features, please perform a full
> game restart first—and **report an issue** with your log so compatibility can be improved.

---

## Configuration & Controls

* **Open Unified Settings:** Press `H` (or your configured **Open Settings Key**) in-game or via **Mod Menu**.

| Module               | Default Keybind(s)         | Action                                  |
|:---------------------|:---------------------------|:----------------------------------------|
| **Lock's Core**      | `H`                        | Open Unified Settings Menu              |
| **Lock's Inventory** | `J` / `K`                  | Cycle Hotbar Slot Down / Up             |
|                      | `Left Alt`                 | Whole Hotbar Cycle / Slot Lock Modifier |
|                      | `N`                        | Toggle Armor / Elytra Quickswap         |
|                      | `Middle Click`             | Sort Container or Player Inventory      |
|                      | `Ctrl + F`                 | Search Container                        |
|                      | `Left Ctrl` / `Left Shift` | Quick-Move Drag Modifiers               |
| **Lock's Overlays**  | `F6`                       | Toggle Light Level Overlay              |
|                      | `F7`                       | Toggle Redstone Overlay                 |
|                      | `P`                        | Toggle Breach Swap Mode                 |
| **Lock's Tweaks**    | `F4`                       | Toggle Freecam                          |
|                      | `V`                        | Toggle Fullbright                       |
|                      | `Z`                        | Hold to Zoom                            |
|                      | `X` / `C`                  | Zoom Out / Zoom In                      |

---

## Requirements & Building

* **Minecraft:** `26.3` & `26.4` | **Mod Loader:** Fabric Loader (`>=0.20.1`) | **Java:** `25`
* **Build from Source:** Run `./gradlew :26.3:build` or `./gradlew :26.4:build` (or `./gradlew :26.3:build :26.4:build`
  to build both) to generate the bundled JAR and individual module JARs in `out/26.3/` and `out/26.4/`.
