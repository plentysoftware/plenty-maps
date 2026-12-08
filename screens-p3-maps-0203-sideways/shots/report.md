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
      topResumedActivity=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{d8aaee0 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{d8aaee0 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{d8aaee0 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{d8aaee0 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
      topResumedActivity=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

  mCurrentFocus=null
  mFocusedApp=ActivityRecord{d8aaee0 u0 org.plentysoftware.maps/.PlentyRestoreActivity t10 f}}

--
```
## Where the window focus and the activity manager disagreed
```
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{e05866 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/app.organicmaps.MwmActivity
mCurrentFocus=Window{e05866 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{e05866 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{d0cdc41 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
```
## Activity manager (Plenty Maps)
```
nicmaps.SplashActivity for user 0: +319ms
12-08 06:16:09.523   518  2170 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:16:10.390   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +942ms
12-08 06:16:27.744   518  2150 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 20842
12-08 06:16:27.745   518  2150 I ActivityManager: Killing 20542:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 20842
12-08 06:16:27.822   518  2668 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:16:27.836   518   546 I ActivityManager: Start proc 20850:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 06:16:28.203   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +405ms
12-08 06:16:28.550   518   589 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:16:28.614   518   589 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:16:29.489   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +937ms
12-08 06:16:43.838   518  1761 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 21005
12-08 06:16:43.840   518  1761 I ActivityManager: Killing 20850:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 21005
12-08 06:16:43.899   518  2145 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:16:43.908   518   546 I ActivityManager: Start proc 21013:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 06:16:44.311   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +419ms
12-08 06:16:44.663   518   532 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:16:44.727   518   532 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:16:45.639   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +973ms
12-08 06:16:59.915   518  1762 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:17:00.234   518  2671 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:00.322   518  2671 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:01.274   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s352ms
12-08 06:17:04.560   518  2146 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:05.417   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +860ms
12-08 06:17:17.230   518  1832 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 21324
12-08 06:17:17.232   518  1832 I ActivityManager: Killing 21013:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 21324
12-08 06:17:17.286   518  2268 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:17:17.297   518   546 I ActivityManager: Start proc 21332:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 06:17:17.719   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +435ms
12-08 06:17:18.014   518  1403 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:18.099   518  1403 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:19.024   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s0ms
12-08 06:17:33.437   518   589 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 21489
12-08 06:17:33.439   518   589 I ActivityManager: Killing 21332:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 21489
12-08 06:17:33.488   518   589 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:17:33.518   518   546 I ActivityManager: Start proc 21497:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-08 06:17:33.904   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +428ms
12-08 06:17:34.206   518   532 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:34.287   518   532 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:35.297   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s95ms
12-08 06:17:49.691   518  1404 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 06:17:50.010   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +332ms
12-08 06:17:50.013   518   589 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:50.091   518  1404 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 06:17:50.965   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +944ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-08 06:17:33.528 21497 21497 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-08 06:17:33.528 21497 21497 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-08 06:17:33.530 21497 21497 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-08 06:17:33.663 21497 21497 W OpenGLRenderer: Unknown dataspace 0
12-08 06:17:33.687 21497 21525 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 06:17:33.944 21497 21497 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-08 06:17:34.067 21497 21497 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 06:17:34.067 21497 21497 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-08 06:17:34.084 21497 21543 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-08 06:17:34.084 21497 21543 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-08 06:17:34.084 21497 21543 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-08 06:17:34.110 21497 21497 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-08 06:17:34.127 21497 21497 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-08 06:17:34.129 21497 21497 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-08 06:17:34.130 21497 21545 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 06:17:34.131 21497 21545 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 06:17:34.140 21497 21497 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-08 06:17:34.141 21497 21497 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-08 06:17:34.142 21497 21497 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-08 06:17:34.157 21497 21545 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 06:17:34.157 21497 21545 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 06:17:34.269 21497 21497 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 06:17:34.269 21497 21497 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 06:17:34.284 21497 21497 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 06:17:34.284 21497 21497 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 06:17:34.388 21497 21497 E platform: Failed to open rendernode: No such file or directory
12-08 06:17:34.395 21497 21497 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-08 06:17:35.155 21497 21569 W OMcore  : (Thread-14) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-08 06:17:35.155 21497 21569 W OMcore  : (Thread-14) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-08 06:17:35.472 21497 21497 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 06:17:35.473 21497 21497 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d12488d
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-08 06:17:35.949 21497 21569 W OMcore  : (Thread-14) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-08 06:17:37.128 21497 21504 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-08 06:17:46.431 21497 21497 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@654e5b7
12-08 06:17:49.781 21497 21525 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 06:17:50.003 21497 21497 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 06:17:50.074 21497 21497 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 06:17:50.074 21497 21497 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 06:17:50.090 21497 21497 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 06:17:50.090 21497 21497 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 06:17:51.207 21497 21497 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@51d7ae8
12-08 06:17:54.248 21497 21497 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 06:17:54.248 21497 21497 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 06:17:54.582 21497 21497 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 06:17:54.582 21497 21497 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 06:18:02.775 21497 21497 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a54c6e8
12-08 06:18:02.797 21497 21497 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 06:18:02.799 21497 21497 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 06:18:02.799 21497 21497 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
