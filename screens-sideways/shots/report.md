# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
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
  - Android Auto, Off (opens com.android.chrome)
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
  - Automatically open third-party links (opens com.android.settings)
- Your data
  - Choose what to export
  - Choose what to import (opens com.google.android.documentsui)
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
  - Date format, Region default: 12/06/2026
  - Time format, Region default: 12-hour
- About
  - Privacy policy
  - About CoMaps
  - Version, 0.20.0 (3000)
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
      topResumedActivity=ActivityRecord{97e24a4 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{97e24a4 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{97e24a4 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{97e24a4 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{97e24a4 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
```
## Activity manager (Plenty Maps)
```
VISIBLE_WINDOW) result code=0
12-06 14:18:45.080   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +334ms
12-06 14:18:45.147   518  2170 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:18:46.316   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s164ms
12-06 14:19:04.116   518  2170 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 19951
12-06 14:19:04.118   518  2170 I ActivityManager: Killing 19668:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 19951
12-06 14:19:04.179   518  2617 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:19:04.214   518   549 I ActivityManager: Start proc 19959:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 14:19:04.648   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +461ms
12-06 14:19:04.983   518  1804 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:05.047   518  2631 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:06.236   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s237ms
12-06 14:19:22.977   518  2549 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 20128
12-06 14:19:22.979   518  2549 I ActivityManager: Killing 19959:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 20128
12-06 14:19:23.033   518  1084 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:19:23.050   518   549 I ActivityManager: Start proc 20136:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 14:19:23.440   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +416ms
12-06 14:19:23.731   518  1084 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:23.805   518  1084 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:24.962   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s231ms
12-06 14:19:39.434   518  1804 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:19:39.859   518   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:39.933   518  2170 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:41.042   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s605ms
12-06 14:19:44.394   518  2170 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:45.443   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s49ms
12-06 14:19:57.112   518  1804 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 20431
12-06 14:19:57.114   518  1804 I ActivityManager: Killing 20136:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 20431
12-06 14:19:57.170   518  1804 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:19:57.211   518   549 I ActivityManager: Start proc 20440:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 14:19:57.610   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +464ms
12-06 14:19:58.043   518  2533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:58.112   518  2533 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:19:59.341   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s302ms
12-06 14:20:16.181   518   940 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 20602
12-06 14:20:16.182   518   940 I ActivityManager: Killing 20440:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 20602
12-06 14:20:16.250   518  2170 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:20:16.288   518   549 I ActivityManager: Start proc 20610:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 14:20:16.694   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +445ms
12-06 14:20:16.983   518  1973 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:20:17.094   518  1973 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:20:18.280   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s296ms
12-06 14:20:32.596   518   747 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:20:32.948   518  1395 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:20:33.024   518  1395 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:20:34.145   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s549ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-06 14:20:16.286 20610 20610 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-06 14:20:16.286 20610 20610 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-06 14:20:16.302 20610 20610 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-06 14:20:16.404 20610 20610 W OpenGLRenderer: Unknown dataspace 0
12-06 14:20:16.424 20610 20637 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 14:20:16.754 20610 20610 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-06 14:20:16.888 20610 20610 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 14:20:16.889 20610 20610 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 14:20:16.905 20610 20654 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-06 14:20:16.905 20610 20654 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-06 14:20:16.905 20610 20654 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-06 14:20:16.933 20610 20610 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-06 14:20:16.945 20610 20656 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:20:16.945 20610 20656 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:20:16.962 20610 20656 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:20:16.962 20610 20656 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:20:16.997 20610 20610 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-06 14:20:16.998 20610 20610 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-06 14:20:17.001 20610 20610 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-06 14:20:17.002 20610 20610 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-06 14:20:17.003 20610 20610 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-06 14:20:17.076 20610 20610 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:20:17.077 20610 20610 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:20:17.090 20610 20610 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:20:17.090 20610 20610 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:20:17.229 20610 20610 E platform: Failed to open rendernode: No such file or directory
12-06 14:20:17.236 20610 20610 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 14:20:17.903 20610 20679 W OMcore  : (Thread-16) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 14:20:17.903 20610 20679 W OMcore  : (Thread-16) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 14:20:18.276 20610 20642 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-06 14:20:18.277 20610 20642 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 14:20:18.451 20610 20679 W OMcore  : (Thread-16) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 14:20:18.475 20610 20610 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c97c9a0
12-06 14:20:18.481 20610 20610 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 14:20:19.838 20610 20617 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 14:20:29.425 20610 20610 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dfc8dd2
12-06 14:20:32.700 20610 20637 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 14:20:32.944 20610 20610 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 14:20:33.013 20610 20610 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:20:33.013 20610 20610 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:20:33.021 20610 20610 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:20:33.021 20610 20610 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:20:34.135 20610 20642 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-06 14:20:34.136 20610 20642 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-06 14:20:34.615 20610 20610 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b7ad537
12-06 14:20:37.608 20610 20610 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:20:37.608 20610 20610 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:20:38.187 20610 20610 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:20:38.187 20610 20610 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:20:46.606 20610 20610 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@81172f8
12-06 14:20:46.612 20610 20610 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 14:20:46.613 20610 20610 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:20:46.613 20610 20610 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
