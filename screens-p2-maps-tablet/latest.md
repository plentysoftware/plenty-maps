# screens-p2-maps-tablet: success

- commit: d81bcee7756791de968e2f0886226e94177ee53b
- ref: p2-maps
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47612028292
- time: 2026-12-06T07:27:30Z

## Errors
```
```
## End of the log
```
12-06 07:24:45.488   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +157ms
12-06 07:25:08.028   518  2269 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:08.507   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +485ms
12-06 07:25:46.307   518  2272 I ActivityTaskManager: Add Task{57a2d42 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{6fe888 #28 type=standard A=10192:org.plentysoftware.maps}
12-06 07:25:46.318   518  2272 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:25:47.161   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +959ms
12-06 07:25:47.322   518  1731 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:47.521   518  2272 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:25:47.770   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +483ms
12-06 07:26:04.832   518  1168 I ActivityTaskManager: Add Task{6fe888 #28 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f163b88 #29 type=standard A=10192:org.plentysoftware.maps}
12-06 07:26:04.839   518  1168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:26:05.351   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +538ms
12-06 07:26:05.503   518  2270 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:05.658   518  3011 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:06.005   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +471ms
12-06 07:26:23.006   518  1168 I ActivityTaskManager: Add Task{f163b88 #29 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2a56c0f #30 type=standard A=10192:org.plentysoftware.maps}
12-06 07:26:23.007   518  1168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 07:26:23.901   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +895ms
12-06 07:26:23.939   518  2254 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:24.071   518  2254 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:24.450   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +507ms
12-06 07:26:58.911   518  2275 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 07:26:59.351   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +436ms
```
## App log (warnings and errors)
```
BackInvokedCallback="true"' in the application manifest.
12-06 07:22:24.707  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9919f9
12-06 07:22:30.039  6307  6307 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{d28161d VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:22:41.408  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 07:22:45.995  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@4071875 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d681204
12-06 07:22:47.109  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:22:47.109  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:22:48.015  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9d4d889
12-06 07:22:56.425  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-06 07:23:38.121  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:23:38.121  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:23:38.131  6307  6307 W View    : requestLayout() improperly called by android.widget.LinearLayout{7bf2b98 V.E...... ......ID 32,1567-128,1761 #7f0905e5 app:id/zoom_buttons_container} during layout: running second layout pass
12-06 07:23:38.132  6307  6307 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{b3e0ff1 VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-06 07:23:38.505  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:23:38.505  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:23:57.248  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@32c603e
12-06 07:24:00.340  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:00.340  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:06.095  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:06.095  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:06.284  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:06.284  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:10.424  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e6051bc
12-06 07:24:10.460  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:10.460  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:17.676  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@9b0c7c1
12-06 07:24:22.966  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:22.966  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:23.091  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:23.091  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:23.117  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:24:23.448  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:24:34.301  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@49f1d43
12-06 07:24:34.330  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:24:34.338  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:24:34.338  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:24:51.001  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b4d56ee
12-06 07:24:52.154  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1218776
12-06 07:24:54.027  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e139c7e
12-06 07:24:55.380  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cee5ad5
12-06 07:24:55.736  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6144880
12-06 07:25:08.169  6307  6307 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{14e87bf VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-06 07:25:15.515  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@4071875 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@d03ef48
12-06 07:25:16.897  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@764b6cb
12-06 07:25:19.540  6307  6307 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-06 07:25:20.923  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:20.923  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:21.030  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:21.030  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:21.056  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:25:21.259  6307  6307 W RecyclerView: No adapter attached; skipping layout
12-06 07:25:31.312  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c082adc
12-06 07:25:31.321  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:25:31.323  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:25:31.323  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:25:47.493  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:25:47.494  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:25:47.509  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:25:47.509  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:25:47.528  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@acb97c5
12-06 07:25:48.057  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aaa4924
12-06 07:26:05.505  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bd38509
12-06 07:26:05.620  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:26:05.620  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:26:05.643  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:26:05.643  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:26:06.250  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2482125
12-06 07:26:23.955  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7cc8d2b
12-06 07:26:24.033  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 07:26:24.043  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 07:26:24.061  6307  6307 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 07:26:24.061  6307  6307 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 07:26:24.797  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2561cbd
12-06 07:26:30.497  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:30.500  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:30.500  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:40.449  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@acbc5ac
12-06 07:26:40.454  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:44.678  6307  6307 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 07:26:54.800  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9b90488
12-06 07:26:54.825  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:27:06.693  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f412efe
12-06 07:27:10.246  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:10.246  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:27:10.372  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:10.372  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 07:27:20.653  6307  6307 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@832d92d
12-06 07:27:20.690  6307  6307 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 07:27:20.691  6307  6307 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 07:27:20.691  6307  6307 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
