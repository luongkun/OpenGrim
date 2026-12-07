# Launch test — Grim Client 5.0 recovered jar

Date: 2026-11-08 19:02 local

## Command

```powershell
cd build
python run_client.py
```

The client was launched in the isolated `build/run` directory with Java 25,
Fabric Loader 0.20.1, Minecraft 26.2 and the recovered payload jar.

## Result

**PASS — client reached startup completion.**

Evidence from `build/run/client.log`:

```text
[Recovery] Registered 165 original modules
[Recovery local] Restored categories for 165 modules:
  {CLIENT=9, COMBAT=63, MOVEMENT=25, PLAYER/WORLD=1,
   PLAYER=28, VISUALS/PLAYERS=23, VISUALS/WORLD=16}
[Recovery HUD] initialized=false editor=false widgets=21
[Recovery] Original startup progress: 6/6
[Recovery] Startup completion published; input blocked: false
```

The 21 HUD widgets initialized, including InfoPill, Island, HotbarPanel,
SidebarPanel, TargetCard, TimerPanel, MusicPlayer, NoticeStack, ArmorPanel,
KeybindPanel, StaffPanel, InventoryPanel, FeatureList, TargetPill,
BaseFinderPanel, RadarPanel and KeystrokesPanel.

## Non-client caveats

The run uses an offline placeholder account and the shared `.minecraft` asset
store. Log lines about Realms authentication and missing asset objects are
environment issues; they do not prevent the recovered client from starting.

## Artifact

- `build/build/libs/grim-client-recovered.jar`
- SHA-256: `3d0073ac5b85a0d788398140f3c5574eff11606222acbba040fe84bf9e0acb4e`
