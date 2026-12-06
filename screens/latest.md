# screens: success

- commit: cbed164a295e913d383578ceae42d1c69df24633
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47647127679
- time: 2026-12-06T14:26:47Z

## Errors
```
```
## End of the log
```
12-06 14:24:30.553   520   591 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:24:31.147   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +601ms
12-06 14:25:05.624   520   993 I ActivityTaskManager: Add Task{a964093 #29 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{20a099a #32 type=standard A=10192:org.plentysoftware.maps}
12-06 14:25:05.625   520   993 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:25:06.174   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +552ms
12-06 14:25:06.178   520  2324 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:06.342   520  2751 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:06.636   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +433ms
12-06 14:25:22.208   520  2061 I ActivityTaskManager: Add Task{20a099a #32 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5494572 #33 type=standard A=10192:org.plentysoftware.maps}
12-06 14:25:22.209   520  2061 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:25:22.878   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +690ms
12-06 14:25:22.951   520  2062 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:23.084   520  2020 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:23.259   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +302ms
12-06 14:25:38.512   520   886 I ActivityTaskManager: Add Task{5494572 #33 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{6b13b71 #34 type=standard A=10192:org.plentysoftware.maps}
12-06 14:25:38.530   520   886 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 14:25:39.054   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +564ms
12-06 14:25:39.207   520  2060 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:39.309   520  2060 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:25:39.510   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +299ms
12-06 14:26:11.038   520  2062 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 14:26:11.401   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +358ms
```
## App log (warnings and errors)
```
manifest.
12-06 14:22:31.522  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc35f0a
12-06 14:22:41.091  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@180559705 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@f4d41d1
12-06 14:22:42.699  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@50286d
12-06 14:22:46.487  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 14:22:48.258  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:22:48.258  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:22:48.363  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:22:48.363  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:22:51.409  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 14:22:52.842  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@880a760
12-06 14:22:52.868  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:22:52.868  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:03.702  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bd63cc
12-06 14:23:13.298  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@180559705 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@7b7f4ea
12-06 14:23:14.790  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2be1604
12-06 14:23:18.678  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 14:23:20.392  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:20.392  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:20.498  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:20.498  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:23.571  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 14:23:24.915  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7ac76ba
12-06 14:23:24.981  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:24.981  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:35.813  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e7c6df0
12-06 14:23:40.374  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:40.374  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:45.232  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:45.232  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:46.752  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@92fd9a
12-06 14:23:52.218  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:52.218  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:52.355  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:52.355  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:23:56.597  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@188d15a
12-06 14:23:56.656  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:23:56.656  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:24:07.489  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@55f45c1
12-06 14:24:17.092  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@180559705 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d50e1b0
12-06 14:24:18.764  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4918ccb
12-06 14:24:22.622  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 14:24:27.382  6406  6406 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 14:24:30.909  6406  6406 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{eb6c9e0 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 14:24:37.660  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@180559705 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@948fef3
12-06 14:24:38.734  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@369283c
12-06 14:24:42.893  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:24:42.893  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:24:43.012  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:24:43.012  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:24:43.061  6406  6406 W RecyclerView: No adapter attached; skipping layout
12-06 14:24:43.337  6406  6406 W RecyclerView: No adapter attached; skipping layout
12-06 14:24:51.998  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d50f56
12-06 14:24:52.015  6406  6406 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 14:24:52.015  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:24:52.015  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:25:06.326  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:25:06.326  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:25:06.338  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:25:06.338  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:25:06.444  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c35c45e
12-06 14:25:06.726  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a206a0c
12-06 14:25:22.983  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7a5dd78
12-06 14:25:23.069  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:25:23.069  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:25:23.079  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:25:23.079  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:25:23.476  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4969b04
12-06 14:25:39.228  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ee335f0
12-06 14:25:39.287  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 14:25:39.288  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 14:25:39.303  6406  6406 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 14:25:39.303  6406  6406 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 14:25:39.689  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@712dee8
12-06 14:25:45.856  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:25:45.857  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:25:45.857  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:25:54.249  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8956f00
12-06 14:25:54.274  6406  6406 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 14:25:58.414  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:25:58.414  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:25:58.414  6406  6406 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 14:26:07.042  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5cb701c
12-06 14:26:07.054  6406  6406 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 14:26:18.439  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a811094
12-06 14:26:22.272  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:26:22.272  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:26:22.383  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:26:22.383  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 14:26:31.399  6406  6406 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c80498a
12-06 14:26:31.435  6406  6406 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 14:26:31.435  6406  6406 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 14:26:31.435  6406  6406 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
