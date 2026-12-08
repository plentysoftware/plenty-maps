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
  - Time format, Region default: 12-hour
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
      topResumedActivity=ActivityRecord{fac961f u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{272e262 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{fac961f u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{272e262 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{fac961f u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{272e262 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{fac961f u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{272e262 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{fac961f u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{272e262 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
```
## Where the window focus and the activity manager disagreed
```
```
## Activity manager (Plenty Maps)
```
r=0: from pid 22973
12-08 01:00:16.536   522  1873 I ActivityManager: Killing 22650:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 22973
12-08 01:00:16.591   522  1873 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:00:16.624   522   552 I ActivityManager: Start proc 22982:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:00:17.139   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +542ms
12-08 01:00:17.472   522  1829 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:17.553   522  1829 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:18.741   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s271ms
12-08 01:00:35.177   522  1873 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23154
12-08 01:00:35.179   522  1873 I ActivityManager: Killing 22982:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 23154
12-08 01:00:35.237   522  1873 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:00:35.284   522   552 I ActivityManager: Start proc 23163:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:00:35.734   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +508ms
12-08 01:00:36.095   522   906 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:36.177   522   906 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:37.350   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s252ms
12-08 01:00:54.018   522  2185 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:00:54.418   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +401ms
12-08 01:00:54.421   522  1829 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:54.487   522   904 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:55.617   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s191ms
12-08 01:00:59.370   522  2525 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:00:59.871   522   544 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{f89239c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t156}
12-08 01:00:59.871   522   544 W ActivityTaskManager: Activity pause timeout for ActivityRecord{f89239c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t156}
12-08 01:01:00.854   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s469ms
12-08 01:01:12.426   522  2525 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23483
12-08 01:01:12.427   522  2525 I ActivityManager: Killing 23163:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 23483
12-08 01:01:12.489   522  1829 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:01:12.513   522   552 I ActivityManager: Start proc 23491:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:01:12.986   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +505ms
12-08 01:01:13.319   522  1913 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:13.383   522  1913 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:14.600   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s279ms
12-08 01:01:31.149   522  2426 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23663
12-08 01:01:31.150   522  2426 I ActivityManager: Killing 23491:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 23663
12-08 01:01:31.202   522  2426 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:01:31.222   522   552 I ActivityManager: Start proc 23671:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 01:01:31.790   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +609ms
12-08 01:01:32.159   522  2426 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:32.220   522  2426 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:33.668   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s490ms
12-08 01:01:50.062   522  2426 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 01:01:50.523   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +460ms
12-08 01:01:50.527   522  2426 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:50.603   522  1901 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 01:01:51.715   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s189ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-08 01:01:31.258 23671 23671 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-08 01:01:31.258 23671 23671 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-08 01:01:31.276 23671 23671 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-08 01:01:31.405 23671 23671 W OpenGLRenderer: Unknown dataspace 0
12-08 01:01:31.433 23671 23698 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 01:01:31.836 23671 23671 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-08 01:01:31.962 23671 23671 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 01:01:31.962 23671 23671 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 01:01:31.981 23671 23715 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-08 01:01:31.981 23671 23715 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-08 01:01:31.981 23671 23715 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-08 01:01:32.012 23671 23671 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-08 01:01:32.033 23671 23717 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:01:32.033 23671 23717 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:01:32.051 23671 23717 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:01:32.052 23671 23717 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:01:32.059 23671 23671 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-08 01:01:32.061 23671 23671 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-08 01:01:32.066 23671 23671 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-08 01:01:32.074 23671 23671 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-08 01:01:32.077 23671 23671 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-08 01:01:32.204 23671 23671 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:01:32.204 23671 23671 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:01:32.215 23671 23671 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:01:32.216 23671 23671 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:01:32.449 23671 23671 E platform: Failed to open rendernode: No such file or directory
12-08 01:01:32.487 23671 23671 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-08 01:01:33.296 23671 23756 W OMcore  : (Thread-15) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-08 01:01:33.296 23671 23756 W OMcore  : (Thread-15) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-08 01:01:33.523 23671 23703 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-08 01:01:33.523 23671 23703 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-08 01:01:33.786 23671 23671 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@afd5d02
12-08 01:01:33.921 23671 23671 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 01:01:35.006 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-08 01:01:35.006 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-08 01:01:35.007 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-08 01:01:35.008 23671 23756 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-08 01:01:38.889 23671 23678 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-08 01:01:47.371 23671 23671 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5516577
12-08 01:01:50.156 23671 23698 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 01:01:50.515 23671 23671 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 01:01:50.585 23671 23671 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 01:01:50.585 23671 23671 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 01:01:50.599 23671 23671 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 01:01:50.600 23671 23671 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 01:01:51.712 23671 23703 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-08 01:01:51.712 23671 23703 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-08 01:01:52.323 23671 23671 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@688fa9a
12-08 01:01:55.357 23671 23671 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:01:55.357 23671 23671 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 01:01:56.386 23671 23671 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:01:56.386 23671 23671 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 01:02:04.587 23671 23671 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5e833bc
12-08 01:02:04.623 23671 23671 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 01:02:04.624 23671 23671 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 01:02:04.624 23671 23671 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
