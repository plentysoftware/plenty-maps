# screens-small-phone: success

- commit: 04c726b5e9f3784f97de6bb00c7a8683ef6bb2d0
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47937310160
- time: 2026-12-07T23:55:24Z

## Errors
```
```
## End of the log
```
12-07 23:52:54.157   521   592 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:52:54.437   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +296ms
12-07 23:53:28.693   521   900 I ActivityTaskManager: Add Task{36c896d #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{257d554 #13 type=standard A=10192:org.plentysoftware.maps}
12-07 23:53:28.712   521   900 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:53:29.040   521  2680 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:53:29.436   521  2680 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:53:29.660   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s30ms
12-07 23:53:45.739   521  3447 I ActivityTaskManager: Add Task{257d554 #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a6a55bd #14 type=standard A=10192:org.plentysoftware.maps}
12-07 23:53:45.752   521  3447 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:53:46.348   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +614ms
12-07 23:53:46.351   521  2186 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:53:46.432   521   596 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:53:47.356   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s2ms
12-07 23:54:02.531   521  2436 I ActivityTaskManager: Add Task{a6a55bd #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{de83172 #15 type=standard A=10192:org.plentysoftware.maps}
12-07 23:54:02.540   521  2436 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-07 23:54:02.927   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +408ms
12-07 23:54:03.020   521   885 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:03.239   521  1988 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:03.436   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +415ms
12-07 23:54:34.399   521   747 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-07 23:54:34.986   521   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +585ms
```
## App log (warnings and errors)
```
ack is not enabled for the application.
12-07 23:49:03.492  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:49:03.713  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5933298
12-07 23:49:04.749  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:49:04.749  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:49:05.053  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@41acf0
12-07 23:49:10.968  6331  6331 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{9136991 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 23:49:25.344  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@197892843 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@203eeb
12-07 23:49:26.443  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:49:26.443  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:49:26.871  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e71043d
12-07 23:51:28.454  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:28.454  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:28.827  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:28.827  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:45.032  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bf9b622
12-07 23:51:48.417  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:48.417  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:54.760  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:54.760  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:54.846  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:54.846  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:51:59.091  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2296258
12-07 23:51:59.126  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:51:59.126  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:05.869  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@76c3a9c
12-07 23:52:11.453  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:11.453  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:11.528  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:11.528  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:11.537  6331  6331 W RecyclerView: No adapter attached; skipping layout
12-07 23:52:11.693  6331  6331 W RecyclerView: No adapter attached; skipping layout
12-07 23:52:20.775  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ba2efa0
12-07 23:52:20.782  6331  6331 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:52:20.782  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:52:20.782  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:52:37.280  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b92a606
12-07 23:52:40.315  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@daa1f3f
12-07 23:52:40.524  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@355eac5
12-07 23:52:40.611  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a0cb78e
12-07 23:52:41.632  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c7f1920
12-07 23:52:54.294  6331  6331 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{3587522 VFED..CL. .F....I. 0,0-0,0 #7f090433 app:id/query} is not served.
12-07 23:53:01.058  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@197892843 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@8412857
12-07 23:53:01.968  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e82621e
12-07 23:53:06.187  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:06.187  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:06.286  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:06.286  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:06.361  6331  6331 W RecyclerView: No adapter attached; skipping layout
12-07 23:53:06.548  6331  6331 W RecyclerView: No adapter attached; skipping layout
12-07 23:53:11.319  6331  6331 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-07 23:53:15.196  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@87a6273
12-07 23:53:15.207  6331  6331 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:53:15.208  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:53:15.208  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:53:29.411  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:53:29.411  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:53:29.433  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:53:29.433  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:53:29.443  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d042e20
12-07 23:53:29.451  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@57ef8
12-07 23:53:45.938  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@846288c
12-07 23:53:46.097  6331  6331 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-07 23:53:46.129  6331  6358 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-07 23:53:46.411  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:53:46.411  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:53:46.430  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:53:46.430  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:53:47.461  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ef37134
12-07 23:54:03.023  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c61f397
12-07 23:54:03.204  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-07 23:54:03.204  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-07 23:54:03.233  6331  6331 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-07 23:54:03.233  6331  6331 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-07 23:54:03.513  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@349d7ef
12-07 23:54:09.960  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:09.965  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:09.965  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:18.022  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@97791e7
12-07 23:54:18.029  6331  6331 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:54:22.319  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:22.320  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:22.320  6331  6331 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-07 23:54:30.357  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1188d33
12-07 23:54:30.365  6331  6331 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:54:41.664  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ce061e8
12-07 23:54:45.354  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:54:45.354  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:54:45.451  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:54:45.451  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-07 23:54:54.130  6331  6331 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@842652c
12-07 23:54:54.135  6331  6331 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-07 23:54:54.136  6331  6331 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-07 23:54:54.136  6331  6331 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
