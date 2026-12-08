# Plenty Maps screen check

## Problems

- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.2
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
  - Date format, Region default: 12/08/2026
  - Time format, Region default: 12-hour
  - First day of the week, Region default: Sunday
- About
  - Privacy policy (opens com.android.chrome)
  - About CoMaps
  - Version, 0.20.2 (3002)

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
## Where the window focus and the activity manager disagreed
```
```
## Activity manager (Plenty Maps)
```
anager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:13:46.741   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +656ms
12-08 03:14:22.083   522   540 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:14:22.314   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +229ms
12-08 03:14:45.534   522  2216 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:14:45.782   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +253ms
12-08 03:16:13.849   522  2199 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:16:14.488   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +660ms
12-08 03:16:48.219   522   914 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:16:48.677   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +738ms
12-08 03:16:55.667   522  1184 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:16:55.890   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +228ms
12-08 03:17:08.288   522  1184 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:17:08.847   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +528ms
12-08 03:17:25.680   522   796 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-08 03:19:13.835   522   911 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:19:14.205   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +373ms
12-08 03:19:43.154   522  2435 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:19:43.657   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +490ms
12-08 03:19:48.200   522  2460 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:19:48.426   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +227ms
12-08 03:20:07.840   522  2444 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:20:08.430   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +644ms
12-08 03:20:45.251   522  1908 I ActivityTaskManager: Add Task{c6230c8 #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{aa20dfd #14 type=standard A=10192:org.plentysoftware.maps}
12-08 03:20:45.266   522  1908 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:20:45.922   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +812ms
12-08 03:20:45.933   522   540 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:20:46.171   522   912 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:20:46.455   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +468ms
12-08 03:21:03.502   522  2464 I ActivityTaskManager: Add Task{aa20dfd #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{6dd8449 #15 type=standard A=10192:org.plentysoftware.maps}
12-08 03:21:03.533   522  2464 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:21:03.961   522  1979 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:03.961   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +445ms
12-08 03:21:04.386   522   912 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:05.100   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +719ms
12-08 03:21:22.664   522  2460 I ActivityTaskManager: Add Task{6dd8449 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2ae330c #16 type=standard A=10192:org.plentysoftware.maps}
12-08 03:21:22.671   522  2460 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:21:23.732   522  2445 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:23.756   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s81ms
12-08 03:21:23.852   522  2464 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:25.119   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s272ms
12-08 03:22:02.247   522  2460 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:22:03.424   522   545 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s201ms
```
## App log (warnings and errors)
```
he application manifest.
12-08 03:16:48.399  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:16:48.399  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:16:55.746  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:16:55.746  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:17:00.526  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:17:00.526  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:17:00.531  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:17:00.531  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:17:00.964  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@34fc6ba
12-08 03:17:01.776  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:17:01.776  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:17:02.406  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d0a0997
12-08 03:17:08.538  6256  6256 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{ee44d46 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 03:17:24.628  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@32333474 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@892df9e
12-08 03:17:25.748  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:17:25.748  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:17:26.841  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@599f982
12-08 03:17:34.953  6256  6256 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 03:18:39.315  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:18:39.315  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:08.765  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:08.765  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:08.911  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:08.911  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:13.721  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@15f79c1
12-08 03:19:13.823  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:13.823  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:21.208  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@153e1c
12-08 03:19:27.052  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:27.052  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:27.239  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:27.239  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:27.364  6256  6256 W RecyclerView: No adapter attached; skipping layout
12-08 03:19:27.869  6256  6256 W RecyclerView: No adapter attached; skipping layout
12-08 03:19:36.756  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b853a23
12-08 03:19:36.775  6256  6256 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:19:36.775  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:19:36.775  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:19:54.117  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@efde37c
12-08 03:19:55.547  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8dea6de
12-08 03:20:08.098  6256  6256 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{30b0df1 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 03:20:15.357  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@32333474 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c5c1887
12-08 03:20:16.632  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4c53712
12-08 03:20:20.822  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:20:20.822  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:20:20.894  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:20:20.894  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:20:20.920  6256  6256 W RecyclerView: No adapter attached; skipping layout
12-08 03:20:21.330  6256  6256 W RecyclerView: No adapter attached; skipping layout
12-08 03:20:30.469  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8ac9b3
12-08 03:20:30.486  6256  6256 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:20:30.487  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:20:30.487  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:20:45.833  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d08197b
12-08 03:20:46.151  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:20:46.151  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:20:46.166  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:20:46.166  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:20:46.546  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7d4cb8b
12-08 03:21:04.325  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:21:04.325  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:21:04.375  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:21:04.377  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:21:04.688  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fb7d2cc
12-08 03:21:04.798  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8a44fd6
12-08 03:21:22.776  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@82201e2
12-08 03:21:23.289  6256  6256 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:21:23.423  6256  6326 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:21:23.810  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:21:23.810  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:21:23.846  6256  6256 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:21:23.846  6256  6256 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:21:25.001  6256  6331 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#82) as ready
12-08 03:21:25.001  6256  6331 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#83) as ready
12-08 03:21:25.628  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d2e9d6c
12-08 03:21:33.681  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:33.681  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:33.681  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:43.312  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9396c5
12-08 03:21:43.342  6256  6256 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:21:47.711  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:47.712  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:47.718  6256  6256 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:21:57.952  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@eca1b71
12-08 03:21:57.970  6256  6256 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:22:09.967  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fc35e2f
12-08 03:22:13.925  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:22:13.925  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:22:14.106  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:22:14.106  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:22:24.829  6256  6256 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4cbac3
12-08 03:22:24.838  6256  6256 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:22:24.839  6256  6256 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:22:24.839  6256  6256 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
