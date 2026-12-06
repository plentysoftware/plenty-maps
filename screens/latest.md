# screens: success

- commit: 7da336d29f50e2633605ef73b94007bb4ebc0151
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47689806477
- time: 2026-12-06T22:05:00Z

## Errors
```
```
## End of the log
```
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
```
