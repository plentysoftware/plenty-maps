# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.1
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
  - Import saved places (opens com.google.android.apps.nexuslauncher)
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
  - Time format, Region default: 12-hour (opens com.google.android.apps.nexuslauncher)
- About
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
  - About CoMaps (opens com.google.android.apps.nexuslauncher)
  - Version, 0.20.1 (3001) (opens com.google.android.apps.nexuslauncher)
  - About Version (opens com.google.android.apps.nexuslauncher)
  - Made by, Plenty Software (opens com.google.android.apps.nexuslauncher)
  - Licence, GPL-3.0 (opens com.google.android.apps.nexuslauncher)
  - What's new (opens com.google.android.apps.nexuslauncher)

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
    topResumedActivity=ActivityRecord{3ae5b38 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{6d7d665 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{755167a u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{ed1ea5 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{e6ef7ba u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
{flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:03:51.444   520   550 I ActivityManager: Start proc 7951:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 19:03:51.448   520  2251 W WindowManager: Exception thrown during dispatchAppVisibility Window{c276c92 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 19:03:51.843   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +433ms
12-06 19:03:52.095   520  2251 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:03:52.154   520  2251 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:03:53.210   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s126ms
12-06 19:04:03.752   520  2390 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:06.929   520  2391 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:10.075   520  2439 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:13.234   520  1927 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:25.197   520  2437 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:28.410   520  1931 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:31.642   520  2614 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:34.977   520  2436 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 19:04:42.996   520  2436 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:04:43.980   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s12ms
12-06 19:04:47.979   520   899 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:04:48.100   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +110ms
12-06 19:05:09.795   520  1082 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:05:10.246   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +452ms
12-06 19:05:31.113   520  2614 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:05:31.445   520  2614 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:05:31.501   520  2614 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:05:32.602   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s495ms
12-06 19:05:47.043   520  2046 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:05:47.425   520  2048 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:05:47.425   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +386ms
12-06 19:05:47.477   520  2048 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:05:48.545   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s61ms
12-06 19:06:03.390   520   534 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:06:03.790   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +408ms
12-06 19:06:03.794   520  2437 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:03.860   520  1927 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:04.960   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s150ms
12-06 19:06:19.831   520  2439 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:06:20.216   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +390ms
12-06 19:06:20.218   520  1932 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:20.276   520  1932 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:21.361   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s141ms
12-06 19:06:51.614   520  1927 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:52.492   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +876ms
```
## App log (warnings and errors)
```
tReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:03:52.151  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:03:52.265  7951  7951 E platform: Failed to open rendernode: No such file or directory
12-06 19:03:52.276  7951  7951 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 19:03:52.753  7951  8021 W OMcore  : (Thread-22) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 19:03:52.753  7951  8021 W OMcore  : (Thread-22) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 19:03:52.961  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 19:03:52.961  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 19:03:52.962  7951  8021 W OMcore  : (Thread-22) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 19:03:53.253  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d737e34
12-06 19:03:53.377  7951  7951 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 19:03:55.661  7951  7957 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 19:04:53.344  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d1ae152
12-06 19:04:53.538  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6c8e268
12-06 19:04:56.379  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3e6e6e9
12-06 19:04:57.703  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cd90ea3
12-06 19:04:57.957  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5a9a75
12-06 19:05:10.045  7951  7951 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{8728eb9 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 19:05:16.750  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@21040673 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@1b864db
12-06 19:05:17.727  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6be60ba
12-06 19:05:30.911  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@324245c
12-06 19:05:31.215  7951  7980 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:05:31.440  7951  7951 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 19:05:31.485  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:05:31.485  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:05:31.497  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:05:31.497  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:05:32.860  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fd4886c
12-06 19:05:46.960  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1b936cb
12-06 19:05:47.112  7951  7980 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:05:47.460  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:05:47.460  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:05:47.469  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:05:47.470  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:05:48.656  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f0ed564
12-06 19:06:03.265  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@16a0e87
12-06 19:06:03.464  7951  7980 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:06:03.843  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:06:03.844  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:06:03.852  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:06:03.852  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:06:04.935  7951  7985 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#41) as ready
12-06 19:06:04.936  7951  7985 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#42) as ready
12-06 19:06:05.073  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ba2b773
12-06 19:06:19.720  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@41dd403
12-06 19:06:19.880  7951  7980 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:06:20.260  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:06:20.260  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:06:20.268  7951  7951 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:06:20.268  7951  7951 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:06:21.347  7951  7985 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#46) as ready
12-06 19:06:21.347  7951  7985 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#47) as ready
12-06 19:06:21.593  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c596dcb
12-06 19:06:27.425  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:27.426  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:27.426  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:35.405  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@13daa24
12-06 19:06:35.412  7951  7951 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:06:39.561  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:39.561  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:39.561  7951  7951 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:06:47.865  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9436cb9
12-06 19:06:47.876  7951  7951 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:06:58.889  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@68790b6
12-06 19:07:02.527  7951  7951 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:07:02.527  7951  7951 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:07:02.650  7951  7951 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:07:02.650  7951  7951 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:07:11.110  7951  7951 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7f55fbc
12-06 19:07:11.117  7951  7951 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:07:11.118  7951  7951 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:07:11.118  7951  7951 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
