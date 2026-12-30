# Karan TV

Dedicated 16:9 widescreen Android TV / Google TV streaming app based on the Material 3 Expressive design system, built for full A-to-Z D-pad remote control.

## Key Changes in Karan TV Edition
- **Forced 16:9 Widescreen TV Mode:** Always launches in landscape 16:9 TV layout (`TvDetect.isTv() = true`, `screenOrientation="landscape"`).
- **YouTube TV-Style Interface:** Collapsible left icon-to-label navigation drawer with `KARAN` branding, top-right subtle `K A R A N` watermark, YouTube-style category filter chips (`All`, `Movies`, `Series`, `Anime`), and 16:9 widescreen thumbnail cards across Home, Search, Saved, and Details.
- **Full A-to-Z TV Remote Control:** Complete D-pad focus restoration, 3dp crisp focus borders, smooth focus scaling, remote player controls (`TvPlayerControls`), and Android TV Leanback launcher banner (`KARAN`).
- **Complete Rebranding:** App name (`Karan`), TV banner, package ID (`com.karan.tv`), and all localized UI strings updated from OpenStream to **Karan**.

## How to Build the APK (No PC Needed)
### Option 1: GitHub Actions (Fastest from Phone)
1. Extract this ZIP and push the folder to a new GitHub repository.
2. (Optional, recommended) In GitHub repo **Settings → Secrets and variables → Actions**, add `TMDB_API_KEY` with your free key from [themoviedb.org](https://www.themoviedb.org/settings/api).
3. Go to **Actions → Build Karan TV APK → Run workflow**.
4. Download **KaranTV-universal-apk** (or `armeabi-v7a` / `arm64-v8a`) and sideload it on your Google TV.

### Option 2: Local Build (Termux / Antigravity / Android Studio)
```bash
echo "TMDB_API_KEY=your_tmdb_key_here" >> local.properties
./gradlew assembleDebug
```
The compiled APKs will appear in `app/build/outputs/apk/debug/`.

> **Tip for Jio / Indian Networks:** If TMDB artwork doesn't load on Jio, enable Private DNS (`dns.adguard-dns.com` or `one.one.one.one`) on your TV or set DNS inside the app's Settings.
