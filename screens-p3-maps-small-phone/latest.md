# screens-p3-maps-small-phone: success

- commit: 7da336d29f50e2633605ef73b94007bb4ebc0151
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47657240755
- time: 2026-12-06T16:24:26Z

## Errors
```
```
## End of the log
```
12-06 16:21:50.204   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +109ms
12-06 16:22:12.191   519  2568 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:22:12.548   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +389ms
12-06 16:22:46.700   519  2003 I ActivityTaskManager: Add Task{76bc9b4 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{4f979ec #13 type=standard A=10192:org.plentysoftware.maps}
12-06 16:22:46.701   519  2003 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:22:47.417   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +714ms
12-06 16:22:47.560   519  2003 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:22:47.730   519  2003 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:22:47.948   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +380ms
12-06 16:23:03.140   519   595 I ActivityTaskManager: Add Task{4f979ec #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{b64575f #14 type=standard A=10192:org.plentysoftware.maps}
12-06 16:23:03.141   519   595 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:23:03.906   519  1198 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:23:03.994   519  1198 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:23:04.210   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s80ms
12-06 16:23:20.096   519  1906 I ActivityTaskManager: Add Task{b64575f #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{582e788 #15 type=standard A=10192:org.plentysoftware.maps}
12-06 16:23:20.099   519  1906 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 16:23:20.583   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +534ms
12-06 16:23:20.606   519  1768 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:23:20.706   519  2153 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:23:20.841   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +251ms
12-06 16:23:52.631   519  2153 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 16:23:52.891   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +236ms
```
## App log (warnings and errors)
```
16:17:19.560  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1d1f7c5
12-06 16:17:20.581  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:17:20.581  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:17:20.999  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a89e1bd
12-06 16:17:26.766  6255  6255 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{996ccad VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 16:17:37.738  6255  6255 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 16:17:40.921  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@21601597 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@5f36f66
12-06 16:17:41.998  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:17:41.998  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:17:42.609  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2b6c19
12-06 16:20:46.871  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:20:46.871  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:20:47.272  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:20:47.272  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:03.855  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e1300c7
12-06 16:21:07.234  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:07.234  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:13.134  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:13.134  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:13.227  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:13.227  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:17.577  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@499fdad
12-06 16:21:17.595  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:17.595  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:24.286  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@ff06748
12-06 16:21:29.838  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:29.838  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:29.938  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:29.938  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:29.981  6255  6255 W RecyclerView: No adapter attached; skipping layout
12-06 16:21:30.219  6255  6255 W RecyclerView: No adapter attached; skipping layout
12-06 16:21:39.051  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ec3c492
12-06 16:21:39.059  6255  6255 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:21:39.060  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:21:39.060  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:21:55.329  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1c598fd
12-06 16:21:58.372  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@62190a5
12-06 16:21:58.613  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@645effa
12-06 16:21:58.943  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f41e1d2
12-06 16:21:59.692  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@46d81e4
12-06 16:22:12.333  6255  6255 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{169f594 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 16:22:19.051  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@21601597 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@f75128
12-06 16:22:19.925  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9b20030
12-06 16:22:23.306  6255  6255 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 16:22:23.307  6255  6255 W FrameTracker: Missed SF frame:PREDICTION_ERROR, 183428, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 16:22:24.263  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:22:24.263  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:22:24.336  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:22:24.336  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:22:24.399  6255  6255 W RecyclerView: No adapter attached; skipping layout
12-06 16:22:24.787  6255  6255 W RecyclerView: No adapter attached; skipping layout
12-06 16:22:29.309  6255  6255 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 16:22:33.025  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b746aaf
12-06 16:22:33.031  6255  6255 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:22:33.033  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:22:33.033  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:22:47.571  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@925dd47
12-06 16:22:47.713  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:22:47.713  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:22:47.727  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:22:47.727  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:22:47.994  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dfb0922
12-06 16:23:03.768  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3081bf0
12-06 16:23:03.951  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:23:03.952  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:23:03.985  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:23:03.986  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:23:04.442  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@437f818
12-06 16:23:20.479  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6fb6768
12-06 16:23:20.691  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 16:23:20.691  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 16:23:20.703  6255  6255 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 16:23:20.703  6255  6255 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 16:23:20.936  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c98e58e
12-06 16:23:27.534  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:27.535  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:27.535  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:35.902  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@381fa78
12-06 16:23:35.930  6255  6255 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:23:40.074  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:40.083  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:40.083  6255  6255 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 16:23:48.538  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@803a114
12-06 16:23:48.548  6255  6255 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:23:59.829  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8537d5
12-06 16:24:03.552  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:24:03.552  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:24:03.619  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:24:03.619  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 16:24:12.049  6255  6255 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@47aed53
12-06 16:24:12.056  6255  6255 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 16:24:12.057  6255  6255 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 16:24:12.057  6255  6255 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
