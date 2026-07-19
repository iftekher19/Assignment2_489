# CSE 489 - Assignment 2

## Before you run it
1. Open this folder in Android Studio ("Open an existing project").
2. Let Gradle sync (it will pull Material Components, Fragment-KTX, Glide, ViewBinding).
3. Add two media files (required by the Video/Audio screens, not included here for size reasons):
   - `app/src/main/res/raw/sample_video.mp4`
   - `app/src/main/res/raw/sample_audio.mp3`
   Any small mp4/mp3 works - just rename it and drop it in `res/raw/` (create the folder if Android Studio didn't).
4. Run on a device/emulator with internet access (needed for the Image Scale screen, which loads from a URL).

## Where each requirement lives
| Requirement | File(s) |
|---|---|
| Navigation Drawer | `activity_main.xml`, `MainActivity.kt`, `drawer_menu.xml` |
| Broadcast Receiver - Step 1 (spinner + Proceed) | `BroadcastReceiverFragment.kt` |
| Broadcast Receiver - Step 2 (text input OR battery %) | `SecondActivity.kt` |
| Broadcast Receiver - Step 3 (custom receiver) | `ThirdActivity.kt`, `CustomBroadcastReceiver.kt` |
| Image Scale (load + pinch) | `ImageScaleFragment.kt` |
| Video | `VideoFragment.kt` |
| Audio | `AudioFragment.kt` |
