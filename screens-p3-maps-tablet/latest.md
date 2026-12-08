# screens-p3-maps-tablet: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-08T00:09:50Z

## Errors
```
```
## End of the log
```
12-08 00:06:54.583   522  1825 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:06:55.045   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +464ms
12-08 00:07:32.923   522  1991 I ActivityTaskManager: Add Task{87569d0 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{339733c #21 type=standard A=10192:org.plentysoftware.maps}
12-08 00:07:33.011   522  1991 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 00:07:33.973   522  1817 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:07:33.976   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s70ms
12-08 00:07:34.119   522   985 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:07:35.157   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s183ms
12-08 00:07:52.474   522  1426 I ActivityTaskManager: Add Task{339733c #21 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2742f8 #22 type=standard A=10192:org.plentysoftware.maps}
12-08 00:07:52.475   522  1426 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 00:07:53.240   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +772ms
12-08 00:07:53.245   522  1832 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:07:53.385   522  1829 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:07:54.530   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s291ms
12-08 00:08:12.801   522   750 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-08 00:08:13.576   522   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:08:13.682   522  1828 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:08:14.926   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s128ms
12-08 00:08:49.311   522   595 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-08 00:08:50.314   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +983ms
```
## App log (warnings and errors)
```
putEditText{a42ceed VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 00:04:27.226  6437  6437 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-08 00:04:31.333  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@7404938 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2ec2267
12-08 00:04:32.455  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:04:32.455  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:04:33.462  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c9b6259
12-08 00:04:41.647  6437  6437 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-08 00:05:26.506  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:26.506  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:05:26.793  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:26.793  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:05:44.032  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5010e15
12-08 00:05:47.306  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:47.306  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:05:53.242  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:53.242  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:05:53.400  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:53.400  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:05:57.645  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d476ff6
12-08 00:05:57.705  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:05:57.705  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:06:04.854  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@4fd4da6
12-08 00:06:10.253  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:06:10.253  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:06:10.370  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:06:10.370  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:06:10.411  6437  6437 W RecyclerView: No adapter attached; skipping layout
12-08 00:06:10.594  6437  6437 W RecyclerView: No adapter attached; skipping layout
12-08 00:06:20.394  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5840eb
12-08 00:06:20.419  6437  6437 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 00:06:20.422  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:06:20.422  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:06:37.372  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@65b87b7
12-08 00:06:39.435  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2ee723e
12-08 00:06:40.458  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c564a46
12-08 00:06:41.822  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@af1d285
12-08 00:06:42.485  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b539720
12-08 00:06:54.842  6437  6437 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{1b6d1dc VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-08 00:07:02.218  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@7404938 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@efffd6
12-08 00:07:03.201  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2101af8
12-08 00:07:07.525  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:07:07.525  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:07:07.699  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:07:07.699  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:07:07.719  6437  6437 W RecyclerView: No adapter attached; skipping layout
12-08 00:07:07.938  6437  6437 W RecyclerView: No adapter attached; skipping layout
12-08 00:07:17.828  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@939fddf
12-08 00:07:17.887  6437  6437 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 00:07:17.895  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:07:17.895  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:07:32.992  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f54c7b0
12-08 00:07:33.650  6437  6478 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 00:07:33.966  6437  6437 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 00:07:34.089  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 00:07:34.089  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 00:07:34.117  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 00:07:34.117  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 00:07:35.328  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9804c0e
12-08 00:07:52.647  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f328119
12-08 00:07:52.956  6437  6478 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 00:07:53.225  6437  6437 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 00:07:53.352  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 00:07:53.352  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 00:07:53.375  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 00:07:53.375  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 00:07:54.796  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@888b607
12-08 00:08:12.657  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@799f016
12-08 00:08:13.077  6437  6437 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-08 00:08:13.240  6437  6478 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-08 00:08:13.656  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-08 00:08:13.656  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-08 00:08:13.679  6437  6437 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-08 00:08:13.679  6437  6437 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-08 00:08:14.893  6437  6483 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#97) as ready
12-08 00:08:14.894  6437  6483 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#98) as ready
12-08 00:08:15.364  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@368f818
12-08 00:08:21.205  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:21.206  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:21.206  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:30.825  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8ce2632
12-08 00:08:30.838  6437  6437 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 00:08:35.089  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:35.093  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:35.093  6437  6437 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-08 00:08:45.326  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8e342ee
12-08 00:08:45.335  6437  6437 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 00:08:57.237  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9236ae7
12-08 00:09:00.792  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:09:00.792  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:09:00.984  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:09:00.984  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-08 00:09:10.881  6437  6437 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@732a5f5
12-08 00:09:10.904  6437  6437 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-08 00:09:10.906  6437  6437 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-08 00:09:10.906  6437  6437 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
