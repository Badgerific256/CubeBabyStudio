# Protocol research and safety notes

## Primary implementation reference
CubeControl's hardware core: https://github.com/MrGariZack/cubecontrol
- MIT-licensed protocol packages and API
- USB MIDI / SysEx transport and framing
- preset, bank and IR helper functions
- confirmation-oriented CLI write protections

App reference: https://github.com/MrGariZack/cubecontrol-app (MIT)
Android companion uses Expo and a native USB-MIDI host bridge. We are building a native Android app, so transport integration may require a Kotlin implementation or an Android MIDI API bridge.

Secondary reference: https://github.com/F1LIP3/cubeBabyPresetsLive (MIT)

## Reverse-engineering notes
- Pedal operations are over USB-MIDI SysEx.
- Exact model/firmware memory layouts must be checked before writing.
- Some IR memory regions are persistent ROM slots and overwriting them may destroy factory IRs.
- The Cube Baby AC protocol documentation warns that memory addresses differ across family variants. Never apply AC-specific addresses to the standard Cube Baby without validation.

## Required safety policy
1. Detect and identify device/model before any write.
2. Read and save a full backup before editing or writing.
3. Display the target preset or IR slot and data preview.
4. Require fresh user confirmation for each persistent write.
5. Verify readback after write; if mismatch, stop and preserve logs.
6. Do not implement firmware flashing.
7. Never silently overwrite user presets or factory IRs.

## Development status
The initial app currently provides the UI shell and Android USB/MIDI discovery only. No preset or IR write path is active.
