# screens-p3-maps-dim-dark: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47774588461
- time: 2026-12-07T08:58:32Z

## Errors
```
```
## End of the log
```
12-07 08:55:42.686   520  1715 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:55:42.852   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +172ms
12-07 08:56:01.702   520  2726 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:56:02.131   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +416ms
12-07 08:56:38.043   520  2217 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 08:56:38.657   520   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:56:38.670   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +608ms
12-07 08:56:38.737   520   535 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:56:39.888   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s234ms
12-07 08:56:56.182   520  2216 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 08:56:56.871   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +701ms
12-07 08:56:56.873   520  1763 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:56:56.944   520  1750 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:56:58.080   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s207ms
12-07 08:57:14.138   520  2216 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 08:57:14.661   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +528ms
12-07 08:57:14.666   520  2727 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:57:14.750   520  1207 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:57:15.947   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s278ms
12-07 08:57:48.176   520  1207 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 08:57:48.955   520   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +767ms
```
## App log (warnings and errors)
```
 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:53:41.203  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ad8b8c8
12-07 08:53:42.128  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:53:42.128  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:53:42.619  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d8d5920
12-07 08:53:48.859  6404  6404 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{864cba0 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 08:54:03.526  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@254171044 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@9a68711
12-07 08:54:04.657  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:54:04.657  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:54:05.530  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b753485
12-07 08:54:35.934  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:54:35.934  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:04.196  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:04.196  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:04.304  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:04.304  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:08.740  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a8f6c1d
12-07 08:55:08.928  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:08.928  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:15.704  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@b70dcc1
12-07 08:55:21.129  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:21.129  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:21.359  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:21.359  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:21.407  6404  6404 W RecyclerView: No adapter attached; skipping layout
12-07 08:55:21.588  6404  6404 W RecyclerView: No adapter attached; skipping layout
12-07 08:55:31.229  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d4b9fd8
12-07 08:55:31.272  6404  6404 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 08:55:31.272  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:55:31.272  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:55:48.402  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cb09fac
12-07 08:55:49.735  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2dfded7
12-07 08:56:01.914  6404  6404 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{ceffd0d VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 08:56:08.972  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@254171044 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@81f9047
12-07 08:56:09.976  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6ddd3be
12-07 08:56:14.167  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:56:14.167  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:56:14.243  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:56:14.243  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:56:14.280  6404  6404 W RecyclerView: No adapter attached; skipping layout
12-07 08:56:14.631  6404  6404 W RecyclerView: No adapter attached; skipping layout
12-07 08:56:23.786  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@205f430
12-07 08:56:23.805  6404  6404 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 08:56:23.806  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:56:23.806  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:56:37.792  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@315207e
12-07 08:56:38.319  6404  6432 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 08:56:38.640  6404  6404 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 08:56:38.719  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 08:56:38.719  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 08:56:38.732  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 08:56:38.732  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 08:56:39.880  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#68) as ready
12-07 08:56:39.880  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#69) as ready
12-07 08:56:40.169  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1680bd4
12-07 08:56:55.943  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8afe351
12-07 08:56:56.498  6404  6404 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 08:56:56.573  6404  6432 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 08:56:56.929  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 08:56:56.929  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 08:56:56.939  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 08:56:56.939  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 08:56:58.077  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#75) as ready
12-07 08:56:58.078  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#76) as ready
12-07 08:56:58.409  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@30a8fff
12-07 08:57:13.896  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2eb198f
12-07 08:57:14.282  6404  6404 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 08:57:14.423  6404  6432 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 08:57:14.730  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 08:57:14.730  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 08:57:14.738  6404  6404 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 08:57:14.738  6404  6404 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 08:57:15.913  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#80) as ready
12-07 08:57:15.914  6404  6437 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#81) as ready
12-07 08:57:16.164  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9b7f30
12-07 08:57:22.307  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:22.308  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:22.308  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:31.036  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bb871df
12-07 08:57:31.050  6404  6404 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 08:57:35.247  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:35.247  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:35.259  6404  6404 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 08:57:44.089  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a667aab
12-07 08:57:44.095  6404  6404 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 08:57:55.521  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1ba9500
12-07 08:57:59.233  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:57:59.233  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:57:59.346  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:57:59.346  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 08:58:08.300  6404  6404 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7827f56
12-07 08:58:08.329  6404  6404 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 08:58:08.337  6404  6404 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 08:58:08.337  6404  6404 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
