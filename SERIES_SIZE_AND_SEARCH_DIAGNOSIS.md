# 0-byte series episodes and empty search (2026-12-05 issue upload)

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
