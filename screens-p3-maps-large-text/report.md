# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.1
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
## Activity manager (Plenty Maps)
```
rg.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:48:50.902   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +472ms
12-06 16:48:55.473   522  1973 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:48:55.661   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +191ms
12-06 16:49:32.350   522  2205 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:49:32.915   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +669ms
12-06 16:50:09.882   522   914 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:50:10.402   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +516ms
12-06 16:50:17.744   522  2282 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:50:18.027   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +285ms
12-06 16:50:30.096   522  1926 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:50:30.751   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +655ms
12-06 16:50:47.684   522   914 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 16:53:14.300   522  2475 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:53:14.647   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +354ms
12-06 16:53:35.629   522   536 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:53:36.347   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +708ms
12-06 16:54:10.166   522  2282 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:54:10.552   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +390ms
12-06 16:54:15.235   522   914 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:54:15.403   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +152ms
12-06 16:54:38.527   522   914 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:54:39.147   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +622ms
12-06 16:55:27.520   522  2191 I ActivityTaskManager: Add Task{bcaa541 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{3d1576f #13 type=standard A=10192:org.plentysoftware.maps}
12-06 16:55:27.528   522  2191 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:55:28.341   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +880ms
12-06 16:55:28.342   522  2474 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:55:28.660   522  2137 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:55:29.011   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +350ms
12-06 16:55:48.491   522  2477 I ActivityTaskManager: Add Task{3d1576f #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{cdf52ca #14 type=standard A=10192:org.plentysoftware.maps}
12-06 16:55:48.506   522  2477 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:55:49.304   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +872ms
12-06 16:55:49.321   522  2497 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:55:49.439   522  2477 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:55:49.747   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +428ms
12-06 16:56:09.861   522  2191 I ActivityTaskManager: Add Task{cdf52ca #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ef0961d #15 type=standard A=10192:org.plentysoftware.maps}
12-06 16:56:09.867   522  2191 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:56:10.521   522  2191 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:56:10.729   522  2191 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:56:11.229   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s374ms
12-06 16:56:49.986   522  1926 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:56:50.663   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +686ms
```
## App log (warnings and errors)
```
plication.
12-06 16:50:22.641  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:50:22.650  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:50:22.650  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:50:23.117  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@29b244
12-06 16:50:23.900  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:50:23.900  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:50:24.470  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c38a6ee
12-06 16:50:30.514  5740  5740 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{78d749b VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 16:50:46.625  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@192374051 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@821579c
12-06 16:50:47.751  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:50:47.751  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:50:48.872  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ae7467
12-06 16:53:02.461  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:02.461  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:02.886  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:02.886  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:20.669  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@139c6e3
12-06 16:53:23.967  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:23.967  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:30.390  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:30.390  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:30.561  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:30.561  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:35.447  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e896029
12-06 16:53:35.573  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:35.573  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:43.006  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@d627c0c
12-06 16:53:48.876  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:48.876  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:49.070  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:53:49.070  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:53:49.117  5740  5740 W RecyclerView: No adapter attached; skipping layout
12-06 16:53:49.511  5740  5740 W RecyclerView: No adapter attached; skipping layout
12-06 16:54:03.659  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@488eec3
12-06 16:54:03.670  5740  5740 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:54:03.670  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:54:03.670  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:54:20.886  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f2518
12-06 16:54:22.296  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e97c760
12-06 16:54:23.939  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@626232d
12-06 16:54:25.336  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@da3057f
12-06 16:54:25.788  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@640248e
12-06 16:54:38.678  5740  5740 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{675d6aa VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 16:54:46.793  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@192374051 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4a7006d
12-06 16:54:48.310  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d01c267
12-06 16:54:50.453  5740  5740 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 16:54:52.622  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:54:52.622  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:54:52.711  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:54:52.711  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:54:52.773  5740  5740 W RecyclerView: No adapter attached; skipping layout
12-06 16:54:53.380  5740  5740 W RecyclerView: No adapter attached; skipping layout
12-06 16:55:07.163  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@97f693b
12-06 16:55:07.197  5740  5740 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:55:07.201  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:55:07.201  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:55:28.156  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a4b039e
12-06 16:55:28.617  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:55:28.617  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:55:28.652  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:55:28.652  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:55:29.267  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3715e14
12-06 16:55:49.102  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ef96ff7
12-06 16:55:49.416  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:55:49.417  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:55:49.435  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:55:49.435  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:55:49.932  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e468b3f
12-06 16:56:10.695  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:56:10.697  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:56:10.724  5740  5740 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:56:10.724  5740  5740 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:56:10.938  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@50ed12e
12-06 16:56:10.981  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2d196e6
12-06 16:56:18.053  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:18.053  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:18.054  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:29.331  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@19e386c
12-06 16:56:29.361  5740  5740 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:56:34.020  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:34.020  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:34.028  5740  5740 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:56:45.480  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d01d348
12-06 16:56:45.490  5740  5740 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:56:57.767  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1567a79
12-06 16:57:01.662  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:57:01.662  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:57:01.772  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:57:01.772  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:57:14.264  5740  5740 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f5d5f17
12-06 16:57:14.277  5740  5740 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:57:14.279  5740  5740 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:57:14.279  5740  5740 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
