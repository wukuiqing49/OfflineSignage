# Google Play Store Listing — LocalSignage (English, ASO v3)

> Verified by `google-play-aso` `validate-copy` against codebase `v1.5.4` (`77fa8fb`). All capabilities, hardware caveats, and monetization terms strictly match verified source code in this repository.
> Status: Ready for native-speaker & legal/compliance review before uploading to Play Console.

---

## 1. App Title (应用标题)
* **Character Limit**: 30 chars
* **Validated Length**: 29 chars (`withinLimit: true`)

```text
LocalSignage: Digital Signage
```

*(Alternative variant: `Local Signage: Digital Signage` — 30 chars)*

---

## 2. Short Description (简短说明)
* **Character Limit**: 80 chars
* **Validated Length**: 79 chars (`withinLimit: true`)

```text
Offline digital signage, kiosk & menu board for Android. LAN control, no cloud.
```

---

## 3. Full Description (完整详细说明)
* **Character Limit**: 4000 chars
* **Validated Length**: 3909 chars (`withinLimit: true`)

```text
Turn Android tablets, commercial displays, and compatible media boxes into a reliable, local-first digital signage player, kiosk display, and dynamic digital menu board with LocalSignage.

Built for restaurants, cafes, retail stores, hotels, clinics, and office lobbies, LocalSignage runs your screens from local storage without cloud accounts, external media uploads, or internet-outage black screens.

WHY CHOOSE LOCALSIGNAGE (LOCAL-FIRST & OFFLINE)
• True Local Playback: Images, HD/4K videos (device-dependent), HTML5 packages, and playlists stay on device storage and play smoothly without internet.
• No Cloud Account Required: Zero sign-up and zero cloud media uploads. Business content stays inside your local network.
• Built-In Local Hotspot Fallback: No Wi-Fi router on site? Start a local-only hotspot from supported Android 8+ devices to connect and update screens.

3-STEP SETUP (ANY BROWSER, NO PC SOFTWARE)
1. Open LocalSignage on your display device to show the QR code, local address, and 6-digit pairing code.
2. Scan the QR code or enter the local IP in any phone, tablet, or computer browser on the same Wi-Fi.
3. Upload media, build scenes, playlists, or schedules, and press Play—then close the browser while the screen keeps running.

MULTI-FORMAT MEDIA, LAYOUTS & SCHEDULING
• Image Slideshows: JPG, PNG, WebP, GIF, BMP, and AVIF with custom duration, fit/crop modes, blur background (Android 12+), and fade, slide, or zoom transitions.
• Video Loops: Hardware-accelerated MP4, WebM, MKV, and MOV playback via Media3 with volume, mute, and playback speed control.
• Scrolling Text & Overlays: Fullscreen announcements and ticker banners with custom fonts, sizes, colors, and scroll speeds.
• Dual-Zone & Fullscreen Layouts: Choose fullscreen or a Main + Sidebar layout template to pair videos or posters with side info.
• HTML5 & Web Dashboards: Display local HTML5/ZIP packages or HTTPS intranet web pages with optional auto-refresh.
• Local Live Streams: Play local or HTTPS HLS (.m3u8), MPEG-DASH (.mpd), and RTSP streams.
• Schedules & Offline Backup: Organize reusable Resources, Scenes, and Playlists with weekly time schedules, portrait/landscape orientation, and offline project export/import.

MULTI-SCREEN LAN FLEET MANAGEMENT
Discover and pair multiple displays on your local network via NSD/mDNS or UDP fallback. Organize screens into device groups, monitor live playback status, broadcast updates, or assign dedicated playlists per screen.

24/7 COMMERCIAL RELIABILITY
Designed for unattended screens with foreground playback service, optional Home/Kiosk launcher mode, auto-start on boot (subject to Android/vendor policies), keep-screen-awake, fullscreen immersive mode, operation logs, and automatic retry/skip/fallback error recovery.

TRIAL, PRO SUBSCRIPTION & LIFETIME LICENSE
• 7-Day Full Trial: Evaluate all features right after first launch with no payment card required.
• Ongoing Basic Mode: After the trial ends, existing content keeps playing; adding new content is limited to basic image/video playback (up to 10 media items and 1 basic playlist).
• Optional Pro Upgrade: Unlock unlimited media, advanced formats, schedules, and multi-screen fleet features via Google Play monthly/yearly subscription or a one-time Lifetime purchase.
• License Terms: Purchases are tied to your Google account and can be restored on compatible Google Play devices. Subscriptions require periodic Google Play verification (up to 7-day offline grace); Lifetime is recommended for long-term offline deployments.

FREQUENTLY ASKED QUESTIONS
Q: Does playback work without internet?
A: Yes. Local media, playlists, and schedules play offline directly from device storage.

Q: Do I need PC software or a cloud account?
A: No. Control everything from a standard web browser on the same local Wi-Fi.

Start deploying private, reliable offline digital signage with LocalSignage today.
```

---

## 4. Play Console Release & Compliance Checklist (v3)

- **Suggested Category**: `Business` (more aligned with commercial signage/menu boards than `Tools`).
- **Android TV Note**: `app/src/main/AndroidManifest.xml` now declares optional `android.software.leanback`, `android.hardware.touchscreen` (`required="false"`), `LEANBACK_LAUNCHER`, and a `320x180` TV banner (`tv_banner.png`). Complete physical Android TV D-pad focus QA before expanding strong "Android TV" catalog promises.
- **Data Safety Alignment**: Accurately declare Firebase / optional DevHub usage analytics if enabled in release builds; do not assume "No data collected" without verifying release SDK behavior.
- **Monetization Alignment**: Verify Play Console products (`pro_subscription` monthly/yearly + `pro_lifetime`) in the internal testing track before publishing.
