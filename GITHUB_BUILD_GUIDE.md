# Build PURRFECT APK with GitHub Actions

This project includes a cloud-build workflow at `.github/workflows/build-apk.yml`. GitHub's runner installs JDK 17, Android SDK Platform 34, Build Tools 34.0.0, and Gradle 8.7, then runs `gradle assembleDebug`.

## Steps

1. On a computer, extract this ZIP file.
2. Create a new repository on GitHub. A private repository is fine.
3. Upload the **contents of the `PURRFECT` folder** to the repository root. Make sure `.github/workflows/build-apk.yml` is included. Do not upload only the ZIP file.
4. Open the repository's **Actions** tab. Select **Build PURRFECT APK**.
5. Choose **Run workflow** and confirm. (A push to `main` or `master` also starts a build automatically.)
6. When the run finishes successfully, open that run and download the artifact named **PURRFECT-debug-apk**.
7. Extract the downloaded artifact ZIP. It contains `app-debug.apk`.
8. Transfer `app-debug.apk` to your Android phone and tap it to install. Android may ask you to allow your file manager to install apps from that source.

## Important

- This produces a **debug APK** for personal testing, not a Play Store release.
- The APK is not signed with a Play Store release key.
- Android Studio or GitHub Actions must complete the build before an APK exists; source files alone are not an installable app.
- The app can set wallpapers. Applying the icon pack requires a compatible launcher; stock Android/ColorOS launchers may not support third-party icon packs.
