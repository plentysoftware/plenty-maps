# How Plenty Maps syncs

This is for anyone curious, and for building a compatible app later (such as the planned iPhone and iPad version).
Plenty Maps keeps your saved places in step three ways. Downloaded map regions are never sent by any of them: each
phone downloads its own (or gets them from a Plenty Connect server that keeps them).

## The records

The same records go to Plenty Connect and to your other phone (`app/src/main/java/org/plentysoftware/maps/`):

| Collection | Record | Fields |
|---|---|---|
| `places` | a list | `kind: "list"`, `name` |
| `places` | a saved place | `name`, `list`, `listId` (its list's record), `lat`, `lon`, `notes`, `color` (CoMaps' colour number) |
| `places` | Home, Work (your other phone only) | `kind: "home"` or `"work"`, `name`, `lat`, `lon` |
| `tracks` | a track (your other phone only) | `name`, `list`, `listId`, `color` (ARGB), `description`, `file: {hash, size}` |

A place's own id is worked out from what it is: the first 12 bytes of SHA-256 of its list, its spot (6 decimals) and
its name, in hex. A list's is `L` and the same of its name. So the same place on two phones has the same id. A track's
id is `T` and the hash of its points file (below), so renaming or recolouring a track keeps its id.

A track's points go as a file: the line `plenty-track 1`, then `lat,lon,altitude,time` a line (7 decimals; metres;
seconds since 1970 or 0), with an empty line between the parts of a track that has gaps. The other phone makes the
track again from it (two small calls added to CoMaps' engine at build time by `tools/plenty/apply_engine.py`).

## Plenty Connect

Each list on your account (or shared with the household or some people) is a record `<device>.<id>` on your
household's server, with its places (`PlentyMapsSync.kt`). Lists shared with you come back as lists named after whose
they are ("Fishing spots · Sam"); you can change their places if you can edit them.

Two phones on one account show each other's places. A place has one record on the server, sent by the phone that had
it first. The other phone shows it, and a change or delete made there goes to that record (the last change wins).
When both phones already had the same place, the one whose record id is smaller keeps sending it and the other stops,
so the server never has two copies. A reinstall moves its records to its new name; the other phone keeps the places.

## Sync with your other phone, and through a folder

Settings › Plenty Connect › Other ways to sync, from the shared code every Plenty app uses (`plenty-apps`,
`org.plentysoftware.sync`): the two phones pair once by scanning a QR code and checking a six-digit code, then sync
over your Wi-Fi, encrypted end to end, with no server. Or each phone writes an encrypted file into a folder you pick
(a cloud folder, a USB stick). The last change wins; deletes go to the recycle bin (a place only renamed on the other
phone isn't put there). Lists kept on **This phone only**, and lists shared with you by someone else, never go.

`PlentyMapsPhoneSync.kt` is Plenty Maps' side of it: what's here, saving what came, and tracks' points files.
