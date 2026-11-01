# VDH Android Compat Probe

A 6-file, offline, MV3 extension (~22 KB) that answers one question:

> **Can this Android browser host Video DownloadHelper Pro (`10.6.1.2`)?**

It prints a report you can copy and paste back, and it writes nothing outside the
extension's own storage.

## What it reports

| Section | Why it matters |
|---|---|
| **MV3 service worker** | VDH's entire background brain is an MV3 module service worker. If it does not boot here, nothing else matters. |
| **API surface** | Presence of `webRequest.onSendHeaders/onResponseStarted`, `tabs`, `scripting`, `declarativeNetRequest.updateSessionRules`, `downloads.*` (incl. **`onDeterminingFilename`**, desktop-only), `sidePanel`, `offscreen`, `notifications`, and `runtime.connectNative`. |
| **OPFS + quota** | VDH writes the finished media to OPFS before saving; we measure a real 16 MB write. |
| **WASM** | `WebAssembly`, `SharedArrayBuffer`, `crossOriginIsolated`, and heap allocation at 256 MB / 512 MB / 1 GB. |
| **Module worker** | The muxer (`libav-6.5.7.1`) runs in a worker; we test worker + WASM + OPFS inside it. |
| **WebCrypto AES-CBC** | Needed for AES-128 HLS segments. |
| **`chrome.downloads`** | We download a 1-byte text file to `vdh-probe/dir-test.txt` and check whether the sub-directory survives, plus what `downloads.search` reports. |
| **Companion** | Probes `http://127.0.0.1:8787/health` to see whether our native `vdh-companion` is reachable (and whether loopback is firewalled). |
| **Verdict** | PASS/FAIL list of the hard requirements. |

## Install

Pick whichever your browser allows:

1. **Load unpacked / add-on from zip** (Lemur, Quetta, Mises, Bare, Kiwi-era forks,
   Edge Canary):
   `⋮ → Extensions → Enable developer mode → Load unpacked` (or “+”/“Install from
   file”) → select `vdh-probe-1.0.0.zip` *or* the extracted `probe/` folder.
   The `manifest.json` must be at the archive root — the zip here is already flat.

2. **Vivaldi 8.2+** installs from the Chrome Web Store, so an unpacked probe may be
   unavailable; in that case skip the probe: install VDH Pro directly from the store
   to test MV3 support, and use this probe only if Vivaldi exposes a developer-mode
   loader.

3. **Desktop Chrome/Brave/Edge** (baseline sanity check):
   `chrome://extensions → Developer mode → Load unpacked → probe/`
   → open the toolbar icon → the report should be all `present`.

## Reading the result

| Symptom in report | Meaning |
|---|---|
| `sw.js executed : NO` | No MV3 service worker on this build → VDH Pro needs the **MV2 twin build** (`background.page` + `browserAction` shim). |
| `downloads.onDeterminingFilename : ABSENT` | Sub-folder/`SmartNaming` filenames are ignored → **native companion** required for exact filenames/paths. |
| `declarativeNetRequest.updateSessionRules : ABSENT` | VDH's header/referer rules silently no-op → we replay captured `webRequest` headers natively instead. |
| `memory 1024 MB : FAILED` | Big (≥ 2 GB) movies will fail to mux in-browser → native mux path required. |
| `downloads.download : accepted` + `subdir preserved : NO` | Downloads work but land in the browser's `Download/` folder. |
| `127.0.0.1:8787 : not reachable (refused)` | Normal until `vdh-companion` is installed and running. |
| `127.0.0.1:8787 : blocked by policy / CORS` | Loopback is firewalled for this browser → companion transport must be WebSocket or intent-based. |

Zip integrity: `vdh-probe-1.0.0.zip`, SHA-256 recorded next to it in this folder.
