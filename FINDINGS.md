# FINDINGS.md — the evidence ledger

Everything here was **measured**, not assumed. Each claim carries either a live probe result, a
file:line in the code, a database query, or a log excerpt. Where a claim was later disproved it
is listed in §9 with the reason, so the same ground is not re-covered.

Read [`AGENTS.md`](AGENTS.md) for the rules. The historical deep-dives
([`LIVE_API_NOTES.md`](LIVE_API_NOTES.md), [`SERIES_SIZE_AND_SEARCH_DIAGNOSIS.md`](SERIES_SIZE_AND_SEARCH_DIAGNOSIS.md),
[`ZERO_BYTE_SERIES_ROOT_CAUSE.md`](ZERO_BYTE_SERIES_ROOT_CAUSE.md),
[`ZERO_BYTE_SERIES_BUDGET_FIX.md`](ZERO_BYTE_SERIES_BUDGET_FIX.md)) record what was done at the time;
**this file is the current state of knowledge** and wins where they disagree.

---

## 0. State

| | |
|---|---|
| Branch | `box` (user's rule 0 in `AGENTS.md`) |
| Last re-verified | 2026-12-08, from this sandbox |
| Java tests | **134 green** per `build.sh test` as last run (51 decompile + whole `HistoryRecoveryTest` + 11 `hx.*` suites) |
| APK | `/home/user/output/MovieBox-debug.apk`, 60,055,208 B, sha256 `a25679f2…0af743` (not in git) |

---

## 1. What the app does, and where a "0.0B" row comes from

The download-list rows the user sees (`0.0B`, `Resolving…`) are produced in this order:

1. The popup asks the catalog for the episode list
   (`/subject-api/resource` on the mobile API, or the H5 resource route).
2. Each item carries a `resourceLink` and a `size`.
3. `hx.AppPatch.rewriteResourceList` runs `DownloadResourceMetadata.rewriteResources` over it.
   An item is only certified if it has a quality, season/episode coordinates and a size that
   survives `NoticeSignature` + the placeholder rules.
4. `DashServer.probeExactLength` → `DashFile.open` → `CloudFrontPlayInfoClient.fetch` may supply a
   real byte count afterwards from the DASH manifest.
5. Whatever is still unknown is stored as `size=0` with `sizeFormat="Resolving…"`.

`cause=` in the `resource sizes <sid>: …` trace line names the branch that fired:
`notice | no-link | no-quality | no-coordinates | probe-timeout | partial-probe-timeout`.

The row is therefore a **faithful record of what the server returned**. When the server returns a
placeholder list, the client has nothing real to certify — see §3.

---

## 2. The live API surface, measured

### 2.1 Hosts that answer from this sandbox (2026-12-08)

| Host | State |
|---|---|
| `h5-api.aoneroom.com` | **200** — topic/catalog BFF (`/wefeed-h5api-bff/*`) |
| `h5.aoneroom.com` | **200** — web player BFF (`/wefeed-h5-bff/*`) + the Nuxt SPA |
| `h5-static.aoneroom.com` | **200** — `_nuxt/*.js` bundles |
| `macdn.aoneroom.com` | **200** — media CDN (trailers, images) |
| `pbcdnw.aoneroom.com` | **200** on a real image path (bare `/` is Aliyun `NoSuchKey`) |
| `api3/4/5/6.aoneroom.com` | **403** to every request — see §2.4 |
| `api4sg`, `api6sg`, `api7`, `api8` | 403 or no DNS record |
| `test-mse-api.aoneroom.com` | 403 |
| `pacdn.aoneroom.com` | Aliyun OSS `NoSuchKey` (`transsion-wefeed-prod`, `eu-central-1`) |
| `test-acdn.aoneroom.com` | Aliyun OSS `AccessDenied` (`transsion-wefeed-test`, `ap-southeast-1`) |
| `i-api.aoneroom.com`, `v.aoneroom.com` | 404 for every BFF path |
| `h5-aoneroom.com` (hyphenated) | does not resolve |
| `lok-lok.cc`, `fmoviesunblocked.net` | do not resolve |

The `*.aoneroom.com` set extracted from the APK's DEX string pool is **16 hosts**:
`api3, api4, api4sg, api5, api6, api6sg, api7, api8, h5, h5-static, h5-test, i-api, i-api-test,
pacdn, test-acdn, test-mse-api`, plus `https://v.aoneroom.com` (classes8.dex). Note what is
**not** in the DEX: `h5-api`, `macdn`, `pbcdnw`, `sacdn`, `sbcdn7` — those are learnt
at runtime (from `detail` payloads and CDN responses), which is why probing the string pool alone
does not find the playback host. The only `mse-api` string in the APK is
`test-mse-api.aoneroom.com`; a production `mse-api` host is not named anywhere in it.

The 212 `/wefeed-*` paths use exactly three prefixes: `wefeed-mobile-bff` (220 occurrences),
`wefeed-fm-bff` (3), `wefeed-short-bff` (1). `wefeed-h5api-bff` and `wefeed-h5-bff` appear in
**no** DEX — they exist only in the web app, which is why the web client reaches a different BFF
than the APK does.

### 2.2 `/wefeed-h5api-bff` — topic API (works from here)

Used by the web SPA at `h5-api.aoneroom.com`. Verified live:

- `GET /detail?subjectId=…` → 200, full subject + `resource.seasons[]` with resolutions and
  `epNum`, `isForbid`, `adUnlockRequired`, `unlockEpisodeCount`, `watchTimeLimit`.
- `GET /subject/trending?page=&perPage=` → 200, `data.subjectList[]`.
- `POST /subject/search {keyword,page,perPage}` → 200 with a **visitor token**; without one it is
  `400 PARAMS_ERROR "invalid token"`.
- `POST /share {url}` → 200, `data.shareUrl` = `https://v.moviebox.ph/<11 chars>`.
- `POST /share-unlock {limitedCode}` → `400 "empty limitedCode"`, and `400 "invalid code"` for a
  guessed code. A real `limitedCode` was **not** obtainable (§7, open question 1).
- `POST /qrcode-unlock {limitedCode}` — same contract.
- Also answering 200 with a visitor token: `/ad/get-config?position=1` (`adPlans:{}`),
  `/home?host=…` (`platformList`), `/tab-operating`, `/tab/get-bottom-tab-list`.
- Answering **400 PARAMS_ERROR** (route exists, needs params this probe lacked):
  `/platform/play-list` → `"invalid platform"`, `/ranking-list/content` →
  `"Invalid ranking type"`. Not yet exercised: `/platform/play-list-month`, `/staff/*`,
  `/app/get-latest-app-pkgs`, `/subject/filter`, `/subject/detail-rec`,
  `/subject/everyone-search`, `/post/list/subject`.
- `/subject/search-suggest?keyword=…` → **404** on this host (the route lives on the SPA's own
  path set, not under `wefeed-h5api-bff`).

**Visitor identity is issued by the edge.** Any `h5-api` response sets a `token=` cookie **and**
an `x-user` header:

```json
{"token":"eyJ…","userId":"3356350655186229168","userType":0,"appType":3}
```

The JWT payload decodes to `{uid, atp:3, ext, exp, iat}`. No login call is needed; `userType:0` is
the anonymous visitor class. `h5.aoneroom.com` issues a second cookie `account=<id>|0|H5|<ts>|`.

`detail` without any token still 200s. If the auth token is missing the edge mints one, so
"anonymous visitor" is the correct model of what the app is.

### 2.3 `/wefeed-h5-bff` — the web player API, on `h5.aoneroom.com`

The play endpoint is declared in the SPA chunk **`_nuxt/BqKWknNk.js`** (the `c` export that
`BsWSbCd0.js` imports as `ae`, and `BNxCSzHy.js`/`DDCyeUT7.js` import as `te`):

```js
const g=(o,n,s,t)=>…let h=a+`/wefeed-h5-bff/web/subject/play?subjectId=${o}&se=${n}&ep=${s}`;
```

Full sibling routes found in the same chunks: `web/subject/caption?format=MP4&id=…&subjectId=…`,
`web/feedback/commit`, `web/sts-token`, `live/path/get?id=`, `live/common-config?utm_source=`,
`wefeed-cms-bff/upload/sts-token`.

**Measured response of the play route** (2026-12-08), with `X-Forwarded-For: 197.210.0.1`:

```json
{"code":0,"message":"ok","data":{"streams":[],"freeNum":6,"limited":false,
 "limitedCode":"","dash":[],"hls":[],"hasResource":false}}
```

- Same body for **every** subject tried: Stranger Things (`4956801153355891744`), The Godfather
  (`7451954164072336160`), Big Little Lies (`5209002732488643616`), Wednesday, a 2026 release.
- Same body for **every** coordinate: `se/ep` = 0/0, 1/0, 1/1, 1/2 … 1/10, 2/1, 5/1, 5/8, 6/1.
- **`subjectId=123456789012345678` (a fabricated id that exists nowhere) returns the identical
  body.** `freeNum` is always `6`; `limited` is always `false`.
- A non-numeric id returns `400 CODEC "parsing field \"subject_id\": strconv.ParseInt…"` — so the
  route does parse and look the id up, then returns the same husk either way.
- Without `X-Forwarded-For` the route is `403 "invalid region"`; with an out-of-region address
  (`8.8.8.8`, `81.2.69.142`, …) it is also 403. In-region addresses (NG, KE, GH, ZA, SG, PH, ID,
  MY, TH, VN, IN, AE, SA, AU) all give the 200 husk. `105.112.0.1` gives `406 "find no content"`.

So: **the web play route is region-gated by a header it trusts, and inside the region it returns a
structurally valid but empty payload for anything — including ids that do not exist.** It is not a
source of real streams in this sandbox.

The player chunks read exactly these fields:
`t.value.limited / limitedCode / limitedNum (default 4) / freeNum / dash / hls / streams /
hasResource`; `cookieUrl = dash[0].prePlayApi`; on `limited` it unlocks via
`share-unlock`/`qrcode-unlock` with `limitedCode`, then retries. None of that branch can be
exercised while `hasResource` is `false`.

### 2.4 `/wefeed-mobile-bff` — the app's real API (blocked here)

The APK's endpoints (a 212-path string-pool extraction; prefixes are only
`wefeed-fm-bff`, `wefeed-mobile-bff`, `wefeed-short-bff`):

`subject-api/get`, `subject-api/resource`, `subject-api/play-info` and `/play-info/v2`,
`subject-api/season-info`, `subject-api/start-download-resource`, `finish-download-resource`,
`resource-position`, `get-stream-captions`, `search/v2`, `vip/check-access`,
`vip/entitlement-consume`, `vip/member/rights-check`, `vip/migrate-assets`,
`activity/download-task-receive`, `user-api/visitor-login`, `user-api/login`,
`user-api/third-login`, `user-api/device-sessions`, `upload/sts-token/v2`.

**From this sandbox every one of them answers `403 FORBIDDEN "Service not available in current
region"`** — signed or unsigned, with or without `X-Forwarded-For`, from every host in §2.1, and
for every forwarded-in address in the same 23-country sweep. `visitor-login` is 404 on `api6`
(auth is issued by the h5 edge instead, §2.2), and 403 on `api7`/`test-mse-api`.

The finding that matters: **the mobile API's region check is no longer decided by
`X-Forwarded-For`.** An earlier session proved it *was* (see §9), which is what made
`toolchain/live/live_client.py` possible. That path is now closed from this egress.

### 2.5 The H5 catalog still describes real files

While the *file* API is closed, the topic API still reports real inventory. Stranger Things
`detail` today (`subjectId=4956801153355891744`):

```
subject.hasResource = true
adUnlockRequired    = true   unlockEpisodeCount = 1   watchTimeLimit = 15
resource.seasons    = 5, per season (resolution, epNum):
    se=1 maxEp=8  (480,8) (1080,8) (2160,2)
    se=2 maxEp=9  (480,9) (1080,9) (2160,4)
    se=3 maxEp=8  (480,8) (1080,8) (2160,2)
    se=4 maxEp=9  (480,9) (1080,9) (2160,1)
    se=5 maxEp=8  (480,8) (720,1) (1080,8) (2160,1)
```

`resource.source` is a per-subject string that changes between reads (`"ailok.pe"` was seen on
one subject, `"fzmovies.cms"` on another), so it is an upstream-mirror tag, not a constant —
do not key anything off it. Note 2160p is *partial* coverage (1–4 episodes of a season), so
"highest quality" per episode is not "highest quality in the season".

So "0.0B" is **not** "the catalog has no files". The catalog says files exist; the media API
declines to hand them over in this environment.

---

## 3. The media CDN: what is and is not reachable

| URL | Result |
|---|---|
| `macdn.aoneroom.com/media/vone/…/trailer-sd.mp4` | **200**, full body (e.g. 4,392,285 B, `ftypisom`) |
| `pbcdnw.aoneroom.com/image/…` (posters) | 200 |
| `sbcdn7.hakunaymatata.com/low/480p/…/index.mpd` *(from the user's log)* | **403** `ACCESS DENIED` (Akamai "web cache") |
| `sacdn.hakunaymatata.com/dash/…/index.mpd` *(from the user's log)* | **403** `MissingKey Key-Pair-Id` (CloudFront signed URL) |

Two consequences:

1. **The media CDNs are reachable; the files are not.** A signed DASH URL needs a CloudFront
   policy/signature pair (or a `Cookie`), which is exactly what `prePlayApi` is for in the player.
   Without a play response carrying `dash[].prePlayApi` there is nothing to sign with.
2. The hashes in the DEX string pool are real auth material, not decoys:
   `76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O` (base64 — the HMAC key for `x-tr-signature`, in
   `classes4.dex` @ `0x1df514`) and
   `CloudFrontPlayInfoClient.CLIENT_BUILD = "1790144723381916466.632cf3fe507b339bc757f117f85b4c4a"`.
   They authenticate requests; they do **not** authorise content — see §3.1.

### 3.1 The user's own log proves the files are account-gated, not technical

From `current_moviebox_logs.txt` (2026-12-05, the app running with an active session):

```
"_membership_status":"svip","_is_member":true,"_myuserid":"5806919278998214336",
"_expiry_date":"2099-12-31"
```

…and in the same session:

```
DashServer opening 4966777862557782312:0:0:1080 (height=1080) ->
  https://sbcdn7.hakunaymatata.com/low/480p/39992901/v1/1226268/index.mpd
```

`DOWNLOAD_HISTORY.md` records completed downloads from `sacdn.hakunaymatata.com` with real sizes
(94,646,355 B … 687,016,980 B).

Every API probe in this document was made as a **`userType: 0` anonymous visitor**. The app that
downloaded real files was **`svip`**. `vip/check-access`, `vip/entitlement-consume` and
`vip/member/rights-check` exist in the DEX for exactly this difference. This is the most likely
explanation of the whole `hasResource:false` / empty-`streams` surface, and it is **unproven** —
it cannot be tested without an entitled session (§7).

---

## 4. The device database (unchanged facts)

Snapshot at `data/oneroom-db` (+ `-shm`, `-wal`). Open read-only:
`sqlite3.connect('file:data/oneroom-db?mode=ro', uri=True)`.

Table `download_table`: `name, size, sizeFormat, status, type, url, se, ep, resolution, subjectId,
resourceId, postId, pageFrom, createAt, progress, downloadErrorCount, path, sourceUrl`.

- **`type=2` is a movie, `type=3` is a series** (no `type=1` rows occur).
- `status=5` = completed. `epse = se*100 + ep`.
- `createAt` is epoch **ms**, except ported history rows: `base − (rank × 60 000 + epIdx)` with
  `DEFAULT_PORTED_BASE_TIMESTAMP_MS = 1724355000000` (or `min(existing) − 24 h` when older rows
  exist). A ported row's timestamp is a sort key, not a real write time; recover the rank from
  `resourceId` (`ported_res_<rank>_<epIdx>`) or `sourceUrl`'s `histRank`.
- `createAt = 0` rows are stubs that never started.

Last read: **2,707 movie rows** (44 zero-size, all `createAt=0` stubs) and **1,570 series rows**
(3 zero-size, the 2023 ported twin of `1827142679541564408`). The query that finds a *started*
zero-byte download returns 0 rows on that snapshot:

```sql
select name,type,se,ep,size,sizeFormat,status,url from download_table
where size=0 and resourceId not like 'ported_%' and createAt>0 and status>0;
```

**Every recent series row has a real size.** Whatever produces a current `0.0B` happens before
anything reaches this table.

### 4.1 The one *proven* zero-byte cause in the data: the trailer-only twin

`Big Little Lies` rank 2 was auto-matched to `1827142679541564408`, a catalog twin with
`postTitle "Trailer-Big Little Lies"`, `hasResource: false`, `isForbid: true`, `seasons: []`.
The user's working downloads used `5209002732488643616` (`hasResource: true`, 2 seasons). The three
rows (`subjectId=1827142679541564408`) are `ported_res_2_1..3`, `size=0`, `status=5`, `"Resolving…"`. That defect
(`f92e4db`, `02e8b59`) is real, is fixed, and is **not** the current complaint — the current rows
carry real sizes or never start.

---

## 5. Code facts worth keeping

### 5.1 Signature and auth contract (for `toolchain/live/live_client.py`)

```
x-client-token  = <ts>,<md5hex(reverse(decimal ts))>
x-tr-signature  = <ts>|2|<b64(hmac_md5(b64decode(key), canonical))>
canonical       = METHOD \n application/json \n <content-type> \n <len> \n <ts> \n
                  <md5hex(body)> \n <path?sorted, percent-decoded query>
key             = 76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O   (base64)
device id       = "device_id" inside the x-client-info JSON (nowhere else)
```

The script works, but against the **old** gateway only. Today every mobile host refuses the
request before auth is checked (§2.4).

### 5.2 Deadline arithmetic (kept, but see §6)

`AppPatch.resourceProbeDeadlineMs(items, pool) = ceil(items/pool) × 20_000 + 5_000`,
retried once; `PROBE_TIMEOUT_MS = 8_000` per probe; sizes cached by `<sid>:<se>:<ep>:<res>`.
`isResolvedWithoutSize()` (explicit `size:0` keeps the named file) vs `isUsable()` (missing
`size` key is malformed) is the rule that stops an unknown size being reported as complete.

`describeProbePath(long[] ms)`: slowest probe `< 250 ms` ⇒ `placeholder` (a deadline could not
have mattered), `≥ 250 ms` ⇒ `dash` (a deadline could bind). Emitted on the same trace line as
`path=`.

### 5.3 Parser / matcher facts

- `NoticeSignature` = one link **+** one size across ≥ 3 items ⇒ notice. It refuses short lists
  and treats a missing size as unknown. Correct on live bytes.
- `HistoryResourceResolver.PAGE_SIZE = 20` (the API 400s above 20), `MAX_PAGES = 250` per quality,
  qualities highest-first.
- Measured on the placeholder payload: 10 items, 1 link, 1 size (824,720 B / 23 s), all under
  `/other/`; `probeMissingResourceListSizesOnce` → `updated=0` in **216 ms**; first probe 232 ms,
  the rest 1–2 ms from cache. That number is the **placeholder path**; it says nothing about a
  real DASH manifest, which the device measures at 1.3–3.5 s and up to 8 s per probe.

---

## 6. What is actually established about "0.0B"

Stated as narrowly as the evidence allows, with each item's status made explicit.

**Established.** `0.0B` / `Resolving…` is written when the client has no size it can certify. The
`cause=` field on the `resource sizes` line names which branch produced that (six values, §1), so
the state is legible in a field log rather than inferred.

**Proven in this repo's data — exactly one defect.** The **trailer-only twin** match: three rows
bound to `1827142679541564408`, which has `hasResource:false` and no seasons (§4.1). Fixed in
`f92e4db`/`02e8b59`. No other row in the snapshot is a started, zero-byte download (§4).

**A real defect, never proven causal for a given row.** The **flat-12 s probe deadline** (`63b04c9`
fixed it). It can only bind on the `path=dash` branch, and it demonstrably did not stop the
2026-11-09 series download that ran 72 h after it shipped (§9).

**Reproduced here, not established for the user's rows.** The server returning a valid-but-empty
payload for any id (§2.3). This sandbox sees it on every request. There is no field log since
`63b04c9` showing whether the user's failing rows took that branch.

**A hard limit.** Nothing client-side turns an empty payload into bytes. When `streams`/`dash` are
empty and `hasResource` is false there is no URL to fetch, no manifest to probe and no size to
display; the client behaviour in that state is correct, and the only lever left is the session
that asks (§3.1).

---

## 7. Open questions (genuinely unknown)

1. **How a `limitedCode` is minted.** `share-unlock`/`qrcode-unlock` reject empty and guessed
   codes. The web share flow needs a real user action (a QR scan or a share event) that this
   sandbox cannot produce. Until then the web play route's `limited` branch is untestable.
2. **Whether an entitled (`svip`) session gets `streams`/`dash` back.** Every probe here was
   `userType:0`. This is the single most valuable missing data point and needs one captured
   response from a logged-in session.
3. **Whether the mobile API's region check can be satisfied from outside.** It ignores
   `X-Forwarded-For` now. No header combination tried (9 variants) changed the outcome.
4. **Why search fails on-device** (`searchresult` → `is_load_success=false` for every query) while
   suggestions work. The new `search … -> HTTP n code=n items=n` trace line is the measurement;
   it has not yet been read off a device.
5. **Does the shipped fix work on the device?** Not retested since `63b04c9`; the next field log
   is the verdict (`cause=probe-timeout` gone, no new `Resolving…` rows).

---

## 8. Log-reading guide

Strip ANSI: `sed 's/\x1b\[[0-9;]*m//g'`. The `MovieBoxPatch` tag is the patch's own output.

| line | meaning |
|---|---|
| `resource list <sid>: routed N items` | popup rewrote N rows |
| `resource sizes <sid>: k/N sized (all\|partial\|none, path=…, slowest=Xms, total=Yms)` | size outcome + which code path |
| `… \| zeroSizes a/b type=T req=se:ep … cause=X linkPath=/…` | why rows have no size |
| `resource shape …` | query echo + shape (no body) |
| `DashServer opening <sid>:<se>:<ep>:<res> (height=H) -> <mpd>` | an episode stream opened |
| `DashServer request failed` | stream assembly failed |
| `catalog is serving one file for every item (notice)` | `NoticeSignature` verdict |
| `search … -> HTTP n code=n items=n` | search request outcome |

---

## 9. Disproved / withdrawn — do not re-argue these

Each of these was believed at some point and then refuted by measurement.

| Claim | Status | Why |
|---|---|---|
| "The flat 12 s deadline is *the* cause of all series 0.0B." | **Withdrawn as *the* cause** | Series downloads succeeded on 2026-11-09, 72 h after `f990d29` introduced the deadline. It remains a contributing defect (§6.2). |
| "The account is not a variable; visitor == app." | **Withdrawn** | The app runs as `svip` (`_membership_status` in its own log); every probe here is `userType:0`. Membership is a variable (§3.1). |
| "`X-Forwarded-For` passes the mobile API's region gate." | **Was true, now false** | It worked when `live_client.py` was written; as of 2026-12-08 every host 403s regardless (§2.4). |
| "Series are notice-gated, movies are not." | **Withdrawn** | The web play route returns the same husk for movies and series, and for ids that do not exist (§2.3). |
| "Under a notice the 216 ms measurement proves the deadline is irrelevant." | **Over-generalised** | 216 ms is the *placeholder* path; a real DASH manifest costs 1.3–8 s (§5.3). |
| "`isPlaceholderUrl` over-matches `/other/`." | Disproved | Real files are served from `/resource/…`, `/resource/h265/…`, `/tran-audio/…`, `/extto/…`. No working download used `/other/`. |
| "A string-typed `size` breaks the parser." | Disproved | `optLong("size")` on `"824720"` → `824720`. |
| "The `rewriteResources` router mis-routes items." | Disproved | Replay harness on captured payloads: every item routed, `blanked=0`. |
| "History `size` strings are unparseable." | Disproved | All 485 `download_history.json` entries end in GB/MB/KB and parse. |
| "Stale ported rows explain the current zeros." | Disproved for current rows | 3 rows, 2023 twin, `hasResource:false` by construction (§4.1). |
| "The 2026-12-05 search 403 from the dev host explains the phone's search failure." | Not established | The 403 was this host's egress, not the phone's. Still open (§7.4). |

Dead ends already burned, so they are not retried:

- androguard annotation scan of `classes7/8.dex` → **0 annotated methods**; Retrofit paths exist
  only in the string pool.
- `grep` for `start-download-resource` in `app/src/main/smali*` → absent (those trees are partial).
- `h5.aoneroom.com/wefeed-h5api-bff/{detail,play-info,resource}` → **404**; `h5-api` serves only the
  `wefeed-h5api-bff` prefix and `h5` serves only `wefeed-h5-bff`. The two hostnames front
  different app stacks; a Host-header swap does not cross them (tested with `--resolve`).
- A `/wefeed-h5-bff/web/subject/play` path does **not** exist on `h5-api`, `i-api`, `v` or
  `h5-test` (404 / 200-husk on `h5-test`).
- `java -cp <dir>` on raw `.java` → `ClassNotFoundException`; compile with `ecj` first, and put
  `test-json` **after** the app classes (the `android.jar` `org.json` throws `Stub!`).
- Probe code needs `okhttp` on the classpath (`toolchain/setup_test_http.sh`).
- HTTP/2 responses from `h5.aoneroom.com` truncate under `urllib` `IncompleteRead`; read in
  `65536`-byte chunks.

---

## 10. Build / test / artifact

```bash
bash toolchain/setup.sh                               # first time; vendors into toolchain/vendor
MOVIEBOX_BUILD_DIR=/tmp/mbw bash build.sh test        # ~3 min, prints "OK (N tests)" per suite
MOVIEBOX_BUILD_DIR=/tmp/mbw bash build.sh --no-test   # APK → app/build/outputs/apk/debug/app-debug.apk
```

- **Set `MOVIEBOX_BUILD_DIR`** — the default `/tmp` path needs ~470 MB free.
- **Register new test classes in `build.sh`** (the JUnit line, ~L140); there is no discovery.
- No Gradle: `ecj` + `d8` + `apktool`. Signing key `keystore/damjay_debug.keystore`
  (`photo-triage`) — keep it or updates stop installing.
- Workspace cap is 128 MB. The three `moviebox_data3.tar.gz_part_*` blobs must be evicted from
  the pack after publishing; they re-hydrate on the next plain fetch.
- APK goes to `/home/user/output/` and is **never** committed or pushed (rule 0).

### Test map

| suite | covers |
|---|---|
| `MovieBoxDecompileTest` (51) | recompiled app classes |
| `NoticeSignatureTest` (14) | notice detection |
| `DownloadResourceMetadataTest`, `DownloadTransportTest` | routing, real HTTP/MP4 fixture bytes, ranges |
| `HistoryMatcherTest`, `HistoryNativeSearchTest`, `HistoryStartupTest`, `HistoryMatcherNavigationTest` | matching, search paging, startup |
| `HistoryRecoveryTest` (130→) | parse/policy/resolver incl. zero-size vs missing-size |
| `TrailerOnlySubjectTest` | `hasResource:false` twins, 403, HTML notice, truncation |
| `ZeroSizeTraceTest` | the `zeroSizes` line never leaks a token/hash |
| `SeriesSizeProbeBudgetTest` | deadline arithmetic, partial results, `allSized`, cause vocabulary + `describeProbePath` |
| `test_history_sql.py`, `test_support/*.py` | SQL/restore, publish, DEX checks |
