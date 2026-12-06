# screens-small-phone: success

- commit: 7da336d29f50e2633605ef73b94007bb4ebc0151
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47689806477
- time: 2026-12-06T23:02:04Z

## Errors
```
```
## End of the log
```
12-06 23:00:11.843   521   592 I ActivityManager: Killing 6305:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 6790
12-06 23:00:11.846   521   592 W ActivityTaskManager: Force removing ActivityRecord{be60699 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t143 f}}: app died, no saved state
12-06 23:00:12.065   521   542 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-06 23:00:12.088   521  1708 I ActivityTaskManager: Add Task{dd88cbd #143 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{34e0c58 #144 type=standard A=10192:org.plentysoftware.maps}
12-06 23:00:12.090   521  1708 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:12.124   521   551 I ActivityManager: Start proc 6801:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-06 23:00:12.356   521  1708 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.389   521  1708 W WindowManager: Exception thrown during dispatchAppVisibility Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.401   521  1708 W WindowManager: Failed to deliver inset control state change to w=Window{efc1ef8 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-06 23:00:12.792   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +718ms
12-06 23:00:13.116   521  1708 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:13.229   521  2584 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:14.444   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s310ms
12-06 23:00:38.680   521  2225 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:39.196   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +525ms
12-06 23:00:39.197   521  1913 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:39.253   521  1913 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:40.420   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s197ms
12-06 23:00:54.661   521  2284 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-06 23:00:55.156   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +499ms
12-06 23:00:55.181   521  1772 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:55.233   521   943 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:00:56.359   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s184ms
12-06 23:01:26.049   521  2284 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-06 23:01:26.901   521   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +842ms
```
## App log (warnings and errors)
```
re.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-06 23:00:12.136  6801  6801 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-06 23:00:12.479  6801  6801 W OpenGLRenderer: Unknown dataspace 0
12-06 23:00:12.502  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:12.877  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-06 23:00:12.973  6801  6801 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 23:00:12.974  6801  6801 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-06 23:00:12.986  6801  6848 W OMcore  : (Thread-11) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-06 23:00:13.004  6801  6801 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-06 23:00:13.018  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:13.018  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:13.044  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:13.044  6801  6850 W OMcore  : (Thread-12) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:13.063  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-06 23:00:13.065  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-06 23:00:13.067  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-06 23:00:13.067  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-06 23:00:13.069  6801  6801 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-06 23:00:13.217  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:13.218  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:13.225  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:13.225  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:13.332  6801  6801 E platform: Failed to open rendernode: No such file or directory
12-06 23:00:13.351  6801  6801 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-06 23:00:13.722  6801  6891 W OMcore  : (Thread-15) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-06 23:00:13.722  6801  6891 W OMcore  : (Thread-15) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-06 23:00:14.400  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-06 23:00:14.401  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-06 23:00:14.585  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:14.587  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5760eb
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-06 23:00:14.956  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-06 23:00:14.957  6801  6891 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-06 23:00:14.986  6801  6807 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-06 23:00:38.525  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66fd2f4
12-06 23:00:38.862  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:38.920  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:39.241  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:39.241  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:39.250  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:39.250  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:40.392  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-06 23:00:40.393  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-06 23:00:40.607  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@65aeb2c
12-06 23:00:54.631  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e01ce05
12-06 23:00:54.935  6801  6831 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-06 23:00:55.151  6801  6801 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-06 23:00:55.219  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-06 23:00:55.219  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-06 23:00:55.229  6801  6801 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-06 23:00:55.230  6801  6801 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-06 23:00:56.354  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-06 23:00:56.355  6801  6836 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-06 23:00:56.534  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5292b8e
12-06 23:01:02.209  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:02.210  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:02.211  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:09.818  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cdfe6ea
12-06 23:01:09.833  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:13.932  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:13.933  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:13.933  6801  6801 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-06 23:01:22.010  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc31d67
12-06 23:01:22.024  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:33.099  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6a14cdb
12-06 23:01:36.902  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:36.902  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:01:36.956  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:36.956  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-06 23:01:45.294  6801  6801 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@177163e
12-06 23:01:45.301  6801  6801 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-06 23:01:45.303  6801  6801 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-06 23:01:45.303  6801  6801 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
