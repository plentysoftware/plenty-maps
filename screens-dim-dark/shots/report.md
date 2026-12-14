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
  - Save maps to, Internal private storage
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
  - Date format, Region default: 12/14/2026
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
ctivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +172ms
12-14 04:21:22.954   517  2692 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:21:23.123   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +161ms
12-14 04:21:50.385   517   531 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:21:50.516   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +136ms
12-14 04:22:12.806   517  1875 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:22:12.941   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +130ms
12-14 04:23:36.336   517  1080 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:23:36.691   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +355ms
12-14 04:24:07.788   517  2724 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:24:08.163   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +349ms
12-14 04:24:15.283   517   586 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:24:15.476   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +165ms
12-14 04:24:26.953   517  1872 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:24:27.502   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +547ms
12-14 04:24:42.968   517  1080 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-14 04:26:51.925   517  1621 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:26:52.440   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +551ms
12-14 04:27:18.990   517  2721 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:27:19.304   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +315ms
12-14 04:27:23.966   517  2568 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:27:24.058   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +90ms
12-14 04:27:43.129   517  1873 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:27:43.553   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +433ms
12-14 04:28:17.468   517   741 I ActivityTaskManager: Add Task{55857e6 #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{10f61b1 #14 type=standard A=10192:org.plentysoftware.maps}
12-14 04:28:17.472   517   741 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:28:17.979   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +513ms
12-14 04:28:17.987   517  2700 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:18.182   517   741 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:18.369   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +380ms
12-14 04:28:33.632   517  2700 I ActivityTaskManager: Add Task{10f61b1 #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5f85e3d #15 type=standard A=10192:org.plentysoftware.maps}
12-14 04:28:33.633   517  2700 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:28:34.197   517   895 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:34.426   517  2700 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:34.660   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s31ms
12-14 04:28:51.036   517  1873 I ActivityTaskManager: Add Task{5f85e3d #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ccaf643 #16 type=standard A=10192:org.plentysoftware.maps}
12-14 04:28:51.115   517  1873 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:28:51.917   517  1859 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:51.919   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +912ms
12-14 04:28:51.967   517  2568 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:28:53.093   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s173ms
12-14 04:29:24.552   517  1373 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:29:25.252   517   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +705ms
```
## App log (warnings and errors)
```
cation manifest.
12-14 04:24:15.353  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:24:15.353  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:24:19.768  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:24:19.768  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:24:19.773  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:24:19.773  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:24:20.080  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3632723
12-14 04:24:21.009  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:24:21.009  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:24:21.449  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a97bdea
12-14 04:24:27.296  5995  5995 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{3d7049d VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 04:24:41.912  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@201277221 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d4ea4d5
12-14 04:24:43.020  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:24:43.020  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:24:43.999  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@286cf09
12-14 04:24:52.261  5995  5995 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 04:26:19.773  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:26:19.773  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:26:47.304  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:26:47.304  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:26:47.416  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:26:47.416  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:26:51.809  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@45d2e8d
12-14 04:26:51.873  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:26:51.873  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:26:58.713  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@12516f0
12-14 04:27:04.266  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:27:04.266  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:27:04.603  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:27:04.603  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:27:04.672  5995  5995 W RecyclerView: No adapter attached; skipping layout
12-14 04:27:04.976  5995  5995 W RecyclerView: No adapter attached; skipping layout
12-14 04:27:13.056  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66be23
12-14 04:27:13.065  5995  5995 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:27:13.066  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:27:13.066  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:27:29.496  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@87f577c
12-14 04:27:31.046  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@69cfade
12-14 04:27:43.326  5995  5995 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{8d31598 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 04:27:50.303  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@201277221 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@5ad5c87
12-14 04:27:51.487  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@718b574
12-14 04:27:54.271  5995  5995 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-14 04:27:55.634  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:27:55.634  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:27:55.712  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:27:55.712  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:27:55.750  5995  5995 W RecyclerView: No adapter attached; skipping layout
12-14 04:27:56.212  5995  5995 W RecyclerView: No adapter attached; skipping layout
12-14 04:28:00.552  5995  5995 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 04:28:04.159  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5b9f22
12-14 04:28:04.166  5995  5995 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:28:04.167  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:28:04.167  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:28:18.170  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:28:18.170  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:28:18.179  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:28:18.179  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:28:18.266  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e3c9664
12-14 04:28:18.421  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1ea2c4c
12-14 04:28:34.402  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:28:34.402  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:28:34.418  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:28:34.418  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:28:34.533  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2a8d8ff
12-14 04:28:34.541  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e228798
12-14 04:28:51.372  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@abe5d73
12-14 04:28:51.720  5995  6022 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 04:28:51.908  5995  5995 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 04:28:51.954  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:28:51.954  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:28:51.965  5995  5995 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:28:51.965  5995  5995 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:28:53.079  5995  6027 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#80) as ready
12-14 04:28:53.080  5995  6027 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#81) as ready
12-14 04:28:53.265  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6f9116c
12-14 04:28:59.165  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:28:59.166  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:28:59.166  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:29:07.716  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@68c734b
12-14 04:29:07.720  5995  5995 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:29:11.739  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:29:11.739  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:29:11.739  5995  5995 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:29:20.418  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b7995d7
12-14 04:29:20.428  5995  5995 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:29:31.670  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b6222f
12-14 04:29:35.282  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:29:35.282  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:29:35.366  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:29:35.366  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:29:44.462  5995  5995 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5fc6a72
12-14 04:29:44.493  5995  5995 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:29:44.505  5995  5995 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:29:44.505  5995  5995 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
