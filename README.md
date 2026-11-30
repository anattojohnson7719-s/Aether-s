# Aether Browser

A freshly written Android browser starter with a custom dark interface.

- Minimum Android: Android 10 (API 29)
- Compile SDK: 35
- Search/URL bar, WebView browsing, back/forward, reload, home and basic desktop-site toggle

## Build
Open this folder in Android Studio, allow Gradle sync, then use **Build > Build APK(s)**. First build requires internet to download Gradle plugins and dependencies and requires Android SDK Platform 35.

## License
The original code in this project is licensed under MIT. This project is independently written and does not include AA Browser source. Android WebView and Android SDK remain subject to their respective terms.

## Limitations
Starter version: single tab, no bookmarks/download manager/private mode yet. Android Auto support is not included; changing minSdk does not make a normal browser available on the car screen.


## Build APK with GitHub Actions

1. Create a GitHub repository named `Aether`.
2. Upload the **contents of this folder** to the repository root (including `.github`).
3. Commit and push to the `main` or `master` branch, or open **Actions → Build Aether APK → Run workflow**.
4. Open the completed workflow run and download the `Aether-debug-APK` artifact.

The workflow uses Java 17, Android SDK Platform 35, and Gradle 8.9. It builds a debug APK. This is not a signed release APK.

### Android Studio
Open this project folder in Android Studio and let it sync. The GitHub workflow uses a Gradle installation supplied by the action; this project currently does not include a Gradle wrapper.
