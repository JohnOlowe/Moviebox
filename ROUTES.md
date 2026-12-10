# Getting real bytes when the catalogue serves a notice

Status: plan, written after `official_logs.txt` (23.7 MB, 188,693 lines, captured
2026-12-09 12:37–13:41 on the phone). Branch `check` currently carries **none** of the
rejected fixes: commit `6c51b44` reverts the port from `a9f20de`.

## 1. The two symptoms are one mechanism

| Symptom | What the UI is actually showing |
| --- | --- |
| Series episodes "0.0 B" | `com.transsnet.downloader.adapter.g.D1` prints `item.getSize()` verbatim. The row's `size` is `0` because `/subject-api/resource` handed back either a notice clip or nothing usable. |
| Movie row "0.0 B / 0.0 B" and never starts | Same zero, but the downloader now also has no openable origin: `DownloadFileInfoTask` only runs after the row has a size and a link, so the transfer is never created. Nothing is "failing" - it is never attempted. |

So the target is not "make the label nicer". It is: **produce a URL that serves the
actual movie/episode**, for the same subject, from a route the anti-mod gate does not
neutralise.

## 2. What `official_logs.txt` proves, and what it cannot

Proves:
- The phone, OS and network are healthy, and the **official** build (`com.community.oneroom`)
  ran fine for an hour on that exact device - so a block we see is not a network fault.
- The official app's own downloads exist on disk with its naming scheme
  (`$I8Q7P8O.mp4`, `$R8Q7P8O.mp4`, `1759513732-e9de4172....mp4`, `Riverdale_NP_SN_EN.mp4`).
  Those are plain progressive MP4s, not DASH segments.
- The official app *does* talk to `bcdn.hakunaymatata.com` (OkHttp leak warnings at
  13:03, 13:10, 13:24, 13:34) - a host our current routing does not prefer.
- A SIGSEGV in `com.community.oneroom:dyso` at 12:37 (the DRM/aux process), unrelated to
  our patch, worth watching if downloads crash rather than stall.

Cannot: it contains **no API traffic**. `MovieBoxPatch:` never appears, so this is the
unmodified build, not ours; and default logcat does not log request/response bodies.
It tells us the official app works. It does not tell us *what it sends* that we do not.

## 3. What I can and cannot verify from this sandbox

Can: compile every source with the SDK-less ECJ/AAPT2 toolchain, run the full JUnit
suite (`./build.sh test` -> 178 tests on the current branch), build + sign + verify the
APK, and replay recorded responses through the real interceptor code.

Cannot: reach production. `api6.aoneroom.com` now answers
`403 {"code":403,"reason":"FORBIDDEN","message":"Service not available in current region"}`
to `visitor-login` for every Nigerian `X-Forwarded-For` tried (105.112/197.210/41.58/
197.211/154.113/102.89/41.203). The gate no longer trusts that header alone. Any route I
pick has to be confirmed on your phone, not here.

## 4. What the logs have ruled out so far

| Route | Status |
| --- | --- |
| Alternate host for the same manifest path | **Ruled out.** `current_build_logs-5.txt`: "gave up on 8897005422016611368:0:0: sbcdn7 and sacdn,bcdn,sbcdn6,sbcdn5,sbcdn8 all failed". sbcdn7 answers 404, every sibling 403. The `/hls/<sid>-<se>-<ep>-<res>-<n>/` family is dead everywhere we can name. |
| Twin subject | **Ruled out for this title.** No exact-title resource-bearing twin was found; the catalogue exposes only the poisoned one. |
| Own-detail `downloadUrl` | **Works where it exists**, and is what sizes episodes now. For San Andreas the detail carries no per-file `downloadUrl`. |
| Ladder fallback | **Works.** "served 480p instead of 1080p" appears whenever the manifest carries a lower rung. |
| `/low/<res>p/<id>/v1/<id>/index.mpd` | **Works.** Series 2036860087691609120 and 4956801153355891744 download through it at 4-6 MB/s. The breakage is specific to the `/hls/` family, not to DASH. |

## 5. Routes still open, cheapest first

**A. The HLS playlist behind the dead manifest path.**
The failing URL is `/hls/<sid>-<se>-<ep>-<res>-<n>/index.mpd` - an `.mpd` name under an `/hls/`
directory. That smells like an extension bug rather than a missing file. The app now probes
`index.m3u8` at the same path and logs the status. If it answers 200, the bytes are reachable
and the work is a playlist reader: fMP4 HLS (EXT-X-MAP + byte-range segments) can reuse the
piece model DashFile already builds for DASH; TS segments would need repackaging.
*Decided by:* one log line, `DashServer hls-playlist <url> -> HTTP <code> <type>`.

**B. The H5 web door.**
`/wefeed-h5api-bff/detail` answers 200 on three hosts with full subject JSON, while
`/wefeed-h5-bff/web/subject/play` and `/download` answer 403 *unauthenticated* - gated, not
missing. The web player must obtain its own token. Work: find the H5 token call, then read the
play/download URL out of the web BFF and hand it to DashServer like any other origin.
*Decided by:* the same detail response for 8897005422016611368, plus one authenticated play call.

**C. `resourceLink` as an info page.**
For some titles the resource row's `resourceLink` is an `extto.com` page rather than media (seen
on Purple Hearts in the earlier sessions). Those pages resolve to a signed MP4. Work: follow the
page, extract the media URL, route it as a direct origin.

**D. Other coordinates for a movie.**
A movie is addressed `se=0&ep=0`. The app now asks the catalogue about `se=1&ep=1`, `0&1` and
`1&0` for the same subject when the primary coordinate is dead, and logs whatever URL each one
returns. If any of them lands in a live family, the fix is to adopt that coordinate.

**E. Per-install identity rotation.**
Last, and evasion rather than repair: the same title works for other identities, so a tainted
`device_id`/`gaid` pair may be the cause. Do not lead with this.

## 6. The sizing question

`4956801153355891744` reported `215MB` for episodes 1-8 at both 480p and 1080p. That is either
eight genuinely similar episode sizes (rounding to whole MB hid the difference) or one size
broadcast again. The log line now prints exact bytes - `215000000B(205.0MB)` - so the next log
settles it without another round of guessing. If the bytes are identical too, the catalogue is
handing the same `firstSize` to every detector and the row must be left unsized rather than
mis-sized; if they differ, the earlier fix is working and only the rounding was misleading.

## 7. F. The route the official app actually takes (found in its own log, 2026-12-09)

The app's download log (`2026-12-09.log`, 18,856 lines) shows every download it makes,
and it makes them as **plain HTTP range reads of an MP4 on Aliyun OSS behind a CDN**:

```
I/MB_download: OkHttp executeDownload----name = 1080P San Andreas ，resourceId = 3343204751356970288，
  url = https://bcdn.hakunaymatata.com/resource/h265/5f786035128b8d99dd81fd616e649013.mp4?sign=…&t=…
  range.start = 721420288, range.progress = 1610522, range.end = 726663167, buffer_size = 8192
path = /storage/emulated/0/Android/data/com.community.oneroom/files/Download/d/San_Andreas_1080P.mp4
```

5 threads, ~200 ranges per file. No HLS, no DASH, no notice clip, no `.mpd`.

**The URLs still work.** They are Aliyun CDN type-B signatures (`sign` + `t`), and `t` is
not an expiry: a link issued at 10:13 UTC answered `206 video/mp4` at 20:26 UTC from this
sandbox, on a different continent. `toolchain/probe_cdn_url.py` confirms each one:

| Resource | Exact bytes | Container |
| --- | --- | --- |
| San Andreas 1080P | **1,000,156,881** | ftyp + moov 5,972,335 + free + mdat, `hev1` (HEVC) |
| One Night Only 1080P | **1,056,082,745** | ftyp + moov 4,391,682 + mdat 1,051,691,027 |
| How to Rob a Bank 1080P | **1,161,797,655** | ftyp + moov 6,557,738 |
| Guarding Stars 1080P | **1,270,296,656** | ftyp + moov 4,220,972 |
| Normal People S1E12 2160P | **921,789,015** | ftyp + moov 1,028,446 |
| Fast & Furious 1080P | **812,575,885** | ftyp + moov |

Note San Andreas: **954 MiB, not 215 MB.** The `215MB` every detector reported for it was
never its size, and the sizes are all distinct - so the series-broadcast suspicion in §6 was
right about the symptom and wrong about the cause.

**Which call hands out these URLs:** `POST /wefeed-mobile-bff/subject-api/start-download-resource`
answers 200 immediately before each download task is created (six times, 13:02-16:45, each
followed within 30 ms by `DownloadTaskImpl 新任务, set download path`). Our client only calls
`GET /subject-api/play-info/v2` and `/play-info`, which is the path that hands us the notice
clip. So the work is: call `start-download-resource` with the same subject/resource
coordinates, read `url` out of the response, and hand that straight to DashServer.

*Decided by:* one captured response body, or one log line if the body is not logged. Until
then the captured URLs above are already enough to fetch every one of those five titles by
hand, which is the acceptance test for this route.

## 8. The exact contract for route F, recovered from the app's own code

The old APK's `classes8.dex` is still readable (the *new* build ships one packed dex, so this
only works on `MovieBox_signed2.apk`). Decompiled with jadx it hands over the two calls the
official app makes before it downloads anything:

**1. the list** — `qy.a.g`, a Retrofit `GET`:

```
/wefeed-mobile-bff/subject-api/resource/v2?subjectId=<id>&page=1&perPage=10&all=0
    &startPosition=1&endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
```

taken verbatim from the phone's log (`MB_HttpTag`, 43 calls, all 200). Note three things our
client gets wrong today: **`/v2`** (we call `/subject-api/resource`), `resolution=0` rather
than a real height, and `isVip=true`. Returns `BaseDto<DownloadListBean>` (items, resolution
list, sizes).

**2. the claim** — `qy.a.d`, a Retrofit `POST`:

```
POST /wefeed-mobile-bff/subject-api/start-download-resource
body: {"items":[{"subjectId":"<id>","resourceId":"<id>","episode":<int>}]}
   -> BaseDto<StartResponseBean>   (one field: nextDlType)
```

`StartRequestBean` is exactly `{items: List<StartlDownloadBean>}`, and `StartlDownloadBean` is
exactly `{subjectId, resourceId, episode}` — three fields, no more. The app calls it from
`StartDownloadHelper` immediately before `DownloadTaskImpl 新任务`, and only then does the
range download start.

So the likely shape of the gate is: `/resource/v2` hands out the real `bcdn…` URL, and
`start-download-resource` is the entitlement claim that goes with it. Our client does neither
— it reads play-info, which is the path the gate replaces with a notice.

**Next build:** call `/resource/v2` with the exact query above (as a fourth route after the
existing doors), log `status -> host` and whether the returned URL is a `bcdn…/resource/…mp4`
or a notice, then POST the claim with the three-field body and log its status. One log line
decides whether v2 alone is enough or the claim is what unlocks it.

## 8a. What the answer actually looked like (2026-12-10, fix8 on the phone)

First run with the corrected field reader. `8897005422016611368:0:0` is the title whose every
manifest 404s — 1080p, 720p, the re-ask, all six sibling hosts. Route F answered:

```
routeF 8897005422016611368:0:0 v2 200 bcdn.hakunaymatata.com/21e5938ceb3b50127114f0f5610d169e.mp4
routeF row  linkType=2 size=227102823 resolution=360 episode=0 memberType=0
routeF body {"code":0,"message":"ok","data":{"pager":{"hasMore":false,"page":"1","perPage":10,
            "totalCount":5},"list":[{"episode":0,"title":"San Andreas-360P","resourceLink":"https:/
routeF claim 200 {"code":0,"message":"ok","data":{"nextDlType":0}}
routeF bytes bcdn.hakunaymatata.com/21e5938ceb3b50127114f0f5610d169e.mp4 -> HTTP 206 video/mp4
```

Three facts worth keeping:

- the answer is `data.list[]`, five rows for this title, one per resolution. Each row carries
  `title` (`San Andreas-360P`), `resourceId`, `linkType` (2), `resolution`, `size` and
  `resourceLink` — the whole film, not a manifest.
- `resourceLink` answers `206 video/mp4` **without** the claim being useful: `nextDlType` came
  back 0 both before and after, and `StartDownloadHelper` only sleeps 3 s on it. The claim is a
  notification; the list is the thing that carries a usable URL.
- the row's `size` is exact (`227102823` for 360p), so a download can report its real length
  before the first byte. The DASH path could never do that here.

So the fourth door is not a probe any more: `DashServer.serveRouteF()` answers the downloader's
ranged requests from that URL, choosing the row that matches the requested height (exact, else
the best below, else the nearest above; no height at all stops at 1080p). The list is cached per
`subjectId:se:ep` for 15 minutes so a 50-range download costs one list call, not fifty.

## 8b. The size and quality the sheet prints is the size and quality that arrives (fix10)

fix9 proved bytes can be served from route F's row. The log for fix9 shows the download moving
(16 MB, then 84 MB) with three defects around it, all of them the same defect:

| symptom in the fix9 log | cause |
| --- | --- |
| `size=1000156881` in the URL, 254,468,988 B served | `DashServer.knownLength` knew only DASH sessions; the DASH path had substituted 360p for 1080p |
| series 1x12 asked, the list answered `episode:101` | `DownloadResourceDoor.pick` chose by height only; a series list is one row **per episode** |
| `res=720&size=0`, `0B` on the sheet | same as the first: no session, so no length - even though the list carried a per-episode `size` |
| 1080p chip that resolves to a 360p file | the popup offered the manifest's ladder, not the list's qualities |

What changed:

- `Row` carries `se`/`ep`; `pick(rows, se, ep, height)` filters by coordinate first. An episode
  with no matching row yields **null** (the caller falls back), never another episode's file.
  Movies (`se=0,ep=0`) still accept rows that carry no coordinate.
- `DashServer.knownLength` and `probeExactLength` ask the list (`DownloadResourceDoor.knownSize`)
  when no session exists: the sheet's number is the served row's `size`.
- `interceptDirect` remembers what `getOrOpen` actually served (`SERVED_HEIGHTS`); if that is
  below the requested height and the list carries the requested height, the list's row is served
  instead (`serveRouteFWhenTaller`). One decision per coordinate (`ROUTE_F_CHOSEN`) so ranges
  never mix sources.
- `DownloadResourceMetadata.pruneUnservable` drops popup rows whose `(se,ep)` is in the list
  without that resolution. A coordinate the fetched page does not cover is never pruned.
- New log line, one per coordinate: `DashServer routeF rows 360p …B, 480p …B, …`.

Open: whether the 5 rows for `8897005422016611368` include a real 1080p row is not yet known -
only the 360p row has been logged. The `routeF rows` line settles it in the next log, and if the
tall rows exist, fix10's preference rule serves them.

## 9. Quality: what actually exists, and the routes that reach it (fix11)

### Confirmed by direct request (2026-12-10, from this machine, no app involved)

```
GET https://bcdn.hakunaymatata.com/resource/h265/5f786035128b8d99dd81fd616e649013.mp4?sign=d5f9..&t=1796828758
Range: bytes=0-0
-> HTTP 206
   content-range: bytes 0-0/1000156881
   content-disposition: attachment;filename=San Andreas-1080P.mp4
   etag: "3B8D9052F04D620B3F10536B70D2FC28"      x-oss-cdn-auth: success
```

A real 1080p file of exactly the advertised 1,000,156,881 bytes, fetchable today. The quality was
never missing; the route to it was.

### Dead ends, each one request away (do not retry)

| attempt | result |
| --- | --- |
| `…/media/vone/<hash>-hd.mp4`, `-fhd`, `-uhd`, `-4k`, `-1080`, `-720`, `-360`, no suffix | 404 on all; only `-sd.mp4` exists at that hash |
| `sbcdn7…/low/480p/<id>/v1/<id>/index.mpd` → `high/1080p`, `hd/1080p`, `high/720p`, `mid/720p`, `low/720p`, `1080p`, `high/480p` | 403 on all; the DASH bucket is not addressable by height |
| signed h265 URL with `t` dropped, `t=0`, `t=9999999999` | 403 - the sign is bound to its timestamp |
| same object path on `macdn` / `sbcdn` / `cdn` | 404 / 403 / no answer - the sign is host-bound |
| the h265 URL with the query removed | 403 |
| `/?prefix=resource/h265/&max-keys=5`, `?list-type=2` | 403 - the bucket does not list |

So a link cannot be guessed or minted offline. The only source of a signed high-quality link is a
`/resource/v2` answer (or the claim call), which is why fix11 spends its effort on getting more
out of those two calls rather than on URL games.

### What fix11 does to get more rows

- `all=1` and `perPage=50` are tried alongside the app's own `all=0&perPage=10`; the answer with
  the most rows wins, and each coordinate logs `DashServer routeF list <key>: all=0/perPage=10 ->
  N rows, …` once. That line is the experiment: it says whether `all=1` carries the whole ladder.
- The download sheet's own rows (a `/resource/v2` answer with signed links) are captured by
  `DownloadResourceDoor.observe()` before being rewritten, so the byte path has rows even when
  our own copy of the call is refused.
- An empty answer no longer overwrites a good one, is remembered for 60 s, and is named in the
  log (`DashServer routeF nothing for <key>`) instead of failing silently.

### Still to test (needs the app's auth, so it ships as a log line, not a shell probe)

1. `claim` per `resourceId` of the top row - does the claim return a fresh signed link for the
   quality the list named, or only `nextDlType`?
2. `/resource/v2?resolution=1080` as a filter - does it return that row alone, maybe with a link
   the unfiltered answer withholds?
3. `play-info/v2` with a `resolution`/`quality` parameter - the app always receives
   `/low/480p/…` and passes it to us as the 1080p manifest; if a parameter unlocks a higher
   ladder, DASH becomes a second source instead of a 480p-only one.
4. Duplicate catalogue entries: the same film often exists under several subjectIds (`post_id`
   differs from `subject_id` in the ops payload). If a title's list is thin, the copy that has a
   1080p row is worth finding - this needs a search call by title, one per thin title.

## 10. Chips, nested rows, and the second door for a title the list denies (fix12)

What the 10:38-10:50 log showed:

```
DashServer routeF list 8897005422016611368:0:0: all=0/perPage=10 -> 2 rows
resource list 8897005422016611368: routed 8 items
```

Two rows in the list, eight items on the sheet - and fix10's `pruneUnservable` deleted the six the
list did not name. That is why San Andreas offered only 360p and 480p. The 1080p file itself was
verified by hand the same day (`bytes 0-0/1000156881`, `filename=San Andreas-1080P.mp4`), so the
list is simply thinner than the catalogue.

```
DashServer routeF list 6917397835717953296:0:0: all=0/perPage=10 -> 0 rows, all=1/... -> 0 rows
DashServer routeF nothing for 6917397835717953296:0:0:1080
resource list 6917397835717953296: routed 2 items        (no "learned" line: both are placeholders)
```

Land Shark has no row in any shape and both sheet items are notice clips. The retry came from the
downloads page, where the alternate-subject route had been skipped by design.

Changes:

- `pruneUnservable` no longer deletes; it logs `routeF keeps N chip(s) the list omits …: 720p, 1080p`.
- `observe()` walks `resolutions` / `resolutionList` children (a download row is often a container),
  skips cover jpgs, accepts a chip with no size, and logs
  `routeF learned N row(s) from the sheet for <sid>: 360p …B, 480p …B, 1080p …B`.
- `pick()` prefers a sized row when two rows share a height.
- `serveRouteF` now falls through to `AlternateSubjectLinker` (the subject's own `resourceDetectors`,
  then the same-title subject that owns files) and serves those bytes:
  `DashServer serving <key> from twin: 1080p <size>B`. The alternate route also runs on a
  downloads-page refresh, where failed tasks are retried from.
- One verdict line when nothing exists: `routeF nothing for <key> (no row in the list, no detector,
  no twin: this title has no source we can see)`.

Next log to read: `current_build_logs-9.txt`. Look for `routeF learned … 1080p`, `routeF keeps`,
`serving … from Route F: 1080p`, and for Land Shark `serving … from twin` or the verdict line.

## 11. Borrowing the official app: its query, its stored answers, its accounting (fix13)

The 11:05 log put the chips back (`routeF keeps 3 chip(s) the list omits … : 720p, 1080p, 2160p`)
and still served the 480p row for a 1080p request, because the list for that subject carries two
rows. The next question is what the official app has that this build does not. Three things:

### 1. Its query

We always sent `resolution=0`. The app sends the same call once per quality chip, with
`resolution=<chip>`. `fetchForHeight` now does the same, once per coordinate and height per
process, merges the answer and picks again:

```
DashServer routeF list <sid>:<se>:<ep>: resolution=1080 -> N rows (the list does not have that height)
```

Every intercepted resource call also prints the app's own parameters, so the next log is a
specification rather than a guess:

```
resource list <sid> [resolution=1080 all=0 perPage=10 se=1 ep=1] : routed 8 items
```

### 2. Its stored answers

Our code runs inside the app with its UID. The OkHttp cache entry for a `/resource/v2` answer, a
downloader row for a finished task, a prefs blob - all are readable files. `LearnedLinks` reads a
few hundred of them once on a daemon thread and keeps signed mp4 links with the height they name
(`"resolution":1080`, `-1080P.mp4`) and the subjectId stored beside them. A link is only offered
for the subject it was stored with: wrong film, right name is the failure this project keeps
paying for. It is the last door in the byte path:

```
DashServer serving <key> from storage: … link the app received earlier
DashServer learned links: N link(s) in M file(s)
```

### 3. Its accounting

`qualityOf()` / `qualityFromJson()` read the quality out of the same bytes as the URL, which is
what makes a harvested link usable. Several qualities named in one blob tag nothing rather than
guessing wrong.

### Why not simply run the official app

The patched build is the same package, so installing over the official one keeps its data: every
link it ever received is still on disk for the harvester. Running the official app *instead* solves
nothing here - its own list for San Andreas is the same two-row answer this build gets, which is
why the 1080p file had to be found by hand in the first place.

## 12. Watching the app's traffic: proxy, or the interceptor itself (fix14)

### The PC proxy route (works on this build, no root)

This APK is `android:debuggable="true"` and `network_security_config.xml` carries

```xml
<debug-overrides>
    <trust-anchors>
        <certificates overridePins="true" src="user" />
    </trust-anchors>
</debug-overrides>
```

Debug-overrides are honoured only for a debuggable app, and this build is one - so a **user-installed**
CA is trusted. Setup:

1. `mitmproxy` (or HTTP Toolkit) on a PC, phone and PC on the same Wi-Fi.
2. Phone Wi-Fi → Proxy → manual → PC's IP, port 8080.
3. Browse `http://mitm.it` on the phone → Android → download the `.pem` → Settings → Security →
   Encryption & credentials → Install a certificate → CA certificate → pick the file.
4. Launch this build and open a title, its download sheet, and start a download.

What that shows: every `/wefeed-mobile-bff/…` call with its full query and body, decrypted -
including the calls the app itself makes when a quality chip is tapped, which is the thing we have
been guessing at.

What it will not show:

* a **PCAPdroid** capture without a trusted CA - TLS is not decrypted, only hostnames/SNI and sizes;
* the **released** official build if it is not debuggable - `debug-overrides` is ignored there, so a
  user CA is not trusted and every connection fails with a certificate error;
* anything pinned by `CertificatePinner` on a host the app pins (none seen so far in the field logs;
  the catalogue hosts answer with `x-oss-cdn-auth: success`, not pinning).

### The in-app route (added in fix14, needs nothing but the phone)

The interceptor sees every request after TLS, so the patch prints an inventory and the bodies that
decide what a download is:

```
capture path GET /wefeed-mobile-bff/subject-api/resource/v2  [resolution=720&all=0&perPage=20&page=1&se=0&epFrom=0&epTo=0]
capture body /wefeed-mobile-bff/subject-api/resource/v2 {"code":0,"data":{"pager":{"hasMore":false,…}},"list":[…]}
```

Bounded: 120 distinct paths, 14 bodies (3 per endpoint: `/resource`, `/play-info`, `/get`,
`/season-info`), 2400 characters each, noise parameters (`host`, `deviceId`, `nonce`, `sign`, `ts`)
dropped.

### What log10 already answered

| question | answer from the log |
| --- | --- |
| Does `resolution=<chip>` filter the list? | No. `resolution=1080 -> 2 rows`, the same two rows as `resolution=0`. |
| What does the app itself send? | `resolution=<chip> all=0 perPage=20 page=1 se=0 epFrom=0 epTo=0` for a movie, `se=1 epFrom=1 epTo=1` for a series. fix14 copies this shape first. |
| Is the app's own storage a link store? | Not in plain text: `learned links: 0 link(s) in 400 file(s)`. Now 1200 files up to 32 MB, and it says so when empty. |

## 13. The official app's own log names the bug (fix15)

Source: `github.com/JohnOlowe/BuildTools` → `2026-12-09.log` (the official app, versionCode 50020137)
and the official APK in the same repo. The log records the San Andreas 1080P download end to end.

### What the working app does (log lines, paraphrased)

```
16:36:55  resource/v2?subjectId=8897005422016611368&page=1&perPage=10&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
16:37:01  MB_DownloadRes: initGetPositions resolution:1080
16:37:01  resource/v2?subjectId=8897005422016611368&page=1&perPage=20&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
16:37:04  MB_download: subjectId = 8897005422016611368, resourceId = 3343204751356970288,
                      name = 1080P San Andreas
16:37:05  threads fetching https://bcdn.hakunaymatata.com/resource/h265/
                      5f786035128b8d99dd81fd616e649013.mp4?sign=d5f99303…&t=1796828758
```

That URL is the file this build fetched by hand: `bytes 0-0/1000156881`,
`filename=San Andreas-1080P.mp4`. So the 1080p row was inside the single list answer the app got.

### The only difference

| | this build (before fix15) | the official app |
| --- | --- | --- |
| `se` / `epFrom` / `epTo` for a movie | `0 / 0 / 0` | `1 / 1 / 1` |
| `perPage` | 10, then 20 | 20 |
| answer | 2 rows (360p, 480p) | includes the 1080p row |

Everything else - host, path, `all`, `startPosition`, `pagerMode`, `resolution`, `isVip` - was
already identical. A movie has no season, so this build "correctly" sent `se=0`; the server does
not agree, and answers a thinner list.

### For a series the app windows by episode

```
resource/v2?…&page=1&perPage=20&all=0&startPosition=1&endPosition=12&pagerMode=1
           &resolution=720&se=1&epFrom=1&epTo=1&isVip=true
```

### fix15

- `resourceQuery()` clamps a movie to `se=1, epFrom=epTo=1` and takes `pagerMode`/`endPosition`.
- First shape = the app's exact call; second = the episode window (`pagerMode=1`, `endPosition=ep`);
  third = `all=1&perPage=50`.
- Two tests pin both strings to what the official log shows.
- `network_security_config` trusts user CAs in the base config too, so proxying no longer depends
  on the debuggable flag.

## 14. Land Shark's own row, from the official app's 2026-12-10 log (fix16)

The user pushed the official app's log for today to this branch (`2026-12-10.log`). It records the
Land Shark download that this build kept failing:

```
12:00:09  resource/v2?subjectId=6917397835717953296&page=1&perPage=10&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
12:00:12  MB_DownloadRes: initGetPositions resolution:1080
12:00:12  resource/v2?subjectId=6917397835717953296&page=1&perPage=20&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
12:00:13  MB_download: subjectId = 6917397835717953296, resourceId = 7631989860693691976,
                      name = 1080P Land Shark
12:00:14  try_update_download_size, net size = 1760119334, real size = 1760119334
          ranges: 342 chunks of 512 KB over 6 threads
```

Two things follow.

1. **Land Shark has a 1080p row too**, `resourceId=7631989860693691976`, and the size is exactly
   the 1,760,119,334 B this build's sheet advertised. The sheet was right; the list call was wrong
   for the same reason as San Andreas — `se`. fix15's clamp (`se=1, epFrom=epTo=1` for a movie)
   applies to both, so this needed no new query work.
2. **Its link is not under `/resource/`**. The URL that served those bytes is
   `https://bcdn.hakunaymatata.com/Search-Youtube/de25ffdda825965cb9f6332ba1d50497.mp4?sign=…`,
   a different CDN folder on the same host. `LearnedLinks.extractUrls` only accepted `/resource/`
   or `/media/` paths, so a harvested link of this shape would have been discarded. Any signed
   `.mp4` is accepted now, with the Land Shark URL as a test case.

Both titles therefore need the same single fix, which fix15 already ships. If Land Shark still
fails on fix16, the log line to look for is whether `routeF list 6917397835717953296:0:0` reports
rows at all.

## 15. The endpoint we never asked (field log 2026-12-10 12:43)

The patched build's own log, from the phone, sitting next to the app's own calls:

| title | our `/resource/v2` | the app's `/resource` (v1), same minute |
| --- | --- | --- |
| Frozen `3361412976908583976` | 0 rows (three shapes, then `resolution=1080` and `2160` probes: 0) | **2 rows**: 480p and 2160p, both with `resourceLink` |
| Cheaper by the Dozen `4785208963543501304` | 1 row | **2 rows**: 480p and 1080p |
| Land Shark `6917397835717953296` | 0 rows everywhere, then `direct open failed` | (the reference app got 1,760,119,334 B from `/v2` on its own account) |

So `/v2` is not the only door, and on this build/account it is not even the reliable one. The app's
own call is:

```
GET /wefeed-mobile-bff/subject-api/resource?subjectId=<sid>&page=1&perPage=20&all=0
    &startPosition=1&endPosition=20&pagerMode=1&resolution=<h>&se=1&epFrom=1&epTo=1
```

- no `/v2`, and **no `isVip`** - the flag only appears on the v2 call;
- `pagerMode=1` and `endPosition=20` even for a movie;
- an episode is still carried by `endPosition`, never `epFrom`/`epTo`.

fix18 asks that first, then `/v2`, then `/v2` with the VIP flag stripped (to test whether the flag
is what empties the answer), then the wider `all=1` shapes. Every attempt is logged with the answer's
`code`, `message`, `reason` and row count, because "0 rows" alone cannot tell an empty catalogue
from a refusal.

Also from this log: **824,720 B is not a size.** Two different films, two different qualities, one
number - the notice clip in `/other/2026/10/10/80da…mp4`. A row that claims it is treated as
unsized and gets a real DASH measurement before the sheet is allowed to show it.

## 16. The account is part of the request

The owner's note, 2026-12-10: the VIP on the reference app is **time-limited** - that is exactly why
it can be used as a reference right now. It is not a permanent property of the build.

What follows from that:

- The reference log's `MemberInfo(isActive=true, memberType=2, expiryDate=12/12/2026)` is the reason
  its `/resource/v2` calls return the sponsored rows: 1,760,119,334 B Land Shark, 1,533,198,496 B
  Secret Circle 1x22, 1,060,082,745 B One Night Only.
- A free account on the same endpoint gets the user-uploaded rows instead: `requireMemberType:0`,
  the 824,720-byte notice clip, two qualities at most (Frozen 480+2160, Cheaper by the Dozen
  480+1080, both in the 12:43 log).
- Therefore `isVip=true` hardcoded into every call is a lie the moment the membership lapses, and a
  server may answer a lie with `{"code":0,"list":[]}` - which a row-count-only log cannot tell
  apart from "no source".

fix19 reads the membership off the app's own `user-api/profile/v2` (and any `vip/*` answer), logs
it once as `DashServer membership: memberType=.. isActive=.. expiry=.. -> list calls will send
isVip=..`, and sends the truth. Until the app has said anything, it keeps sending `true`, which is
what the reference app sends. When an answer is thin, the door asks once with the flag flipped, so
an entitlement mistake shows up in the log as `v2 flipped vip [code=0 list=N]` instead of hiding.

## 17. Two identities, one endpoint

Read `ACCOUNT_NOTES.md`. In one line: the reference app is the owner's real VIP session until
12/12/2026; this build presents the backend with a server-issued **guest** JWT (the `X-Client-Token`
handshake) and a DEX patch that *claims* TV Pro locally. The server cannot see the claim, so it
answers a guest with user-uploaded rows: `requireMemberType:0`, two qualities, the 824,720-byte
anti-mod placeholder.

Consequences for the door: ask with the account's real `isVip` (fix19), never ask for `perPage`
above 20 (the endpoint answers 400), prefer `downloadUrl` when `resourceLink` is a source page
(fix20), and never present a placeholder length as a size.
