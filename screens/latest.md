# screens: success

- commit: 7b1bb9fd50c6a95f87583c5c8bcc1b64e66e188f
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/49175988200
- time: 2026-12-14T03:07:45Z

## Errors
```
```
## End of the log
```
12-14 03:05:03.950   523   913 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:05:04.853   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +938ms
12-14 03:05:45.298   523  2241 I ActivityTaskManager: Add Task{bec59bf #22 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{8bc9bd2 #25 type=standard A=10192:org.plentysoftware.maps}
12-14 03:05:45.299   523  2241 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 03:05:47.184   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s930ms
12-14 03:05:47.194   523  1122 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:05:47.367   523  2241 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:05:48.573   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s372ms
12-14 03:06:07.154   523  1821 I ActivityTaskManager: Add Task{8bc9bd2 #25 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f5e27a7 #26 type=standard A=10192:org.plentysoftware.maps}
12-14 03:06:07.156   523  1821 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 03:06:07.925   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +824ms
12-14 03:06:08.025   523   603 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:06:08.240   523  1122 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:06:08.565   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +542ms
12-14 03:06:27.358   523  1922 I ActivityTaskManager: Add Task{f5e27a7 #26 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{8c37b4e #27 type=standard A=10192:org.plentysoftware.maps}
12-14 03:06:27.502   523  1922 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-14 03:06:28.166   523  2105 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:06:28.644   523  1821 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:06:29.129   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s780ms
12-14 03:07:07.066   523   918 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-14 03:07:08.521   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s457ms
```
## App log (warnings and errors)
```
.plentysoftware.maps>
12-14 03:03:13.164  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:13.164  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:03:13.416  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:13.416  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:03:15.656  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 03:03:18.273  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@37c57c5
12-14 03:03:18.403  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:18.403  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:03:29.773  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@170b167
12-14 03:03:39.914  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@152438111 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@b6e1370
12-14 03:03:41.848  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@367a58b
12-14 03:03:44.864  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-14 03:03:47.833  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:47.833  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:03:48.083  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:48.083  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:03:50.245  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 03:03:52.672  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5dd0654
12-14 03:03:52.782  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:03:52.782  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:04.505  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e094359
12-14 03:04:08.940  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:04:08.940  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:14.282  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:04:14.282  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:16.076  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3a1db5b
12-14 03:04:22.366  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:04:22.366  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:22.535  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:04:22.535  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:27.264  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6538e3d
12-14 03:04:27.385  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:04:27.385  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:04:38.712  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9edcb40
12-14 03:04:48.862  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@152438111 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@430e59
12-14 03:04:50.929  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@496f97b
12-14 03:04:53.904  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-14 03:04:59.214  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-14 03:05:04.632  5783  5783 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{9eac6d0 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-14 03:05:11.761  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@152438111 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@3ebcda3
12-14 03:05:12.918  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d7b0af5
12-14 03:05:15.992  5783  5783 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-14 03:05:17.609  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:05:17.609  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:05:17.763  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:05:17.763  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:05:17.775  5783  5783 W RecyclerView: No adapter attached; skipping layout
12-14 03:05:18.121  5783  5783 W RecyclerView: No adapter attached; skipping layout
12-14 03:05:28.702  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b50d5a1
12-14 03:05:28.767  5783  5783 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 03:05:28.768  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:05:28.768  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:05:46.464  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b668d92
12-14 03:05:46.550  5783  5835 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-14 03:05:47.147  5783  5783 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-14 03:05:47.328  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 03:05:47.328  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 03:05:47.362  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 03:05:47.362  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 03:05:48.551  5783  5847 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#82) as ready
12-14 03:05:48.551  5783  5847 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#83) as ready
12-14 03:05:49.148  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@190f918
12-14 03:06:08.081  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e0646fe
12-14 03:06:08.198  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 03:06:08.198  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 03:06:08.232  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 03:06:08.232  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 03:06:08.870  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bc74cfd
12-14 03:06:28.122  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8b5c56c
12-14 03:06:28.605  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-14 03:06:28.605  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-14 03:06:28.638  5783  5783 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-14 03:06:28.639  5783  5783 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-14 03:06:29.609  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@740467
12-14 03:06:36.777  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:06:36.778  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:06:36.781  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:06:46.831  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@82a702
12-14 03:06:46.849  5783  5783 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 03:06:51.650  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:06:51.652  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:06:51.652  5783  5783 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-14 03:07:02.575  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@24864be
12-14 03:07:02.624  5783  5783 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 03:07:15.171  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@46e96e4
12-14 03:07:19.188  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:07:19.188  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:07:19.358  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:07:19.358  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-14 03:07:30.278  5783  5783 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@940c48b
12-14 03:07:30.300  5783  5783 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-14 03:07:30.301  5783  5783 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-14 03:07:30.301  5783  5783 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
