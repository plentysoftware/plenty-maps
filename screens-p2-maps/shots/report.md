# Plenty Maps screen check

## Problems

- Place card (light): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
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
  - Version, 0.20.0 (3000)
  - About Version
  - Made by, Plenty Software (opens com.android.chrome)
  - Licence, GPL-3.0 (opens com.android.chrome)
  - About Licence
  - Source code (opens com.android.chrome)
  - What's new (opens com.android.chrome)
  - Fossify (opens com.android.chrome)
  - About Fossify
  - CoMaps: the map engine and the maps (opens com.android.chrome)
  - Organic Maps, where CoMaps began (opens com.android.chrome)
  - © OpenStreetMap contributors (opens com.android.chrome)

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
- directions: opened
- route options: opened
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
  - www.townsvillenorthqueensland.com.au → com.android.chrome
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
- A place card, opened up (MwmActivity)
  - Save → MwmActivity
  - Directions → MwmActivity
  - Flinders Street, 340 → MwmActivity
  - Share → MwmActivity
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.android.chrome
  - +61 7 4721 3660 → com.google.android.dialer
  - hello@townsvillenorthqueensland.com.au → com.google.android.gm
  - -19.259901, 146.817257 → MwmActivity
  - Add a Review via Mangrove → com.android.chrome
  - Open in another app → android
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
  - Search → SearchActivity
  - Places → BookmarkCategoriesActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
  - 1 min • 560 m → MwmActivity
  - Manage route → MwmActivity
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
NGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 11:16:35.452   518  2039 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:16:36.105   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +557ms
12-06 11:16:40.498   518  2454 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:16:40.745   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +250ms
12-06 11:16:52.119   518  2451 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 11:17:09.529   518   894 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:17:10.185   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +614ms
12-06 11:17:14.630   518   894 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:17:14.911   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +248ms
12-06 11:17:26.212   518  2422 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 11:17:43.342   518  2328 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:17:43.893   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +496ms
12-06 11:17:48.438   518  2198 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:17:48.737   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +294ms
12-06 11:17:59.777   518  2455 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 11:18:16.660   518  2038 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:18:17.227   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +544ms
12-06 11:18:21.707   518  1011 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:18:21.957   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +253ms
12-06 11:18:33.296   518  2038 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 11:18:46.220   518  2451 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:18:47.012   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +795ms
12-06 11:19:25.815   518  2422 I ActivityTaskManager: Add Task{6c467db #31 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{c0b5932 #34 type=standard A=10192:org.plentysoftware.maps}
12-06 11:19:25.818   518  2422 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:19:26.152   518  1011 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:19:26.651   518  2038 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:19:27.015   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s227ms
12-06 11:19:45.465   518   590 I ActivityTaskManager: Add Task{c0b5932 #34 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{c361c3e #35 type=standard A=10192:org.plentysoftware.maps}
12-06 11:19:45.468   518   590 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:19:46.372   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +938ms
12-06 11:19:46.376   518   819 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:19:46.523   518  2322 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:19:46.897   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +374ms
12-06 11:20:05.123   518  2116 I ActivityTaskManager: Add Task{c361c3e #35 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{bdf7e8b #36 type=standard A=10192:org.plentysoftware.maps}
12-06 11:20:05.125   518  2116 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 11:20:06.035   518  2322 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:20:06.142   518  2116 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:20:06.502   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s391ms
12-06 11:20:42.255   518  2454 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 11:20:42.813   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +599ms
```
## App log (warnings and errors)
```
N_ERROR, 507411, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 11:16:58.935  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:16:58.935  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:16:59.076  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:16:59.076  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:01.380  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 11:17:03.801  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ea56a3a
12-06 11:17:03.832  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:03.832  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:15.227  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@150baed
12-06 11:17:25.110  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@5162493 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@cea0e64
12-06 11:17:26.702  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a023ddc
12-06 11:17:30.369  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 11:17:32.567  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:32.567  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:32.707  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:32.707  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:35.497  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 11:17:37.698  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9462ca1
12-06 11:17:37.862  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:37.862  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:49.105  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@83dd1eb
12-06 11:17:53.494  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:53.494  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:17:58.688  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:17:58.688  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:00.457  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@87d8824
12-06 11:18:06.076  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:18:06.076  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:06.187  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:18:06.187  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:10.919  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ef40f1
12-06 11:18:10.962  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:18:10.962  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:22.341  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3830697
12-06 11:18:32.215  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@5162493 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@62ab050
12-06 11:18:34.087  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e6c5eb
12-06 11:18:37.517  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 11:18:37.518  6129  6129 W FrameTracker: Missed SF frame:JANK_SURFACEFLINGER_DEADLINE_MISSED, 514527, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 11:18:42.553  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 11:18:46.780  6129  6129 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{a794afe VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 11:18:53.942  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@5162493 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@79b9049
12-06 11:18:55.078  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7b3d8ba
12-06 11:18:59.349  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:18:59.349  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:59.581  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:18:59.581  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:18:59.599  6129  6129 W RecyclerView: No adapter attached; skipping layout
12-06 11:18:59.777  6129  6129 W RecyclerView: No adapter attached; skipping layout
12-06 11:19:04.210  6129  6129 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 11:19:10.044  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e168bc9
12-06 11:19:10.050  6129  6129 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:19:10.050  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:19:10.050  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:19:26.511  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:19:26.518  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:19:26.634  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:19:26.634  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:19:26.854  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@90d2859
12-06 11:19:26.865  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3e03c57
12-06 11:19:46.165  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@81b0818
12-06 11:19:46.495  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:19:46.496  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:19:46.517  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:19:46.517  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:19:47.348  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c4b5327
12-06 11:20:04.508  6129  6137 W tysoftware.maps: Long monitor contention with owner ReferenceQueueDaemon (6136) at void java.lang.ref.ReferenceQueue.enqueuePending(java.lang.ref.Reference, java.util.concurrent.atomic.AtomicInteger)(ReferenceQueue.java:274) waiters=1 in void java.lang.Object.wait(long, int) for 109ms
12-06 11:20:05.853  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@414be78
12-06 11:20:06.097  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 11:20:06.097  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 11:20:06.133  6129  6129 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 11:20:06.133  6129  6129 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 11:20:06.748  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@da249a0
12-06 11:20:13.246  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:13.247  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:13.247  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:23.217  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ffd46e
12-06 11:20:23.231  6129  6129 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:20:27.880  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:27.880  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:27.880  6129  6129 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 11:20:37.882  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8211d78
12-06 11:20:37.906  6129  6129 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:20:50.125  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4ce6e9
12-06 11:20:54.035  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:20:54.035  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:20:54.177  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:20:54.177  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 11:21:04.225  6129  6129 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8744707
12-06 11:21:04.257  6129  6129 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 11:21:04.257  6129  6129 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 11:21:04.257  6129  6129 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
