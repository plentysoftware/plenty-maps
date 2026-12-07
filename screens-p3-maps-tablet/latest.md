# screens-p3-maps-tablet: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-07T09:27:49Z

## Errors
```
```
## End of the log
```
12-07 09:25:05.803   519   890 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:25:06.299   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +501ms
12-07 09:25:45.019   519  1916 I ActivityTaskManager: Add Task{434f8c9 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{edaaa8f #19 type=standard A=10192:org.plentysoftware.maps}
12-07 09:25:45.039   519  1916 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:25:45.863   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +969ms
12-07 09:25:45.866   519   888 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:25:45.951   519  2547 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:25:47.066   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s198ms
12-07 09:26:04.205   519  2106 I ActivityTaskManager: Add Task{edaaa8f #19 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9bbc4f9 #20 type=standard A=10192:org.plentysoftware.maps}
12-07 09:26:04.221   519  2106 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:26:05.067   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +872ms
12-07 09:26:05.076   519  2266 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:26:05.150   519  2266 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:26:06.273   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s197ms
12-07 09:26:23.942   519  2553 I ActivityTaskManager: Add Task{9bbc4f9 #20 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{b7a0554 #21 type=standard A=10192:org.plentysoftware.maps}
12-07 09:26:23.944   519  2553 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 09:26:24.644   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +804ms
12-07 09:26:24.645   519   888 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:26:24.745   519  1891 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:26:26.046   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s301ms
12-07 09:27:00.813   519  1891 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 09:27:01.763   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +941ms
```
## App log (warnings and errors)
```
 View    : requestLayout() improperly called by android.widget.LinearLayout{ff11a4d V.E...... ......ID 32,1567-128,1761 #7f0905e6 app:id/zoom_buttons_container} during layout: running second layout pass
12-07 09:23:37.740  6478  6478 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{439d902 VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-07 09:23:38.177  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:23:38.177  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:23:55.199  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f2ab56d
12-07 09:23:58.386  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:23:58.386  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:04.459  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:04.459  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:04.571  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:04.571  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:09.222  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc13c8f
12-07 09:24:09.276  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:09.276  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:16.508  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@7245820
12-07 09:24:21.981  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:21.981  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:22.117  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:22.117  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:22.141  6478  6478 W RecyclerView: No adapter attached; skipping layout
12-07 09:24:22.412  6478  6478 W RecyclerView: No adapter attached; skipping layout
12-07 09:24:31.422  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@702a577
12-07 09:24:31.433  6478  6478 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:24:31.440  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:24:31.440  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:24:48.395  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@516b6a
12-07 09:24:51.008  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@af19672
12-07 09:24:51.517  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e19c953
12-07 09:24:52.890  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@930c673
12-07 09:24:53.232  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7900b70
12-07 09:25:06.122  6478  6478 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{cc675f5 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 09:25:13.404  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@85924829 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@79986a6
12-07 09:25:14.416  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6484506
12-07 09:25:18.810  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:25:18.810  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:25:18.945  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:25:18.945  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:25:18.993  6478  6478 W RecyclerView: No adapter attached; skipping layout
12-07 09:25:19.325  6478  6478 W RecyclerView: No adapter attached; skipping layout
12-07 09:25:23.655  6478  6478 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 09:25:29.435  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e2cbc05
12-07 09:25:29.443  6478  6478 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:25:29.444  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:25:29.444  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:25:45.009  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8381e83
12-07 09:25:45.399  6478  6521 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:25:45.853  6478  6478 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:25:45.936  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:25:45.936  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:25:45.948  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:25:45.948  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:25:47.061  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#89) as ready
12-07 09:25:47.061  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#90) as ready
12-07 09:25:47.316  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@eb2b090
12-07 09:26:04.391  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9ca239d
12-07 09:26:04.742  6478  6521 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:26:05.064  6478  6478 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:26:05.133  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:26:05.133  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:26:05.146  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:26:05.146  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:26:06.267  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#94) as ready
12-07 09:26:06.268  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#95) as ready
12-07 09:26:06.497  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4d663a1
12-07 09:26:23.937  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9ac96ca
12-07 09:26:24.415  6478  6521 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 09:26:24.637  6478  6478 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 09:26:24.717  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 09:26:24.718  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 09:26:24.735  6478  6478 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 09:26:24.736  6478  6478 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 09:26:25.924  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#99) as ready
12-07 09:26:25.924  6478  6531 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#0) as ready
12-07 09:26:26.249  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8726ac
12-07 09:26:32.094  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:32.101  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:32.115  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:42.137  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b82f705
12-07 09:26:42.142  6478  6478 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:26:46.397  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:46.399  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:46.402  6478  6478 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 09:26:56.771  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f8f0fb1
12-07 09:26:56.797  6478  6478 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:27:08.667  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5b2346f
12-07 09:27:12.347  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:27:12.347  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:27:12.477  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:27:12.477  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 09:27:23.081  6478  6478 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e20bd03
12-07 09:27:23.090  6478  6478 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 09:27:23.102  6478  6478 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 09:27:23.102  6478  6478 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
