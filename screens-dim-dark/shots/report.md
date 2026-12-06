# Plenty Maps screen check

## Problems

- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.1
- screen: dim-dark, 1080x2400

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
- settings: 13 rows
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
  - Language and region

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
  - Your lists and tracks
  - What's stored
- Other ways to sync
  - Sync with your other phone, Off
  - Sync through a folder, Off
- Notifications
  - Notification settings (opens com.android.settings)
- Permissions
  - Notifications, Allowed (opens com.android.settings)
  - Camera, Allowed (opens com.android.settings)
  - Location, Allowed (opens com.android.settings)
  - App permissions (opens com.android.settings)
- Format
  - Units, Metric
  - Temperature, Region default: Fahrenheit (°F)
  - Currency, Region default: US Dollar (USD)
  - Date format, Region default: 12/06/2026
  - Time format, Region default: 12-hour
  - First day of the week, Region default: Sunday
- About
  - Privacy policy (opens com.android.chrome)
  - About CoMaps
  - Version, 0.20.1 (3001)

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
```
## Activity manager (Plenty Maps)
```
Manager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:21:16.044   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +439ms
12-06 23:21:43.827   524  2152 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:21:44.069   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +230ms
12-06 23:22:07.293   524  2428 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:22:07.625   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +297ms
12-06 23:23:35.164   524   598 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:23:35.657   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +495ms
12-06 23:24:09.352   524   598 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:24:09.692   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +319ms
12-06 23:24:17.132   524   910 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:24:17.331   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +200ms
12-06 23:24:29.445   524  2007 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:24:29.989   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +558ms
12-06 23:24:47.030   524  2429 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 23:26:01.059   524  1448 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:26:01.534   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +477ms
12-06 23:26:30.315   524   909 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:26:30.799   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +431ms
12-06 23:26:35.393   524  2168 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:26:35.681   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +287ms
12-06 23:26:55.533   524  2152 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:26:56.049   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +564ms
12-06 23:27:33.246   524  2367 I ActivityTaskManager: Add Task{a443501 #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{3744ad6 #14 type=standard A=10192:org.plentysoftware.maps}
12-06 23:27:33.283   524  2367 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:27:34.569   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s351ms
12-06 23:27:34.571   524   537 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:27:34.781   524   537 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:27:35.925   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s352ms
12-06 23:27:52.476   524  2307 I ActivityTaskManager: Add Task{3744ad6 #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{c66b2c3 #15 type=standard A=10192:org.plentysoftware.maps}
12-06 23:27:52.477   524  2307 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:27:53.192   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +718ms
12-06 23:27:53.211   524  1448 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:27:53.343   524  2171 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:27:53.514   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +313ms
12-06 23:28:10.545   524  2704 I ActivityTaskManager: Add Task{c66b2c3 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{748e7a6 #16 type=standard A=10192:org.plentysoftware.maps}
12-06 23:28:10.546   524  2704 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:28:11.083   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +610ms
12-06 23:28:11.128   524  1001 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:28:11.222   524   537 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:28:11.433   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +295ms
12-06 23:28:48.229   524  2429 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:28:49.096   524   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +870ms
```
## App log (warnings and errors)
```
ation manifest.
12-06 23:24:17.203  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:24:17.203  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:24:21.981  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:24:21.981  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:24:21.987  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:24:21.987  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:24:22.404  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@161ca83
12-06 23:24:23.231  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:24:23.231  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:24:23.813  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4124b58
12-06 23:24:29.679  6123  6123 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{c310f95 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 23:24:40.984  6123  6123 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 23:24:46.018  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@196214895 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@edc6b82
12-06 23:24:47.097  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:24:47.097  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:24:48.054  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9b0e826
12-06 23:25:27.483  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:25:27.483  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:25:56.111  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:25:56.111  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:25:56.238  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:25:56.238  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:26:00.790  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c110b6a
12-06 23:26:00.962  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:26:00.962  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:26:08.153  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@3831ac3
12-06 23:26:13.839  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:26:13.839  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:26:14.020  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:26:14.020  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:26:14.054  6123  6123 W RecyclerView: No adapter attached; skipping layout
12-06 23:26:14.458  6123  6123 W RecyclerView: No adapter attached; skipping layout
12-06 23:26:23.967  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bb9d0a0
12-06 23:26:24.117  6123  6123 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:26:24.122  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:26:24.122  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:26:41.343  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bb3ef1d
12-06 23:26:42.932  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ea343f
12-06 23:26:55.787  6123  6123 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{39b5b4a VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 23:27:03.111  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@196214895 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@5a59fbc
12-06 23:27:04.265  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1dcdfb4
12-06 23:27:07.029  6123  6123 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 23:27:08.512  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:27:08.512  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:27:08.652  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:27:08.652  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:27:08.665  6123  6123 W RecyclerView: No adapter attached; skipping layout
12-06 23:27:09.208  6123  6123 W RecyclerView: No adapter attached; skipping layout
12-06 23:27:13.412  6123  6123 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 23:27:18.107  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4e9b2d1
12-06 23:27:18.121  6123  6123 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:27:18.121  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:27:18.121  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:27:33.701  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@43b8b94
12-06 23:27:34.065  6123  6123 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:27:34.147  6123  6150 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:27:34.761  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:27:34.761  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:27:34.777  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:27:34.777  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:27:35.919  6123  6155 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#68) as ready
12-06 23:27:35.920  6123  6155 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#69) as ready
12-06 23:27:36.778  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4fae725
12-06 23:27:53.066  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e0f0b3
12-06 23:27:53.321  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:27:53.321  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:27:53.340  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:27:53.340  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:27:53.586  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@644d012
12-06 23:28:11.020  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@689f30
12-06 23:28:11.198  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:28:11.198  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:28:11.217  6123  6123 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:28:11.217  6123  6123 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:28:11.457  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@411103b
12-06 23:28:19.108  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:19.113  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:19.114  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:28.513  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@90e0c7d
12-06 23:28:28.538  6123  6123 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:28:33.783  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:33.783  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:33.783  6123  6123 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:28:43.909  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5d3ffcf
12-06 23:28:43.957  6123  6123 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:28:55.966  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@99c1f27
12-06 23:28:59.562  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:28:59.562  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:28:59.689  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:28:59.689  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:29:10.139  6123  6123 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4110a3b
12-06 23:29:10.159  6123  6123 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:29:10.160  6123  6123 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:29:10.160  6123  6123 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
