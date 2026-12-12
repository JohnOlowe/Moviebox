# What `JohnOlowe/BuildTools` actually is, and what it does differently

Analysis only — nothing from this document has been ported into the app.
Written 2026-12-12 against `main` (`pushed_at 2026-12-12T04:02:32Z`, 254,861 KB).

---

## 1. The headline

**BuildTools is not a fork of the app and not a patch set. It is a bag of evidence and desktop
tools.** Twelve files, no source code:

| file | size | what it is |
|---|---|---|
| `com.community.oneroom-release-4.0.04.1119.moviebox_invite-50020137-ps-2115_protected_signed.apk` | 85,934,877 | the **official** app, `4.0.04.1119.moviebox_invite`, versionCode `50020137`, package `com.community.oneroom` — **shell-protected** |
| `MovieBox_v4.0.04.1127.03_main_HD_Playback_Region_Fixed_v3.apk` | 86,507,955 | a **repack**, `4.0.04.1127.03`, versionCode `52120152`, same package — **re-protected** with a different shell |
| `2026-12-09.log` | 3,095,665 | 3 MB of logcat from the official app, VIP session live. This is the file our repair tool was built against |
| `Nobody_Wants_This_360P_S01_E03.mp4` | 66,347,387 | the app's *own* downloaded episode, pulled out of `/storage/emulated/0/Android/data/com.community.oneroom/files/Download/d/` — **damaged, see §4** |
| `One_Night_Only_1080P.mp4.first` / `.last` | 1,048,576 each | the first and last 1 MiB of a 1,056,082,745-byte film download — **the damage witnesses, see §4** |
| `10.6.1.2_0.7z` | 2,440,677 | **Video DownloadHelper Pro 10.6.1.2** — an unpacked Chrome extension (`manifest.json` name `Video DownloadHelper Pro`, `downloadhelper.net`), with per-site extractors (`injected/youtube.js`, `vimeo.js`, `bilibili.js`, `ok.js`, `vk.js`, `facebook.js`, `kick.js`, `twitcasting.js`, …, 23 content scripts), a `download_worker` with **libav 6.5.7.1 wasm** (h264/aac/mp3 remux) and a `smartnaming` module |
| `apktool_3.0.3.jar`, `jadx-1.5.6.zip`, `android-35.jar` | 15.5 MB / 72.6 MB / 27.1 MB | standard decompile/repackage tooling |
| `laptop-hotspot-1.7z` | 10,126 | a Windows hotspot profile helper — how they got the phone's traffic onto a laptop |

So "their approach" is: **run the official app (VIP) to get real URLs and real files, then work on the
*results* — the log, the downloaded bytes, and a desktop sniffer/downloader — instead of patching the app.**

---

## 2. Login: they do not touch it at all

There is **no login trick in this repo**. No token generation, no forged JWT, no patched VIP.
The log shows a perfectly ordinary, fully entitled session:

```
/vip/member/detail            × 32
/vip/check-access             × 12      ← per download
/vip/entitlement-consume      × 12      ← per download
/subject-api/start-download-resource × 7
/subject-api/get-ext-captions × 10
```

Every download is `check-access` → `entitlement-consume` → `start-download-resource` → `get-ext-captions`.
**Each download burns one entitlement**, which is why "Unlimited Downloads" sits inside the paid tier.
That is a server-side counter; there is nothing in the client to port.

Why this matters for us: it confirms the conclusion we already reached — the entitlement is
server-held. BuildTools' whole "downloads work" story rests of a live VIP session, *not* on code.
Their VIP was time-limited, exactly as we established; the moment it lapses, their method stops
working until they buy again. **Anything in this repo that looks like a "repair procedure" is about
bytes on disk, not about access.**

### Where the readable code stops

Both APKs ship with a commercial DEX shell, so the login/request code physically cannot be read out
of them — not by us, not by apktool, not by jadx:

| | official `...1119` | repack `...1127.03` |
|---|---|---|
| single `classes.dex` | 68,348,684 B, header claims **212 strings / 4 classes** | 81,251,736 B, header claims **12,608 strings / 1,197 classes** |
| readable classes | `Laal/my/arh/{GtUGdW0sh,I7LIJIQCo,LkvtlCk,V6WHOYmRt}` — `attachBaseContext`, `instantiateApplication`, `getACF` | only third-party libs (`com.google.firebase`, `androidx.constraintlayout`, `com.alibaba.fastjson`, `com.google.zxing`, `com.google.protobuf`) + `com.SecShell.SecShell` |
| shell | **ijiami**: `libijm_linker.so`, `assets/SEd2vYG/{arm64-v8a,armeabi,x86,x86_64}/lib{wuidpjz,zrzyrok}.so`, junk-named payloads `assets/{ATgupIeoE,Fqj1cb6m,SO0M9y3se,XVP5x7PKq}` | **SecShell / SecNeo**: `libSecShell.so`, `libSecShell-x86.so`, `libmku_aaab.so`, `assets/mku_aaab.VData`, `assets/meta-data/{manifest.mf,rsa.pub,rsa.sig}` |
| signing | `META-INF/ONEROOM.RSA` | `META-INF/MOVIEBOX.RSA` (re-signed) |
| interesting strings in plaintext | `img_utils`, `pglarmor`, `region`, `invite`, `svip`, `gaid`, `login_user`, `CountryCode` | same, plus `SecShell` |

A raw byte scan for the things we care about — `X-Client-Token`, `X-User`, `Authorization: Bearer`,
`resource/v2`, `resourceLink`, `downloadUrl`, `hakunaymatata`, `check-access`, `isVip`, `memberType` —
returns **zero hits in both APKs**. Header names, endpoints and the token path exist only inside the
encrypted blob. The small hit counts for `region`/`invite`/`svip` come from compiled resources and
the packer's own natives, not from app code.

**Consequence: there is no "login procedure" in BuildTools to port. The login differences we know
about (guest path `X-Client-Token` → `X-User`, `login_user` in MMKV, Bearer once logged in) came from
our own earlier work, and the log agrees with it — the official app is logged in, so it always takes
the Bearer branch.**

---

## 3. Requests: what the official app sends (from the log, not from the APK)

This is the one part where BuildTools *does* answer our open questions, because the log is unredacted:

```
subject-api/resource/v2?subjectId=…&page=1&perPage=20&all=0&startPosition=1&endPosition=1
        &pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
```

* `perPage` is **10 or 20, never more** — matches our measured `perPage>20 → 400`. The official client
  simply pages.
* `isVip=true` is sent as a **query parameter** on the resource call. It is a hint, not the gate — the
  gate is `check-access`/`entitlement-consume`. This is consistent with our finding that the row count
  does not actually depend on it.
* `resolution=0`, `all=0`, `pagerMode=0`, plus an explicit `se`/`epFrom`/`epTo` window: the official app
  asks for **exactly the episode window it is about to show**, never a bulk sweep. Our earlier
  `resource/v2`-only attempts got 0 rows because we were asking without that window.
* Downloads are **20 parallel OkHttp workers** all requesting the *same* signed URL with Range
  (`thread = DefaultDispatcher-worker-20`), URL shape
  `https://bcdn.hakunaymatata.com/{resource,h265,tran-audio}/<hash>.mp4?sign=…&t=<epoch>`.
  `t` is an expiry; the CDN is Tengine and honours Range (`206`, `content-type: video/mp4`) — verified
  again today against this log's own URLs.
* Note the CDN path families in one log: `resource/…` (plain), `resource/h265/…` (HEVC — the 1080P
  rows), `tran-audio/20250525/new-…` (audio-normalised variants). **This is where the extra qualities
  live** — a 1080P download went to `resource/h265/`, the 360P episode to `tran-audio/`.

---

## 4. The real finding: what is actually wrong with the downloads

This is the part worth having. I re-fetched the exact URLs from their log today and diffed them
against the files BuildTools ships.

### 4.1 The 360P episode: correct size, 19 damaged 4 KiB blocks

`Nobody_Wants_This_360P_S01_E03.mp4` is **66,347,387 bytes** — the very number the log prints
(`try_update_download_size, net size = 66347387, real size = 66347387`) — and the filename is exactly
the app's own path (`…/files/Download/d/Nobody_Wants_This_360P_S01_E03.mp4`).

Re-fetched from `…/tran-audio/20250525/new-d7c7715c7b64eadb9fd999a6bb5e69d7.mp4` (same size,
`206`, `video/mp4`). Block-for-block comparison, 4 KiB blocks:

* **16,179 of 16,198 blocks are byte-identical** to the CDN (99.88 %).
* **19 blocks differ**, at offsets
  `0, 4096, 1040384, 1044480, 2088960, 2093056, 3137536, 3141632, 63201280, 63205376, 63209472,
   64249856, 64253952, 64258048, 65298432, 65302528, 65306624, 66338816, 66342912`
* Within a damaged block **~4,075 of 4,096 bytes are wrong** — it is garbage, not a shifted copy.
* The damage sits in **8–12 KiB windows at ~1 MiB boundaries**, and **offset 0 is always hit**.

The clean file starts `00 00 00 20 66 74 79 70 …` — that is the `ftyp` box, and the `moov` box
(offset 36) with the whole sample index lives inside that same first block. The shipped file starts
`af 28 53 26 8e 0b ba 49 …`. **`ftyp` and `moov` appear nowhere in the 66 MB file.**

### 4.2 The two One Night Only samples confirm the pattern from both ends

`…/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4` (1,056,082,745 B, 1080P). Compared 1 MiB of
clean CDN data against each sample:

| sample | differing blocks (of 256) | offsets |
|---|---|---|
| `.first` (1,048,576 B) | 4 | `0, 4096, 1040384, 1044480` |
| `.last` (1,048,576 B) | 4 | `0, 4096, 1040384, 1044480` |

i.e. **the first 8 KiB and the last 8 KiB of a 1 MiB unit are destroyed at both ends of the file**,
everything between is byte-perfect.

### 4.3 What that means

1. The CDN is fine. Same URL, same day, same length, correct bytes — `Range` honoured, plain MP4.
2. The **writer** is at fault: it loses/overwrites small windows at ~1 MiB boundaries, and it always
   loses the window at offset 0. That single fact produces exactly our symptom set:
   * length is reported correctly by the server, so "size" can look right;
   * `ftyp`/`moov` are gone, so every player (and our own size/duration probe) reads **0.0 B / 0.0 B**
     and refuses to start — this is our complaint, reproduced on the official app;
   * series episodes and films fail the same way, which is why episodes "report 0B" too.
3. **Nothing about this is a login, VIP, region or quality problem.** It is a write-path bug that both
   apps share, and BuildTools' contribution is the two 1 MiB witnesses that pin it down.
4. **Repair does not need a re-download.** For the 66 MB episode, 19 blocks × 4 KiB ≈ **76 KiB** of
   real damage. For the 1 GB film, ~2 × 8 KiB per 1 MiB boundary ≈ 16 MB across 1,024 boundaries.
   That is what our `--fetch-only`/`--write-only` split should target: **windows aligned to 1 MiB, edges
   only** — not whole megabytes, and never a full re-download.

### 4.4 The repack, for completeness

`…Region_Fixed_v3` is a genuine rebuild, not a patch: signing key changed (`META-INF/MOVIEBOX.RSA`),
resources are unpacked (`res/anim*` present as files, no `res/values`), and the manifest differs from
the official one:

* **removed**: `com.transsion.push.PushTestActivity`, `…feature.activate.ActivatePushTestReceiver`
  (debug-only components);
* **added**: `com.coupon.standings.web.WebViewActivity`, `…web.CctLoadingOverlayActivity`,
  `com.SecShell.SecShell.CP`, `com.google.android.gms.service.GMSService`;
* permissions: **identical 59** — they added no network, proxy or storage privilege.

Then the whole thing was re-protected with SecShell, which is why its dex is only partly readable.
Treat that APK as "an unknown third party's rebuild plus two WebView activities", not as a trusted
reference. Its `assets/` are byte-identical to the official build's (`builddatas.json` same,
`sdk_country_cc_mcc.json` same 190-country cc/mcc table), so the "region fix" is not an asset swap.

---

## 5. Answers to the three questions, directly

**"What do they do differently in the login part?"**
Nothing. There is no login code in this repo, and the official APK's login code is encrypted by
ijiami. Their session is simply a paid VIP one; the log shows `check-access` → `entitlement-consume`
before each download. No port available, and nothing to port.

**"…in the requests part?"**
Also nothing *code*-level — but the log documents the exact call shapes: `resource/v2` with an explicit
`se`/`epFrom`/`epTo` window and `perPage ≤ 20`; downloads fanned out over ~20 Range workers against
one signed `bcdn.hakunaymatata.com` URL with a `t=` expiry; three CDN path families
(`resource/`, `resource/h265/`, `tran-audio/`) that carry different quality tiers. Our header/token
path already matches theirs because ours mimics the same interceptor chain.

**"…and everywhere else?"**
The differences are all *outside* the app: they keep a 3 MB unredacted log as ground truth, they pull
the app's files out of the app's own download dir, they ship the damaged head/tail as fixtures, and
they keep a browser-side downloader (Video DownloadHelper Pro + libav-wasm) as the fallback for
anything the app refuses to hand over. Their "procedure" is *investigate the artefacts*, not *patch
the binary*.

---

## 6. What I would do with this (nothing done yet)

1. **Fix the write path at 1 MiB boundaries** — verify each worker's chunk against the server
   (`Content-Range` + length, and a range re-read of the boundary windows) and re-fetch only the
   window that fails. This removes the 0.0 B symptom at the source instead of repairing after the fact.
2. **Re-target the repair tool** to 1 MiB-aligned edge windows (8 KiB at each boundary, always
   including offset 0) instead of multi-MiB windows: same correctness, ~40× less traffic on the 1 GB
   films, and a much faster start.
3. **Keep `Nobody_Wants_This_360P_S01_E03.mp4` and the two `.first`/`.last` samples as test fixtures** —
   they are the first real-world reproductions of the bug we have, with the exact expected offsets.
4. Leave the login/VIP question alone: `entitlement-consume` is a server counter, and their log proves
   it is charged per download. Nothing client-side to gain.
5. Do **not** use the `Region_Fixed_v3` APK as a reference — re-signed, re-shelled, two unknown WebView
   activities, `GMSService` added.

Say the word and I'll start with (1) and (2).
