# Random Quote Generator - Android App

## Project Structure

```
RandomQuoteApp/
├── build.gradle                          ← Project-level Gradle
├── settings.gradle                       ← Module includes
└── app/
    ├── build.gradle                      ← App-level Gradle (dependencies)
    └── src/
        └── main/
            ├── AndroidManifest.xml       ← App manifest
            ├── java/
            │   └── com/example/randomquote/
            │       └── MainActivity.kt   ← Main activity + Quote data class
            └── res/
                ├── layout/
                │   └── activity_main.xml ← UI layout
                ├── drawable/
                │   └── button_background.xml  ← Custom button shape
                ├── font/
                │   ├── playfair_display.xml       ← Google Font (downloaded at runtime)
                │   ├── playfair_display_bold.xml  ← Bold variant
                │   ├── lato.xml                   ← Google Font
                │   └── lato_italic.xml            ← Italic variant
                └── values/
                    ├── colors.xml        ← Color palette
                    ├── strings.xml       ← App strings
                    ├── themes.xml        ← App theme
                    └── font_certs.xml    ← Google Fonts certificates
```

## Setup Instructions (Android Studio)

1. Open Android Studio → **File > New > New Project** (or **Open** if importing)
2. Choose **Empty Activity**, Kotlin, min SDK 21
3. Replace the generated files with these files, matching the paths above
4. Sync Gradle (`File > Sync Project with Gradle Files`)
5. Run on emulator or device

## Features

- 20 curated inspirational quotes with author names
- Smooth fade-in/out animation on quote change
- Quote counter (e.g., "3 / 20")
- Clean, editorial design with Playfair Display serif font
- Warm cream + dark charcoal + gold accent color palette
- Fonts load automatically via Google Fonts (no manual download)

## Notes

- Fonts use **Downloadable Fonts** via Google Play Services — no manual .ttf files needed
- Requires internet connection on first launch to download fonts (cached afterwards)
- Supports Android 5.0 (API 21) and above
