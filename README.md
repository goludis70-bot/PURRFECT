# PURRFECT 🐾 — Cat Launcher & Android Customization

**PURRFECT** is an Android customization app and icon pack with a warm kawaii cat aesthetic: cream `#FFF8F0`, pastel pink `#F7C6D0`, soft brown `#8D6756`, and milk white `#FFFFFF`.

## What's Included

1. **Animated Welcome Screen (`WelcomeActivity`)**
   - Gentle cat mascot bounce, twinkling paw prints, and soft entrance animations.
2. **Theme Preview & Apply Hub (`MainActivity`)**
   - Interactive Home Screen and Lock Screen previews.
   - Apply wallpapers to Home, Lock, or both with `WallpaperManager`.
   - Restore original wallpapers and follow guided setup steps.
3. **PURRFECT Cats Home Launcher (`CatLauncherActivity`)**
   - Registered with Android's `HOME`, `DEFAULT`, and `LAUNCHER` categories.
   - Live clock and date, app search, a 4-column app grid, real app icons, and cat-themed cards.
   - Refreshes installed apps when returning to the launcher and includes a Theme Studio shortcut.
4. **4 Illustrated Wallpapers + 60 Cat Photo Wallpapers**
   - Illustrated: Cream Dream, Pastel Blush, Mocha Cozy, and Milk Cloud.
   - Photos: 4 Unsplash images and 56 funny cat photos retrieved through Openverse.
   - Photos are bundled for offline use and can be applied to Home, Lock, or both.
   - Full creator and license attribution is in [`CAT_PHOTO_CREDITS.md`](CAT_PHOTO_CREDITS.md).
5. **Custom Cat Icon Pack (Common Apps)**
   - Consistent rounded-squircle kawaii cat-ear icons for popular apps.
   - Includes `appfilter.xml` and `drawable.xml` metadata for compatible launchers.
   - Icon changes depend on launcher and app support.
6. **3 Native Home-Screen Widgets (`AppWidgetProvider`)**
   - Cat Clock & Date, Paw-Print Greeting Deco, and Matching Cat-Ear Folder Card.
7. **Minimal Permissions**
   - Requests only `android.permission.SET_WALLPAPER`.
   - No storage, contacts, accessibility, or internet permission is requested.

---

## How to Build the APK

### Option A: Android Studio
1. Install Android Studio with JDK 17 and Android SDK 34.
2. Arrange the flat repository sources into `app/src/main` using the **Arrange sources into app module** step in [`.github/workflows/build-apk.yml`](.github/workflows/build-apk.yml).
3. Open the project, wait for Gradle Sync, and choose **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

### Option B: Command Line
With Android SDK and Gradle 8.7 installed, run the same source-arrangement step and then:
```bash
gradle assembleDebug
```

### Option C: GitHub Actions
Open the **Build PURRFECT APK** workflow. It installs the Android SDK, arranges the sources, builds the debug APK, and uploads the `PURRFECT-debug-apk` artifact.

---

## Installing & Using PURRFECT on Your Phone

1. Download `app-debug.apk` from the workflow artifact and install it on Android 7.0 or newer.
2. Open **PURRFECT** and tap **Enter PURRFECT**.
3. To use the custom home screen, open **Settings → Default home app → PURRFECT Cats**, or tap **Use Cat Launcher** inside PURRFECT.
4. Tap a cat photo or illustrated wallpaper to apply it to Home, Lock, or both.
5. Add native widgets by long-pressing your Home screen and choosing **Widgets → PURRFECT**.
6. For icon-pack support in another launcher, open that launcher's icon style settings and select PURRFECT when available.
7. Use **Restore Original** to clear PURRFECT wallpapers and follow the on-screen guidance to remove widgets or change icon packs.

## Photo Credits

The 60 bundled photos come from Unsplash and Openverse. Each Openverse photo includes its creator, source, and license in [`CAT_PHOTO_CREDITS.md`](CAT_PHOTO_CREDITS.md). The original 4 Unsplash photos are used under the [Unsplash License](https://unsplash.com/license).
