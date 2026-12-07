# Grim Client 5.0 - Hook / Mixin Sources

Readable reference source for every class under `recovery-bundle/hooks/**` in
`grim-client-5.0.jar`.

## Result

| Metric | Count |
|---|---:|
| Bundled hook classes | 97 |
| Source files produced | 97 |
| Paths and class names matched to the original index | 97 |
| `ok` | 94 |
| `ok-warning` | 3 |
| Named mixin handler methods | 231 |
| Classes containing named handlers | 39 |
| Native declarations preserved | 6 (all in `a/fR`) |

Package distribution:

| Root package | Classes |
|---|---:|
| `net.minecraft` | 84 |
| `com.mojang` (Blaze3D) | 9 |
| `a` (Grim runtime support) | 4 |

Every file keeps its original binary package path and class name, including
nested classes such as `DeltaTracker$Timer`, `FeatureRenderDispatcher$PreparedFrame`,
`ItemStackRenderState$LayerRenderState`, `UnconfiguredPipelineHandler$Inbound`
and `RegistryLoadTask$PendingRegistration`.

## Header format

Each file starts with a short header:

```
Original class : net.minecraft.world.entity.LivingEntity
Original path  : recovery-bundle/hooks/net/minecraft/world/entity/LivingEntity.java
Kind           : Minecraft hook class
Hook surface   : 31 named handler(s), 1 Li bridge call(s), 5 callback object(s), 0 native method(s)
Mixin sources  : Fabric API (...)
Role           : ...
```

`Hook surface` counts:

- named `handler$...`, `wrapOperation$...`, `redirect$...` and
  `modifyExpressionValue$...` methods;
- calls into the Grim static bridge `Li.*`;
- Grim cancellable-callback objects (`new b(...)`);
- `native` declarations.

Named hook methods also carry a one-line source comment, for example:

```java
// Fabric API (entity-events-v1) handler: beforeDamage.
```

## Cleanup performed

- Removed CFR banners, `Unable to fully structure code` notes, all `** GOTO`
  lines and labels, and inline `/* !! */` / `/* synthetic */` markers. Terminal
  jumps were folded to direct returns; the remaining flattened branches were
  reconstructed as ordinary Java blocks.
- Removed unused, duplicate and same-package imports.
- Removed the DES string/number decoder static initializers and their private
  crypto/reflection helpers from the four `a/*` support classes.
- Neutralized XOR decoder-key locals in the support classes to `0L`.
- Replaced missing anonymous inner-class decompiler notes with
  `/* anonymous class omitted from the recovery bundle */`.
- Preserved every non-decoder field and method signature, all hook bodies, and
  the exact JVM member names. Decoder fields/helpers were the only intentional
  removals. No hook logic in the Minecraft/Blaze3D classes was invented or
  replaced; support-class control flow was reconstructed only where the
  flattened form was unambiguous.

The large Minecraft and Blaze3D files are merged runtime classes: Fabric API
and Sodium handler methods are already folded into the vanilla method bodies.
Their original class bodies, imports, fields and methods are retained.

## The four `a/*` support classes

These are not Mixin classes. They are the obfuscated Grim runtime support
classes that happened to be bundled with the hooks.

| Class | Role | Status |
|---|---|---|
| `a/fR` | Native module-state bridge | `ok` |
| `a/QO` | `@EventHandler` registry and event dispatch bus | `ok-warning` |
| `a/La` | Render-target / texture / window access bridge | `ok-warning` |
| `a/Li` | Static hook bridge for rendering, combat, world and GUI helpers | `ok-warning` |

For `a/La`, `a/Li` and `a/QO` the decoder initializer, decoder fields and
private decoder helpers have been removed. The remaining bodies are the
control-flow-flattened bytecode recovered by CFR, with decoder key material
neutralized. They still contain opaque calls such as `Li.a(...)`, `Li.c(...)`
and `QO.a(...)`; those calls are the original decoder call sites and are left
in place rather than guessed at.

`a/Li` had its flattened branch targets reconstructed: terminal jumps were
folded into direct returns, and the `Z`/`e` render guards and piercing-attack
helpers were restructured to ordinary `if` blocks. Other untouched helpers
still use CFR block labels and try/catch scaffolding. `a/QO` keeps its
reflective method lookup and method-handle dispatch because that is the
functional event bus, not decoder scaffolding.

`a/fR` is fully cleaned: the `native.Loader.initClass` bootstrapper and its
private decoder natives are gone, and the six public native entry points are
marked `// Native method: implemented in native-core.dll`.

## Warnings and limitations

- `a/La`, `a/Li` and `a/QO` are `ok-warning` for the reasons above.
- Hook method names contain `-` (for example
  `handler$zmg000$fabric-permission-api-v1$createPermissionContext`). Those
  names come directly from the JVM and are not legal Java identifiers. The
  tree is reference material and is not intended to compile as-is.
- Anonymous inner classes are separate class files and were not part of the
  hook bundle. Where CFR referenced one, a short recovery note is left in the
  expression.
- `net/minecraft/network/Connection.java` contains vanilla `Cipher` pipeline
  code (`setEncryptionKey`), not decoder scaffolding.
- `LambdaMetafactory` references in a few files are MixinExtras /
  invokedynamic bridge residue or functional support-class dispatch, not
  string decryption.

## Index

`index.csv` columns:

| Column | Meaning |
|---|---|
| `path` | source path relative to this directory |
| `class` | binary class name |
| `size` | source file size in bytes |
| `status` | `ok` or `ok-warning` |
| `kind` | `hook` or `support` |
| `hooks` | named mixin handler methods |
| `native` | native method declarations |
| `notes` | short status note |

The 97 `path` / `class` pairs are an exact match for the original
`source_hooks/index.csv` inventory. No Minecraft process was launched while
producing this tree.

