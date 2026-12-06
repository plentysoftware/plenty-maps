# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
- screen: tablet, 1600x2560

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
- settings: 18 rows
  - Search settings
  - Plenty Connect
  - Sharing lists
  - Other ways to sync
  - Your data
  - Recycle bin
  - Navigation
  - Voice instructions
  - Map look
  - Map buttons
  - Offline maps and storage
  - Battery
  - Home
  - Work
  - OpenStreetMap account
  - Notifications
  - Permissions
  - Make it yours
  - Help

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
  - Voice instructions, On (opens com.google.android.apps.nexuslauncher)
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone (opens com.google.android.apps.nexuslauncher)
  - Font size for map labels, Normal (opens com.google.android.apps.nexuslauncher)
  - Map language, Auto (opens com.google.android.apps.nexuslauncher)
  - Alternative map languages, Prefer and only use where native (opens com.google.android.apps.nexuslauncher)
- Offline maps and storage
  - Update maps by themselves, Off (opens com.google.android.apps.nexuslauncher)
  - Mobile internet, Always ask (opens com.google.android.apps.nexuslauncher)
  - Save maps to, Internal shared storage (opens com.google.android.apps.nexuslauncher)
- Map privacy
- Advanced
- Your data
  - Choose what to export (opens com.google.android.apps.nexuslauncher)
  - Choose what to import (opens com.google.android.apps.nexuslauncher)
  - Move to a new phone (opens com.google.android.apps.nexuslauncher)
  - Import saved places (opens com.google.android.apps.nexuslauncher)
  - Export all saved places (opens com.google.android.apps.nexuslauncher)
  - Restore from a backup (opens com.google.android.apps.nexuslauncher)
  - Your lists and tracks (opens com.google.android.apps.nexuslauncher)
  - What's stored (opens com.google.android.apps.nexuslauncher)
- Other ways to sync
  - Sync with your other phone, Off (opens com.google.android.apps.nexuslauncher)
  - Sync through a folder, Off (opens com.google.android.apps.nexuslauncher)
- Notifications
- Permissions
- Format
  - Units, Metric (opens com.google.android.apps.nexuslauncher)
  - Temperature, Region default: Fahrenheit (°F) (opens com.google.android.apps.nexuslauncher)
  - Currency, Region default: US Dollar (USD) (opens com.google.android.apps.nexuslauncher)
  - Date format, Region default: 12/06/2026 (opens com.google.android.apps.nexuslauncher)
  - Time format, Region default: 12-hour (opens com.google.android.apps.nexuslauncher)
  - First day of the week, Region default: Sunday (opens com.google.android.apps.nexuslauncher)
- About
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
  - About CoMaps (opens com.google.android.apps.nexuslauncher)
  - Version, 0.20.0 (3000) (opens com.google.android.apps.nexuslauncher)
  - About Version (opens com.google.android.apps.nexuslauncher)
  - Made by, Plenty Software (opens com.google.android.apps.nexuslauncher)
  - Licence, GPL-3.0 (opens com.google.android.apps.nexuslauncher)
  - About Licence (opens com.google.android.apps.nexuslauncher)
  - Source code (opens com.google.android.apps.nexuslauncher)
  - What's new (opens com.google.android.apps.nexuslauncher)
  - Fossify (opens com.google.android.apps.nexuslauncher)
  - About Fossify (opens com.google.android.apps.nexuslauncher)
  - CoMaps: the map engine and the maps (opens com.google.android.apps.nexuslauncher)
  - Organic Maps, where CoMaps began (opens com.google.android.apps.nexuslauncher)
  - © OpenStreetMap contributors (opens com.google.android.apps.nexuslauncher)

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
- directions: opened
- route options: opened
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
    topResumedActivity=ActivityRecord{4d99693 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{a2cc23a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t14}

--
    topResumedActivity=ActivityRecord{733c3c2 u0 org.plentysoftware.maps/.MapsSettingsActivity t15}

--
    topResumedActivity=ActivityRecord{5930592 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t16}

--
    topResumedActivity=ActivityRecord{73e341d u0 org.plentysoftware.maps/.MapsSettingsActivity t17}

--
```
## Activity manager (Plenty Maps)
```
ity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:40:11.194   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s379ms
12-06 11:40:21.123   521   897 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:24.960   521   897 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:28.778   521  2212 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:32.464   521   594 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 2195
12-06 11:40:32.466   521   594 I ActivityManager: Killing 1934:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 2195
12-06 11:40:32.467   521   594 W ActivityTaskManager: Force removing ActivityRecord{839c2f7 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t162 f}}: app died, no saved state
12-06 11:40:32.635   521  1705 W WindowManager: Failed to deliver inset control state change to w=Window{dbd9793 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 11:40:32.694   521  1705 I ActivityTaskManager: Add Task{aae2caa #162 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{295176c #163 type=standard A=10192:org.plentysoftware.maps}
12-06 11:40:32.695   521  1705 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:40:32.757   521   549 I ActivityManager: Start proc 2205:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 11:40:33.075   521  1706 W WindowManager: Failed to deliver inset control state change to w=Window{dbd9793 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 11:40:33.096   521   542 W WindowManager: Failed to deliver inset control state change to w=Window{dbd9793 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 11:40:33.108   521   928 W WindowManager: Exception thrown during dispatchAppVisibility Window{dbd9793 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 11:40:33.860   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s179ms
12-06 11:40:34.362   521  1706 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:40:34.482   521  1706 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:40:35.577   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s211ms
12-06 11:40:46.875   521  1705 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:50.989   521  1705 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:54.984   521   924 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:40:58.554   521   924 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 11:41:13.294   521  2251 I ActivityTaskManager: Add Task{295176c #163 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ff596c2 #164 type=standard A=10192:org.plentysoftware.maps}
12-06 11:41:13.320   521  2251 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:41:14.204   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s5ms
12-06 11:41:14.216   521  1706 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:41:14.336   521   924 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:41:15.499   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s287ms
12-06 11:41:33.758   521  2372 I ActivityTaskManager: Add Task{ff596c2 #164 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{fa590a4 #165 type=standard A=10192:org.plentysoftware.maps}
12-06 11:41:33.764   521  2372 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:41:34.891   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s127ms
12-06 11:41:34.902   521   924 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:41:35.080   521   924 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:41:36.491   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s463ms
12-06 11:41:58.033   521   897 I ActivityTaskManager: Add Task{fa590a4 #165 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a3bb237 #166 type=standard A=10192:org.plentysoftware.maps}
12-06 11:41:58.077   521   897 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:41:58.857   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +891ms
12-06 11:41:58.860   521   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:41:58.960   521   924 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:42:00.154   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s291ms
12-06 11:42:36.707   521   594 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:42:37.810   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s121ms
```
## App log (warnings and errors)
```
: (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-06 11:40:34.243  2205  2283 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:40:34.243  2205  2283 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:40:34.253  2205  2205 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-06 11:40:34.255  2205  2205 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-06 11:40:34.259  2205  2205 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-06 11:40:34.259  2205  2205 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-06 11:40:34.261  2205  2205 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-06 11:40:34.307  2205  2283 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:40:34.307  2205  2283 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:40:34.434  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:40:34.437  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:40:34.463  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:40:34.463  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:40:34.662  2205  2205 E platform: Failed to open rendernode: No such file or directory
12-06 11:40:34.682  2205  2205 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 11:40:35.133  2205  2310 W OMcore  : (Thread-17) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 11:40:35.138  2205  2310 W OMcore  : (Thread-17) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 11:40:35.729  2205  2205 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 11:40:35.741  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 11:40:35.741  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 11:40:35.741  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 11:40:35.742  2205  2310 W OMcore  : (Thread-17) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 11:40:35.942  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@efa79a5
12-06 11:40:38.268  2205  2216 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 11:41:13.685  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@be54e34
12-06 11:41:13.795  2205  2205 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 11:41:13.827  2205  2243 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 11:41:14.312  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:41:14.312  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:41:14.333  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:41:14.333  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:41:15.496  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-06 11:41:15.497  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-06 11:41:15.657  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@160d8ca
12-06 11:41:34.415  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6bd4cb
12-06 11:41:34.560  2205  2243 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 11:41:34.876  2205  2205 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 11:41:35.057  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:41:35.057  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:41:35.077  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:41:35.077  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:41:36.298  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-06 11:41:36.304  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-06 11:41:36.522  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c9b7ef
12-06 11:41:58.370  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@41ea577
12-06 11:41:58.509  2205  2243 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 11:41:58.843  2205  2205 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 11:41:58.929  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:41:58.929  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:41:58.953  2205  2205 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:41:58.953  2205  2205 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:42:00.114  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#18) as ready
12-06 11:42:00.114  2205  2248 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#19) as ready
12-06 11:42:00.565  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d3d5fc0
12-06 11:42:06.921  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:06.922  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:06.922  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:17.405  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@abc14b7
12-06 11:42:17.414  2205  2205 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:42:21.861  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:21.862  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:21.879  2205  2205 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:42:32.586  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1afd657
12-06 11:42:32.596  2205  2205 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:42:44.961  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e3e819a
12-06 11:42:48.958  2205  2205 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:42:48.958  2205  2205 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:42:49.071  2205  2205 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:42:49.071  2205  2205 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:43:00.147  2205  2205 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e65869
12-06 11:43:00.170  2205  2205 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:43:00.171  2205  2205 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:43:00.171  2205  2205 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
