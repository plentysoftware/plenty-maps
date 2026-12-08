# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.3
- screen: sideways, 2400x1080

## First start
- tapped “Let's start”
- tapped “I agree, carry on”
- tapped “Start fresh”
- tapped “Not now”
- tapped “Download”
Waiting for the world map…

## Screens
- search: opened
- saved: opened
- menu: opened
- settings: 6 rows
  - Search settings
  - Plenty Connect
  - Sharing lists
  - Other ways to sync
  - Your data
  - Recycle bin
  - Map look

## Inside Settings pages
- Navigation
  - Roads to avoid, None
  - Voice instructions, On
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone
  - Font size for map labels, Normal
  - Map language, Auto
  - Alternative map languages, Prefer and only use where native
- Offline maps and storage
  - Update maps by themselves, Off
  - Mobile internet, Always ask
  - Save maps to, Internal shared storage
- Map privacy
- Advanced
  - Custom map server, CoMaps
  - Automatically open third-party links (opens com.google.android.apps.nexuslauncher)
- Your data
  - Choose what to export
  - Choose what to import (opens com.google.android.apps.nexuslauncher)
  - Move to a new phone
  - Import saved places
  - Export all saved places
  - Restore from a backup
- Other ways to sync
  - Sync with your other phone, Off
  - Sync through a folder, Off
- Notifications
  - Notification settings
- Permissions
  - Notifications, Allowed
  - Camera, Allowed
  - Location, Allowed
  - App permissions
- Format
  - Units, Metric
  - Temperature, Region default: Fahrenheit (°F)
  - Currency, Region default: US Dollar (USD)
  - Date format, Region default: 12/08/2026
  - Time format, Region default: 12-hour
- About
  - Privacy policy
  - About CoMaps
  - Version, 0.20.3 (3003)
  - About Version
  - Made by, Plenty Software
  - Licence, GPL-3.0
  - What's new

## More screens (light)
- search: History, Contacts and the categories under it
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contacts and the categories under it
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## Every button on the map

- Search Plenty Maps: changes the screen
- Map styles and layers: no visible change
- Zoom in: no visible change
- Zoom out: no visible change
- My Position: no visible change
- Home, Tap to set: changes the screen
- Work, Tap to set: changes the screen
- Saved: changes the screen
- Menu: changes the screen

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
      topResumedActivity=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{6b25563 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{6b25563 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{6b25563 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{6b25563 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{6b25563 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
```
## Where the window focus and the activity manager disagreed
```
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{fde9db9 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/app.organicmaps.MwmActivity
mCurrentFocus=Window{fde9db9 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{fde9db9 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{7820ebb u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
```
## Activity manager (Plenty Maps)
```
.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:20:16.313   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s320ms
12-08 10:20:34.654   522  2428 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 24658
12-08 10:20:34.655   522  2428 I ActivityManager: Killing 24328:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 24658
12-08 10:20:34.740   522  2408 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:20:34.756   522   553 I ActivityManager: Start proc 24666:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 10:20:35.223   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +509ms
12-08 10:20:35.578   522  2408 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:20:35.666   522  2408 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:20:36.912   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s330ms
12-08 10:20:53.771   522  2382 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 24839
12-08 10:20:53.772   522  2382 I ActivityManager: Killing 24666:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 24839
12-08 10:20:53.824   522  2327 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:20:53.854   522   553 I ActivityManager: Start proc 24847:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 10:20:54.325   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +504ms
12-08 10:20:54.673   522  1673 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:20:54.770   522  1673 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:20:55.972   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s299ms
12-08 10:21:12.524   522   595 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:21:12.959   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +438ms
12-08 10:21:12.960   522   952 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:13.022   522   952 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:14.131   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s167ms
12-08 10:21:17.629   522  2384 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:18.989   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s369ms
12-08 10:21:30.600   522  2190 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 25184
12-08 10:21:30.602   522  2190 I ActivityManager: Killing 24847:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 25184
12-08 10:21:30.659   522  1673 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:21:30.743   522   553 I ActivityManager: Start proc 25193:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 10:21:31.321   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +656ms
12-08 10:21:31.678   522  2190 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:31.821   522  2368 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:33.097   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s394ms
12-08 10:21:49.317   522  2190 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 25366
12-08 10:21:49.319   522  2190 I ActivityManager: Killing 25193:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 25366
12-08 10:21:49.372   522  2134 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:21:49.391   522   553 I ActivityManager: Start proc 25374:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 10:21:49.828   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +463ms
12-08 10:21:50.168   522  2190 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:50.233   522  2190 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:21:51.415   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s247ms
12-08 10:22:07.912   522  2412 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 10:22:08.328   522  2428 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:22:08.344   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +422ms
12-08 10:22:08.418   522  2428 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 10:22:09.819   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s141ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-08 10:21:49.399 25374 25374 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-08 10:21:49.399 25374 25374 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-08 10:21:49.400 25374 25374 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-08 10:21:49.525 25374 25374 W OpenGLRenderer: Unknown dataspace 0
12-08 10:21:49.557 25374 25402 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 10:21:49.894 25374 25374 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-08 10:21:50.028 25374 25374 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 10:21:50.029 25374 25374 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 10:21:50.046 25374 25419 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-08 10:21:50.046 25374 25419 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-08 10:21:50.046 25374 25419 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-08 10:21:50.069 25374 25374 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-08 10:21:50.090 25374 25421 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 10:21:50.090 25374 25421 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 10:21:50.109 25374 25421 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 10:21:50.110 25374 25421 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 10:21:50.120 25374 25374 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-08 10:21:50.122 25374 25374 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-08 10:21:50.127 25374 25374 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-08 10:21:50.129 25374 25374 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-08 10:21:50.130 25374 25374 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-08 10:21:50.219 25374 25374 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 10:21:50.219 25374 25374 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 10:21:50.229 25374 25374 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 10:21:50.229 25374 25374 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 10:21:50.339 25374 25374 E platform: Failed to open rendernode: No such file or directory
12-08 10:21:50.354 25374 25374 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-08 10:21:51.182 25374 25444 W OMcore  : (Thread-22) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-08 10:21:51.195 25374 25444 W OMcore  : (Thread-22) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-08 10:21:51.413 25374 25407 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-08 10:21:51.413 25374 25407 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-08 10:21:51.881 25374 25374 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 10:21:51.890 25374 25374 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bbf16e5
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-08 10:21:52.142 25374 25444 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-08 10:21:55.635 25374 25380 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-08 10:22:04.697 25374 25374 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@92e864f
12-08 10:22:08.022 25374 25402 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 10:22:08.322 25374 25374 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 10:22:08.405 25374 25374 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 10:22:08.405 25374 25374 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 10:22:08.415 25374 25374 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 10:22:08.415 25374 25374 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 10:22:09.555 25374 25407 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-08 10:22:09.556 25374 25407 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-08 10:22:10.028 25374 25374 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b817bd9
12-08 10:22:12.994 25374 25374 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 10:22:12.994 25374 25374 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 10:22:13.539 25374 25374 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 10:22:13.539 25374 25374 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 10:22:22.237 25374 25374 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f398652
12-08 10:22:22.249 25374 25374 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 10:22:22.249 25374 25374 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 10:22:22.249 25374 25374 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
