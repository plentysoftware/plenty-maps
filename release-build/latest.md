# release-build: success

- commit: cbed164a295e913d383578ceae42d1c69df24633
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47647127684
- time: 2026-12-06T12:23:33Z

## Errors
```
```
## End of the log
```
> Task :app:mergeReleaseNativeLibs
> Task :sdk:packageReleaseResources FROM-CACHE
> Task :sdk:processReleaseNavigationResources FROM-CACHE
> Task :sdk:parseReleaseLocalResources FROM-CACHE
> Task :sdk:generateReleaseRFile FROM-CACHE
> Task :sdk:compileReleaseKotlin NO-SOURCE
> Task :sdk:javaPreCompileRelease FROM-CACHE
> Task :app:stripReleaseDebugSymbols
> Task :sdk:compileReleaseJavaWithJavac FROM-CACHE
> Task :sdk:mergeReleaseGeneratedProguardFiles
> Task :sdk:exportReleaseConsumerProguardFiles
> Task :app:buildKotlinToolingMetadata
> Task :app:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :app:checkReleaseDuplicateClasses
> Task :app:dataBindingMergeDependencyArtifactsRelease
> Task :app:generateReleaseResValues FROM-CACHE
> Task :app:generateReleaseResources
> Task :app:extractReleaseNativeDebugMetadata
> Task :app:packageReleaseResources
> Task :app:processReleaseNavigationResources
> Task :app:dataBindingTriggerRelease
> Task :app:generateReleaseBuildConfig
> Task :sdk:bundleLibCompileToJarRelease
> Task :app:parseReleaseLocalResources
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :app:generateReleaseRFile
> Task :sdk:writeReleaseAarMetadata
> Task :app:mapReleaseSourceSetPaths
> Task :app:compileReleaseNavigationResources FROM-CACHE
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :app:checkReleaseAarMetadata
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :app:mergeReleaseResources

> Task :app:processReleaseMainManifest
/home/runner/work/plenty-maps/plenty-maps/app/src/main/AndroidManifest.xml Warning:
	uses-permission#com.samsung.android.providers.context.permission.WRITE_USE_APP_FEATURE_SURVEY was tagged at AndroidManifest.xml:0 to remove other declarations but no other declaration present

> Task :app:dataBindingGenBaseClassesRelease
> Task :app:processReleaseManifest
> Task :sdk:mapReleaseSourceSetPaths
> Task :sdk:compileReleaseLibraryResources FROM-CACHE
> Task :app:mergeReleaseNativeDebugMetadata
> Task :app:processReleaseManifestForPackage
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :app:extractProguardFiles
> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :app:mergeReleaseStartupProfile
> Task :app:generateReleaseAssets UP-TO-DATE
> Task :sdk:generateReleaseAssets UP-TO-DATE
> Task :sdk:mergeReleaseAssets
> Task :app:mergeReleaseAssets
> Task :app:processReleaseResources
> Task :app:compressReleaseAssets FROM-CACHE
> Task :app:extractReleaseVersionControlInfo
> Task :sdk:createFullJarRelease
> Task :sdk:extractProguardFiles
> Task :sdk:generateReleaseLintModel
> Task :sdk:prepareLintJarForPublish
> Task :sdk:extractDeepLinksForAarRelease FROM-CACHE
> Task :sdk:checkReleaseAarMetadata
> Task :sdk:extractReleaseAnnotations FROM-CACHE
> Task :sdk:mergeReleaseConsumerProguardFiles
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:lintVitalAnalyzeRelease FROM-CACHE
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:generateReleaseLintVitalModel
> Task :app:validateSigningRelease
> Task :app:writeReleaseAppMetadata
> Task :app:writeReleaseSigningConfigVersions

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/MapsDialogs.kt:117:81 'static field SOFT_INPUT_ADJUST_RESIZE: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyLook.kt:18:18 This declaration overrides a deprecated member but is not marked as deprecated itself. Add the '@Deprecated' annotation or suppress the diagnostic.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:220:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsPhoneSync.kt:281:47 Condition is always 'true'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:330:37 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:345:83 Unnecessary safe call on a non-null receiver of type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:366:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:626:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:754:43 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:816:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.

> Task :app:compileReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :app:mergeReleaseGeneratedProguardFiles
> Task :app:compressReleaseJavaRes
> Task :app:mergeReleaseJavaResource
> Task :app:generateReleaseLintVitalReportModel
> Task :app:expandReleaseArtProfileWildcards
> Task :app:lintVitalAnalyzeRelease
> Task :app:minifyReleaseWithR8
> Task :app:lintVitalReportRelease
> Task :app:lintVitalRelease
> Task :app:convertShrunkResourcesToBinaryRelease
> Task :app:optimizeReleaseResources
> Task :app:l8DexDesugarLibRelease
> Task :app:compileReleaseArtProfile
> Task :app:packageRelease
> Task :app:createReleaseApkListingFileRedirect
> Task :app:assembleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_7-1796559067940.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 12m 8s
132 actionable tasks: 108 executed, 24 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```
