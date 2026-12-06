# Plenty Maps: status

## Version

0.20.1 (beta), December 2026. Shared code: plenty-apps 807f0c0. Engine: CoMaps (submodule `engine`).

## What it does now

Offline maps on CoMaps with a Google Maps-like layout: search, directions, Explore / Saved / Menu, lists, tracks, Home and Work; places and lists sync with Plenty Connect and your other phone.

## In 0.20.1

- The server's reason, by name, for places and lists it didn't keep (view-only refusals stay quiet: the server's copy comes back).
- The engine's backup folder (`backup_location`) is `phoneOnly`.
- Screens: all six variants (dim dark added to `tools/plenty/screens.py`); runs on p3-* branches.
- Shared code 807f0c0.

## Held (waiting for Declan's go)

- Nothing.

## Known issues

- The map engine keeps most of its own settings (dark map, voice, text size) in its own native config, not in settings files.
- "Couldn't get back to the map" was seen in 4 screen sizes in 0.20.0: watch the screens reports.

## Click-test first

- Settings › Plenty Connect after a sync with a full server: the place is named with the reason.
- Back out of Settings to the map.

## For the Plenty Connect chat

- Nothing.
