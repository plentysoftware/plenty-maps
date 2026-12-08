# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.2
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
  - Date format, Region default: 12/08/2026
  - First day of the week, Region default: Sunday
- About
  - Privacy policy
  - About CoMaps
  - Version, 0.20.2 (3002)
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
      topResumedActivity=ActivityRecord{a8a2559 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{cfed61b u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{a8a2559 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{cfed61b u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{a8a2559 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{cfed61b u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{a8a2559 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{cfed61b u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{a8a2559 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{cfed61b u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
```
## Where the window focus and the activity manager disagreed
```
```
## Activity manager (Plenty Maps)
```
p.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:02:51.242   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s191ms
12-08 01:03:09.237   524  2104 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 22638
12-08 01:03:09.239   524  2104 I ActivityManager: Killing 22327:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22638
12-08 01:03:09.322   524  1089 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:03:09.338   524   555 I ActivityManager: Start proc 22646:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:03:09.828   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +519ms
12-08 01:03:10.153   524  2104 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:10.238   524  2104 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:11.529   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s372ms
12-08 01:03:26.260   524  2312 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 22806
12-08 01:03:26.261   524  2312 I ActivityManager: Killing 22646:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22806
12-08 01:03:26.321   524  2104 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:03:26.361   524   555 I ActivityManager: Start proc 22814:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:03:26.937   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +624ms
12-08 01:03:27.270   524  2104 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:27.363   524  2104 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:28.556   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s283ms
12-08 01:03:44.900   524  1860 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:03:45.282   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +387ms
12-08 01:03:45.287   524  1084 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:45.343   524  1084 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:46.584   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s297ms
12-08 01:03:49.703   524  1084 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:03:50.744   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s41ms
12-08 01:04:02.665   524   537 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23130
12-08 01:04:02.666   524   537 I ActivityManager: Killing 22814:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 23130
12-08 01:04:02.721   524   538 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:04:02.754   524   555 I ActivityManager: Start proc 23138:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:04:03.205   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +483ms
12-08 01:04:03.496   524   538 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:03.591   524   538 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:04.775   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s245ms
12-08 01:04:19.428   524   914 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23288
12-08 01:04:19.429   524   914 I ActivityManager: Killing 23138:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 23288
12-08 01:04:19.488   524   914 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:04:19.528   524   555 I ActivityManager: Start proc 23296:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:04:20.000   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +527ms
12-08 01:04:20.290   524   906 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:20.411   524   906 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:21.653   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s342ms
12-08 01:04:36.592   524  2306 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:04:37.050   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +478ms
12-08 01:04:37.053   524  1881 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:37.113   524  2306 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:04:38.228   524   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s175ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-08 01:04:19.545 23296 23296 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-08 01:04:19.545 23296 23296 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-08 01:04:19.556 23296 23296 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-08 01:04:19.686 23296 23296 W OpenGLRenderer: Unknown dataspace 0
12-08 01:04:19.706 23296 23324 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 01:04:20.055 23296 23296 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-08 01:04:20.178 23296 23296 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 01:04:20.178 23296 23296 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 01:04:20.195 23296 23340 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-08 01:04:20.195 23296 23340 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-08 01:04:20.195 23296 23340 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-08 01:04:20.218 23296 23296 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-08 01:04:20.232 23296 23342 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:04:20.232 23296 23342 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:04:20.251 23296 23342 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:04:20.251 23296 23342 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:04:20.294 23296 23296 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-08 01:04:20.301 23296 23296 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-08 01:04:20.307 23296 23296 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-08 01:04:20.307 23296 23296 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-08 01:04:20.309 23296 23296 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-08 01:04:20.398 23296 23296 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:04:20.398 23296 23296 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:04:20.408 23296 23296 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:04:20.408 23296 23296 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:04:20.519 23296 23296 E platform: Failed to open rendernode: No such file or directory
12-08 01:04:20.529 23296 23296 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-08 01:04:21.399 23296 23365 W OMcore  : (Thread-15) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-08 01:04:21.402 23296 23365 W OMcore  : (Thread-15) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-08 01:04:21.570 23296 23329 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-08 01:04:21.571 23296 23329 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-08 01:04:22.062 23296 23296 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@455f2c4
12-08 01:04:22.162 23296 23296 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 01:04:22.730 23296 23303 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-08 01:04:22.948 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-08 01:04:22.948 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-08 01:04:22.949 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-08 01:04:22.950 23296 23365 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-08 01:04:33.936 23296 23296 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@39c3f71
12-08 01:04:36.694 23296 23324 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 01:04:37.044 23296 23296 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 01:04:37.093 23296 23296 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:04:37.093 23296 23296 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:04:37.109 23296 23296 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:04:37.109 23296 23296 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:04:38.225 23296 23329 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-08 01:04:38.226 23296 23329 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-08 01:04:38.657 23296 23296 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@50c3758
12-08 01:04:41.657 23296 23296 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:04:41.657 23296 23296 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 01:04:42.268 23296 23296 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:04:42.268 23296 23296 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 01:04:51.058 23296 23296 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@556235
12-08 01:04:51.072 23296 23296 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 01:04:51.073 23296 23296 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:04:51.073 23296 23296 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
