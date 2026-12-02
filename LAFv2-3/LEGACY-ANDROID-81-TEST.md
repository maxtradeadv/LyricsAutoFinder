# Lyrics Auto Finder — Legacy Android 8.1 compatibility test

This is a source patch for a diagnostic build targeting the YT9217C / HW8227L Android 8.1 head unit.

## Changes
- Removed `androidx.activity:activity-ktx:1.9.3`. The Kotlin source uses Android framework APIs directly and does not require Activity KTX.
- This also removes the transitive AndroidX Core / Startup / ProfileInstaller manifest entries that appeared in the previous APK: `androidx.core.app.CoreComponentFactory`, `androidx.startup.InitializationProvider`, `androidx.profileinstaller.ProfileInstallReceiver`, and the dynamic receiver permission.
- Keeps `minSdk 27`, `targetSdk 28`, and `extractNativeLibs=true`.
- Debug APK signing explicitly enables V1 and V2.
- Bumps version to 2.1 / versionCode 3 so it is distinguishable from the previous test APK.

## Build
Open this project in Android Studio, sync Gradle, then Build > Build APK(s).
Output: `app/build/outputs/apk/debug/app-debug.apk`.

Use the new APK for the head-unit trial. Do not install an older `app-debug.apk` copied from a previous build folder.

## Important
This patch has not been compiled in this environment. Build it in Android Studio and first verify with `aapt dump xmltree` that the merged manifest no longer contains `appComponentFactory`, `androidx.startup`, or `androidx.profileinstaller`. Emulator success alone does not guarantee the vendor head unit will accept it.
