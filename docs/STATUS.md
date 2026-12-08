# Plenty Maps: status

## Version

0.20.2 (beta), December 2026. Shared code: plenty-apps 807f0c0. Engine: CoMaps (submodule `engine`).

## What it does now

Offline maps on CoMaps with a Google Maps-like layout: search, directions, Explore / Saved / Menu, lists, tracks, Home and Work; places and lists sync with Plenty Connect and your other phone.

## In 0.20.2

- The map engine's own settings are a settings file (`plenty_maps_engine`, `PlentyEngineSettings.kt`): zoom buttons, keep screen on, show on lock screen, auto-download maps, 3D and 3D buildings, auto zoom, bookmark labels, transliteration, map language handling, power saving, map theme, mobile data, roads to avoid. So Export everything, Move, your other phone's sync and Reset all settings carry them.
- While the engine is down a value waits (`plenty_maps_engine_waiting`) and is applied as it finishes starting (`MwmApplication`). Search history and Google location: a file can only turn them off (`protect`).
- Not in it: map text size (the map has to be showing), where maps are saved (this phone's), the voice (the phone's voices), the three engine switches already in the Android-side file (auto reroute, speed limit, speed cameras).
- Screens: the check trusts the activity manager when window focus says the launcher (7c6abfd).

0.20.1: the server's reason for places and lists it didn't keep; `backup_location` phoneOnly; six screens variants; shared code 807f0c0.

## Work in progress (branch `p3-maps-0203`, for the next release)

- Leave and join again no longer doubles a place: your other phone's places stay on this phone as yours, and the first sync after joining again sent them as this phone's own before the pull showed they were that phone's. They are now remembered (`own_others_before_leaving`) until that first pull is done. To check: `household-p3-maps-0203-debug` and `-release` ("Leave and join again": this device 2 places, total 3).

## Held (waiting for Declan's go)

- Nothing.

## Known issues

- Engine settings that arrive from a file while the engine is down are applied at the next start of the map, not instantly.
- "Couldn't get back to the map" in the screens report (about 4 runs in 10, any size, back to 0.10.0) is the check losing track, not the app: the phone's window focus stays on the launcher while Plenty Maps is in front and answering taps. The check now asks the activity manager too, and the report lists each disagreement ("Where the window focus and the activity manager disagreed"). Watch the next full set: if it still says "Couldn't get back", read that section and the stacks.

## Click-test first

- Settings › Your data › Choose what to export: the map's settings are in the list; import them on a second phone (dark map, a road to avoid) and open the map.
- Reset all settings (Your data › On this phone): the dark map goes back to following the phone, no road is avoided.
- Settings › Plenty Connect after a sync with a full server: the place is named with the reason.
- Back out of Settings to the map.

## For the Plenty Connect chat

- Nothing.
