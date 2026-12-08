# Plenty Maps screen check

## Problems

- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.3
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
  - Accessibility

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
  - Version, 0.20.3 (3003)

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
12-08 05:11:14.056   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +271ms
12-08 05:11:41.626   521  2776 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:11:41.881   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +197ms
12-08 05:12:04.532   521  2746 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:12:04.695   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +168ms
12-08 05:13:29.959   521  2201 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:13:30.390   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +394ms
12-08 05:14:02.595   521  1832 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:14:03.250   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +673ms
12-08 05:14:10.124   521   534 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:14:10.333   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +207ms
12-08 05:14:22.258   521  2086 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:14:22.699   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +441ms
12-08 05:14:38.656   521  2746 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-08 05:16:43.698   521   918 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:16:44.086   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +394ms
12-08 05:17:11.881   521  2776 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:17:12.313   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +434ms
12-08 05:17:16.896   521   918 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:17:17.065   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +145ms
12-08 05:17:36.300   521   918 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:17:36.773   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +469ms
12-08 05:18:11.743   521  2770 I ActivityTaskManager: Add Task{6e9481c #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f95ce9c #14 type=standard A=10192:org.plentysoftware.maps}
12-08 05:18:11.745   521  2770 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 05:18:12.628   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +806ms
12-08 05:18:12.633   521  2586 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:12.732   521  2649 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:14.239   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s597ms
12-08 05:18:32.236   521   917 I ActivityTaskManager: Add Task{f95ce9c #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{355128d #15 type=standard A=10192:org.plentysoftware.maps}
12-08 05:18:32.237   521   917 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 05:18:32.798   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +588ms
12-08 05:18:32.902   521   917 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:32.990   521   917 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:33.259   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +356ms
12-08 05:18:49.515   521   968 I ActivityTaskManager: Add Task{355128d #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{279935a #16 type=standard A=10192:org.plentysoftware.maps}
12-08 05:18:49.603   521   968 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 05:18:50.489   521   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:50.493   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s4ms
12-08 05:18:50.568   521   535 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:18:51.716   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s221ms
12-08 05:19:27.858   521  2650 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 05:19:28.911   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s35ms
```
## App log (warnings and errors)
```
edCallback="true"' in the application manifest.
12-08 05:14:10.226  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:14:10.226  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:14:14.778  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:14:14.778  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:14:14.782  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:14:14.782  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:14:15.163  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4dbaccf
12-08 05:14:16.021  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:14:16.021  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:14:16.747  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@57688e6
12-08 05:14:22.539  6343  6343 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{f9b2ea1 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 05:14:37.622  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@159068881 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@7679b1e
12-08 05:14:38.712  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:14:38.712  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:14:39.625  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@19cdd02
12-08 05:14:47.960  6343  6343 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 05:16:11.267  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:11.267  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:39.061  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:39.061  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:39.154  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:39.154  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:43.628  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5651e0e
12-08 05:16:43.682  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:43.682  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:50.716  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@c235ba5
12-08 05:16:56.409  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:56.409  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:56.649  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:16:56.649  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:16:56.686  6343  6343 W RecyclerView: No adapter attached; skipping layout
12-08 05:16:56.946  6343  6343 W RecyclerView: No adapter attached; skipping layout
12-08 05:17:05.954  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a691bcd
12-08 05:17:05.978  6343  6343 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 05:17:05.981  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:17:05.981  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:17:22.659  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8fbeb51
12-08 05:17:24.026  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a329210
12-08 05:17:36.541  6343  6343 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{8a167ee VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 05:17:43.716  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@159068881 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@839d1c0
12-08 05:17:44.924  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@647b0aa
12-08 05:17:49.036  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:17:49.036  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:17:49.137  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:17:49.137  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:17:49.187  6343  6343 W RecyclerView: No adapter attached; skipping layout
12-08 05:17:49.652  6343  6343 W RecyclerView: No adapter attached; skipping layout
12-08 05:17:57.821  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9954b3c
12-08 05:17:57.839  6343  6343 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 05:17:57.847  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:17:57.847  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:18:12.144  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@67ce21d
12-08 05:18:12.539  6343  6343 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 05:18:12.716  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 05:18:12.716  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 05:18:12.728  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 05:18:12.728  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 05:18:12.756  6343  6371 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 05:18:14.537  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cdce320
12-08 05:18:32.973  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 05:18:32.973  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 05:18:32.986  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 05:18:32.986  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 05:18:33.103  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7534346
12-08 05:18:33.328  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d94fbc8
12-08 05:18:49.864  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5a51e48
12-08 05:18:50.101  6343  6343 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 05:18:50.212  6343  6371 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 05:18:50.557  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 05:18:50.557  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 05:18:50.565  6343  6343 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 05:18:50.565  6343  6343 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 05:18:51.704  6343  6376 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#82) as ready
12-08 05:18:51.705  6343  6376 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#83) as ready
12-08 05:18:52.210  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6f3529c
12-08 05:19:00.858  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:00.865  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:00.866  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:09.752  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@448c172
12-08 05:19:09.759  6343  6343 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 05:19:13.892  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:13.897  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:13.897  6343  6343 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 05:19:23.756  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ad9af92
12-08 05:19:23.767  6343  6343 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 05:19:35.471  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a082d3b
12-08 05:19:39.025  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:19:39.025  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:19:39.170  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:19:39.170  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 05:19:49.001  6343  6343 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@409cce9
12-08 05:19:49.015  6343  6343 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 05:19:49.016  6343  6343 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 05:19:49.016  6343  6343 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
