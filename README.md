# PURRFECT 🐾 — Cat-Themed Android Customization App

**PURRFECT** is a complete, legitimate Android customization app & icon pack designed with a warm, polished kawaii cat aesthetic (cream `#FFF8F0`, pastel pink `#F7C6D0`, soft brown `#8D6756`, and milk white `#FFFFFF`).

## What's Included

1. **Animated Welcome Screen (`WelcomeActivity`)**
   - Gentle cat mascot bounce, twinkling paw prints, and soft entrance animations.
2. **Theme Preview & Apply Hub (`MainActivity`)**
   - Interactive home-screen & lock-screen preview mockup.
   - **Apply Theme** dialog for Home Wallpaper, Lock Wallpaper, or Both (`WallpaperManager`).
   - **Restore Original** flow using `WallpaperManager.clear(...)` plus clear guidance for reverting widgets/icons.
3. **4 Matching Cat Vector Wallpapers + 4 Internet Photo Wallpapers**
   - **Cream Dream** (minimalist kittens, soft cream gradient, paw trail)
   - **Pastel Blush** (pastel pink gradient, whiskers & heart paws)
   - **Mocha Cozy** (warm soft brown & cream café cat vibe)
   - **Milk Cloud** (clean serene white/blush lock screen design)
   - **Cloud Kitten**, **Kitten Trio**, **Bronze Kitten**, and **White & Gray Kitten** (bundled Unsplash photos, available offline)
   - Tap a photo to apply it directly to Home, Lock, or both
4. **Custom Cat Icon Pack (Common Apps)**
   - Consistent rounded-squircle kawaii cat-ear icon design for:
     Phone, Messages, Camera, Gallery, Settings, Chrome, YouTube, Instagram, WhatsApp, Spotify, Play Store, and additional common apps including Google, Gmail, Telegram, Clock, Calculator, Browser, Facebook, Maps, Contacts, Calendar, Reddit, LinkedIn, and TikTok.
   - Includes `appfilter.xml` and `drawable.xml` in the APK assets for Nova Launcher, Lawnchair, Action Launcher, Apex, ADW, and Smart Launcher.
   - **Enable Cat Icons** opens launcher settings with selection steps; icon changes depend on launcher and app support.
5. **3 Native Home-Screen Widgets (`AppWidgetProvider`)**
   - **Purrfect Cat Clock & Date** (native `TextClock`, zero battery drain)
   - **Paw-Print Greeting Deco** (cozy decorative card with paw prints)
   - **Matching Cat-Ear Folder Card** (aesthetic folder-style widget accent)
6. **Minimal Permissions & Honest Android Compliance**
   - Requests **only** `android.permission.SET_WALLPAPER`.
   - Zero internet, storage, contacts, or accessibility permissions.
   - Does not claim to override system elements that Android restricts (such as forcing system icons on stock Pixel/OneUI launchers without a supported launcher or theme engine).

---

## How to Build the APK

Because this project is delivered as complete Android Studio source code, you can compile the real installable `.apk` using any of these two methods:

### Option A: Android Studio (Recommended)
1. Install **Android Studio Ladybug / Koala** (includes JDK 17 & Android SDK 34).
2. Extract `PURRFECT_Android_Project.zip` and choose **Open** → select the `PURRFECT` folder.
3. Wait for Gradle Sync to finish.
4. Click **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Your APK will be created at:
   `app/build/outputs/apk/debug/app-debug.apk`

### Option B: Command Line (with Android SDK + Gradle 8.7)
```bash
cd PURRFECT
gradle assembleDebug
```

### Option C: Cloud Build via GitHub Actions
See [`GITHUB_BUILD_GUIDE.md`](GITHUB_BUILD_GUIDE.md) for the exact steps. The workflow installs Android SDK 34 and Gradle 8.7, builds the debug APK, and uploads it as the `PURRFECT-debug-apk` artifact.

---

## Installing & Applying PURRFECT on Your Phone

1. Transfer `app-debug.apk` to your Android device (API 24 / Android 7.0 or newer).
2. Tap the APK to install (if prompted, allow **Install unknown apps** for your file manager).
3. Open **PURRFECT** and tap **Enter the Cat Café** on the animated welcome screen.
4. Tap **Apply Theme** to set your coordinated **Home Screen** and **Lock Screen** cat wallpapers.
5. **Add Cat Widgets**: Long-press your home screen → **Widgets** → **PURRFECT** → drag the Clock & Date, Paw Deco, or Folder Card onto your screen.
6. **Apply the Cat Icon Pack**:
   - Install a launcher with icon pack support (e.g., **Lawnchair**, **Nova Launcher**, or **Smart Launcher**).
   - Tap **Enable Cat Icons** in PURRFECT, then open the launcher's **Settings → Look & Feel / Icon Style → Icon Pack → PURRFECT**.
   - On stock Samsung One UI, use **Theme Park** (Good Lock) to apply icons from PURRFECT.
7. **Lock Screen Settings**: Inside PURRFECT, use the **Setup Guide** cards to jump directly to Android's Display and Lock Screen settings to match your lock-screen clock font and color to the pastel theme.
8. **Restore Original Appearance**: Tap **Restore** at any time to clear the PURRFECT wallpapers back to system defaults, then remove widgets or switch your launcher icon pack back.

## Photo Credits

The bundled photo wallpapers are free to use under the Unsplash License:

- **Cloud Kitten**: [White kitten by hang niu](https://unsplash.com/photos/white-kitten-Tn8DLxwuDMA).
- **Kitten Trio**: [Three assorted-color kittens by The Lucky Neko](https://unsplash.com/photos/three-assorted-color-kittens-rplhB9mYF48).
- **Bronze Kitten**: [Brown tabby kitten by Edgar](https://unsplash.com/photos/brown-tabby-kitten-sitting-on-floor-nKC772R_qog).
- **White & Gray Kitten**: [White and gray kitten by Kote Puerto](https://unsplash.com/photos/so5nsYDOdxw).
