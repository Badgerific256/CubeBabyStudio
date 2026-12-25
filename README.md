# CubeBabyStudio

An ad-free Android USB-OTG editor for the M-VAVE / CUVAVE Cube Baby guitar multi-effects pedal.

**Status: early development scaffold.** USB device discovery and app shell are being built first. Preset decoding/writing and IR transfer will be added only after protocol behavior is verified against real hardware.

## Goals
- Native Android UI, English-first, offline, no ads or tracking
- Read/edit A, B, C presets and manage local preset library
- Export/restore backups before hardware writes
- WAV cabinet IR import/conversion and controlled slot writing
- Clear USB-MIDI status, logs and error handling
- No firmware flashing functionality

## Safety
Writes to the pedal can overwrite presets or cabinet IR memory. The app is designed to back up before writing, show a preview, require a fresh confirmation, and read back/verify after writing. IR writes are not enabled until device/model and protocol validation are complete.

## Build APK on GitHub (phone-friendly)
Open **Actions → Android Debug APK → Run workflow**. Once it succeeds, download the artifact ZIP from that workflow run and extract the APK on your Android device.

## Project structure
- `app/` — Android application
- `.github/workflows/` — cloud build workflow
- `docs/PROTOCOL_NOTES.md` — protocol references and safety boundaries

## Open-source references
This project may adapt protocol ideas and code from:
- [CubeControl hardware core](https://github.com/MrGariZack/cubecontrol) — MIT
- [CubeControl app](https://github.com/MrGariZack/cubecontrol-app) — MIT
- [Cube Baby Presets Live](https://github.com/F1LIP3/cubeBabyPresetsLive) — MIT

Any copied/adapted code will retain required attribution and license notices. Other projects are research references only unless their license permits reuse. Not affiliated with M-VAVE or CUVAVE.

## Requirements
Android 8.0+ (USB MIDI support depends on the device), USB OTG adapter and Cube Baby pedal.
