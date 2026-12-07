# Visual test — Grim ClickGUI

Date: 2026-11-08 20:02 local

## Result

**PASS — the recovered client launched and the original ClientMenu opened.**

Evidence:

```text
[Recovery] Registered 165 original modules
[Recovery HUD] initialized=false editor=false widgets=21
[Recovery] Startup completion published; input blocked: false
[Step3 +55075ms] phase=gui, modules=165, hud_widgets=21,
                 settings=1876, gui_instances=58
[System] [CHAT] Saved screenshot as 2026-11-08_20.02.46.png
```

Screenshot:

- `reports/CLICKGUI_SCREENSHOT.png`
- source copy: `build/visual_run/screenshots/2026-11-08_20.02.46.png`

Visible UI:

- dark Grim-style ClickGUI
- FEATURES categories: Combat, Movement, Player, Visuals, Client
- OTHER: Configs, Hud
- Combat selected
- module cards with names and descriptions, including Trigger Bot, Auto Logout,
  Auto Shield Break, Hitbox, Kill Aura, Target Margin, Refill, Aim Assist,
  Backtrack, Attribute Swap, Auto Web, Auto Trap, Stun Web, Anti Bot, Critials,
  Spear Reach, Spear Dash, Spear Double Tap
- search icon, user/UID panel and version marker

The client is running as the recovered Grim payload, not a reconstructed UI
mock-up. The screenshot was captured from the live process via the game's F2
screenshot command.

Non-client errors in the log were Realms authentication and missing shared
asset objects; neither prevented startup or the GUI.
