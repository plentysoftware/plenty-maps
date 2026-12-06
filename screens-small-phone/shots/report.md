# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.1
- screen: small-phone, 720x1280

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
- settings: 9 rows
  - Search settings
  - Plenty Connect
  - Sharing lists
  - Other ways to sync
  - Your data
  - Recycle bin
  - Navigation
  - Voice instructions
  - Map look
  - Work
  - OpenStreetMap account

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
  - Voice instructions, On (opens com.google.android.apps.nexuslauncher)
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone (opens com.google.android.apps.nexuslauncher)
  - Font size for map labels, Normal (opens com.google.android.apps.nexuslauncher)
  - Map language, Auto (opens com.google.android.apps.nexuslauncher)
- Offline maps and storage
  - Update maps by themselves, Off (opens com.google.android.apps.nexuslauncher)
  - Mobile internet, Always ask (opens com.google.android.apps.nexuslauncher)
  - Save maps to, Internal shared storage (opens com.google.android.apps.nexuslauncher)
- Map privacy
- Advanced
  - Custom map server, CoMaps (opens com.google.android.apps.nexuslauncher)
  - Automatically open third-party links (opens com.google.android.apps.nexuslauncher)
- Your data
  - Choose what to export (opens com.google.android.apps.nexuslauncher)
  - Choose what to import (opens com.google.android.apps.nexuslauncher)
  - Move to a new phone (opens com.google.android.apps.nexuslauncher)
  - Restore from a backup (opens com.google.android.apps.nexuslauncher)
- Other ways to sync
  - Sync with your other phone, Off (opens com.google.android.apps.nexuslauncher)
  - Sync through a folder, Off (opens com.google.android.apps.nexuslauncher)
- Notifications
  - Notification settings (opens com.google.android.apps.nexuslauncher)
- Permissions
  - Notifications, Allowed (opens com.google.android.apps.nexuslauncher)
  - Camera, Allowed (opens com.google.android.apps.nexuslauncher)
  - Location, Allowed (opens com.google.android.apps.nexuslauncher)
  - App permissions (opens com.google.android.apps.nexuslauncher)
- Format
  - Units, Metric (opens com.google.android.apps.nexuslauncher)
  - Temperature, Region default: Fahrenheit (°F) (opens com.google.android.apps.nexuslauncher)
  - Currency, Region default: US Dollar (USD) (opens com.google.android.apps.nexuslauncher)
  - Date format, Region default: 12/06/2026 (opens com.google.android.apps.nexuslauncher)
- About
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
  - About CoMaps (opens com.google.android.apps.nexuslauncher)
  - Version, 0.20.1 (3001) (opens com.google.android.apps.nexuslauncher)
  - About Version (opens com.google.android.apps.nexuslauncher)
  - Made by, Plenty Software (opens com.google.android.apps.nexuslauncher)
  - Licence, GPL-3.0 (opens com.google.android.apps.nexuslauncher)
  - About Licence (opens com.google.android.apps.nexuslauncher)
  - Source code (opens com.google.android.apps.nexuslauncher)
  - CoMaps: the map engine and the maps (opens com.google.android.apps.nexuslauncher)

## More screens (light)
- search: History, Contacts and the categories under it
- place page: opened
- directions: opened
- route options: opened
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

- Search Plenty Maps: opens com.google.android.apps.nexuslauncher
- Map styles and layers: opens com.google.android.apps.nexuslauncher
- Zoom in: opens com.google.android.apps.nexuslauncher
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
    topResumedActivity=ActivityRecord{bfd6b9d u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{1ebd51a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{25459ee u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{88ad404 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{865466d u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
 W WindowManager: Exception thrown during dispatchAppVisibility Window{d57c300 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 22:59:24.445   521  2482 W WindowManager: Failed to deliver inset control state change to w=Window{d57c300 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 22:59:25.284   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +914ms
12-06 22:59:25.640   521  1250 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:59:25.795   521  1704 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:59:26.796   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s143ms
12-06 22:59:37.587   521  1704 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 22:59:40.857   521   592 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 22:59:44.061   521  1704 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 22:59:47.291   521  2764 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 22:59:57.887   521  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 22:59:58.391   521   997 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:59:58.453   521  1706 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:59:59.539   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s653ms
12-06 23:00:01.662   521  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 23:00:05.099   521  2584 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 23:00:08.441   521  1704 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 23:00:11.838   521   592 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 6790
12-06 23:00:11.843   521   592 I ActivityManager: Killing 6305:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 6790
12-06 23:00:11.846   521   592 W ActivityTaskManager: Force removing ActivityRecord{be60699 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t143 f}}: app died, no saved state
12-06 23:00:12.065   521   542 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-06 23:00:12.088   521  1708 I ActivityTaskManager: Add Task{dd88cbd #143 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{34e0c58 #144 type=standard A=10192:org.plentysoftware.maps}
12-06 23:00:12.090   521  1708 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:12.124   521   551 I ActivityManager: Start proc 6801:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 23:00:12.356   521  1708 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.389   521  1708 W WindowManager: Exception thrown during dispatchAppVisibility Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.401   521  1708 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.792   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +718ms
12-06 23:00:13.116   521  1708 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:13.229   521  2584 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:14.444   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s310ms
12-06 23:00:38.680   521  2225 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:39.196   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +525ms
12-06 23:00:39.197   521  1913 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:39.253   521  1913 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:40.420   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s197ms
12-06 23:00:54.661   521  2284 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:55.156   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +499ms
12-06 23:00:55.181   521  1772 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:55.233   521   943 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:56.359   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s184ms
12-06 23:01:26.049   521  2284 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:01:26.901   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +842ms
```
## App log (warnings and errors)
```
re.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-06 23:00:12.136  6801  6801 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-06 23:00:12.479  6801  6801 W OpenGLRenderer: Unknown dataspace 0
12-06 23:00:12.502  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:12.877  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-06 23:00:12.973  6801  6801 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 23:00:12.974  6801  6801 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-06 23:00:13.004  6801  6801 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-06 23:00:13.018  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:13.018  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:13.044  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:13.044  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:13.063  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-06 23:00:13.065  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-06 23:00:13.067  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-06 23:00:13.067  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-06 23:00:13.069  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-06 23:00:13.217  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:13.218  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:13.225  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:13.225  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:13.332  6801  6801 E platform: Failed to open rendernode: No such file or directory
12-06 23:00:13.351  6801  6801 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 23:00:13.722  6801  6891 W OMcore  : (Thread-15) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 23:00:13.722  6801  6891 W OMcore  : (Thread-15) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 23:00:14.400  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-06 23:00:14.401  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-06 23:00:14.585  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:14.587  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5760eb
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 23:00:14.986  6801  6807 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 23:00:38.525  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66fd2f4
12-06 23:00:38.862  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:38.920  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:39.241  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:39.241  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:39.250  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:39.250  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:40.392  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-06 23:00:40.393  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-06 23:00:40.607  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@65aeb2c
12-06 23:00:54.631  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e01ce05
12-06 23:00:54.935  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:55.151  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:55.219  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:55.219  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:55.229  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:55.230  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:56.354  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-06 23:00:56.355  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-06 23:00:56.534  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5292b8e
12-06 23:01:02.209  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:02.210  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:02.211  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:09.818  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cdfe6ea
12-06 23:01:09.833  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:13.932  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:13.933  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:13.933  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:22.010  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc31d67
12-06 23:01:22.024  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:33.099  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6a14cdb
12-06 23:01:36.902  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:36.902  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:01:36.956  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:36.956  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:01:45.294  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@177163e
12-06 23:01:45.301  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:45.303  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:45.303  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
