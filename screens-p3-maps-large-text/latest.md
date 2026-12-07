# screens-p3-maps-large-text: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-07T09:42:51Z

## Errors
```
```
## End of the log
```
12-07 09:39:43.500   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +142ms
12-07 09:40:05.976   520  2263 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:40:06.435   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +473ms
12-07 09:40:46.300   520  2746 I ActivityTaskManager: Add Task{9511cb #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{223e5a8 #13 type=standard A=10192:org.plentysoftware.maps}
12-07 09:40:46.304   520  2746 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:40:46.919   520  1161 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:40:47.227   520  2745 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:40:47.451   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s190ms
12-07 09:41:04.728   520  2746 I ActivityTaskManager: Add Task{223e5a8 #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{e6bbd6a #14 type=standard A=10192:org.plentysoftware.maps}
12-07 09:41:04.730   520  2746 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:41:05.352   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +626ms
12-07 09:41:05.387   520   819 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:41:05.523   520  2743 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:41:05.688   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +314ms
12-07 09:41:23.622   520  2743 I ActivityTaskManager: Add Task{e6bbd6a #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a3947d2 #15 type=standard A=10192:org.plentysoftware.maps}
12-07 09:41:23.623   520  2743 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:41:24.347   520   918 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:41:24.440   520   918 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:41:25.608   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s973ms
12-07 09:42:00.567   520  1738 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:42:01.201   520   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +605ms
```
## App log (warnings and errors)
```
theticLambda17@e9979c4
12-07 09:34:39.008  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:34:39.008  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:34:39.597  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b28b26e
12-07 09:34:45.218  6448  6448 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{662d7c0 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 09:35:00.266  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@103039842 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@632720d
12-07 09:35:01.375  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:35:01.375  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:35:02.490  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3174025
12-07 09:38:37.792  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:38:37.792  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:38:38.181  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:38:38.181  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:38:55.378  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2cc1ae6
12-07 09:38:58.592  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:38:58.592  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:04.711  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:04.711  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:04.926  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:04.926  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:09.501  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c12a63c
12-07 09:39:09.541  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:09.541  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:16.687  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@6560940
12-07 09:39:22.147  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:22.147  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:22.321  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:22.321  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:22.341  6448  6448 W RecyclerView: No adapter attached; skipping layout
12-07 09:39:22.886  6448  6448 W RecyclerView: No adapter attached; skipping layout
12-07 09:39:31.831  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a620ad2
12-07 09:39:31.900  6448  6448 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:39:31.900  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:39:31.900  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:39:48.746  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1bda878
12-07 09:39:51.048  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9636ec0
12-07 09:39:51.808  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@21a08c2
12-07 09:39:53.163  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9722c4f
12-07 09:39:53.643  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c67d26d
12-07 09:40:06.187  6448  6448 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{2c508b8 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 09:40:13.109  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@103039842 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@457e322
12-07 09:40:14.150  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7224294
12-07 09:40:17.423  6448  6448 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 09:40:18.557  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:40:18.557  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:40:18.700  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:40:18.700  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:40:18.767  6448  6448 W RecyclerView: No adapter attached; skipping layout
12-07 09:40:19.046  6448  6448 W RecyclerView: No adapter attached; skipping layout
12-07 09:40:30.206  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1054c25
12-07 09:40:30.227  6448  6448 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:40:30.227  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:40:30.227  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:40:47.088  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5dbe14
12-07 09:40:47.211  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:40:47.211  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:40:47.223  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:40:47.223  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:40:47.669  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c901582
12-07 09:41:05.393  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@62a514d
12-07 09:41:05.498  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:41:05.499  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:41:05.520  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:41:05.520  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:41:05.765  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2d524cf
12-07 09:41:23.938  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@30d5de5
12-07 09:41:24.043  6448  6448 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:41:24.081  6448  6482 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:41:24.425  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:41:24.425  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:41:24.435  6448  6448 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:41:24.435  6448  6448 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:41:25.585  6448  6496 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#22) as ready
12-07 09:41:25.590  6448  6496 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#23) as ready
12-07 09:41:25.950  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9562169
12-07 09:41:32.090  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:32.091  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:32.091  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:41.733  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@16e5f3e
12-07 09:41:41.752  6448  6448 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:41:45.910  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:45.911  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:45.912  6448  6448 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:41:56.366  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@478b7ba
12-07 09:41:56.384  6448  6448 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:42:08.029  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed110f2
12-07 09:42:11.730  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:42:11.730  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:42:11.886  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:42:11.886  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:42:22.345  6448  6448 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e6f7d8
12-07 09:42:22.356  6448  6448 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:42:22.356  6448  6448 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:42:22.356  6448  6448 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
