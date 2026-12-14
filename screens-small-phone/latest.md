# screens-small-phone: success

- commit: 7b1bb9fd50c6a95f87583c5c8bcc1b64e66e188f
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/49175988200
- time: 2026-12-14T04:34:24Z

## Errors
```
```
## End of the log
```
12-14 04:31:45.357   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +111ms
12-14 04:32:06.921   523   898 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:32:07.254   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +342ms
12-14 04:32:40.326   523  2665 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:32:40.829   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +513ms
12-14 04:32:40.832   523   914 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:32:40.900   523  2665 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:32:41.943   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s102ms
12-14 04:32:56.271   523   538 I ActivityTaskManager: Add Task{eeeec88 #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{aec58db #14 type=standard A=10192:org.plentysoftware.maps}
12-14 04:32:56.296   523   538 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:32:56.838   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +570ms
12-14 04:32:56.847   523  2059 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:32:56.926   523  2059 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:32:58.070   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s184ms
12-14 04:33:12.317   523  2601 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 04:33:12.903   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +594ms
12-14 04:33:12.907   523  2059 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:33:12.984   523  2061 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:33:14.064   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s153ms
12-14 04:33:43.538   523  2065 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 04:33:44.144   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +626ms
```
## App log (warnings and errors)
```
ackInvokedCallback="true"' in the application manifest.
12-14 04:28:26.201  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@794ba81
12-14 04:28:34.704  6121  6121 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 04:30:43.586  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:30:43.586  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:30:43.590  6121  6121 W View    : requestLayout() improperly called by android.widget.LinearLayout{b851fda V.E...... ......ID 16,444-112,638 #7f0905e6 app:id/zoom_buttons_container} during layout: running second layout pass
12-14 04:30:43.590  6121  6121 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{3ff2c0b VFED..C.. ......ID 16,654-112,750 #7f090361 app:id/my_position} during layout: running second layout pass
12-14 04:30:43.996  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:30:43.996  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:30:59.901  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c3f2fdd
12-14 04:31:03.171  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:03.171  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:09.135  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:09.135  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:09.201  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:09.201  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:13.448  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c2f4eab
12-14 04:31:13.522  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:13.522  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:20.113  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@859727f
12-14 04:31:25.585  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:25.585  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:25.641  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:25.641  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:25.652  6121  6121 W RecyclerView: No adapter attached; skipping layout
12-14 04:31:25.725  6121  6121 W RecyclerView: No adapter attached; skipping layout
12-14 04:31:34.285  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@85e31e4
12-14 04:31:34.355  6121  6121 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:31:34.357  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:31:34.357  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:31:50.438  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d948dd1
12-14 04:31:53.500  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5a3e90
12-14 04:31:53.696  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@69b5a79
12-14 04:31:54.718  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ff24797
12-14 04:31:54.854  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f640699
12-14 04:32:07.112  6121  6121 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{446f895 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 04:32:13.733  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@206170307 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@a400119
12-14 04:32:14.618  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@42fd881
12-14 04:32:18.763  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:32:18.763  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:32:18.825  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:32:18.825  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:32:18.848  6121  6121 W RecyclerView: No adapter attached; skipping layout
12-14 04:32:19.045  6121  6121 W RecyclerView: No adapter attached; skipping layout
12-14 04:32:24.023  6121  6121 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 04:32:27.149  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d14ef6a
12-14 04:32:27.161  6121  6121 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:32:27.164  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:32:27.164  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:32:40.141  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dde9685
12-14 04:32:40.467  6121  6200 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 04:32:40.825  6121  6121 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 04:32:40.879  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:32:40.879  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:32:40.889  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:32:40.889  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:32:42.205  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4973b8f
12-14 04:32:56.248  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@de21e4b
12-14 04:32:56.581  6121  6200 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 04:32:56.835  6121  6121 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 04:32:56.906  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:32:56.906  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:32:56.920  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:32:56.920  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:32:58.021  6121  6209 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#5) as ready
12-14 04:32:58.023  6121  6209 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#6) as ready
12-14 04:32:58.161  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@993667c
12-14 04:33:12.126  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c96eccc
12-14 04:33:12.578  6121  6121 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 04:33:12.627  6121  6200 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 04:33:12.970  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 04:33:12.970  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 04:33:12.980  6121  6121 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 04:33:12.980  6121  6121 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 04:33:14.160  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4d3e5e
12-14 04:33:20.001  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:20.001  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:20.002  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:27.491  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6ebd8c8
12-14 04:33:27.496  6121  6121 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:33:31.597  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:31.598  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:31.598  6121  6121 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 04:33:39.508  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1405864
12-14 04:33:39.535  6121  6121 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:33:50.471  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4351dba
12-14 04:33:54.243  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:33:54.243  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:33:54.326  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:33:54.326  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 04:34:02.589  6121  6121 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bc5ee0
12-14 04:34:02.597  6121  6121 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 04:34:02.597  6121  6121 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 04:34:02.597  6121  6121 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
