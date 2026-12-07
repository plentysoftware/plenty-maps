# screens-p3-maps-small-phone: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-07T09:37:20Z

## Errors
```
```
## End of the log
```
12-07 09:34:22.877   517   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:34:22.979   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +103ms
12-07 09:34:45.925   517  1686 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:34:46.178   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +254ms
12-07 09:35:20.846   517  1642 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:35:21.640   517  2482 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:21.641   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +800ms
12-07 09:35:21.736   517  2482 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:22.752   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s87ms
12-07 09:35:38.581   517  1642 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:35:39.378   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +873ms
12-07 09:35:39.379   517  2482 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:39.452   517  2482 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:40.583   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s200ms
12-07 09:35:57.177   517  2456 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:35:57.775   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +594ms
12-07 09:35:57.782   517  2486 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:57.862   517  2456 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:35:59.006   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s226ms
12-07 09:36:31.598   517  1939 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:36:32.425   517   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +891ms
```
## App log (warnings and errors)
```
oring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{bf3e3ba VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 09:29:33.219  6328  6328 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 09:29:36.250  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@46219904 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@bb4341f
12-07 09:29:37.340  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:29:37.340  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:29:37.903  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@69e5836
12-07 09:33:34.515  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:33:34.515  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:33:43.974  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:33:43.974  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:33:44.092  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:33:44.092  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:33:48.743  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1079fe3
12-07 09:33:48.889  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:33:48.889  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:33:55.743  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@3efa6d3
12-07 09:34:01.535  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:01.535  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:01.634  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:01.634  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:01.659  6328  6328 W RecyclerView: No adapter attached; skipping layout
12-07 09:34:01.966  6328  6328 W RecyclerView: No adapter attached; skipping layout
12-07 09:34:11.201  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3c67bc5
12-07 09:34:11.383  6328  6328 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:34:11.387  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:11.387  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:28.209  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6698ce9
12-07 09:34:30.209  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@edf4df6
12-07 09:34:31.253  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d5bd468
12-07 09:34:32.615  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8bae470
12-07 09:34:32.987  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@afbdc32
12-07 09:34:45.990  6328  6328 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{e5fdb61 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 09:34:53.030  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@46219904 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@944d325
12-07 09:34:53.975  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@370170d
12-07 09:34:57.072  6328  6328 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 09:34:57.083  6328  6328 W FrameTracker: Missed SF frame:PREDICTION_ERROR, 177100, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 09:34:58.261  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:58.261  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:58.332  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:58.332  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:58.355  6328  6328 W RecyclerView: No adapter attached; skipping layout
12-07 09:34:58.740  6328  6328 W RecyclerView: No adapter attached; skipping layout
12-07 09:35:03.292  6328  6328 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 09:35:07.504  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3c7a821
12-07 09:35:07.515  6328  6328 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:35:07.516  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:35:07.516  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:35:20.658  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3c63e42
12-07 09:35:21.046  6328  6361 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:35:21.633  6328  6328 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:35:21.710  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:35:21.710  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:35:21.730  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:35:21.731  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:35:22.993  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d5841f1
12-07 09:35:38.323  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d9039da
12-07 09:35:38.995  6328  6328 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:35:39.043  6328  6361 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:35:39.436  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:35:39.436  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:35:39.449  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:35:39.449  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:35:40.576  6328  6374 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-07 09:35:40.578  6328  6374 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-07 09:35:40.940  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@881bf0e
12-07 09:35:56.986  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9e95b63
12-07 09:35:57.359  6328  6328 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:35:57.462  6328  6361 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:35:57.841  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:35:57.841  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:35:57.855  6328  6328 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:35:57.855  6328  6328 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:35:59.004  6328  6374 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-07 09:35:59.004  6328  6374 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-07 09:35:59.294  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9000d07
12-07 09:36:05.175  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:05.176  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:05.176  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:13.608  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8b281ed
12-07 09:36:13.615  6328  6328 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:36:18.113  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:18.113  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:18.114  6328  6328 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:36:27.203  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c793319
12-07 09:36:27.226  6328  6328 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:36:38.838  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4088ed
12-07 09:36:42.601  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:36:42.601  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:36:42.682  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:36:42.682  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:36:51.174  6328  6328 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@904df7a
12-07 09:36:51.256  6328  6328 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:36:51.257  6328  6328 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:36:51.257  6328  6328 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
