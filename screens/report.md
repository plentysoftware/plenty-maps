# Plenty Maps screen check

## Problems

- Place card (light): no Directions button
- Place card (dark): no Directions button
- Couldn't open: A place card
- Couldn't open: A place card, opened up


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.1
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

- A place card: **couldn't open** (see 7-a-place-card-could-not-open.png)
- A place card, opened up: **couldn't open** (see 7-a-place-card-opened-up-could-not-open.png)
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
  - Search → SearchActivity
  - Places → BookmarkCategoriesActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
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
  - More → BookmarkListActivity
- A saved list's menu (BookmarkListActivity)
  - Edit → BookmarkCategorySettingsActivity
- OpenStreetMap account (OsmLoginActivity)
  - Sign in to OpenStreetMap → com.android.chrome
  - Create an OpenStreetMap account → com.android.chrome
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
## Activity manager (Plenty Maps)
```
ode=0
12-06 22:00:32.423   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +417ms
12-06 22:00:37.060   519   901 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:00:37.249   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +191ms
12-06 22:00:48.491   519  1491 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 22:01:04.988   519  2452 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:01:05.400   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +404ms
12-06 22:01:10.059   519   991 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:01:10.283   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +225ms
12-06 22:01:21.413   519  1491 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 22:01:37.598   519   919 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:01:38.137   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +468ms
12-06 22:01:42.694   519  2044 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:01:42.922   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +241ms
12-06 22:01:53.890   519  2044 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 22:02:10.039   519   596 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:02:10.423   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +374ms
12-06 22:02:15.163   519  1887 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:02:15.388   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +226ms
12-06 22:02:26.495   519   991 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 22:02:39.194   519   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:02:39.680   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +486ms
12-06 22:03:15.309   519   596 I ActivityTaskManager: Add Task{334a427 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{37f4cf1 #18 type=standard A=10192:org.plentysoftware.maps}
12-06 22:03:15.311   519   596 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 22:03:16.062   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +777ms
12-06 22:03:16.075   519  1491 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:16.155   519  1491 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:17.140   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s71ms
12-06 22:03:33.281   519   596 I ActivityTaskManager: Add Task{37f4cf1 #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{bda6a6e #19 type=standard A=10192:org.plentysoftware.maps}
12-06 22:03:33.282   519   596 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 22:03:34.022   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +743ms
12-06 22:03:34.025   519  2456 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:34.110   519   534 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:35.272   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s245ms
12-06 22:03:51.265   519  2451 I ActivityTaskManager: Add Task{bda6a6e #19 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{699c706 #20 type=standard A=10192:org.plentysoftware.maps}
12-06 22:03:51.266   519  2451 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 22:03:52.132   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +869ms
12-06 22:03:52.143   519  1669 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:52.249   519  1669 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:03:53.434   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s268ms
12-06 22:04:26.329   519  2447 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 22:04:27.096   519   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +775ms
```
## App log (warnings and errors)
```
.view.ViewRootImpl$$ExternalSyntheticLambda17@9548760
12-06 22:00:59.414  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:00:59.414  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:10.592  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bbe4ab3
12-06 22:01:20.337  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@160568137 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4ba3b93
12-06 22:01:21.919  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ad4a0ba
12-06 22:01:25.751  5851  5851 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 22:01:27.559  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:01:27.559  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:27.658  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:01:27.658  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:30.658  5851  5851 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 22:01:32.022  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9957e95
12-06 22:01:32.079  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:01:32.079  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:43.287  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dbea2db
12-06 22:01:47.768  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:01:47.768  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:52.818  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:01:52.818  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:01:54.432  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ff746c7
12-06 22:02:00.074  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:02:00.074  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:02:00.301  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:02:00.301  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:02:04.615  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f5943b6
12-06 22:02:04.711  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:02:04.711  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:02:15.639  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7045093
12-06 22:02:25.424  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@160568137 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ac652d8
12-06 22:02:27.053  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8a25782
12-06 22:02:30.797  5851  5851 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 22:02:35.766  5851  5851 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 22:02:39.435  5851  5851 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{f2938b2 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 22:02:46.462  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@160568137 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@1605b4d
12-06 22:02:47.569  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@88012ae
12-06 22:02:51.806  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:02:51.806  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:02:51.975  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:02:51.975  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:02:51.988  5851  5851 W RecyclerView: No adapter attached; skipping layout
12-06 22:02:52.373  5851  5851 W RecyclerView: No adapter attached; skipping layout
12-06 22:02:56.760  5851  5851 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 22:03:01.398  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@39ad31b
12-06 22:03:01.410  5851  5851 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 22:03:01.411  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:03:01.411  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:03:15.456  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b9a8878
12-06 22:03:15.715  5851  5851 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 22:03:15.824  5851  5897 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 22:03:16.134  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 22:03:16.134  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 22:03:16.153  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 22:03:16.153  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 22:03:17.444  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@31b786b
12-06 22:03:33.661  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@43808a
12-06 22:03:33.784  5851  5897 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 22:03:34.016  5851  5851 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 22:03:34.088  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 22:03:34.088  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 22:03:34.107  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 22:03:34.107  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 22:03:35.246  5851  5917 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#63) as ready
12-06 22:03:35.247  5851  5917 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#64) as ready
12-06 22:03:35.392  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc68abe
12-06 22:03:51.495  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@29f3089
12-06 22:03:51.905  5851  5897 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 22:03:52.125  5851  5851 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 22:03:52.226  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 22:03:52.226  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 22:03:52.246  5851  5851 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 22:03:52.246  5851  5851 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 22:03:53.371  5851  5917 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#68) as ready
12-06 22:03:53.372  5851  5917 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#69) as ready
12-06 22:03:53.511  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a2be193
12-06 22:03:59.482  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:03:59.483  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:03:59.484  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:04:08.381  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d0586cc
12-06 22:04:08.400  5851  5851 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 22:04:12.740  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:04:12.741  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:04:12.741  5851  5851 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 22:04:22.161  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f80dfa8
12-06 22:04:22.201  5851  5851 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 22:04:33.937  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@62d6b59
12-06 22:04:37.579  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:04:37.579  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:04:37.666  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:04:37.666  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 22:04:46.877  5851  5851 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@40206f7
12-06 22:04:46.891  5851  5851 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 22:04:46.892  5851  5851 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 22:04:46.892  5851  5851 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
