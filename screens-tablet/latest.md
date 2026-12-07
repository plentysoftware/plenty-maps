# screens-tablet: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47937310160
- time: 2026-12-07T23:56:37Z

## Errors
```
```
## End of the log
```
12-07 23:53:20.187   522   538 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:53:20.774   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +622ms
12-07 23:54:06.481   522  2313 I ActivityTaskManager: Add Task{d4ffd2f #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{102423c #19 type=standard A=10192:org.plentysoftware.maps}
12-07 23:54:06.489   522  2313 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:54:07.231   522   829 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:07.676   522  1392 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:08.096   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s766ms
12-07 23:54:28.946   522  1700 I ActivityTaskManager: Add Task{102423c #19 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f732b2f #20 type=standard A=10192:org.plentysoftware.maps}
12-07 23:54:28.948   522  1700 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:54:29.998   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s81ms
12-07 23:54:30.015   522   537 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:30.202   522  2235 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:31.470   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s449ms
12-07 23:54:54.447   522   538 I ActivityTaskManager: Add Task{f732b2f #20 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{57557b3 #21 type=standard A=10192:org.plentysoftware.maps}
12-07 23:54:54.449   522   538 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:54:55.331   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +905ms
12-07 23:54:55.352   522   538 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:55.516   522  2115 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:56.744   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s403ms
12-07 23:55:39.900   522  2278 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:55:41.381   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s508ms
```
## App log (warnings and errors)
```
noring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{358e714 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 23:49:56.994  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@6870323 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@bed0151
12-07 23:49:58.148  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:49:58.148  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:49:59.192  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@70e5029
12-07 23:50:07.400  5587  5587 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 23:51:44.648  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:44.648  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:45.058  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:45.058  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:04.568  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2989288
12-07 23:52:07.707  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:07.707  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:14.326  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:14.326  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:14.576  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:14.576  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:18.977  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8132317
12-07 23:52:19.060  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:19.060  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:26.851  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@a0297a5
12-07 23:52:32.520  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:32.520  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:32.644  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:32.644  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:32.694  5587  5587 W RecyclerView: No adapter attached; skipping layout
12-07 23:52:33.042  5587  5587 W RecyclerView: No adapter attached; skipping layout
12-07 23:52:44.331  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e25e07
12-07 23:52:44.351  5587  5587 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:52:44.353  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:44.353  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:02.067  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d297e82
12-07 23:53:05.120  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2f47312
12-07 23:53:05.638  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ee37cf5
12-07 23:53:06.501  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6d1be3
12-07 23:53:07.205  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1ec5b29
12-07 23:53:20.419  5587  5587 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{880e671 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 23:53:28.317  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@6870323 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@851f683
12-07 23:53:29.610  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bd06d92
12-07 23:53:34.373  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:34.373  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:34.593  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:34.593  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:34.798  5587  5587 W RecyclerView: No adapter attached; skipping layout
12-07 23:53:35.122  5587  5587 W RecyclerView: No adapter attached; skipping layout
12-07 23:53:38.581  5587  5587 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 23:53:47.152  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fe8dbb9
12-07 23:53:47.191  5587  5587 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:53:47.192  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:47.192  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:54:07.639  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:54:07.642  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:54:07.671  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:54:07.671  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:54:07.682  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@534df8d
12-07 23:54:29.139  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8938699
12-07 23:54:29.530  5587  5587 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 23:54:29.604  5587  5655 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 23:54:30.168  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:54:30.169  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:54:30.199  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:54:30.199  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:54:31.448  5587  5671 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#92) as ready
12-07 23:54:31.448  5587  5671 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#93) as ready
12-07 23:54:31.731  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bf41208
12-07 23:54:54.318  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9ceca3b
12-07 23:54:54.806  5587  5587 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 23:54:55.029  5587  5655 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 23:54:55.488  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:54:55.488  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:54:55.512  5587  5587 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:54:55.512  5587  5587 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:54:56.737  5587  5671 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#97) as ready
12-07 23:54:56.741  5587  5671 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#98) as ready
12-07 23:54:57.587  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a08d975
12-07 23:55:06.075  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:06.076  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:06.076  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:18.225  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8dfcc68
12-07 23:55:18.262  5587  5587 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:55:23.038  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:23.039  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:23.039  5587  5587 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:55:35.684  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@85d2e04
12-07 23:55:35.695  5587  5587 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:55:48.519  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4aa805
12-07 23:55:52.564  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:55:52.564  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:55:52.923  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:55:52.923  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:56:06.078  5587  5587 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fe794b9
12-07 23:56:06.088  5587  5587 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:56:06.094  5587  5587 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:56:06.094  5587  5587 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
