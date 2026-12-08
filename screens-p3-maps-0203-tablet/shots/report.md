# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.2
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
  - Search Plenty Maps
  - History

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
  - Accessibility
  - Language and region
  - Format
  - Privacy and security
  - Map privacy (opens com.android.chrome)
  - Help (opens com.android.chrome)
  - Send feedback
  - About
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
- Permissions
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
  - Notifications (opens com.android.chrome)
  - Make it yours
  - Accessibility
  - Language and region
  - Format
  - Privacy and security (opens com.android.chrome)
  - Map privacy
  - Advanced
  - Help (opens com.android.chrome)
  - Send feedback
  - About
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
```
## Where the window focus and the activity manager disagreed
```
```
## Activity manager (Plenty Maps)
```
ntysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:30:28.764   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +489ms
12-08 03:30:33.344   521  2355 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:30:33.497   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +158ms
12-08 03:31:09.477   521  2417 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:31:09.822   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +350ms
12-08 03:31:45.895   521  1855 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:31:46.366   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +551ms
12-08 03:31:53.889   521   930 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:31:54.181   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +292ms
12-08 03:32:06.732   521  1698 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:32:07.225   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +486ms
12-08 03:32:24.546   521  2360 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-08 03:35:30.554   521  2416 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:35:30.881   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +343ms
12-08 03:35:51.054   521   823 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:35:51.447   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +399ms
12-08 03:36:20.946   521  2361 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:36:21.476   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +526ms
12-08 03:36:25.996   521  1698 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:36:26.194   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +189ms
12-08 03:36:49.609   521  1698 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:36:50.070   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +474ms
12-08 03:37:30.368   521  1623 I ActivityTaskManager: Add Task{f7aabfc #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{b1d4d0b #21 type=standard A=10192:org.plentysoftware.maps}
12-08 03:37:30.374   521  1623 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:37:31.610   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s302ms
12-08 03:37:31.615   521  2125 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:37:32.015   521  2125 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:37:32.419   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +407ms
12-08 03:37:51.101   521   753 I ActivityTaskManager: Add Task{b1d4d0b #21 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{447dfef #22 type=standard A=10192:org.plentysoftware.maps}
12-08 03:37:51.107   521   753 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:37:52.180   521  1923 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:37:52.368   521  2417 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:37:53.656   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s510ms
12-08 03:38:13.245   521  2360 I ActivityTaskManager: Add Task{447dfef #22 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{86ece3a #23 type=standard A=10192:org.plentysoftware.maps}
12-08 03:38:13.267   521  2360 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:38:14.372   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s138ms
12-08 03:38:14.378   521  2360 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:38:14.494   521  2125 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:38:15.656   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s270ms
12-08 03:38:54.193   521  1923 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:38:55.196   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +997ms
```
## App log (warnings and errors)
```
nvokedCallback is not enabled for the application.
12-08 03:32:24.615  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:32:25.439  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ae810c2
12-08 03:32:33.922  6050  6050 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 03:35:18.624  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:18.624  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:19.065  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:19.065  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:37.347  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9e02290
12-08 03:35:40.236  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:40.236  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:46.460  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:46.460  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:46.601  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:46.601  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:50.985  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@93258d5
12-08 03:35:51.040  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:35:51.040  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:35:58.491  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@a8da3f2
12-08 03:36:04.425  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:36:04.425  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:36:04.632  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:36:04.632  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:36:04.660  6050  6050 W RecyclerView: No adapter attached; skipping layout
12-08 03:36:05.179  6050  6050 W RecyclerView: No adapter attached; skipping layout
12-08 03:36:14.396  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@208ea97
12-08 03:36:14.411  6050  6050 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:36:14.411  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:36:14.411  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:36:31.899  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e7181b5
12-08 03:36:33.001  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2f316aa
12-08 03:36:34.954  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@84eb1df
12-08 03:36:36.353  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@995e007
12-08 03:36:37.006  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8d38505
12-08 03:36:49.830  6050  6050 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{8717437 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 03:36:57.623  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@218355722 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2df91e0
12-08 03:36:58.595  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ff8e0c3
12-08 03:37:01.278  6050  6050 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-08 03:37:01.278  6050  6050 W FrameTracker: Missed SF frame:DISPLAY_HAL, 182208, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-08 03:37:03.014  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:37:03.014  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:37:03.217  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:37:03.217  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:37:03.232  6050  6050 W RecyclerView: No adapter attached; skipping layout
12-08 03:37:03.909  6050  6050 W RecyclerView: No adapter attached; skipping layout
12-08 03:37:07.918  6050  6050 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 03:37:14.244  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@23a31c7
12-08 03:37:14.277  6050  6050 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:37:14.278  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:37:14.278  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:37:31.961  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:37:31.962  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:37:32.009  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:37:32.011  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:37:32.280  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9020b55
12-08 03:37:32.287  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8b535e6
12-08 03:37:51.168  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4da2a2
12-08 03:37:51.569  6050  6050 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:37:51.636  6050  6093 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:37:52.341  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:37:52.342  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:37:52.363  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:37:52.363  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:37:53.570  6050  6100 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#60) as ready
12-08 03:37:53.576  6050  6100 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#61) as ready
12-08 03:37:54.201  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f8b2e06
12-08 03:38:13.742  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2dcb9f1
12-08 03:38:13.894  6050  6093 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:38:14.366  6050  6050 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:38:14.472  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:38:14.474  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:38:14.491  6050  6050 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:38:14.491  6050  6050 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:38:15.645  6050  6100 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#65) as ready
12-08 03:38:15.646  6050  6100 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#66) as ready
12-08 03:38:16.010  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@65618b5
12-08 03:38:24.281  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:24.282  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:24.282  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:34.622  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b3e7f66
12-08 03:38:34.632  6050  6050 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:38:39.016  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:39.016  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:39.020  6050  6050 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:38:50.023  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@86f9462
12-08 03:38:50.045  6050  6050 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:39:02.230  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b29a3cb
12-08 03:39:05.919  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:39:05.919  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:39:06.067  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:39:06.067  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:39:17.606  6050  6050 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4e15ff9
12-08 03:39:17.622  6050  6050 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:39:17.629  6050  6050 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:39:17.629  6050  6050 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
