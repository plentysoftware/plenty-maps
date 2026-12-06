# screens-p3-maps: success

- commit: 7da336d29f50e2633605ef73b94007bb4ebc0151
- ref: p3-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47657240755
- time: 2026-12-06T17:36:27Z

## Errors
```
```
## End of the log
```
12-06 17:33:41.999   524  1984 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-06 17:33:54.746   524  1984 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:33:55.447   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +711ms
12-06 17:34:32.593   524   824 I ActivityTaskManager: Add Task{cf498dc #17 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{317c98c #20 type=standard A=10192:org.plentysoftware.maps}
12-06 17:34:32.755   524   824 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 17:34:33.299   524  2562 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:34:33.473   524  2562 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:34:33.766   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s192ms
12-06 17:34:51.648   524  2560 I ActivityTaskManager: Add Task{317c98c #20 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9e75888 #21 type=standard A=10192:org.plentysoftware.maps}
12-06 17:34:51.653   524  2560 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 17:34:52.556   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +990ms
12-06 17:34:52.572   524  2560 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:34:52.720   524  2560 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:34:53.125   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +552ms
12-06 17:35:10.370   524   755 I ActivityTaskManager: Add Task{9e75888 #21 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5bd7073 #22 type=standard A=10192:org.plentysoftware.maps}
12-06 17:35:10.372   524   755 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 17:35:11.045   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +726ms
12-06 17:35:11.245   524  1973 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:35:11.358   524  1392 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:35:11.520   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +283ms
12-06 17:35:46.484   524  1983 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 17:35:46.937   524   547 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +463ms
```
## App log (warnings and errors)
```
lSyntheticLambda17@a78a6a3
12-06 17:32:02.727  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@60243933 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@dfa0cb4
12-06 17:32:04.478  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1430e8a
12-06 17:32:07.980  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 17:32:07.980  6243  6243 W FrameTracker: Missed SF frame:PREDICTION_ERROR, 420243, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 17:32:09.879  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:09.879  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:10.009  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:10.009  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:13.050  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 17:32:14.516  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@864a3e9
12-06 17:32:14.599  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:14.599  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:25.549  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cd10098
12-06 17:32:35.453  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@60243933 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2402e6a
12-06 17:32:37.115  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9512fa2
12-06 17:32:40.790  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 17:32:42.727  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:42.727  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:42.884  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:42.884  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:45.801  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 17:32:47.290  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c798acf
12-06 17:32:47.335  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:32:47.335  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:32:58.424  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f28babe
12-06 17:33:02.884  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:33:02.884  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:33:07.982  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:33:07.982  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:33:09.784  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9a7a62a
12-06 17:33:15.275  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:33:15.275  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:33:15.412  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:33:15.412  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:33:20.003  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7cc8dfc
12-06 17:33:20.087  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:33:20.087  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:33:31.204  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1622b10
12-06 17:33:40.944  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@60243933 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@10b3aef
12-06 17:33:42.483  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6d33861
12-06 17:33:46.379  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 17:33:51.227  6243  6243 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 17:33:55.041  6243  6243 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{81cda30 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-06 17:34:02.149  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@60243933 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ab66400
12-06 17:34:03.288  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4be18c
12-06 17:34:07.666  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:34:07.666  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:34:07.782  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:34:07.782  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:34:07.818  6243  6243 W RecyclerView: No adapter attached; skipping layout
12-06 17:34:08.061  6243  6243 W RecyclerView: No adapter attached; skipping layout
12-06 17:34:17.927  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cdae35f
12-06 17:34:17.946  6243  6243 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 17:34:17.949  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:34:17.949  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:34:33.440  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 17:34:33.441  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 17:34:33.461  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 17:34:33.467  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 17:34:33.615  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f49b26b
12-06 17:34:33.627  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed8a3c7
12-06 17:34:52.406  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1434a99
12-06 17:34:52.683  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 17:34:52.684  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 17:34:52.711  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 17:34:52.712  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 17:34:53.444  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@536198f
12-06 17:35:11.265  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@862ff1f
12-06 17:35:11.332  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 17:35:11.332  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 17:35:11.348  6243  6243 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 17:35:11.348  6243  6243 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 17:35:11.684  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c4d8111
12-06 17:35:18.398  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:18.401  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:18.401  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:27.899  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7020c02
12-06 17:35:27.952  6243  6243 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 17:35:32.482  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:32.483  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:32.484  6243  6243 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 17:35:42.018  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fee316c
12-06 17:35:42.035  6243  6243 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 17:35:54.168  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6788702
12-06 17:35:57.895  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:35:57.895  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:35:58.004  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:35:58.004  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 17:36:07.946  6243  6243 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aa8da81
12-06 17:36:07.951  6243  6243 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 17:36:07.951  6243  6243 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 17:36:07.951  6243  6243 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
