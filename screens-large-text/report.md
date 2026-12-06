# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
- screen: large-text, 1080x2400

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
- settings: 12 rows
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
  - Accessibility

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
  - Custom map server, CoMaps (opens com.google.android.apps.nexuslauncher)
  - Automatically open third-party links (opens com.google.android.apps.nexuslauncher)
- Your data
  - Choose what to export (opens com.google.android.apps.nexuslauncher)
  - Choose what to import (opens com.google.android.apps.nexuslauncher)
  - Move to a new phone (opens com.google.android.apps.nexuslauncher)
  - Import saved places (opens com.google.android.apps.nexuslauncher)
  - Export all saved places (opens com.google.android.apps.nexuslauncher)
  - What's stored (opens com.google.android.apps.nexuslauncher)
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

- Search Plenty Maps: changes the screen
- Map styles and layers: changes the screen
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
    topResumedActivity=ActivityRecord{3d216d7 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{527b4de u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{86dca7a u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{eab1d7 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{ab449f2 u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
re.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:21.993   526  1703 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:25.328   526  2567 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:38.588   526  2559 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:42.206   526   993 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:45.917   526  1687 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:49.625   526  1667 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-06 15:20:53.287   526  1687 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 6679
12-06 15:20:53.288   526  1687 I ActivityManager: Killing 6257:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 6679
12-06 15:20:53.289   526  1687 W ActivityTaskManager: Force removing ActivityRecord{e156156 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t150 f}}: app died, no saved state
12-06 15:20:53.738   526  1706 I ActivityTaskManager: Add Task{c31d437 #150 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{755efc7 #151 type=standard A=10192:org.plentysoftware.maps}
12-06 15:20:53.740   526  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 15:20:53.751   526   554 I ActivityManager: Start proc 6690:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 15:20:54.045   526   547 W WindowManager: Failed to deliver inset control state change to w=Window{e70330 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 15:20:54.095   526  1706 W WindowManager: Exception thrown during dispatchAppVisibility Window{e70330 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 15:20:54.104   526  1706 W WindowManager: Failed to deliver inset control state change to w=Window{e70330 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 15:20:54.555   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +905ms
12-06 15:20:54.816   526  1687 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:20:54.925   526  2206 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:20:55.977   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s145ms
12-06 15:21:11.803   526  2559 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:21:12.897   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s120ms
12-06 15:21:16.788   526   604 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:21:17.025   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +237ms
12-06 15:21:38.964   526  2567 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:21:39.583   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +618ms
12-06 15:22:15.433   526   945 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 15:22:16.184   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +840ms
12-06 15:22:16.187   526   945 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:16.254   526   945 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:17.386   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s197ms
12-06 15:22:33.218   526  1704 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 15:22:33.812   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +607ms
12-06 15:22:33.817   526  2591 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:33.869   526  2591 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:34.890   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s58ms
12-06 15:22:50.992   526  2567 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 15:22:51.651   526  1699 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:51.656   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +665ms
12-06 15:22:51.742   526   540 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:22:53.018   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s277ms
12-06 15:23:25.434   526  1699 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 15:23:26.074   526   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +643ms
```
## App log (warnings and errors)
```
n/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 15:20:55.796  6690  6781 W OMcore  : (Thread-20) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 15:20:55.801  6690  6781 W OMcore  : (Thread-20) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 15:20:56.092  6690  6690 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 15:20:56.195  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@42bba66
12-06 15:20:56.818  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 15:20:56.821  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 15:20:56.822  6690  6781 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 15:20:59.696  6690  6697 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 15:21:22.218  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@57d2b46
12-06 15:21:22.440  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@80eafc
12-06 15:21:25.264  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e805f6d
12-06 15:21:26.609  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@615e7b5
12-06 15:21:26.915  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6c6bf77
12-06 15:21:39.364  6690  6690 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{7efb713 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 15:21:46.085  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@92196401 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2bbef20
12-06 15:21:47.080  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bf5130a
12-06 15:21:51.426  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:21:51.426  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 15:21:51.572  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:21:51.572  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 15:21:51.721  6690  6690 W RecyclerView: No adapter attached; skipping layout
12-06 15:21:52.171  6690  6690 W RecyclerView: No adapter attached; skipping layout
12-06 15:21:56.329  6690  6690 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 15:22:00.966  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2ccae1b
12-06 15:22:00.973  6690  6690 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 15:22:00.974  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:22:00.974  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 15:22:15.109  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ab2e732
12-06 15:22:15.664  6690  6721 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 15:22:16.180  6690  6690 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 15:22:16.240  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 15:22:16.240  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 15:22:16.250  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 15:22:16.250  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 15:22:17.381  6690  6726 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#33) as ready
12-06 15:22:17.383  6690  6726 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#34) as ready
12-06 15:22:17.654  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7408ec8
12-06 15:22:33.053  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e27678a
12-06 15:22:33.457  6690  6690 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 15:22:33.572  6690  6721 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 15:22:33.855  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 15:22:33.855  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 15:22:33.867  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 15:22:33.867  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 15:22:35.260  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6d701be
12-06 15:22:50.784  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4f2b553
12-06 15:22:51.169  6690  6690 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 15:22:51.353  6690  6721 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 15:22:51.729  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 15:22:51.729  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 15:22:51.739  6690  6690 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 15:22:51.739  6690  6690 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 15:22:52.947  6690  6726 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#45) as ready
12-06 15:22:52.947  6690  6726 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#46) as ready
12-06 15:22:53.210  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3d7f7f7
12-06 15:22:59.152  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:22:59.153  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:22:59.153  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:23:08.051  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6f45fa0
12-06 15:23:08.060  6690  6690 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 15:23:12.504  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:23:12.504  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:23:12.510  6690  6690 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 15:23:21.425  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a08b245
12-06 15:23:21.439  6690  6690 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 15:23:32.751  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@13ddfa3
12-06 15:23:36.456  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:23:36.456  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 15:23:36.579  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:23:36.579  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 15:23:45.608  6690  6690 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9f01691
12-06 15:23:45.617  6690  6690 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 15:23:45.627  6690  6690 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 15:23:45.627  6690  6690 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
