# build-p3-maps-0203: success

- commit: 9e7c222a368e8f9af7cce994df7bc6f7c237dd94
- ref: p3-maps-0203
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47971473895
- time: 2026-12-08T02:40:15Z

## Errors
```
```
## End of the log
```
> Task :plenty-apps:commons:syncReleaseLibJars FROM-CACHE
> Task :plenty-apps:commons:bundleReleaseLocalLintAar
> Task :plenty-apps:commons:writeReleaseLintModelMetadata
> Task :app:mergeDebugResources FROM-CACHE
> Task :app:processDebugNavigationResources FROM-CACHE
> Task :app:parseDebugLocalResources FROM-CACHE
> Task :app:dataBindingGenBaseClassesDebug FROM-CACHE
> Task :app:generateDebugRFile FROM-CACHE
> Task :sdk:bundleLibCompileToJarDebug
> Task :app:javaPreCompileDebug FROM-CACHE
> Task :sdk:writeDebugAarMetadata
> Task :app:mapDebugSourceSetPaths
> Task :app:compileDebugNavigationResources FROM-CACHE
> Task :app:checkDebugAarMetadata
> Task :app:createDebugCompatibleScreenManifests
> Task :app:extractDeepLinksDebug FROM-CACHE
> Task :sdk:extractDeepLinksDebug FROM-CACHE
> Task :sdk:processDebugManifest FROM-CACHE
> Task :app:processDebugMainManifest FROM-CACHE
> Task :app:processDebugManifest FROM-CACHE
> Task :app:processDebugManifestForPackage FROM-CACHE
> Task :sdk:mapDebugSourceSetPaths
> Task :sdk:compileDebugLibraryResources FROM-CACHE
> Task :app:processDebugResources FROM-CACHE
> Task :app:preDebugUnitTestBuild UP-TO-DATE
> Task :app:javaPreCompileDebugUnitTest FROM-CACHE
> Task :sdk:compressDebugJavaRes NO-SOURCE
> Task :sdk:bundleLibRuntimeToJarDebug
> Task :app:buildKotlinToolingMetadata
> Task :app:extractProguardFiles
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :app:processReleaseMainManifest FROM-CACHE
> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :sdk:extractProguardFiles
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :sdk:generateReleaseLintModel
> Task :sdk:createFullJarRelease
> Task :sdk:prepareLintJarForPublish
> Task :sdk:extractDeepLinksForAarRelease FROM-CACHE
> Task :sdk:checkReleaseAarMetadata
> Task :sdk:extractReleaseAnnotations FROM-CACHE
> Task :sdk:generateReleaseAssets UP-TO-DATE
> Task :sdk:mergeReleaseAssets
> Task :sdk:mergeReleaseGeneratedProguardFiles
> Task :sdk:mergeReleaseConsumerProguardFiles
> Task :sdk:prepareReleaseArtProfile
> Task :sdk:writeReleaseAarMetadata
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/MapsDialogs.kt:117:81 'static field SOFT_INPUT_ADJUST_RESIZE: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyLook.kt:18:18 This declaration overrides a deprecated member but is not marked as deprecated itself. Add the '@Deprecated' annotation or suppress the diagnostic.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:220:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:281:47 Condition is always 'true'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:358:37 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:373:83 Unnecessary safe call on a non-null receiver of type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:394:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:672:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:801:43 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:863:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.

> Task :app:compileDebugKotlin
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/MapsDialogs.kt:117:81 'static field SOFT_INPUT_ADJUST_RESIZE: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyLook.kt:18:18 This declaration overrides a deprecated member but is not marked as deprecated itself. Add the '@Deprecated' annotation or suppress the diagnostic.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:220:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:281:47 Condition is always 'true'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:358:37 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:373:83 Unnecessary safe call on a non-null receiver of type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:394:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:672:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:801:43 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:863:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.

> Task :app:compileReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :app:compileDebugJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :app:compressDebugJavaRes FROM-CACHE
> Task :app:bundleDebugClassesToCompileJar
> Task :app:bundleDebugClassesToRuntimeJar
> Task :app:generateReleaseLintReportModel
> Task :app:compileDebugUnitTestKotlin

> Task :app:compileDebugUnitTestJavaWithJavac
Note: /home/runner/work/plenty-maps/plenty-maps/app/src/test/java/app/organicmaps/widget/placepage/sections/PlaceOpeningHoursAdapterTest.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :app:compressDebugUnitTestJavaRes FROM-CACHE
> Task :app:extractDebugUnitTestJavaRes
OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
> Task :app:testDebugUnitTest
> Task :app:lintAnalyzeRelease

> Task :app:lintReportRelease
Wrote HTML report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.html
Wrote SARIF report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.sarif

> Task :app:lintRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1796697450351.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 2m 34s
149 actionable tasks: 63 executed, 86 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```
