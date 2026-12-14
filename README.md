# Fitech Nig Ltd - Android app

A native Android app (Kotlin + Jetpack Compose) for https://fitechng.wordpress.com

## What it does
- **Blog tab**: live posts from the blog (images, search, pull-to-refresh, load more). Tap a post to read it, share it, or open links in the browser.
- **Services / About / Contact tabs**: company info with tap-to-call, email and website buttons.
- Light and dark mode, splash screen, adaptive icon.

Posts come from the public WordPress.com API, so new blog posts show up in the app automatically with no login or key:
`https://public-api.wordpress.com/rest/v1.1/sites/fitechng.wordpress.com/posts`

## Build it on GitHub (no Android Studio needed)
1. Create a new GitHub repository and upload everything in this folder
   (including the hidden `.github` folder), on the `main` branch.
2. Open the repo's **Actions** tab. The "Build Android APK" workflow runs automatically
   (or click **Run workflow**).
3. When it turns green, open the run and download **Fitech-app-debug-apk** from
   the Artifacts section. Unzip it and install `app-debug.apk` on an Android phone
   (allow "install unknown apps" when asked).

If the build fails, open the failed step in the run and send me the error text.

## Build it with Android Studio (optional)
1. Install Android Studio (latest stable).
2. File > Open > choose this `FitechApp` folder. Let Gradle sync finish.
3. Run on a phone or emulator (green play button).
4. For a Play Store / shareable file: Build > Generate Signed Bundle / APK.

## Customise
- Package / app ID: `ng.fitech.app` (change in `app/build.gradle.kts` before publishing if needed).
- Logo: replace the placeholder in `app/src/main/res/drawable/ic_launcher_foreground.xml`
  (Android Studio: right-click `res` > New > Image Asset to use the real Fitech logo).
- Colours: `ui/Theme.kt`.
- Contact details and service text: `ui/InfoScreens.kt`.
