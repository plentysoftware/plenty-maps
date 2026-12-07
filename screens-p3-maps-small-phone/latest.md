# screens-p3-maps-small-phone: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-07T11:20:56Z

## Errors
```
```
## End of the log
```
12-07 11:17:50.986   521  1799 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:17:51.149   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +162ms
12-07 11:18:13.805   521   913 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:18:14.213   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +436ms
12-07 11:18:51.147   521  2386 I ActivityTaskManager: Add Task{7123867 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{6258b57 #13 type=standard A=10192:org.plentysoftware.maps}
12-07 11:18:51.153   521  2386 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 11:18:52.084   521  2386 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:18:52.284   521  2367 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:18:52.586   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s555ms
12-07 11:19:09.333   521   891 I ActivityTaskManager: Add Task{6258b57 #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d463a96 #14 type=standard A=10192:org.plentysoftware.maps}
12-07 11:19:09.354   521   891 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 11:19:10.126   521   891 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:19:10.127   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +781ms
12-07 11:19:10.234   521  2342 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:19:11.429   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s311ms
12-07 11:19:28.430   521  2113 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 11:19:29.246   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +821ms
12-07 11:19:29.248   521  2433 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:19:29.396   521   891 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:19:30.573   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s324ms
12-07 11:20:03.915   521  2069 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 11:20:04.967   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s27ms
```
## App log (warnings and errors)
```
indowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@143085f
12-07 11:13:17.412  5909  5909 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 11:16:43.333  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:16:43.333  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:16:43.341  5909  5909 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{2a81218 VFED..C.. ......ID 16,654-112,750 #7f090361 app:id/my_position} during layout: running second layout pass
12-07 11:16:43.348  5909  5909 W View    : requestLayout() improperly called by android.widget.LinearLayout{4bad1fb V.E...... ......ID 16,444-112,638 #7f0905e6 app:id/zoom_buttons_container} during layout: running second layout pass
12-07 11:16:43.854  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:16:43.854  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:01.562  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b216aa4
12-07 11:17:05.189  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:05.189  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:11.779  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:11.779  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:11.911  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:11.911  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:16.467  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b69e012
12-07 11:17:16.515  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:16.515  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:23.632  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@9900ff8
12-07 11:17:29.578  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:29.578  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:29.678  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:29.678  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:29.812  5909  5909 W RecyclerView: No adapter attached; skipping layout
12-07 11:17:30.195  5909  5909 W RecyclerView: No adapter attached; skipping layout
12-07 11:17:39.547  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a9e2640
12-07 11:17:39.557  5909  5909 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 11:17:39.559  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:17:39.559  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:17:56.392  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e8dc00f
12-07 11:17:58.037  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7b189f7
12-07 11:17:59.462  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@319e5f
12-07 11:18:00.864  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e832910
12-07 11:18:01.434  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a693ed7
12-07 11:18:13.986  5909  5909 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{58543 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 11:18:20.903  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@242134415 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@bdfe6a6
12-07 11:18:21.942  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d3e6c1c
12-07 11:18:25.137  5909  5909 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-07 11:18:26.479  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:18:26.479  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:18:26.604  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:18:26.604  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:18:26.616  5909  5909 W RecyclerView: No adapter attached; skipping layout
12-07 11:18:26.876  5909  5909 W RecyclerView: No adapter attached; skipping layout
12-07 11:18:36.034  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9529c05
12-07 11:18:36.060  5909  5909 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 11:18:36.061  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:18:36.061  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:18:51.929  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@95a06a7
12-07 11:18:52.253  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 11:18:52.253  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 11:18:52.279  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 11:18:52.279  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 11:18:52.789  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@26940d5
12-07 11:19:09.362  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d3c43dc
12-07 11:19:09.582  5909  5909 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 11:19:09.732  5909  5949 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 11:19:10.203  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 11:19:10.205  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 11:19:10.229  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 11:19:10.229  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 11:19:11.424  5909  5967 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#5) as ready
12-07 11:19:11.424  5909  5967 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#6) as ready
12-07 11:19:11.569  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@358e2f0
12-07 11:19:28.340  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f81abc3
12-07 11:19:28.581  5909  5909 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 11:19:28.791  5909  5949 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 11:19:29.355  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 11:19:29.356  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 11:19:29.390  5909  5909 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 11:19:29.390  5909  5909 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 11:19:30.569  5909  5967 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#10) as ready
12-07 11:19:30.570  5909  5967 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#11) as ready
12-07 11:19:30.918  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1612914
12-07 11:19:37.164  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:37.165  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:37.166  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:46.098  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5038b13
12-07 11:19:46.113  5909  5909 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 11:19:50.546  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:50.547  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:50.549  5909  5909 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 11:19:59.604  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7a98c1f
12-07 11:19:59.614  5909  5909 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 11:20:11.426  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@658124d
12-07 11:20:15.289  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:20:15.289  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:20:15.402  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:20:15.402  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 11:20:24.562  5909  5909 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8dc8068
12-07 11:20:24.615  5909  5909 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 11:20:24.621  5909  5909 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 11:20:24.621  5909  5909 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
