# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.2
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
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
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
  - Automatically open third-party links (opens com.google.android.apps.nexuslauncher)
- Your data
  - Choose what to export
  - Choose what to import (opens com.google.android.apps.nexuslauncher)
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
  - Notification settings (opens com.google.android.apps.nexuslauncher)
- Permissions
  - Notifications, Allowed (opens com.google.android.apps.nexuslauncher)
  - Camera, Allowed (opens com.google.android.apps.nexuslauncher)
  - Location, Allowed (opens com.google.android.apps.nexuslauncher)
  - App permissions (opens com.google.android.apps.nexuslauncher)
- Format
  - Units, Metric
  - Temperature, Region default: Fahrenheit (°F)
  - Currency, Region default: US Dollar (USD)
  - Date format, Region default: 12/08/2026
  - Time format, Region default: 12-hour
  - First day of the week, Region default: Sunday
- About
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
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
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{ea79f05 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{b386c04 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/app.organicmaps.MwmActivity
mCurrentFocus=Window{ea79f05 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{b386c04 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{ea79f05 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{b386c04 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
```
## Activity manager (Plenty Maps)
```
E_WINDOW) result code=0
12-08 03:20:21.953   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +280ms
12-08 03:20:41.269   520  2762 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:20:41.754   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +486ms
12-08 03:21:08.923   520   593 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:09.593   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +740ms
12-08 03:21:13.865   520   593 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:13.971   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +103ms
12-08 03:21:44.806   520  2124 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:21:45.045   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +257ms
12-08 03:22:15.564   520  2762 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:22:15.968   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +400ms
12-08 03:22:22.925   520  2441 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:22:23.296   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +378ms
12-08 03:22:34.667   520  2762 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:22:34.969   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +293ms
12-08 03:22:50.177   520  2085 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-08 03:25:19.295   520  2610 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:25:19.576   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +287ms
12-08 03:25:38.809   520   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:25:39.121   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +287ms
12-08 03:26:06.610   520  1391 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:26:06.867   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +283ms
12-08 03:26:11.578   520  2319 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:26:11.696   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +118ms
12-08 03:26:33.870   520  2111 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:26:34.219   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +347ms
12-08 03:27:09.861   520   916 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:27:10.431   520  2762 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:10.569   520   597 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:11.620   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s789ms
12-08 03:27:27.277   520   916 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:27:27.831   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +560ms
12-08 03:27:27.832   520   905 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:27.899   520  2762 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:28.952   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s119ms
12-08 03:27:44.299   520   905 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 03:27:44.771   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +478ms
12-08 03:27:44.774   520   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:44.865   520   905 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:27:45.980   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s199ms
12-08 03:28:16.813   520   905 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 03:28:17.497   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +707ms
```
## App log (warnings and errors)
```
lication.
12-08 03:22:28.620  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:22:28.912  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2f88f6f
12-08 03:22:34.749  6462  6462 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{5704fc0 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 03:22:49.119  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@33666877 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@7605250
12-08 03:22:50.199  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:22:50.199  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:22:50.829  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cdde41c
12-08 03:22:59.401  6462  6462 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 03:25:08.244  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:08.244  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:08.655  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:08.655  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:25.013  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aabf843
12-08 03:25:28.365  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:28.365  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:34.331  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:34.331  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:34.407  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:34.407  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:38.773  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@811108e
12-08 03:25:38.803  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:38.803  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:45.691  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@90a29bb
12-08 03:25:51.099  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:51.099  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:51.206  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:25:51.206  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:25:51.330  6462  6462 W RecyclerView: No adapter attached; skipping layout
12-08 03:25:51.594  6462  6462 W RecyclerView: No adapter attached; skipping layout
12-08 03:26:00.470  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9121108
12-08 03:26:00.521  6462  6462 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:26:00.525  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:26:00.525  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:26:16.875  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9c08ddc
12-08 03:26:19.936  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dd675c7
12-08 03:26:20.149  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc6d70d
12-08 03:26:20.169  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a8dc9c1
12-08 03:26:21.276  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6d3d976
12-08 03:26:34.075  6462  6462 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{b88f791 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 03:26:40.824  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@33666877 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@63fa66a
12-08 03:26:41.695  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@47a2383
12-08 03:26:46.061  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:26:46.061  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:26:46.152  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:26:46.152  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:26:46.174  6462  6462 W RecyclerView: No adapter attached; skipping layout
12-08 03:26:46.379  6462  6462 W RecyclerView: No adapter attached; skipping layout
12-08 03:26:55.465  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2a3b19
12-08 03:26:55.496  6462  6462 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:26:55.499  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:26:55.499  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:27:09.540  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3172dcc
12-08 03:27:10.128  6462  6497 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:27:10.427  6462  6462 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:27:10.550  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:27:10.551  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:27:10.564  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:27:10.565  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:27:11.776  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9ec007
12-08 03:27:27.020  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f08bd8
12-08 03:27:27.450  6462  6497 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:27:27.828  6462  6462 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:27:27.882  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:27:27.882  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:27:27.896  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:27:27.896  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:27:29.037  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5afcedf
12-08 03:27:43.906  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bc0050
12-08 03:27:44.382  6462  6497 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 03:27:44.768  6462  6462 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 03:27:44.849  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 03:27:44.849  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 03:27:44.861  6462  6462 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 03:27:44.861  6462  6462 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 03:27:46.120  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2f52942
12-08 03:27:51.905  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:27:51.906  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:27:51.906  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:28:00.109  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@56f0160
12-08 03:28:00.121  6462  6462 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:28:04.335  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:28:04.335  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:28:04.335  6462  6462 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 03:28:12.802  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d6a007c
12-08 03:28:12.811  6462  6462 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:28:23.866  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9d5f063
12-08 03:28:27.702  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:28:27.702  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:28:27.787  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:28:27.787  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 03:28:36.344  6462  6462 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dca8d51
12-08 03:28:36.366  6462  6462 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 03:28:36.367  6462  6462 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 03:28:36.367  6462  6462 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
