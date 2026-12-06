# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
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
  - Version, 0.20.0 (3000)
  - About Version
  - Made by, Plenty Software (opens com.android.chrome)
  - Licence, GPL-3.0 (opens com.android.chrome)
  - About Licence
  - Source code (opens com.android.chrome)
  - What's new (opens com.android.chrome)
  - Fossify
  - About Fossify
  - CoMaps: the map engine and the maps (opens com.android.chrome)
  - Organic Maps, where CoMaps began (opens com.android.chrome)
  - © OpenStreetMap contributors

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
tivity for user 0: +779ms
12-06 07:41:21.959   519   898 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:41:22.145   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +185ms
12-06 07:41:54.226   519   909 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:41:54.591   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +375ms
12-06 07:42:27.301   519   897 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:42:27.727   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +425ms
12-06 07:42:34.832   519  2059 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:42:35.467   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +643ms
12-06 07:42:47.212   519   826 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:42:47.768   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +606ms
12-06 07:43:03.524   519  1814 W ActivityTaskManager: Duplicate finish request for r=ActivityRecord{395dd95 u0 org.plentysoftware.maps/.MapsSettingsActivity t10 f}}
12-06 07:43:03.526   519  1814 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 07:44:47.380   519  1962 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:44:47.740   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +368ms
12-06 07:45:07.934   519  2059 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:45:08.389   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +453ms
12-06 07:45:37.396   519  2059 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:45:37.829   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +418ms
12-06 07:45:42.468   519  2313 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:45:42.622   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +141ms
12-06 07:46:05.471   519  2059 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:46:05.853   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +387ms
12-06 07:46:42.281   519   826 I ActivityTaskManager: Add Task{d2830bf #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{c193e28 #21 type=standard A=10192:org.plentysoftware.maps}
12-06 07:46:42.283   519   826 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:46:43.023   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +785ms
12-06 07:46:43.043   519  2308 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:46:43.220   519   826 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:46:43.442   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +371ms
12-06 07:47:00.587   519   907 I ActivityTaskManager: Add Task{c193e28 #21 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2d56873 #22 type=standard A=10192:org.plentysoftware.maps}
12-06 07:47:00.648   519   907 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:47:01.182   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +606ms
12-06 07:47:01.228   519  1962 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:47:01.352   519   897 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:47:01.561   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +332ms
12-06 07:47:18.166   519   910 I ActivityTaskManager: Add Task{2d56873 #22 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ab7df43 #23 type=standard A=10192:org.plentysoftware.maps}
12-06 07:47:18.173   519   910 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:47:19.007   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +845ms
12-06 07:47:19.018   519   907 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:47:19.372   519  2308 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:47:19.670   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +612ms
12-06 07:47:52.917   519  1962 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:47:53.292   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +419ms
```
## App log (warnings and errors)
```
ation.
12-06 07:42:39.337  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:42:39.623  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@528f515
12-06 07:42:40.608  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:42:40.608  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:42:41.027  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4ab9a80
12-06 07:42:47.473  5865  5865 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{4769f16 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:43:02.434  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@211143178 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c2bc08b
12-06 07:43:03.617  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:43:03.617  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:43:04.279  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c55cb23
12-06 07:43:12.722  5865  5865 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 07:44:35.580  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:44:35.580  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:44:35.988  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:44:35.988  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:44:53.531  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1d03273
12-06 07:44:56.727  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:44:56.727  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:03.350  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:03.350  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:03.421  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:03.421  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:07.893  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7bb187e
12-06 07:45:07.921  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:07.921  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:14.887  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@2999c4
12-06 07:45:20.661  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:20.661  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:20.745  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:20.745  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:20.755  5865  5865 W RecyclerView: No adapter attached; skipping layout
12-06 07:45:21.146  5865  5865 W RecyclerView: No adapter attached; skipping layout
12-06 07:45:30.932  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ccbecf
12-06 07:45:30.952  5865  5865 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:45:30.952  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:45:30.952  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:45:47.954  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@74270db
12-06 07:45:49.430  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@17ed0f2
12-06 07:45:51.019  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@38e6ca5
12-06 07:45:52.417  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e76f275
12-06 07:45:52.957  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@974a9f0
12-06 07:46:05.605  5865  5865 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{489e9c9 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:46:12.638  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@211143178 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@5ddc30d
12-06 07:46:13.633  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a1adf5
12-06 07:46:16.793  5865  5865 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 07:46:18.132  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:46:18.132  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:46:18.325  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:46:18.325  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:46:18.458  5865  5865 W RecyclerView: No adapter attached; skipping layout
12-06 07:46:18.826  5865  5865 W RecyclerView: No adapter attached; skipping layout
12-06 07:46:22.911  5865  5865 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 07:46:27.498  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@11f8f78
12-06 07:46:27.508  5865  5865 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:46:27.508  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:46:27.508  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:46:42.761  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6f39aac
12-06 07:46:43.193  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:46:43.193  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:46:43.216  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:46:43.216  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:46:43.724  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b3a2bb3
12-06 07:47:01.132  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2ea584c
12-06 07:47:01.304  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:47:01.304  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:47:01.330  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:47:01.330  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:47:01.698  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@eaeaeb
12-06 07:47:18.800  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c85e43e
12-06 07:47:19.321  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:47:19.321  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:47:19.358  5865  5865 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:47:19.358  5865  5865 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:47:19.718  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ef289e8
12-06 07:47:26.229  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:26.230  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:26.231  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:35.015  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dd2c491
12-06 07:47:35.025  5865  5865 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:47:39.464  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:39.465  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:39.465  5865  5865 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:47:48.371  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6843043
12-06 07:47:48.377  5865  5865 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:48:00.378  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cf2daf6
12-06 07:48:04.157  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:48:04.157  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:48:04.314  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:48:04.314  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:48:13.562  5865  5865 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@76d84ef
12-06 07:48:13.576  5865  5865 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:48:13.577  5865  5865 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:48:13.577  5865  5865 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
