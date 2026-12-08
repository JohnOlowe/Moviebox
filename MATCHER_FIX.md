# History Matcher search compatibility, readiness, and loaded-quality selection

> Historical record. Current state: [`FINDINGS.md`](FINDINGS.md). The test counts quoted below
> (179) were true at the time of this change; the suite is larger now.

## Follow-up: advance immediately after verification

Verification in **Unverified** and **Unverified · needs review** now refreshes the
counts and selects/searches the next eligible history row as soon as the confirmed
selection is recorded. The drawer can stay collapsed. Movies with recorded quality,
the explicit-quality chooser, title-only confirmation, selected series episodes, and
**Confirm & Re-download** all use the same save-completion callback.

The regression was in UI completion, not catalog matching: the old handler called
three independent refresh/search callbacks. The list rebuild returned immediately
when the drawer was hidden, and the last callback searched the just-verified item
again. When visible, rebuilding could instead select the first remaining row without
loading its matches. Advancement is now an explicit action independent of rendering.

* Choose the **next** unverified row in the original list order, skipping verified
  rows and respecting the active tab and local name/rank filter. Search all 485 rows,
  not only the first 80 rendered rows. Wrap once to earlier unfinished items.
* Start the next title's catalog search immediately; no debounce or native-resource/
  re-download completion is required. Existing cached results/quality choices remain
  available, and the old search/preview is stopped when selection changes.
* When the current filter is complete, clear the old candidates/search and show
  **No unverified items remain in this filter.** Do not reload the verified row or
  silently drop the filter. Other tabs retain their existing stay-on-selection behavior.
* Failed saves, cancelled/closed searches and callbacks for another selected entry
  do not advance. Verify the saved subject/type/episode/explicit-quality identity
  before notifying the UI. A re-download-queue failure does not undo a saved match.
* Keep the per-rank save guard until its UI callback completes, so intervening native
  refresh events cannot select a different row first. Refresh chip counts even while
  the list is hidden, without constructing hidden history rows.

Sixteen new host regressions cover next-row order, skipped/filtered rows, sparse ranks,
rows beyond the first page, wrapping, queue completion, stale/duplicate/failed callbacks,
movie/series choice validation, and callback/refresh wiring. The wiring test fails
against the previously published refresh-only source and passes against the new handler.
The signed-APK verifier additionally checks that the real DEX uses a single save
callback and invokes both saved-choice validation and the next-row policy.

## Follow-up: search regression while normal viewing works

The previous optimization removed the native Retrofit search path, changed V2's
`perPage` from the app's **10** to **24**, removed the suggestion fallback, and
replaced native network deadlines with a much shorter 8-second call / 15-second
search budget. Its host tests passed but did **not** establish live-catalog
compatibility. The reported failure is not evidence that the user's internet is down.

The native contract was rechecked in the original APK:

* `com.transsion.search.fragment.result.SearchResultViewModel$requestSearchResult$1`
  builds V2 with page, **perPage=10**, keyword, and only an explicitly selected tab.
* `yq.g.c` is the native V2 coroutine service; `yq.g.e` is V1. V1's body follows
  `yq.j.i`: page, perPage=24, keyword, subjectType, resultMode=1.
* `zg.c` owns the signed, dynamic-host client and `retrofit2.k0` configuration,
  including converters, adapters and its callback executor.

`HistoryNativeSearch` now clones that native Retrofit configuration **per search**,
replacing only its call factory with an operation-owned factory. It does not change
the global factory or cancel unrelated viewing/download calls. The native service,
request signing, host selection and response conversion are retained. A native
bridge that is unavailable can use the same authenticated client directly. V1 and
GET suggestions provide bounded fallbacks. Already observed normal-search results
can be shown as clearly labelled, non-authoritative suggestions after a live failure.

Native calls keep their configured timeouts (up to the app's 40-second maximum),
within a **45-second overall ceiling**; direct fallback/metadata calls are capped at
12 seconds and their remaining operation budget. These are upper limits, not waits:
a successful first response returns immediately. Changing the query or closing the
matcher cancels its owned calls and wakes a suspended native wait immediately.
Opening the matcher also cancels the current optional background cover lookup.

HTTP/service errors, malformed responses, unrecognized response schemas, timeouts,
and missing native initialization are distinguished from valid empty results. The
UI no longer tells the user to check their connection for every failure. Safe
`MovieBoxMatcher` diagnostics include the route and error category, not query text,
response bodies, URLs, tokens or request headers.

Without a device trace or live API access, it is not possible to prove which of the
removed native behavior, payload change, or shortened deadlines caused the specific
reported backend failure. This repair restores compatibility instead of assuming a
connectivity problem.

## Local history, scrolling and launch

* Local asset/saved-match loading starts at the packaged splash entry, using the
  actual application context on its own worker. There is no 25×200 ms context polling loop or permanently latched
  failed initialization.
* Local readers see the complete ordered snapshot **with saved choices**, independently
  of Room repair, catalog matching, cover lookup or native-resource synchronization.
  Failed local loading can retry; it never marks a partial asset/preferences load ready.
* Loading saved matches warms filename metadata in memory without rewriting hundreds
  of preferences. Normal metadata persistence skips unchanged values.
* The matcher displays its shell first, fills the list from a readiness callback, and
  offers a local retry if necessary. Native lists refresh when local data/seeded rows
  are ready. Match status updates use notifications rather than 1.5-second polling.
* Only the compact toolbar is fixed. History rows, filters, actions, preview player,
  search input and candidate cards share **one vertical scroll area**. There is no
  155dp nested history list or competing result viewport. Keyboard resize is enabled;
  80-row / 8-card incremental rendering and all existing filters/choices remain.
* Verification updates coalesce while a finger/fling is active, rather than rebuilding
  the history drawer under the gesture. Native Downloads restores anchors only while
  idle, including its posted restoration. Unchanged header text does not trigger layout.
* Repeat launch no longer schedules an obsolete `ColdStartScene` ad deadline after
  already navigating to Main. Navigation is one-shot, late callbacks are ignored, and
  pending splash callbacks are cleared on navigation/destruction.

Background hotfix configuration, crash-recovery retries, network deadlines, typing
debounce, and playback ticks are **not launch gates** and have not been indiscriminately
removed. The app does not wait for history/network work before entering Main.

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

* Interactive suggestions use the restored native service and compatible V2/V1/
  suggestion schemas described above. A successful first response returns immediately;
  unrelated fallback searches are not performed after results are found.
* Repeated queries use a bounded three-minute cache. Explicit **Search** refreshes it.
  Failed searches are not cached as empty results or reported as confirmed absence.
* New queries and dialog dismissal cancel obsolete HTTP calls and coroutine waits.
  Native-compatible deadlines replace the over-aggressive earlier limits.
* Metadata requests bypass response-rewrite side effects: no synchronous trailer-host
  probes or native download reconciliation while loading a matcher card.
* Same-subject detail requests coalesce into one load, with a bounded five-minute
  cache. If details already contain the available movie qualities **and their sizes**,
  a redundant resource request is skipped. When a response declares only a quality
  label (including a single movie quality) but omits size, fetch that movie's resource
  data and merge the exact size before rendering the catalog comparison. Series episode
  sizes are not misrepresented as a series-wide movie size.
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

The verify-and-continue release passed **154 tests**: 136 Java, 3 native download-probe DEX,
3 native search/Retrofit ABI, 6 SQLite, and 6 Git publication checks. The native-search/
startup follow-up added 26 checks to the earlier 112-test suite; verification auto-advance
adds the 16 checks described above. The subsequent [memory repair](MEMORY_FIX.md)
extends the current `bash build.sh test` suite to **179 checks**, retaining all of these.
The single-quality movie regression declares only 720P in its detail response, returns
688.1MB in the resource response, and verifies that the card displays both `720P` and
that size while loading the resource endpoint exactly once. Coverage also includes:

* V2 payload fidelity, V1 and GET-suggest recovery, safe HTTP/schema diagnostics, and
  labelled non-authoritative recent-search results.
* A real loopback HTTP transfer through the scoped asynchronous service fixture,
  native configuration/legacy-tag retention, cancellation isolation, synchronous
  completion, suspended-wait cancellation and deadline expiry.
* Actual original-DEX reflection descriptors and Retrofit GET/POST annotations,
  rather than assuming the obfuscated native API is a standard Retrofit release.
* Coalesced/retry-safe local readiness, listener failures, DB-independent readiness,
  memory-only filename warming, and static Android UI/startup wiring checks.

The APK build also checks **actual packaged DEX call sites**: early local preload in
`SplashActivity`, native-search/cancellation dispatch, typed metadata bypass, the
one-shot navigation guard, removal of splash delays, and a byte-identical history
asset. This caught a preload initially placed in a decompiled `SubRoomAppLike` source
file that the build retains from native DEX. Preload was moved to the real packaged
splash entry; the old artifact fails the new verifier. Unrelated application/native
startup classes have not been replaced just to add the hook.

A mutation test reinstates the previous V2 `perPage=24` payload **outside the source
tree**. The stricter native-contract fixture then rejects V2 and the first-request
regression fails (two requests rather than one); the repaired payload passes. This
checks test sensitivity, not the behavior of the inaccessible production backend.

The retained quality HTTP fixture reproduces a usable 480P/720P detail list alongside
a failing `resolution=0` endpoint:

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


### On-device follow-up checklist

1. Install over the current build without uninstalling or clearing data. Cold-launch
   and reopen the app; Main must not be opened a second time by a late splash callback.
2. Open History Matcher immediately. Confirm the 485 ordered rows and existing manual
   confirmations/episode/quality choices appear without waiting for a catalog request.
3. Scroll past the first 80 rows, load more, switch filters, rotate/use the keyboard,
   and scroll candidate cards and preview controls. In native Downloads, fling while
   synchronization updates arrive; the list should not snap to a saved anchor.
4. Search several known titles, including Measure of Revenge. Change a query quickly,
   close/reopen the matcher, and confirm stale callbacks do not replace the current
   result. If an endpoint fails, capture the displayed error / `MovieBoxMatcher` log.
5. Recheck already loaded 480P/720P choice reuse and native local-file playback versus
   the native Download again dialog. Verify normal viewing and other download tasks
   continue while cancelling a matcher search.

No Android device/emulator or live-catalog access was available in this environment;
actual gestures, startup latency, and production responses still need device validation.


### Verify-and-continue device check

Open Unverified, choose a middle row, let the browser collapse, and confirm its movie
quality or series episodes. The next unverified row should open and search immediately,
with updated counts. Repeat with the drawer visible and with a local name filter;
verify the final matching row to see the completion message. Also change rows/close
the matcher during a save: the accepted choice can finish saving, but its late UI
callback must not move a newer selection. Actual phone gestures still need device
confirmation; this environment provides host tests and packaged-DEX checks only.
