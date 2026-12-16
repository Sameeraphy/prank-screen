# Prank Screen

A harmless Android prank that displays fictional scrolling code. It requests no
permissions, makes no network connections, and closes automatically after one
minute. Use the close button or Android's back button to exit sooner.

The GitHub Actions build provides a debug APK as an artifact. Download and unzip
the artifact, then install the APK on an Android device. Android may require
confirmation before installing apps from outside its app store. Only install
apps on a device with its owner's permission.

To build locally, use Android SDK 35, Java 17 and Gradle 8.9:

```sh
gradle assembleDebug
```
