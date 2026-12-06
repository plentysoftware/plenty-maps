# screens-p3-maps-tablet: success

- commit: 7da336d29f50e2633605ef73b94007bb4ebc0151
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47657240755
- time: 2026-12-06T19:09:00Z

## Errors
```
```
## End of the log
```
12-06 19:06:49.864   523  1901 I ActivityTaskManager: Add Task{dbc962c #146 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{486127 #153 type=standard A=10192:org.plentysoftware.maps}
12-06 19:06:49.893   523  1901 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:06:51.281   523   915 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:51.282   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s428ms
12-06 19:06:51.406   523   906 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:06:52.653   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s295ms
12-06 19:07:10.094   523  2483 I ActivityTaskManager: Add Task{486127 #153 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{87c72d4 #154 type=standard A=10192:org.plentysoftware.maps}
12-06 19:07:10.095   523  2483 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:07:10.972   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +852ms
12-06 19:07:11.021   523   905 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:07:11.245   523   596 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:07:11.847   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +726ms
12-06 19:07:29.967   523  1778 I ActivityTaskManager: Add Task{87c72d4 #154 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f28da37 #155 type=standard A=10192:org.plentysoftware.maps}
12-06 19:07:29.969   523  1778 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 19:07:31.016   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s121ms
12-06 19:07:31.024   523   596 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:07:31.140   523   823 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:07:32.582   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s556ms
12-06 19:08:10.968   523  1754 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 19:08:11.935   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +969ms
```
## App log (warnings and errors)
```
:0@0@org.plentysoftware.maps>
12-06 19:02:35.583   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@106920461 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@723c08e
12-06 19:02:36.730   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:02:36.730   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:02:37.846   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dcf5247
12-06 19:02:45.896   485   485 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 19:04:35.784   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:04:35.784   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:04:36.181   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:04:36.181   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:04:54.250   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@297a52a
12-06 19:04:58.012   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:04:58.012   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:04.560   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:04.560   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:04.782   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:04.782   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:09.130   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3fc2b1e
12-06 19:05:09.211   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:09.211   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:16.828   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@9aecfcd
12-06 19:05:22.681   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:22.681   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:23.080   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:23.080   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:23.211   485   485 W RecyclerView: No adapter attached; skipping layout
12-06 19:05:23.705   485   485 W RecyclerView: No adapter attached; skipping layout
12-06 19:05:34.109   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9e718da
12-06 19:05:34.153   485   485 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:05:34.218   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:05:34.218   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:05:51.504   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6b88eeb
12-06 19:05:54.537   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@911e435
12-06 19:05:54.942   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e351753
12-06 19:05:55.919   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@efb4574
12-06 19:05:56.647   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bf9cf3c
12-06 19:06:09.490   485   485 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{c1adf69 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 19:06:17.333   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@106920461 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ef264a
12-06 19:06:18.655   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@19576aa
12-06 19:06:20.976   485   485 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 19:06:22.968   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:06:22.968   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:06:23.225   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:06:23.225   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:06:23.236   485   485 W RecyclerView: No adapter attached; skipping layout
12-06 19:06:23.525   485   485 W RecyclerView: No adapter attached; skipping layout
12-06 19:06:27.615   485   485 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 19:06:34.083   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1eb6a1f
12-06 19:06:34.106   485   485 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:06:34.147   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:06:34.147   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:06:50.846   485   485 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 19:06:50.864   485   583 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:06:51.367   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:06:51.368   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:06:51.402   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:06:51.402   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:06:52.572   485   592 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#31) as ready
12-06 19:06:52.573   485   592 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#32) as ready
12-06 19:06:52.823   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fc5726f
12-06 19:07:10.795   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1612ff6
12-06 19:07:11.208   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:07:11.209   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:07:11.240   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:07:11.240   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:07:11.940   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bd01541
12-06 19:07:30.336   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1ccdf78
12-06 19:07:30.492   485   583 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 19:07:31.009   485   485 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 19:07:31.106   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 19:07:31.106   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 19:07:31.136   485   485 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 19:07:31.136   485   485 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 19:07:32.534   485   592 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#41) as ready
12-06 19:07:32.534   485   592 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#42) as ready
12-06 19:07:32.926   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f2a122a
12-06 19:07:41.549   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:07:41.549   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:07:41.550   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:07:51.947   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@99fe07
12-06 19:07:51.958   485   485 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:07:56.299   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:07:56.300   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:07:56.300   485   485 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 19:08:06.808   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d888353
12-06 19:08:06.839   485   485 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:08:19.521   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5c0a92b
12-06 19:08:23.369   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:08:23.369   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:08:23.606   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:08:23.606   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 19:08:34.654   485   485 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@18a0059
12-06 19:08:34.677   485   485 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 19:08:34.682   485   485 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 19:08:34.682   485   485 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
