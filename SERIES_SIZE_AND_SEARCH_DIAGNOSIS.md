# 0-byte series episodes and empty search (2026-12-05 issue upload)

> **Superseded for current state by [`FINDINGS.md`](FINDINGS.md).** Two claims in this file were
> later corrected: the search 403 came from *this* host's egress (not evidence about the phone),
> and "the notice explains movies" was replaced by the sharper finding that the play route returns
> the same empty payload for ids that do not exist (`FINDINGS.md` §2.3). The trailer-only-twin
> root cause and the code fixes described below are unchanged and still in the tree.

Provenance: `current_moviebox_logs.txt` (4,561 lines), `data/oneroom-db*`,
`download_history.json`, uploaded 2026-12-05. The app binary is unchanged since
2026-11-09 (`f46151894` is a data commit), so nothing in this report is explained by a
new patch: both symptoms started while the same APK was installed.

## What the log actually proves

Search **requests are failing**, while suggestions still work:

| Signal | Value |
| --- | --- |
| `searchresult` page loads reporting `is_load_success` | `false` for every query (`free guy`, `free guy 2`, …) |
| Search **suggestions** (`kv_search_list`, `search_suggest`, `search_hot_subject`) | present and working |
| Trending / ranking lists | routing and playing normally |
| `MovieBoxMatcher` diagnostics | none (that logger belongs to the in-app History Matcher, not the search screen) |

So the search *screen* opens, accepts the query and tracks it, then the result page
resolves as a failed load. It is not a dead input field and not a drained
`kv_search_list`.

A direct unauthenticated request to the catalog from outside the user's region is
refused, which confirms the API does region-gate:

```text
POST /wefeed-mobile-bff/subject-api/search/v2 -> HTTP 403
{"code":403,"reason":"FORBIDDEN","message":"Service not available in current region"}
```

That response came from this development host, **not** from the phone, so it does not by
itself explain the user's failure. Regional rollout, an expired/rotated account token, or
a server-side change to the search contract are all still possible. Guessing a fix there
would be worse than measuring, so this build adds the missing measurement (below).

## 0-byte series episodes: the concrete defect found

The database shows the failing rows precisely. Every other downloaded title carries a
real per-episode size; one series does not:

```text
Big Little Lies  t2 1x1 res0 size=0 rid=ported_res_2_1
Big Little Lies  t2 1x2 res0 size=0 rid=ported_res_2_2
Big Little Lies  t2 1x3 res0 size=0 rid=ported_res_2_3
```

Its subject id (`1827142679541564408`) is the same one that logs
`resource list 1827142679541564408: routed 0 items`. `routeItem` refuses to label a file
when the quality or the season/episode coordinates are unknown - correctly, since an
unlabelled episode must never be presented as a real file - so all three episodes render
as `0 B`.

Two contributing defects were repaired here, and one was measured:

1. **Anti-mod notice hash was only recognised by its path.** `DashServer.isPlaceholderUrl`
   matched the MovieBox anti-mod notice (824,720 B, `80da5272…`) only because it lives
   under `/other/`. A CDN path change would have certified that clip as a real episode
   size. The hash is now listed explicitly, next to the other notice hashes.
2. **Silent zero-size routing.** `DownloadResourceMetadata.rewriteResources` returned `0`
   without saying why. It now logs the subject, type, requested quality, season/episode,
   row count, how many rows could not be placed, and the qualities the catalog actually
   declared - enough to tell "catalog sent no qualities" apart from "catalog sent a
   placeholder" apart from "coordinates missing" on the next log.
3. **Search failures were invisible.** The interceptor now logs the search path, the HTTP
   status, the API `code`, and the number of result items returned. It deliberately logs
   no keyword, title, host, header or response body.

## Regression coverage

* `antiModSeriesPlaceholderIsNotReportedAsARealEpisodeFile` - a series detector row whose
  link is the anti-mod notice must be rewritten out and must never be certified as a
  real, downloadable episode at 824,720 B.
* Full suite: 179 checks (50 + 14 + 91 Java, 18 + 6 Python), three consecutive green runs.

## Still unproven without a device

* Why the live search request fails for this account/region.
* Whether the failing series' catalog response omits qualities, notices, or coordinates.

The next upload of `current_moviebox_logs.txt` after this build answers both directly:
`MovieBoxPatch: search … -> HTTP n code=n items=n` and
`MovieBoxPatch: resource sizes <sid>: type=… qualities=…`.

---

# Follow-up (2026-12-06): the failing series was linked to a trailer-only subject

The 2026-12-05 upload could only say "resource list ...: routed 0 items". The current data set
answers *why*, and it is not a size problem at all.

## Proven root cause

Rank 2 of **Big Little Lies** was linked to subjectId `1827142679541564408`. That subject is a
catalog twin that carries a poster and a trailer and **no episode files**:

```text
POST /wefeed-h5api-bff/detail?subjectId=1827142679541564408
  subject.title      = "Big Little Lies"
  subject.subjectType= 2
  subject.postTitle  = "Trailer-Big Little Lies"
  subject.hasResource= false          <-- the discriminator
  data.resource.seasons = []          <-- no seasons, no episodes, no files
  data.isForbid      = true
```

Compare with the subject the user's working downloads actually used:

```text
subjectId 5209002732488643616
  subject.title      = "Big Little Lies S1-S2"
  subject.hasResource= true
  seasons = 2  (S1: 360p/480p x7, S2: 360-2160p x5-7)
```

`data/oneroom-db` shows both links side by side. Six episodes of S1/S2 downloaded from
`5209002732488643616` with real sizes (94,646,355 B ... 687,016,980 B). The three "Resolving…"
rows are the ones bound to `1827142679541564408`:

```text
1827142679541564408  Big Little Lies  1 1 res=0 size=0  status=5  sizeFormat="Resolving…"
1827142679541564408  Big Little Lies  1 2 res=0 size=0  status=5  sizeFormat="Resolving…"
1827142679541564408  Big Little Lies  1 3 res=0 size=0  status=5  sizeFormat="Resolving…"
5209002732488643616  Big Little Lies  2 1 res=1080 size=586200567 status=5
```

So the sequence was: an auto-match scored `1827142679541564408` as an exact title hit (same
title, same 2017 release date, same poster, same subjectType 2), verified it, wrote per-episode
rows at size 0 with `status=5` (**completed**), and then every download of those rows failed
because the subject has nothing to download. `0 B` was the honest value; `status=5` and
`"Resolving…"` were the dishonest ones.

This is why the anti-mod-notice-hash fix in `9a92de3` did not help: no notice URL is ever
involved. The catalog returns a **successful, empty** resource list.

## Fix (code)

1. **`CatalogSubjectCapability`** (new) reads `hasResource` from a successful catalog response as
   a three-valued fact - has files / no files / unknown. A region 403, an HTML notice page, a
   truncated body or a string `"false"` stays *unknown*; only a real JSON `false` blocks.
2. **Candidate selection prefers the subject that owns files.**
   `DownloadHistoryManager.preferResourceBearingExact()` drops a confirmed-empty twin whenever an
   exact-title, same-type alternative exists; `unknown` alternatives stay eligible.
   `HistoryMatchPolicy.assess()` no longer verifies a subject it knows is empty.
3. **The download gates are closed.** `catalogBlocksDownloads(match)` refuses
   `triggerRedownload`, `prepareBeanForRedownload`, `syncNativeResources` and per-episode row
   creation (`writeEntryRowsToDb`) for a blocklisted subject. Rows that already exist are left
   alone - no file, row or watch position is deleted.
4. **The row explains itself.** `DownloadHistoryPortDialog` shows
   `⚠ Catalog entry has a trailer but no files - 0 B is expected`, names the exact-title
   alternative when one was found, and adds a **Fix Match** action that re-searches, prefers the
   resource-bearing exact twin, preserves the episode selection and re-links the rank.
5. **Runtime self-healing.** A successful but empty `/subject-api/resource` answer - whether it
   arrives from the history sync or from browsing the title normally - records
   `catalogCapability = NO_RESOURCES` on every rank bound to that subject, so the deck stops
   offering a download that cannot work, without any user action.

## Verification

`hx.TrailerOnlySubjectTest` (11 tests) reproduces the exact phone response shapes:
trailer-only detail, the failed 403, an HTML notice page, a truncated body, an empty resource
list, a volume-declaring page that must *not* be treated as empty, the resolver result, and the
match-record round trip. Full suite after the change: **186 checks** - 50 decompile + 14
play-info + 102 matcher/resource (including the 11 new) + 18 constrained-heap + 6 SQL + 6
publish + 4 probe-DEX + 3 matcher-DEX, all green.

Still device-only: the live search 403 for the user's region, and clicking Fix Match on the real
installation.
