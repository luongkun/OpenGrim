# Module field-consistency repair

Date: 2026-11-08

## Result

- 49 modules changed.
- 1,157 `this.<originalField>` references remapped to the recovered readable
  field names.
- 0 duplicate fields introduced.
- Field mapping used the exact class entry from `grim-client-5.0.jar`
  (case-sensitive extraction) plus the recovered source field order and JVM type.

The source tree previously had a mix of renamed fields and body references to
the original obfuscated field names. This pass makes each method reference the
same field names declared by its class.

Examples:

- `ShieldStatus`: `this.N/k/g/o/v` -> `this.modeSetting/modeSetting2/colorSetting/...`
- `AimAssist`: already-consistent runtime fields left unchanged.
- `AutoDrain`, `KillAura`, `Backtrack`, `Nametags`, `Trails` and others cleaned.

## Limits

This fixes name consistency, not unresolved native logic. Decoder callsites,
`blockN` labels and unresolved native methods remain where present.
