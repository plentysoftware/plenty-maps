Plenty Maps 0.20.0 is a beta, like every Plenty app at this version: it works and people use it every day, but expect the odd rough edge.

## New

- **Sync with your other phone.** Settings › Plenty Connect › Other ways to sync. Scan a code once and your lists, saved places, tracks, and Home and Work stay the same on both phones, straight from phone to phone over your Wi-Fi, encrypted, with no server. Or keep them in step through a folder you pick (locked with your backup password). Downloaded maps aren't sent: each phone keeps its own.
- **Your two phones show each other's places** when both are on your household's Plenty Connect. A change on one reaches the other, and the server keeps one copy of each place.
- **Settings look and work like every other Plenty app**, in the same order: Plenty Connect, Your data, Backups and the recycle bin, then Maps' own settings, Notifications, Permissions, the look, Privacy and security, and Help. The map engine's technical settings (your own map server, logs, map links) are now under **Advanced**.
- **Permissions** has its own page: what each one is for, whether it's allowed, and a tap to change it.
- **Send feedback** lets you email us (no account needed) or report it on GitHub.
- **Your data** is one page: choose what to export or import, move everything to a new phone, and Maps' own "Saved places" (import, export all, restore from a backup).
- Your settings, including where each list is kept and who it's shared with, now go to a new phone with Move to a new phone and settings files.
- Every popup, picker and menu has the same Plenty look as the other apps. The first screen's main button is now **Start fresh**.

## Fixed

- Switching a list to **This phone only** while joined to Plenty Connect could take its places off the phone at the next sync. It no longer does.
- A place deleted on your other phone or by someone you share a list with now goes to the recycle bin here, where you can bring it back.
- Your own map download server must be https, or plain http only to an address on your own network (checked when you save it). An older plain http address to the internet is cleared.
- Android's "App settings" link now opens Plenty's settings, and other apps can no longer open the map engine's old settings screens.
- File names and paths are no longer written to the app's log when bringing in a backup fails.
- Screen readers say what the Home and Work buttons do, and that holding one changes it.

## Before you update

Update your Plenty Connect server to 0.20.0 as well, for the newest sync and sharing features. Phones that joined Plenty Connect before version 0.2.0 need to join again (the app says so).
