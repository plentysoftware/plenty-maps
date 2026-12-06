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
      topResumedActivity=ActivityRecord{71f77ba u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{71f77ba u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{71f77ba u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{71f77ba u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{71f77ba u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
```
## Activity manager (Plenty Maps)
```
.MwmActivity for user 0: +1s240ms
12-06 08:24:57.804   524   538 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 21881
12-06 08:24:57.804   524   538 I ActivityManager: Killing 21571:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 21881
12-06 08:24:57.863   524  1734 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:24:57.913   524   553 I ActivityManager: Start proc 21889:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 08:24:58.363   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +499ms
12-06 08:24:58.753   524   920 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:24:58.841   524   920 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:00.134   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s362ms
12-06 08:25:14.951   524  2398 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 22034
12-06 08:25:14.953   524  2398 I ActivityManager: Killing 21889:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22034
12-06 08:25:15.018   524  2420 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:25:15.050   524   553 I ActivityManager: Start proc 22042:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 08:25:15.559   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +541ms
12-06 08:25:15.954   524  2420 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:16.039   524  2420 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:17.312   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s293ms
12-06 08:25:34.070   524  2398 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:25:34.463   524  2016 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:34.575   524   921 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:35.773   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s711ms
12-06 08:25:39.352   524  1363 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:39.813   524   544 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{b014a43 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t153}
12-06 08:25:39.813   524   544 W ActivityTaskManager: Activity pause timeout for ActivityRecord{b014a43 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t153}
12-06 08:25:40.485   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s199ms
12-06 08:25:52.704   524  1137 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 22350
12-06 08:25:52.705   524  1137 I ActivityManager: Killing 22042:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22350
12-06 08:25:52.780   524  1137 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:25:52.800   524   553 I ActivityManager: Start proc 22358:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 08:25:53.258   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +479ms
12-06 08:25:53.678   524   922 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:53.790   524  1733 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:25:55.034   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s355ms
12-06 08:26:11.817   524   922 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 22526
12-06 08:26:11.818   524   922 I ActivityManager: Killing 22358:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22526
12-06 08:26:11.883   524   922 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:26:11.914   524   553 I ActivityManager: Start proc 22535:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 08:26:12.387   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +513ms
12-06 08:26:12.791   524   922 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:26:12.872   524   922 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:26:14.105   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s319ms
12-06 08:26:30.799   524   538 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 08:26:31.203   524  1737 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:26:31.211   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +410ms
12-06 08:26:31.315   524  1737 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 08:26:32.699   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s381ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-06 08:26:11.924 22535 22535 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-06 08:26:11.924 22535 22535 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-06 08:26:11.925 22535 22535 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-06 08:26:12.084 22535 22535 W OpenGLRenderer: Unknown dataspace 0
12-06 08:26:12.101 22535 22560 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 08:26:12.467 22535 22535 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-06 08:26:12.609 22535 22535 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 08:26:12.610 22535 22535 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 08:26:12.630 22535 22577 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-06 08:26:12.631 22535 22577 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-06 08:26:12.631 22535 22577 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-06 08:26:12.662 22535 22535 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-06 08:26:12.706 22535 22579 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 08:26:12.706 22535 22579 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 08:26:12.715 22535 22535 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-06 08:26:12.716 22535 22535 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-06 08:26:12.719 22535 22535 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-06 08:26:12.719 22535 22535 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-06 08:26:12.720 22535 22535 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-06 08:26:12.739 22535 22579 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 08:26:12.739 22535 22579 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 08:26:12.849 22535 22535 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 08:26:12.849 22535 22535 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 08:26:12.869 22535 22535 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 08:26:12.869 22535 22535 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 08:26:13.048 22535 22535 E platform: Failed to open rendernode: No such file or directory
12-06 08:26:13.066 22535 22535 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 08:26:13.864 22535 22605 W OMcore  : (Thread-21) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 08:26:13.865 22535 22605 W OMcore  : (Thread-21) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 08:26:14.101 22535 22566 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-06 08:26:14.102 22535 22566 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-06 08:26:14.609 22535 22535 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aa5b025
12-06 08:26:14.673 22535 22535 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 08:26:15.301 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 08:26:15.301 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 08:26:15.301 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 08:26:15.302 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 08:26:15.303 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 08:26:15.303 22535 22605 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 08:26:18.248 22535 22541 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 08:26:28.158 22535 22535 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6cad8f
12-06 08:26:30.945 22535 22560 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 08:26:31.190 22535 22535 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 08:26:31.289 22535 22535 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 08:26:31.289 22535 22535 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 08:26:31.312 22535 22535 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 08:26:31.312 22535 22535 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 08:26:32.684 22535 22566 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-06 08:26:32.685 22535 22566 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-06 08:26:32.945 22535 22535 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8d5d860
12-06 08:26:36.053 22535 22535 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 08:26:36.053 22535 22535 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 08:26:36.635 22535 22535 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 08:26:36.635 22535 22535 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 08:26:45.649 22535 22535 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3e2323a
12-06 08:26:45.695 22535 22535 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 08:26:45.695 22535 22535 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 08:26:45.695 22535 22535 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
