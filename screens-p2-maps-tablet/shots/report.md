# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.20.0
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
  - Format (opens com.android.chrome)
  - Privacy and security
  - Map privacy
  - Advanced
  - Help (opens com.android.chrome)
  - Send feedback (opens com.android.chrome)
  - About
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
OW_VISIBLE_WINDOW) result code=0
12-06 07:20:58.744   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +360ms
12-06 07:21:03.419   518  2688 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:21:03.584   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +165ms
12-06 07:21:35.414   518  3091 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:21:35.786   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +399ms
12-06 07:22:10.106   518  2254 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:22:10.604   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +479ms
12-06 07:22:17.905   518  2637 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:22:18.151   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +248ms
12-06 07:22:29.833   518  2637 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:22:30.361   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +533ms
12-06 07:22:47.003   518   893 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 07:23:51.006   518  2254 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:23:51.221   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +212ms
12-06 07:24:10.469   518   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:24:10.699   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +216ms
12-06 07:24:40.341   518   898 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:24:40.838   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +526ms
12-06 07:24:45.323   518   898 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:24:45.488   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +157ms
12-06 07:25:08.028   518  2269 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:08.507   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +485ms
12-06 07:25:46.307   518  2272 I ActivityTaskManager: Add Task{57a2d42 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{6fe888 #28 type=standard A=10192:org.plentysoftware.maps}
12-06 07:25:46.318   518  2272 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:25:47.161   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +959ms
12-06 07:25:47.322   518  1731 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:47.521   518  2272 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:47.770   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +483ms
12-06 07:26:04.832   518  1168 I ActivityTaskManager: Add Task{6fe888 #28 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f163b88 #29 type=standard A=10192:org.plentysoftware.maps}
12-06 07:26:04.839   518  1168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:26:05.351   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +538ms
12-06 07:26:05.503   518  2270 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:05.658   518  3011 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:06.005   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +471ms
12-06 07:26:23.006   518  1168 I ActivityTaskManager: Add Task{f163b88 #29 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2a56c0f #30 type=standard A=10192:org.plentysoftware.maps}
12-06 07:26:23.007   518  1168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:26:23.901   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +895ms
12-06 07:26:23.939   518  2254 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:24.071   518  2254 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:24.450   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +507ms
12-06 07:26:58.911   518  2275 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:59.351   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +436ms
```
## App log (warnings and errors)
```
BackInvokedCallback="true"' in the application manifest.
12-06 07:22:24.707  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9919f9
12-06 07:22:30.039  6307  6307 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{d28161d VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:22:41.408  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 07:22:45.995  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@4071875 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d681204
12-06 07:22:47.109  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:22:47.109  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:22:48.015  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9d4d889
12-06 07:22:56.425  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 07:23:38.121  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:23:38.121  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:23:38.131  6307  6307 W View    : requestLayout() improperly called by android.widget.LinearLayout{7bf2b98 V.E...... ......ID 32,1567-128,1761 #7f0905e5 app:id/zoom_buttons_container} during layout: running second layout pass
12-06 07:23:38.132  6307  6307 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{b3e0ff1 VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-06 07:23:38.505  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:23:38.505  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:23:57.248  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@32c603e
12-06 07:24:00.340  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:00.340  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:06.095  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:06.095  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:06.284  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:06.284  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:10.424  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e6051bc
12-06 07:24:10.460  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:10.460  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:17.676  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@9b0c7c1
12-06 07:24:22.966  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:22.966  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:23.091  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:23.091  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:23.117  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:24:23.448  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:24:34.301  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@49f1d43
12-06 07:24:34.330  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:24:34.338  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:34.338  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:51.001  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b4d56ee
12-06 07:24:52.154  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1218776
12-06 07:24:54.027  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e139c7e
12-06 07:24:55.380  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cee5ad5
12-06 07:24:55.736  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6144880
12-06 07:25:08.169  6307  6307 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{14e87bf VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:25:15.515  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@4071875 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d03ef48
12-06 07:25:16.897  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@764b6cb
12-06 07:25:19.540  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 07:25:20.923  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:20.923  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:21.030  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:21.030  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:21.056  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:25:21.259  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:25:31.312  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c082adc
12-06 07:25:31.321  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:25:31.323  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:31.323  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:47.493  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:25:47.494  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:25:47.509  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:25:47.509  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:25:47.528  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@acb97c5
12-06 07:25:48.057  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aaa4924
12-06 07:26:05.505  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bd38509
12-06 07:26:05.620  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:26:05.620  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:26:05.643  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:26:05.643  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:26:06.250  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2482125
12-06 07:26:23.955  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7cc8d2b
12-06 07:26:24.033  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:26:24.043  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:26:24.061  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:26:24.061  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:26:24.797  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2561cbd
12-06 07:26:30.497  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:30.500  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:30.500  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:40.449  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@acbc5ac
12-06 07:26:40.454  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:54.800  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9b90488
12-06 07:26:54.825  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:27:06.693  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f412efe
12-06 07:27:10.246  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:10.246  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:27:10.372  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:10.372  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:27:20.653  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@832d92d
12-06 07:27:20.690  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:27:20.691  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:20.691  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
