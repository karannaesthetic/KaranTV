<div align="center">

# Karan TV

**Movies, series & anime in one native 16:9 Android TV app.**  
Material 3 Expressive design • YouTube TV-style widescreen layout • Full D-pad remote control

[[https://img.shields.io/badge/Platform-Android%20TV%20%7C%20Google%20TV-3DDC84?logo=android&logoColor=white]](https://github.com/USERNAME/KaranTV/releases)
[[https://img.shields.io/badge/Android-8.0%2B-blue]](https://github.com/USERNAME/KaranTV/releases)
[[https://img.shields.io/badge/Kotlin-2.3-7F52FF?logo=kotlin&logoColor=white]](https://kotlinlang.org)
[[https://img.shields.io/badge/License-MIT-green.svg]](LICENSE)

[**Download Latest APK**](https://github.com/USERNAME/KaranTV/releases/latest) • [**Report Bug**](https://github.com/USERNAME/KaranTV/issues) • [**Build Guide**](#build-from-source)

</div>

---

## Overview

**Karan TV** is an open-source, 16:9 widescreen Android TV / Google TV streaming client based on [OpenStream](https://github.com/Ivorisnoob/OpenStream). It delivers a clean, fast, remote-first experience with **Release (R8-optimized)** builds tuned for smooth TV performance.

> Karan TV does **not** host any video content. Metadata and artwork come from TMDB, and streams are resolved from user-installed JSON source extensions.

## Features

- **16:9 Widescreen TV UI** — YouTube TV-style collapsible left navigation rail, category filter pills (`All`, `Movies`, `Series`, `Anime`), and landscape widescreen cards across Home, Search, Saved, and Details.
- **Full A-to-Z Remote Control** — Built for D-pad navigation with crisp 3dp focus borders, smooth scale feedback, focus restoration across rails, and dedicated TV player controls.
- **In-App TMDB API Key** — Paste or update your own free TMDB v3 API key directly inside **Settings → Network → TMDB API Key** (no rebuild required).
- **ISP DNS Bypass Built-In** — Defaults to **AdGuard DNS** (with Cloudflare & Google options) to bypass ISP blocks on `api.themoviedb.org` and artwork.
- **Real Media3 Player** — Quality switching (up to 4K where available), audio/dub selection, built-in & OpenSubtitles support, auto-play next episode, Continue Watching, and Smooth Motion.
- **Offline Downloads & Library** — Episode/season downloads, watch history, release calendar, Saved list, multi-profile support (with Kids PIN), and backup/restore.
- **Material 3 Expressive** — Clean dark 10-foot interface designed specifically for living-room screens.

## Installation (Android TV / Google TV)

1. Download the latest APK from [**Releases**](https://github.com/USERNAME/KaranTV/releases/latest):
   - **`universal`** — works on all TVs (recommended if unsure)
   - **`armeabi-v7a`** — 32-bit Android TVs
   - **`arm64-v8a`** — 64-bit Android TVs
2. Transfer the APK to your TV using **Send Files to TV**, local FTP, USB drive, or ADB:
   ```bash
   adb connect <TV_IP>:5555
   adb install -r KaranTV-release-universal.apk
   ```
3. Launch **Karan** on your TV.
4. *(Recommended)* Get a free API key from [TMDB API Settings](https://www.themoviedb.org/settings/api), open **Settings → Network → TMDB API Key**, paste it, and tap **Save**.

## Build from Source

### GitHub Actions (No PC required)
1. Fork this repository.
2. *(Optional)* Add `TMDB_API_KEY` under **Settings → Secrets and variables → Actions**.
3. Go to **Actions → Build Karan TV APK → Run workflow**.
4. Download the compiled Release APK from **Artifacts**.

### Local Build
```bash
git clone [https://github.com/USERNAME/KaranTV.git](https://github.com/USERNAME/KaranTV.git)
cd KaranTV
echo "TMDB_API_KEY=your_key_here" >> local.properties
./gradlew assembleRelease
```

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **UI** | Jetpack Compose, Compose for TV, Material 3 Expressive |
| **Architecture** | Single Activity, Navigation Compose, MVVM (`StateFlow`), Hilt |
| **Media** | Media3 ExoPlayer (HLS / DASH / MP4), Media3 Session |
| **Data & Network** | Retrofit, OkHttp (+ DoH DNS), kotlinx-serialization, Room, Coil 3 |
| **Build** | Kotlin 2.3, AGP 9, R8 minification & resource shrinking |

## Credits & License

- Built on top of **[OpenStream](https://github.com/Ivorisnoob/OpenStream)** by Ivorisnoob (MIT License).
- Metadata and artwork provided by **[TMDB](https://www.themoviedb.org/)**. *(This product uses the TMDB API but is not endorsed or certified by TMDB.)*
- Subtitles powered by **[OpenSubtitles](https://www.opensubtitles.org/)**.

Licensed under the **MIT License** — see [`LICENSE`](LICENSE) for details.
