# History Matcher responsiveness and loaded-quality selection

## Measure of Revenge: verified reference

History **#70** (`download_history.json` and its asset copy) records:

* `Measure of Revenge`, type `Movie (Multi-file)`.
* **2 files, 930.2 MB total**, 4% watched.
* **No recorded resolution** (`null`).

The original `Screenshot_20260822-193338.jpg` in `Photos-1-001.zip` was inspected.
It shows the grouped entry and total, not either file's individual quality. The
read-only diagnostic backup has an unconfirmed title match to subject
`3749351465513533688`, but no original per-file quality selection for this entry.
Neither the two-file count nor the aggregate size proves which qualities were owned.
The original history, screenshot archive, and diagnostic files are unchanged.

## Why selecting the match failed

The old candidate card formatted loaded resource qualities into `resolutionSummary`
text only. Selection ignored that data and fetched a different, positional resource
request with `resolution=0` and series-style coordinates. That request could fail
even while the card visibly displayed 480P and 720P. Native sync also unnecessarily
required a successful quality-zero discovery request before asking for a known movie
quality.

Cards and confirmation now share an **immutable structured quality list**. Already
loaded 480P/720P choices open immediately with their known sizes; they are not fetched
again. The user explicitly chooses the quality, and it is persisted in the existing
`selectedMovieResolution` field. A saved choice is retained even if a later metadata
request fails. The chooser explains when the historical entry is a multi-file group
without recorded individual qualities; it does not invent an original quality.

Movie sync requests the selected quality directly, using movie coordinates. When the
loaded catalog includes usable exact resource IDs, byte counts, and quality, sync
reuses that fresh data as well. Display-only quality declarations are **not** treated
as fully resolved native resources. Series highest-quality/exhaustive checks remain
conservative and unchanged.

## Responsiveness changes

* Interactive suggestions use the active authenticated client and the normal V2/V1
  search schemas. A successful first response returns immediately; unrelated fallback
  searches are not performed after results are found.
* Repeated queries use a bounded three-minute cache. Explicit **Search** refreshes it.
  Failed searches are not cached as empty results or reported as confirmed absence.
* New queries and dialog dismissal cancel the obsolete HTTP calls. Per-call limits
  are up to four seconds to connect, seven seconds to read, and eight seconds total,
  within a fifteen-second search budget.
* Metadata requests bypass response-rewrite side effects: no synchronous trailer-host
  probes or native download reconciliation while loading a matcher card.
* Same-subject detail requests coalesce into one load, with a bounded five-minute
  cache. If details already contain qualities, a redundant resource request is skipped.
* Saves, explicit catalog actions, background detail prefetch, images, trailers, and
  searches have separate worker queues. Images cannot hold up match confirmation.
* Only two candidates per displayed page prefetch details. Eight cards render at once;
  **Show more matches** exposes the rest in their original order.
* The history drawer initially builds at most 80 rows, with a next-rows control. All
  485 records, filtering, and previous/next navigation remain available. Local filter
  input is debounced, and opening Browse alone no longer starts a needless catalog query.
* Thumbnails are sampled to a 192-pixel maximum edge and full images to 1024 pixels.
  Separate bounded caches, request coalescing, short failure cooldowns, weak view
  references, and stale-callback guards prevent unbounded image work/memory retention.
  Full pictures and the remaining gallery images remain accessible on demand.
* Automatic cover backfill yields while the matcher is open and stops after three
  consecutive failed searches rather than continuing through all 485 items offline.

Suggestion caching is **not** unique-exact-match evidence. Bulk exact verification
still requires correct type/year/name evidence and complete pagination. Existing
manual confirmations, episode choices, native files/tasks, output paths, and the
signing identity are preserved.

## Regression evidence

`bash build.sh test` passes **112 tests**, including **19 new matcher regressions**.
The HTTP fixture reproduces a usable 480P/720P detail list alongside a failing
`resolution=0` endpoint:

| Operation | Fixture request count after the fix |
|---|---:|
| First candidate enrichment with qualities in details | 1 detail request, 0 resource requests |
| Repeatedly opening its loaded quality choices | 0 additional requests |
| Syncing its selected quality using complete cached identities | 0 additional requests |
| Repeating the same successful search | 0 additional requests |
| Concurrent requests for the same subject's details | 1 shared request |

Other tests cover real-call cancellation, failure recovery, cache expiry/LRU bounds,
independent candidate snapshots, subject scoping, conflicting episode sizes, saved
quality serialization, movie request coordinates, and separation from exhaustive
match proof. The explicit-quality sync regression fails against the old resolver
when discovery returns an error and passes with the new resolver.

These are deterministic host tests, not measured phone latency. Android UI gestures
and the live catalog still require on-device confirmation. Install over the existing
app without clearing data, open #70, and select one of its already loaded qualities.
Then move between several entries to check responsiveness and saved selections.
