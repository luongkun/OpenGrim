# Grim Client 5.0 — recovered clean source

Kuzi-style readable reference for the recovered Grim client.

## Coverage

- **165 modules** in `modules/`
  - CLIENT 9
  - COMBAT 63
  - MOVEMENT 25
  - PLAYER 29 (28 normal + 1 PLAYER/WORLD)
  - VISUALS 39
- **21 HUD widgets** in `hud/`
- **46 GUI / ClientMenu classes** in `gui/`
- **97 hook/Mixin classes** in `hooks/`
- **911 native classes / 20,749 native methods** in `native_map/`
- **911 lifted native class references** in `native_lift/`
- **Runtime metadata** in `runtime/` (1,876 settings, 5,360 options)
- **Evidence reports** in `reports/`

## Native notes

Grim’s Java layer is largely a stub surface over J2CC native-core.
Every surviving native declaration is annotated with its native-core address
where the map provides one. Bodies implemented in native-core are marked
`native`; they were not replaced with invented Java.

The runnable jar is built from the recovered payload. The clean sources are
the readable reference tree.

## Build

See `build/README.md`.

```powershell
cd build
.\gradlew.bat clean build
```

Output:

```text
build\libs\grim-client-recovered.jar
```
