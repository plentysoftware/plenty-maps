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
- "Couldn't get back to the map" in the screens report (about 4 runs in 10, any size, back to 0.10.0) is the check losing track, not the app: the phone's window focus stays on the launcher while Plenty Maps is in front and answering taps. The check now asks the activity manager too, and the report lists each disagreement ("Where the window focus and the activity manager disagreed"). Watch the next full set: if it still says "Couldn't get back", read that section and the stacks.

## Click-test first

- Settings › Plenty Connect after a sync with a full server: the place is named with the reason.
- Back out of Settings to the map.

## For the Plenty Connect chat

- Nothing.
