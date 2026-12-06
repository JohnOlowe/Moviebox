# FINDINGS.md — everything already established, so nobody repeats the work

This is the **evidence ledger**: what has been measured, what was ruled out, and where the
proof lives. `AGENTS.md` holds the standing rules; the topic files hold the deep dives
(`LIVE_API_NOTES.md`, `ZERO_BYTE_SERIES_ROOT_CAUSE.md`, `ZERO_BYTE_SERIES_BUDGET_FIX.md`,
`SERIES_SIZE_AND_SEARCH_DIAGNOSIS.md`). Read this page first.

Everything below has a commit behind it. If a claim is not repeated here with evidence,
treat it as unproven.

---

## 0. The state of play (as of 2026-12-06)

| | |
|---|---|
| Branch | `dev` |
| Source head | `c3e800c` |
| Published APK tip | `62a9df0` (source parent `c3e800c`) |
| APK sha256 (prefix) | `f3e6e74a7ce70948c` |
| Checks | 51 + 14 + 130 Java, 18 + 6 Python = **219** |
| Repo | `https://github.com/JohnOlowe/Moviebox.git` |

**Not yet retested on a device:** the series 0.0B fix. The next field log is the verdict.

---

## 1. The series "0.0B" bug — *partly* explained; read `CORRECTION.md` first

> **Correction (written after the user challenged the history).** The flat-12-second probe was
> added on **2026-11-06** (`f990d29`) — 72 hours *before* the last successful series download on
> 2026-11-09. So the deadline cannot be the whole story, and "the catalog withholds the size" is
> the notice signature rather than a normal response. The deadline is still a real defect and the
> fix still stands, but the leading hypothesis for December is now a **series-only server-side
> notice**. See `CORRECTION.md` for the timeline and the one log line that settles it.

### What the user saw
Movies download normally. Series episodes render as `0.0B` and never download.

### The actual cause: a size-probe deadline, not the notice, not the router
A series popup returns one file per episode whose `size` the catalog withheld. `AppPatch.probeMissingResourceListSizes`
opens each episode's DASH manifest to learn its exact length. It did that under a **flat 12-second
deadline for the whole batch across 4 threads**.

Measured cost per episode on the device: **1.3–3.5 s** (play-info round trip + manifest fetch),
8 s worst case. Waves needed = `ceil(items/4)`, so with 8 items the last wave starts at ~10.5 s
and has 1.5 s left. The episodes that lose the race keep `size = 0` and are written as
**completed** rows reading `Resolving…` / `0.0B`.

A movie list has exactly **one** item, so it always finished in time. That is the whole
"movies work, series don't" asymmetry.

Reproduced with the same arithmetic (this is in `ZERO_BYTE_SERIES_BUDGET_FIX.md`):

| episodes | s/episode | old 12 s | new budget |
|---|---|---|---|
| 8 | 6.0 | 7/8 | 8/8 |
| 10 | 4.5 | 8/10 | 10/10 |
| 12 | 8.0 | 4/12 | 12/12 |
| 16 | 6.0 | 7/16 | 16/16 |

### What was changed (`63b04c9`)
1. `AppPatch.resourceProbeDeadlineMs(items, pool)` = `ceil(items/pool) × 20 s + 5 s`. Testable
   without a device; `poolSize <= 0` clamps to 1 so it cannot divide by zero.
2. A lost race is retried once in a fresh batch (`RESOURCE_PROBE_RETRY_ATTEMPTS = 2`).
3. `HistoryResources.Resource.isResolvedWithoutSize()` — a file the catalog **named** with no
   byte count keeps its resource/post identity. `isUsable()` still requires `size > 0`, so an
   unsized file can never be certified or counted as done.
4. `HistoryResourceResolver.allSized()` — "complete" now means every episode has a real size.
5. The resource log line prints `cause=notice|no-link|no-quality|no-coordinates|probe-timeout|partial-probe-timeout`.

### The distinction that makes it safe
| payload | meaning | behaviour |
|---|---|---|
| `{"resourceId":…, "size": 0}` | catalog named the file, bytes unknown | **keep** the identity, never count as done |
| `{…}` with no `size` field at all | malformed / junk | drop, mark `malformedResources` |

Pinned by `HistoryRecoveryTest.anExplicitZeroSizeKeepsTheNamedFileButAMissingSizeIsStillMalformed`.

---

## 2. Ruled out — do not spend time here again

Each of these was investigated with evidence and is **not** the current cause.

| Theory | Why it is wrong |
|---|---|
| The notice / placeholder patch broke series | The user says that patch is fine, and the notice is account-gated: the visitor account gets the notice even for movies, so it cannot explain a movies-OK/series-broken split. |
| `DashServer.isPlaceholderUrl` over-matching `/other/` | Real files live under `/resource/…`, `/resource/h265/…`, `/tran-audio/…`, `/extto/…`. No working download has ever used `/other/`. |
| String-typed `size` in the API | `JSONObject.optLong("size")` on `"824720"` returns `824720`. Not a bug. |
| The `rewriteResources` router | A replay harness (reflection, dynamic `Routes` proxy) on the captured payloads shows every item routed correctly, `blanked=0`, links preserved. |
| The history `size` strings are unparseable | All 485 entries in `download_history.json` end in GB/MB/KB. `parseSizeToExactBytes` handles them. |
| Stale `Big Little Lies` rows (`ported_res_2_1`, subject `1827142679541564408`) | They are a **trailer-only twin** (`hasResource:false`), already documented and handled by `ZERO_BYTE_SERIES_ROOT_CAUSE.md`. Only 3 rows, among the 10 `ported_*` rows in the whole table. Not the current complaint. |

### Dead ends
- The visitor account cannot reproduce the user's failure: `/subject-api/resource` and
  `play-info` always return the notice for it. The real payloads are not obtainable anonymously.
- DASH CDN returns 403 without `signCookie`; the visitor `play-info` has an empty one.
- `java -cp <dir>` on raw `.java` → `ClassNotFoundException`; compile with `ecj` first.
- Probe code needs `okhttp` on the classpath (`toolchain/setup_test_http.sh`).
- Geo/country headers do not pass the gate — only `X-Forwarded-For` does.

---

## 3. Device database cheat-sheet

Snapshot lives at `data/oneroom-db` (+ `-shm`, `-wal`). Open **read-only**:

```python
sqlite3.connect('file:data/oneroom-db?mode=ro', uri=True)
```

Table `download_table`, columns that matter:
`name, size, sizeFormat, status, type, url, se, ep, resolution, subjectId, resourceId,
postId, pageFrom, createAt, progress, downloadErrorCount, path, sourceUrl`.

Decoding the wall clock: **`type=2` is a movie, `type=3` is a series** (only those two occur in
the table; `type=1` does not appear). `status=5` means
*completed*. `epse = se*100 + ep`. `createAt` is `Long.valueOf(...)` of epoch **ms**… *except*
for ported history rows, which are stamped `base − (rank × 60 000 + epIdx)` ms, where `base`
is `DEFAULT_PORTED_BASE_TIMESTAMP_MS = 1724355000000` unless the user already had older rows
(`computePortedBaseTimestampMs` pulls it to `min(existing) − 24 h`). So a ported row's timestamp
is **not** when it was written: it is a deliberately back-dated, rank-sorted slot so the
imported items appear older than everything real. `createAt` alone does not recover the rank —
read `resourceId` (`ported_res_<rank>_<epIdx>`) or the `sourceUrl`'s `histRank`.

Useful queries:
```sql
-- newest rows, newest-first (ported rows sort by rank, not by time)
select name, type, se, ep, size, status, pageFrom, createAt
from download_table where resourceId not like 'ported_%'
order by createAt desc limit 10;

-- rows that were actually started and produced no bytes (the 0.0B signature)
select name, type, se, ep, size, sizeFormat, status, url
from download_table
where size = 0 and resourceId not like 'ported_%'
  and createAt > 0                    -- createAt=0 rows are stubs that never began
  and status > 0;
-- returns 0 rows on the last snapshot. If it ever returns rows again, a download was
-- started, wrote no bytes and was marked done: read the log for cause= on that subject.
```
At last read: **2,707 movie rows** (44 zero-size, every one a `createAt=0` stub — never
started) and **1,570 series rows** (3 zero-size, the 2023 ported twin). There are 10 `ported_*`
rows in total: the 3 series rows above are the only zero-size ones; the other 7 ported movies
carry real sizes. **Every recent series row has a real size**, which is itself evidence that the
current failure happens before anything reaches this table.

---

## 4. Log-reading guide

Strip ANSI first: `sed 's/\x1b\[[0-9;]*m//g'`. The `MovieBoxPatch` tag is the patch's own output.

| line | meaning |
|---|---|
| `resource list <sid>: routed N items` | popup rewrote N rows |
| `… \| zeroSizes a/b type=T req=se:ep … cause=X linkPath=/…` | **why** rows have no size (new) |
| `resource shape …` | query echo + shape (no body) |
| `DashServer opening <sid>:<se>:<ep>:<res> (height=H) -> <mpd>` | an episode stream opened |
| `DashServer request failed` | stream assembly failed |
| `catalog is serving one file for every item (notice)` | `NoticeSignature` verdict |

`play-info` is requested as
`GET /wefeed-mobile-bff/subject-api/play-info/v2?subjectId=…&se=…&ep=…&isVip=true`,
falling back to v1 and to alternate hosts. The probe path is
`DashServer.probeExactLength` → `DashFile.open` → `CloudFrontPlayInfoClient.fetch`, with a
matching `Routes.knownLength` check against the session cache first. `PROBE_TIMEOUT_MS` is
8 000 ms (connect *and* read); the cached copy is keyed `<sid>:<se>:<ep>:<res>`.

Resource pagination: `HistoryResourceResolver.PAGE_SIZE = 20` (the API 400s above 20) and at
most `MAX_PAGES = 250` pages per quality. Qualities are tried highest-first.

---

## 5. Live API from a workstation

```bash
python3 toolchain/live/live_client.py resource 5209002732488643616 --se 1 --ep 1
python3 toolchain/live/live_client.py detail   5209002732488643616
python3 toolchain/live/live_client.py season   5209002732488643616
python3 toolchain/live/live_client.py search   "big little lies"
python3 toolchain/live/live_client.py raw      /wefeed-mobile-bff/subject-api/get?subjectId=…
python3 toolchain/live/check_catalog.py     # exit 0 ok, 1 drift/notice, 2 error
```

Auth, for when something needs rebuilding:
- `x-client-token: <ts>,<md5hex(reverse(ts))>`
- `x-tr-signature: <ts>|2|<b64(hmac_md5(key, canonical))>`
- canonical = `METHOD\napplication/json\n<content-type>\n<len>\n<ts>\n<md5hex(body)>\n<path?sorted, percent-decoded query>`
- fallback key `76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O`, device id inside `x-client-info`
- the region gate reads **`x-forwarded-for`**, not the socket peer.

Requires network. In a sandbox with egress in the wrong region, `check_catalog.py` reports
every subject as `NOTICE` — that is the gate, not a regression.

---

## 6. Build, test, publish

```bash
bash toolchain/setup.sh                       # first time only; vendors into toolchain/vendor (gitignored)
MOVIEBOX_BUILD_DIR=/tmp/mbw bash build.sh test    # ~3 min, prints "OK (N tests)" per suite
MOVIEBOX_BUILD_DIR=/tmp/mbw bash build.sh --no-test   # APK at app/build/outputs/apk/debug/app-debug.apk
bash publish-apk.sh --debug-apk <apk> --branch dev --remote origin
```

Hard-won operational facts:
- **Set `MOVIEBOX_BUILD_DIR`.** The default `/tmp/moviebox-build` plus the toolchain can exceed a
  small `/tmp`; a full build needs ~470 MB free there ("No space left on device" mid-build).
- **Register new test classes in `build.sh`**: they are listed on the JUnit line (~L140) and will
  simply not run otherwise. There is no test discovery.
- **`git push` a source commit before `publish-apk.sh`.** The publisher publishes
  `HEAD^{tree}`; if HEAD is a `[apk-publish]` commit it refuses ("already in source ancestry").
  Rebase source work onto the tip's **source parent** (`git rebase --onto <tip>^ <tip> <source>`).
- **`git fetch --depth` corrupts a shallow repo.** Use `git fetch --filter=blob:none` and full SHAs.
- The publisher rewrites blobs for the three `moviebox_data3.tar.gz_part_*` files, so a
  blob-filtered clone will `fatal: entry … object … is unavailable` unless they are hydrated
  (`git cat-file -s <sha>`) — and hydrating them costs ~108 MB of workspace.
- The decompiled tree has no Gradle; `ecj` + `d8` + `apktool` do the work. The true signing key
  is `keystore/damjay_debug.keystore` (`photo-triage`) — keep it, or updates stop installing.
- Without `toolchain/vendor`, `build.sh` bootstraps it from PyPI/npm/GitHub with no root, no
  SDK manager, no Maven.

### Workspace budget
The workspace is capped at **128 MB**. The three 36 MB tar-part packs alone blow it, and any
`git fetch` from `dev` re-downloads them. After publishing, evict them:
```bash
mv .git/objects/pack/pack-<id>.{pack,idx,rev,promisor} /tmp/   # tar-part packs
```
They come back with the next plain fetch — that is fine, they are re-fetchable. Keep the working
tree clean and do not keep extracted APKs in the repo.

---

## 7. Test map — what is already pinned

| suite | covers |
|---|---|
| `MovieBoxDecompileTest` (50–51) | recompiled app classes |
| `NoticeSignatureTest` | notice detection: one link + one size across ≥3 items |
| `DownloadResourceMetadataTest` | `rewriteResources` routing, parent/quality inheritance |
| `DownloadTransportTest` | real HTTP/MP4 fixture bytes, ranges, resume |
| `HistoryMatcherTest` / `HistoryNativeSearchTest` / `HistoryStartupTest` / `HistoryMatcherNavigationTest` | matching, search paging, startup |
| `HistoryRecoveryTest` (130) | parse/policy/resolver, incl. the zero-size vs missing-size rule |
| `TrailerOnlySubjectTest` | `hasResource:false` twins, 403, HTML notice, truncated body |
| `ZeroSizeTraceTest` | the `zeroSizes` log line never leaks a token/hash |
| `SeriesSizeProbeBudgetTest` | deadline arithmetic, partial results, `allSized`, cause vocabulary |
| `test_history_sql.py`, `test_support/*.py` | SQL/restore behaviour, publish and DEX checks |

---

## 8. Open questions — what is genuinely not known

1. **Does the fix work on the device?** Not retested. The next field log should show
   `cause=probe-timeout` gone and no new `Resolving…` rows.
2. **Search** (`searchresult` `is_load_success=false` for every query) is still unresolved.
   The request fails from a dev host with 403 "Service not available in current region", which
   proves a region gate exists but not that it is the phone's problem. Logging was added; the
   answer needs another device log.
3. **Why the catalog serves the notice to visitor accounts** — server-side policy. No request
   shape escapes it (documented exhaustively in `LIVE_API_NOTES.md`). Do not chase it as a bug.
