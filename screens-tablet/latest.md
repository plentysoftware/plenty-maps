# screens-tablet: success

- commit: 7b1bb9fd50c6a95f87583c5c8bcc1b64e66e188f
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/49175988200
- time: 2026-12-14T01:28:58Z

## Errors
```
```
## End of the log
```
12-14 01:25:39.803   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +139ms
12-14 01:26:02.572   518   886 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:26:03.120   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +544ms
12-14 01:26:42.039   518   591 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:26:42.972   518   592 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:26:42.982   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +950ms
12-14 01:26:43.067   518  2560 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:26:44.192   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s221ms
12-14 01:27:02.171   518   591 I ActivityTaskManager: Add Task{754987f #19 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{43d9033 #20 type=standard A=10192:org.plentysoftware.maps}
12-14 01:27:02.173   518   591 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:27:03.143   518  2562 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:27:03.148   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s22ms
12-14 01:27:03.214   518  2562 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:27:04.485   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s340ms
12-14 01:27:21.795   518  2008 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:27:22.658   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +866ms
12-14 01:27:22.663   518  1398 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:27:22.728   518   912 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:27:23.867   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s194ms
12-14 01:28:01.465   518  2292 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:28:02.566   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s118ms
```
## App log (warnings and errors)
```
nalSyntheticLambda17@91c3e1d
12-14 01:24:31.168  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:24:31.168  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:24:31.178  6344  6344 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{f37bd0c VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-14 01:24:31.178  6344  6344 W View    : requestLayout() improperly called by android.widget.LinearLayout{dab403f V.E...... ......ID 32,1567-128,1761 #7f0905e6 app:id/zoom_buttons_container} during layout: running second layout pass
12-14 01:24:31.540  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:24:31.540  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:24:50.521  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@712e3bd
12-14 01:24:53.639  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:24:53.639  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:24:59.520  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:24:59.520  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:24:59.690  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:24:59.690  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:25:03.908  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f6d598b
12-14 01:25:04.012  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:25:04.012  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:25:11.415  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@f63075f
12-14 01:25:16.765  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:25:16.765  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:25:17.045  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:25:17.045  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:25:17.072  6344  6344 W RecyclerView: No adapter attached; skipping layout
12-14 01:25:17.735  6344  6344 W RecyclerView: No adapter attached; skipping layout
12-14 01:25:28.191  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2fb82e0
12-14 01:25:28.199  6344  6344 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:25:28.200  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:25:28.200  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:25:45.308  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@82a6346
12-14 01:25:45.725  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@73f87ef
12-14 01:25:48.440  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a0a749e
12-14 01:25:49.811  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cd814a2
12-14 01:25:50.420  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@15c4f71
12-14 01:26:02.795  6344  6344 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{99c085b VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 01:26:10.113  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@58897045 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@be8c174
12-14 01:26:11.451  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c75f427
12-14 01:26:15.379  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:26:15.379  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:26:15.521  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:26:15.521  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:26:15.538  6344  6344 W RecyclerView: No adapter attached; skipping layout
12-14 01:26:15.870  6344  6344 W RecyclerView: No adapter attached; skipping layout
12-14 01:26:20.467  6344  6344 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 01:26:26.131  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@59402f4
12-14 01:26:26.168  6344  6344 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:26:26.184  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:26:26.184  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:26:41.980  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@95253a8
12-14 01:26:42.272  6344  6344 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:26:42.421  6344  6381 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:26:43.057  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:26:43.057  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:26:43.064  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:26:43.064  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:26:44.189  6344  6391 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#39) as ready
12-14 01:26:44.190  6344  6391 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#40) as ready
12-14 01:26:44.410  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3e35304
12-14 01:27:02.188  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5a3dfc1
12-14 01:27:02.806  6344  6344 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:27:02.857  6344  6381 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:27:03.194  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:27:03.194  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:27:03.209  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:27:03.209  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:27:04.562  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@18f7185
12-14 01:27:21.507  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@519fa9e
12-14 01:27:22.307  6344  6344 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:27:22.397  6344  6381 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:27:22.705  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:27:22.705  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:27:22.718  6344  6344 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:27:22.718  6344  6344 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:27:23.853  6344  6391 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#49) as ready
12-14 01:27:23.854  6344  6391 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#50) as ready
12-14 01:27:24.215  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1faa560
12-14 01:27:32.752  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:32.753  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:32.754  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:42.431  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e37d5cf
12-14 01:27:42.442  6344  6344 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:27:46.782  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:46.783  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:46.783  6344  6344 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:27:57.186  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f7b399b
12-14 01:27:57.194  6344  6344 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:28:09.366  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dc9b12e
12-14 01:28:13.231  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:28:13.231  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:28:13.371  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:28:13.371  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:28:24.087  6344  6344 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4a60dc7
12-14 01:28:24.100  6344  6344 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:28:24.101  6344  6344 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:28:24.101  6344  6344 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
