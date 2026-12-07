# Plenty Maps screen check

## Problems

- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.2
- screen: normal, 1080x2400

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
  - Date format, Region default: 12/07/2026
  - Time format, Region default: 12-hour
  - First day of the week, Region default: Sunday
- About
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
  - About CoMaps
  - Version, 0.20.2 (3002)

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

## Everywhere else

- A place card (MwmActivity)
  - Save → MwmActivity
  - Directions → MwmActivity
  - Townsville Visitor Information Centre – City → MwmActivity
  - Flinders Street, 340 → MwmActivity
  - Share → MwmActivity
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.google.android.apps.nexuslauncher
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
- A place card, opened up (MwmActivity)
  - Flinders Street, 340 → MwmActivity
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.google.android.apps.nexuslauncher
  - +61 7 4721 3660 → com.google.android.apps.nexuslauncher
  - hello@townsvillenorthqueensland.com.au → com.google.android.apps.nexuslauncher
  - -19.259901, 146.817257 → MwmActivity
  - Open in another app → com.google.android.apps.nexuslauncher
  - Edit place → EditorActivity
- A dropped pin (MwmActivity)
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
  - Home, Tap to set → MwmActivity
  - Work, Tap to set → MwmActivity
  - Saved → BookmarkCategoriesActivity
  - Menu → MwmActivity
- Directions (MwmActivity)
- Menu (MwmActivity)
  - Download maps → DownloaderActivity
  - Add place to OpenStreetMap → MwmActivity
  - Share my location → MwmActivity
  - Settings → MapsSettingsActivity
- Download maps (DownloaderActivity)
  - Find map → DownloaderActivity
  - Australia → DownloaderActivity
  - World Overview → DownloaderActivity
  - World Overview (Coastlines) → DownloaderActivity
  - Check for updates → DownloaderActivity
- A saved list (BookmarkListActivity)
  - Search → BookmarkListActivity
  - More → BookmarkListActivity
  - Townsville Visitor Information Centre – City → MwmActivity
  - View on map → MwmActivity
- A saved list's menu (BookmarkListActivity)
  - Sort… → BookmarkListActivity
  - Export KMZ → BookmarkListActivity
  - Export GPX → BookmarkListActivity
  - Edit → BookmarkCategorySettingsActivity
- OpenStreetMap account (OsmLoginActivity)
  - Sign in to OpenStreetMap → com.google.android.apps.nexuslauncher
  - Create an OpenStreetMap account → com.google.android.apps.nexuslauncher
- Add a place: pick its type (FeatureCategoryActivity)
  - Search → FeatureCategoryActivity
  - ATM → EditorActivity
  - Address → EditorActivity
  - Agricultural Shop → EditorActivity
- Add a place: the editor (EditorActivity)
  - Name of the place → EditorActivity
  - As it is written in the local language → EditorActivity
  - Add a language → EditorActivity
  - Street → EditorActivity
  - Building number → EditorActivity
  - Postal code → EditorActivity
  - Business hours → EditorActivity
  - Website → EditorActivity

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
mCurrentFocus=Window{92a7051 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{6f41e8e u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/app.organicmaps.MwmActivity
mCurrentFocus=Window{92a7051 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{6f41e8e u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
window focus said com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity; the activity manager says org.plentysoftware.maps/.MapsSettingsActivity
mCurrentFocus=Window{92a7051 u0 com.google.android.apps.nexuslauncher/com.google.android.apps.nexuslauncher.NexusLauncherActivity}
  mFocusedApp=ActivityRecord{6f41e8e u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}
--
```
## Activity manager (Plenty Maps)
```
ftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +501ms
12-07 10:34:25.147   517  2355 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:34:25.356   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +207ms
12-07 10:34:36.337   517  2366 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-07 10:34:52.927   517   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:34:53.460   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +536ms
12-07 10:34:57.977   517  2667 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:34:58.163   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +196ms
12-07 10:35:09.371   517  1509 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-07 10:35:26.112   517  1509 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:35:26.595   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +478ms
12-07 10:35:31.110   517  2091 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:35:31.361   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +241ms
12-07 10:35:42.492   517  1684 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-07 10:35:59.075   517  1687 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:35:59.687   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +520ms
12-07 10:36:04.110   517  2101 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:36:04.361   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +253ms
12-07 10:36:15.312   517  1353 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-07 10:36:31.825   517  1959 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:36:32.324   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +454ms
12-07 10:36:36.969   517  2100 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:36:37.223   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +217ms
12-07 10:36:48.368   517  1509 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-07 10:37:00.894   517  2355 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:37:01.731   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +844ms
12-07 10:37:37.877   517  1959 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 10:37:38.535   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +671ms
12-07 10:37:38.540   517   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:37:38.594   517   533 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:37:39.713   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s173ms
12-07 10:37:56.304   517   532 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 10:37:56.999   517  2143 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:37:57.065   517   532 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:37:58.303   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s3ms
12-07 10:38:14.539   517  2669 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 10:38:15.280   517  1235 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:38:15.341   517  1235 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:38:16.540   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s8ms
12-07 10:38:48.549   517  2130 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 10:38:49.545   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s49ms
```
## App log (warnings and errors)
```
502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b4af82d
12-07 10:35:41.378  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@107518181 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@cd318a4
12-07 10:35:42.983  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8c6f01c
12-07 10:35:46.654  6502  6502 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 10:35:46.654  6502  6502 W FrameTracker: Missed SF frame:UNKNOWN: 80, 488130, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 10:35:48.764  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:35:48.764  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:35:48.930  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:35:48.930  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:35:51.697  6502  6502 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 10:35:53.461  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ce565e1
12-07 10:35:53.503  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:35:53.503  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:04.639  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e19258
12-07 10:36:09.136  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:36:09.136  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:14.214  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:36:14.214  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:15.940  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@38dd264
12-07 10:36:21.690  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:36:21.690  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:21.827  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:36:21.827  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:26.360  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@47943a6
12-07 10:36:26.430  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:36:26.430  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:36:37.481  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6644d28
12-07 10:36:47.260  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@107518181 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@1254830
12-07 10:36:48.982  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@281f210
12-07 10:36:52.693  6502  6502 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 10:36:57.601  6502  6502 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 10:37:01.497  6502  6502 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{329528d VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 10:37:08.163  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@107518181 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@e3b9bf4
12-07 10:37:09.344  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d4927f9
12-07 10:37:13.726  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:37:13.726  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:37:13.853  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:37:13.853  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:37:13.866  6502  6502 W RecyclerView: No adapter attached; skipping layout
12-07 10:37:14.490  6502  6502 W RecyclerView: No adapter attached; skipping layout
12-07 10:37:23.228  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f3b8147
12-07 10:37:23.268  6502  6502 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 10:37:23.277  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:37:23.277  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:37:37.696  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d5608ca
12-07 10:37:38.210  6502  6502 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 10:37:38.247  6502  6543 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 10:37:38.575  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 10:37:38.575  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 10:37:38.589  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 10:37:38.589  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 10:37:39.711  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#69) as ready
12-07 10:37:39.712  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#70) as ready
12-07 10:37:40.156  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7bde216
12-07 10:37:55.768  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c91a041
12-07 10:37:56.608  6502  6502 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 10:37:56.636  6502  6543 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 10:37:57.043  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 10:37:57.043  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 10:37:57.061  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 10:37:57.061  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 10:37:58.293  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#74) as ready
12-07 10:37:58.294  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#75) as ready
12-07 10:37:58.773  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@515517c
12-07 10:38:14.315  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8ef4dff
12-07 10:38:14.984  6502  6543 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 10:38:15.276  6502  6502 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 10:38:15.327  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 10:38:15.327  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 10:38:15.337  6502  6502 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 10:38:15.337  6502  6502 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 10:38:16.536  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#79) as ready
12-07 10:38:16.537  6502  6551 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#80) as ready
12-07 10:38:16.966  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@357a7e0
12-07 10:38:22.214  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:22.215  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:22.215  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:31.043  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ba67a4f
12-07 10:38:31.047  6502  6502 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 10:38:35.436  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:35.436  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:35.436  6502  6502 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 10:38:44.376  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f1f1591
12-07 10:38:44.387  6502  6502 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 10:38:55.893  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b1c17ae
12-07 10:38:59.699  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:38:59.699  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:38:59.816  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:38:59.816  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 10:39:09.179  6502  6502 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f8c247
12-07 10:39:09.213  6502  6502 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 10:39:09.213  6502  6502 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 10:39:09.213  6502  6502 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
