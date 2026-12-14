# screens-large-text: success

- commit: 7b1bb9fd50c6a95f87583c5c8bcc1b64e66e188f
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/49175988200
- time: 2026-12-14T01:08:11Z

## Errors
```
```
## End of the log
```
12-14 01:05:10.112   519   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:05:10.672   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +567ms
12-14 01:05:51.643   519   533 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:05:52.458   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +830ms
12-14 01:05:52.460   519   903 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:05:52.564   519   903 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:05:53.572   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s108ms
12-14 01:06:11.524   519  2270 I ActivityTaskManager: Add Task{62b9c1d #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{4211349 #14 type=standard A=10192:org.plentysoftware.maps}
12-14 01:06:11.525   519  2270 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:06:12.353   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +828ms
12-14 01:06:12.368   519  1758 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:06:12.448   519  1758 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:06:13.605   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s242ms
12-14 01:06:31.935   519  2112 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 01:06:32.528   519  2412 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:06:32.537   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +601ms
12-14 01:06:32.724   519   887 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:06:33.964   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s241ms
12-14 01:07:10.482   519  2415 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 01:07:11.259   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +736ms
```
## App log (warnings and errors)
```
ack=ImeCallback=ImeOnBackInvokedCallback@94414326 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@1413785
12-14 01:02:57.454  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:02:57.454  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:02:58.370  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4a23112
12-14 01:03:06.694  6184  6184 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 01:03:39.622  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:03:39.622  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:03:40.000  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:03:40.000  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:03:57.146  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fcb19dd
12-14 01:04:00.556  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:00.556  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:06.825  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:06.825  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:06.980  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:06.980  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:11.152  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a787d7f
12-14 01:04:11.279  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:11.279  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:18.366  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@f5d0975
12-14 01:04:24.018  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:24.018  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:24.170  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:24.170  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:24.226  6184  6184 W RecyclerView: No adapter attached; skipping layout
12-14 01:04:24.614  6184  6184 W RecyclerView: No adapter attached; skipping layout
12-14 01:04:36.201  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f45ee47
12-14 01:04:36.224  6184  6184 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:04:36.224  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:04:36.224  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:04:52.862  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@94d642b
12-14 01:04:53.127  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1c8cd0
12-14 01:04:55.968  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d27bf23
12-14 01:04:57.340  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@19542f7
12-14 01:04:57.905  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3a0db7e
12-14 01:05:10.357  6184  6184 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{958869d VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 01:05:17.393  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@94414326 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@3a75b5f
12-14 01:05:18.549  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6cf8f0e
12-14 01:05:22.805  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:05:22.805  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:05:22.951  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:05:22.951  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:05:22.976  6184  6184 W RecyclerView: No adapter attached; skipping layout
12-14 01:05:23.467  6184  6184 W RecyclerView: No adapter attached; skipping layout
12-14 01:05:35.453  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c6d1071
12-14 01:05:35.472  6184  6184 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:05:35.472  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:05:35.472  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:05:51.556  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@db7e89
12-14 01:05:51.889  6184  6184 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:05:51.940  6184  6225 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:05:52.542  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:05:52.542  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:05:52.560  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:05:52.560  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:05:53.896  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@18f87e6
12-14 01:06:11.594  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@de061db
12-14 01:06:11.991  6184  6225 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:06:12.343  6184  6184 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:06:12.426  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:06:12.426  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:06:12.445  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:06:12.445  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:06:13.600  6184  6230 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-14 01:06:13.600  6184  6230 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-14 01:06:13.846  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b2ea759
12-14 01:06:31.830  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@19380a2
12-14 01:06:32.072  6184  6225 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 01:06:32.519  6184  6184 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 01:06:32.639  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 01:06:32.640  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 01:06:32.707  6184  6184 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 01:06:32.714  6184  6184 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 01:06:33.951  6184  6230 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#20) as ready
12-14 01:06:33.952  6184  6230 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#21) as ready
12-14 01:06:34.250  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@eb39ec4
12-14 01:06:40.460  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:06:40.460  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:06:40.460  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:06:51.128  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@72cc600
12-14 01:06:51.139  6184  6184 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:06:55.528  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:06:55.528  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:06:55.528  6184  6184 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 01:07:06.188  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a1748fa
12-14 01:07:06.194  6184  6184 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:07:18.113  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@473e383
12-14 01:07:21.877  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:07:21.877  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:07:21.966  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:07:21.966  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 01:07:32.823  6184  6184 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ac90356
12-14 01:07:32.841  6184  6184 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 01:07:32.841  6184  6184 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 01:07:32.841  6184  6184 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
