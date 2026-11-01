# Porting **Video DownloadHelper Pro** (`10.6.1.2`) to Android

Feasibility study + architecture for running our patched VDH Pro build on Android
(browsers: Brave, Vivaldi, Lemur, Quetta, Bare, Edge Canary) with an optional
native "companion" app replacing the desktop CoApp.

---

## 0. Verdict (TL;DR)

| Question | Answer |
|---|---|
| Can it run on Android at all? | **Yes.** Nothing in the code is desktop-only. It is MV3 + `ffmpeg.wasm`, no CoApp calls, no `tabCapture`, no OS-specific paths. |
| Does it need the desktop "accompanying software" (CoApp)? | **No — this build has zero CoApp dependency.** See §1.2. The official store build uses the CoApp for HD/muxing; our build muxes in-browser with `libav-6.5.7.1` WASM. |
| Will it work in **Brave** today? | **Not yet.** Brave Android still ships no extension support. Brave *started* the work in Oct 2026 (Canary flag, tablets get toolbar UI, phones "working extensions but no UI entry point"). Plan for it, don't depend on it. |
| Best browser today? | **Vivaldi 8.2+** (Chrome Web Store installs on Android since Sep 2026), then **Lemur / Quetta / Bare / Mises**, then Edge Canary. Kiwi is dead (archived Jan 2025). |
| So what is missing on Android? | Not the extension logic — it is (a) a browser that implements the *extension API subset* VDH needs, and (b) a **native download/mux/save engine** because Android's `chrome.downloads`, WASM memory and background lifetime are all much weaker than desktop. |
| Recommended build | **Route B**: keep the extension as the "detector + extractor + UI", add a small native Android companion (`vdh-companion`) that does HLS/DASH fetch → AES-128 decrypt → remux → save → notify, driven by the extension over `127.0.0.1`. **Route C** (own GeckoView browser with the extension bundled and *real* native messaging) is the best long-term product if we want one APK. |

---

## 1. Measured facts about our shipped package (`10.6.1.2_0.7z`)

### 1.1 Shape

| Item | Value |
|---|---|
| Manifest | MV3, `background.service_worker: service/main.js` (`"type": "module"`), `side_panel` → `content/sidebar.html` |
| Permissions | `tabs, offscreen, downloads, sidePanel, webRequest, webNavigation, scripting, declarativeNetRequest, storage, notifications, contextMenus, unlimitedStorage` + `<all_urls>` |
| Service worker | 557 KB single-file bundle (esbuild, `__webpack_require__`-style module table) |
| Muxer | `download_worker/main.js` (178 KB) + `libav-6.5.7.1-h264-aac-mp3.wasm.wasm` (4.86 MB) — **ffmpeg.wasm in a Worker** |
| UI modes | `sidebar` \| `popup` \| `window` — runtime-selectable (`$b(...)` → `action.setPopup("/content/popup.html")`) |
| License check | `https://downloadhelper.net`, `https://files.downloadhelper.net/` (JWT already patched to `LIFETIME`) |

### 1.2 No CoApp / native messaging, verified

* `grep -i coapp` → **0 hits**; no `net.downloadhelper.coapp` host name anywhere.
* `chrome.runtime.connectNative` → **0 hits**.
* The only `sendNativeMessage` occurrences are inside the bundled `webextension-polyfill` **API table** (`runtime:{…, sendNativeMessage:{minArgs:2,maxArgs:2}, …}`), not a call site.
* Muxing is done by the in-package WASM worker (HLS `#EXT-X` × 58, DASH `mpd` × 28, `aes-128` × 2 in `service/main.js`).

> **Conclusion:** "the accompanying software it requires" does not exist in this build.
> The desktop CoApp is only needed by the *store* build for HD/advanced conversions.
> On Android the equivalent role is played by a native download engine that we write
> ourselves — and it is strictly better than the WASM one (no 4 GB WASM ceiling, no
> background-tab death, real disk writes, resumable, notification-driven).

### 1.3 Extension API surface actually used (this is the porting checklist)

| API | Used | Android fork risk |
|---|---|---|
| `webRequest.onSendHeaders`, `onResponseStarted` (with `requestHeaders`/`responseHeaders`) | ✅ | **High** — the whole detection pipeline. Must be present and non-blocking. |
| `webNavigation.onBeforeNavigate`, `onDOMContentLoaded` | ✅ | Low |
| `tabs.query/create/get/update`, `onUpdated/onRemoved/onActivated`, `tabs.sendMessage` | ✅ | Low |
| `storage.local` (+ `navigator.storage.getDirectory()` = **OPFS**) | ✅ | Medium — OPFS quota on Android |
| `downloads.download`, `downloads.search`, `onChanged`, `erase`, `onErased`, **`onDeterminingFilename`** | ✅ | **High** — `onDeterminingFilename` is desktop-only in Chromium; sub-directory naming will be ignored on forks |
| `scripting.executeScript` | ✅ | Medium |
| `declarativeNetRequest.updateSessionRules` | ✅ | **High** — most forks lack session rules (used for header/referer fixups) |
| `notifications.set/delete`, `contextMenus.update` | ✅ | Low/Medium |
| `action.*`, `sidePanel.setOptions/setPanelBehavior/open` | ✅ (optional-chained) | Low — `chrome.sidePanel?.open()` is guarded; UI can run in `popup` mode |
| `offscreen` | declared, **unused** | none |
| `self.addEventListener('install'|'fetch')` | **0 hits** | none → MV2 background-page conversion is viable |
| `tabCapture` / screen recording | **0 hits** | none |

### 1.4 Request-header capture (important for the companion design)

`webRequest.onSendHeaders` stores `[timestamp, requestHeaders]` per `requestId`
(`service/main.js`: `t.set(d.requestId,[d.timeStamp,d.requestHeaders])`).
That means the extension already knows the **exact Cookie / Referer / Origin / UA**
needed to replay a media request — so a native companion can fetch with those same
headers and **we can delete VDH's DNR dependency entirely**. This is the single
biggest simplification available for Android.

---

## 2. Browser reality on Android (Nov 2026)

| Browser | Extensions on Android | MV3 service worker | Notes |
|---|---|---|---|
| **Brave** | ❌ (development started Oct 2026, Canary flag) | n/a | Brave dev: *"phones get working extensions but no UI entry point"*, tablets use upstream toolbar UI. Unpacked manager / CRX will be the install path. |
| **Chrome / Chrome Beta** | ❌ | n/a | Android extension work is limited to desktop-class Android (Chromebooks / Android PCs). |
| **Vivaldi 8.2+** | ✅ Chrome Web Store, puzzle icon, per-site toggles, desktop↔Android extension *data* sync | unknown → must test | Newest, most "desktop Chromium" implementation. Best first test target. |
| **Lemur / Quetta / Mises** | ✅ load-unpacked / CWS | uncertain; these forks historically **silently reject MV3 zips** and need MV2 builds | Good for MV2 fallback testing. |
| **Bare** | ✅ (MV2-friendly, uBO preinstalled) | ? | New (Oct 2026), minimal, devtools on mobile. |
| **Edge / Edge Canary** | ⚠️ Edge Add-ons only (Kiwi's extension code was donated to Edge) | yes | Curated list; sideloading is awkward. |
| **Firefox for Android** | ✅ curated AMO add-ons; **self-signed XPI** installs on stable | MV2 ✅ (MV3 partial) | VDH has an official Firefox build; GeckoView also gives us *real* native messaging (Route C). |
| **Kiwi** | ✅ but **discontinued Jan 2025** | experimental | Don't build on it. |

**Practical consequence:** the extension will run in *some* Android browser today,
but the risky pieces are exactly the ones we can move into a native app
(downloads, DNR/header replay, muxing, background persistence). Hence Route B.

> `vdh-android/probe/` (this repo) is a 1-minute, offline **compatibility probe**
> extension. Load it in whatever browser you want to test; it reports, on-screen:
> MV3 module-SW boot, which `chrome.*` APIs exist, OPFS write speed + quota,
> WASM memory growth to 512 MB/1 GB/2 GB, `SharedArrayBuffer`, worker creation,
> `downloads.download` (including whether a `subdir/` filename is honoured),
> AES-CBC via WebCrypto, and whether a companion app is listening on `127.0.0.1`.

---

## 3. Route A — extension-only (no companion)

Patch the package, load it in Vivaldi/Lemur/Bare. Nothing else to install.

**Changes required**
1. Force UI mode `popup` (`action.setPopup("/content/popup.html")`), never `sidebar`.
2. Guard `chrome.downloads.onDeterminingFilename` (absent on Android) and drop the
   `subdir` from `downloads.download` — Android browsers write to their own
   `Download/` folder; a subfolder needs MediaStore, which only the companion can do.
3. Replace `declarativeNetRequest.updateSessionRules` with `webRequest` blocking
   header rewrite (if the fork allows `blocking` + `extraHeaders`), else no-op.
4. Keep the WASM muxer; lower memory assumptions (segment-at-a-time, flush to OPFS).
5. Add a `chrome.downloads` fallback: `<a download>` from an extension page, and an
   OPFS "export" page for large files.

**Limits that will not go away**
* Android browsers kill background pages; a 40-minute 1080p HLS job dies if the user
  switches apps (we cannot use a service worker `keepalive` for that long).
* WASM heap: fine for ≤ 1 GB outputs, risky at 2 GB+, fails at 4 GB.
* Filename/subfolder control: none (all files land in `Download/`).
* No `Content-Disposition`/referer spoofing without DNR.

**Verdict:** good for a *demo*, bad for daily use on big files. Keep as a fallback,
because it is the only thing that works the day Brave ships extensions.

---

## 4. Route B — extension + native companion ("Android CoApp") ✅ recommended

```
┌─────────────────────────────── Android phone ───────────────────────────────┐
│  Browser (Vivaldi / Lemur / Brave-future)                                   │
│   └── VDH Pro extension (our patched build)                                 │
│        • webRequest sniffing, site extractors, UI, naming                   │
│        • sends: {url, headers, keys, format} ─────────────────┐             │
│        • receives: progress / done / error  ◄─────────────────┼──┐          │
│                                                               │  │          │
│                      http://127.0.0.1:8787 (loopback only)     ▼  │          │
│  ┌───────────────────────────────────────────────────────────────┴──┴────┐  │
│  │ vdh-companion (foreground service, FGS type dataSync)                  │  │
│  │  • OkHttp fetcher: HTTP/2, Range resume, 4–8 parallel segment workers  │  │
│  │  • HLS: master→variant pick, EXT-X-KEY AES-128 (explicit IV / seq IV)  │  │
│  │  • DASH: MPD SegmentTemplate/Timeline/List, separate audio rep        │  │
│  │  • Mux: MediaExtractor+MediaMuxer passthrough (H.264/AAC, no re-encode)│  │
│  │         ffmpeg arm64 fallback for TS/AC-3/HEVC edge cases             │  │
│  │  • Save: MediaStore Downloads/Movies, or SAF tree (user-chosen dir)   │  │
│  │  • Notification with % / speed / ETA / pause / resume                 │  │
│  └───────────────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 4.1 Wire protocol (extension ⇄ companion)

All requests are `POST` with JSON, `Access-Control-Allow-Origin: *`,
`Access-Control-Allow-Headers: *`, and a `OPTIONS` preflight handler
(extension pages are privileged origins; Private-Network-Access preflight is
answered by the companion). Every request carries a one-time `token` that the
companion prints/QRs on first run (`/handshake`) so other apps on the device
cannot drive it.

```jsonc
// POST /handshake  -> {"token":"…","version":"1.0","capabilities":["hls","dash","aes128","mp4","srt"]}
// POST /jobs       -> {"id":"<uuid>"}
{
  "id": "6f1c…",
  "kind": "hls" | "dash" | "file",
  "url": "https://cdn.example/master.m3u8",
  "headers": {"cookie":"…","referer":"…","origin":"…","user-agent":"…"},  // replayed verbatim
  "filename": "Title_2020_1080P.mp4",      // extension computes SmartNaming
  "dir": "Videos/VDH",                      // optional, relative to chosen root
  "subtitles": [{"url":"…","lang":"en","name":"English"}],
  "keys": {"<keyUri>": "<hex>"}             // when the extension already extracted keys
}
// GET  /jobs/<id>      -> {"state":"running","bytes":1234,"total":5678,"speed":0,"eta":0,"seq":42,"segments":300}
// POST /jobs/<id>/pause | /resume | /cancel
// GET  /events (SSE)   -> live progress for the popup UI
```

### 4.2 What moves out of the extension

| Concern | Before (WASM) | After (companion) |
|---|---|---|
| Segment fetch | `fetch` in SW/worker (killed when browser backgrounds) | OkHttp in a foreground service (survives) |
| AES-128 | WebCrypto | JCE `Cipher.getInstance("AES/CBC/PKCS5Padding")` |
| Mux | ffmpeg.wasm, whole-file memory | `MediaCodec`-free **passthrough** mux (`MediaExtractor`+`MediaMuxer`) or ffmpeg binary |
| Save | OPFS → Blob → `chrome.downloads` | `MediaStore` / SAF, correct folder + filename |
| Subfolder/rename | `onDeterminingFilename` (desktop-only) | native, exact |
| Notifications/progress | none | real FGS notification, per-job |
| DNR header spoofing | `updateSessionRules` | replay captured headers natively → **DNR not required** |
| Big files (2–6 GB) | WASM ceiling/OOM risk | streamed, disk-backed |

### 4.3 Effort

| Piece | Estimate |
|---|---|
| Companion skeleton: FGS, loopback server, handshake, notifications, SAF/MediaStore | 3–4 days |
| HLS (master/variant, AES-128, fMP4 + TS) | 3 days |
| DASH (MPD templates/timeline, audio+video) | 3 days |
| Mux (passthrough + ffmpeg fallback) | 2–3 days |
| Extension patch layer (`fetch` → `POST /jobs`, UI progress, popup mode) | 2–3 days |
| Device test pass across 10 sites | 2 days |
| **Total** | **≈ 3 weeks of focused work** |

---

## 5. Route C — our own browser (best long-term, biggest build)

GeckoView is the only Android engine that gives extensions the *full* desktop-ish
API **and a native bridge**: `browser.runtime.sendNativeMessage` is delivered to the
embedding app through `WebExtensionController.setMessageDelegate(...)`. That is
literal native messaging on Android — no loopback HTTP, no PNA, no CORS; the
"CoApp" becomes a class in our APK, and the extension can hand it `ArrayBuffer`s
directly.

```
vdh-browser.apk
 ├─ GeckoView shell (tabs, URL bar, downloads UI)              ~2–3 k LOC
 ├─ bundled extension: VDH Pro (MV2 build, background page)    repack of our 10.6.1.2
 └─ NativeMessageDelegate → DownloadEngine (same code as Route B's companion)
```

* Extension changes: MV2 (`background.scripts`), `browserAction`↔`action` shim,
  `declarativeNetRequest` → `webRequest` blocking, drop `sidePanel`/`offscreen`.
* Risks: GeckoView's `downloads`/`webRequest blocking` behaviour differs from
  Chromium; no `chrome.*`-only APIs (`chrome.action.openPopup`, `setBadgeTextColor`);
  YouTube extractor is Chromium-cookie oriented (pass `browser.cookies`).
* Effort: **6–8 weeks** to a shippable browser. Only worth it if the goal is
  "one APK that just works, Brave-like, no extension install dance".
* Bonus: while we are at it, the native engine is reusable by **MovieBox** (the
  `.m3u8`→`.mp4` path there already exists via DashServer).

**Middle ground (Route C-lite):** ship our own `GeckoView` *download helper* APK
with the extension pre-installed and no browser chrome changes — i.e. a "VDH
browser" whose only job is video capture. Roughly half of Route C.

---

## 6. Companion spec details (shared by B and C)

**HLS**
* Master playlist → pick variant by user's resolution preference; keep `#EXT-X-MEDIA`
  audio group (separate audio rendition is very common → fetch and mux both).
* `#EXT-X-KEY:METHOD=AES-128` → `IV=` hex or IV = big-endian sequence number;
  fetch key URI with the *media* headers; decrypt segment CBC.
* `METHOD=SAMPLE-AES` / `KEYFORMAT=widevine` → refuse with a clear error (DRM).
* `#EXT-X-MAP` init segment for fMP4 (concat once, then append fragments).
* TS segments → remux with `MediaExtractor` per segment (H.264/AAC) or ffmpeg
  `-c copy`.

**DASH**
* Parse MPD; `SegmentTemplate` (`$Number$`, `$Time$`, `$RepresentationID$`,
  `$Bandwidth$`), `SegmentTimeline`, `SegmentList`, `BaseURL`; separate
  `audio/mp4` + `video/mp4` representations; `ContentProtection` → refuse.
* Merge via `MediaMuxer` passthrough (sample-by-sample copy), or ffmpeg.

**Storage**
* Default root: `Environment.DIRECTORY_MOVIES/VDH` (MediaStore, `IS_PENDING` flag,
  no permission needed on API 29+; legacy `WRITE_EXTERNAL_STORAGE` for API 23–28).
* Optional: `ACTION_OPEN_DOCUMENT_TREE` → persistable URI → user picks any folder
  (mirrors the MovieBox `<output_dir>` feature).
* Subtitles: `<name>.<lang>.srt` next to the video, plus `subtitle_zip` convenience.

**Robustness**
* Segment-level retry with backoff, `Range` resume, skip-list persisted in
  `SharedPreferences`/Room so pause→resume only fetches missing segments.
* Parallelism 4–8 depending on network; no artificial throttling.
* Wi-Fi-only toggle; wake lock held only while a job is running.

---

## 7. Test matrix

| Case | Pass criteria |
|---|---|
| YouTube (own video, non-DRM) | 1080p MP4 lands in `Movies/VDH`, plays in VLC |
| Vimeo progressive + HLS | both, correct filename |
| AES-128 HLS site | decrypted, plays, no green frames |
| DASH site with separate audio | single MP4 with audio |
| 2-hour movie (≥ 3 GB) | completes, no OOM, resume after force-stop works |
| Screen off / app backgrounded 10 min | job continues (FGS notification) |
| Browser restarted mid-job | companion keeps downloading; UI reattaches via `/jobs` |
| DRM stream | clean error, no partial file |
| Filename with `:` `/` `?` and emoji | sanitised, exactly as SmartNaming says |

---

## 8. Risks

1. **MV3 SW support in the chosen browser** — the gate for the whole extension path.
   Mitigation: MV2 build variant (background page) — the code has no service-worker
   lifecycle dependencies, so this is a manifest + `browserAction` shim job.
2. **`chrome.downloads` and `onDeterminingFilename` on forks** — mitigated: all
   saving moves to the companion.
3. **Play Store policy** — "apps that download from YouTube" are rejected.
   Distribution must be GitHub APK / F-Droid style (same as our MovieBox build).
4. **Private Network Access** — a page→`127.0.0.1` fetch may need
   `Access-Control-Allow-Private-Network: true`; extension pages usually bypass it.
   Fallback: WebSocket, or `intent://` handoff + polling via a delivered file.
5. **Foreground-service limits (Android 14+)** — `dataSync` FGS is time-capped
   (~6 h/day) and needs a visible notification; long 4K remuxes may hit the cap.
6. **YouTube extractor** — `ANDROID_VR`/`VISIONOS` clients are patched but the
   extension is Chromium-cookie based; Android Chromium forks share cookie jars OK.

---

## 9. Phased plan

| Milestone | Deliverable | State |
|---|---|---|
| **M0** | Compatibility probe extension (`vdh-android/probe/`, zipped) → run in Vivaldi + Lemur + Bare, capture report | **shipped in this repo** |
| **M1** | Patched "Android" variant of `10.6.1.2` (popup UI, DNR-less header replay, downloads fallback, MV2 twin build) | next |
| **M2** | `vdh-companion` skeleton: FGS + loopback API + handshake + notification + MediaStore save (progressive MP4 only) | next |
| **M3** | HLS + AES-128 + DASH + passthrough mux + resume | |
| **M4** | Extension ↔ companion wiring, progress UI, filename/SmartNaming ownership, site test pass | |
| **M5 (optional)** | Route C GeckoView browser with bundled extension + native messaging delegate | |

---

## 10. Open questions

1. **Which route do we build first** — A (patched extension only), B (extension +
   companion, recommended), or C (own browser)?
2. Should the companion ship as a **separate APK** (`dev.johnolowe.vdh.companion`)
   or be folded into an existing app?
3. Do you want it to share the **MovieBox storage conventions** (`<output_dir>/d`,
   `<output_dir>/subtitle`) or use `Movies/VDH`?
4. Which browser do you actually have installed / are willing to test with
   (Vivaldi 8.2+, Lemur, Bare, Edge Canary)? The probe report decides M1's shape.
