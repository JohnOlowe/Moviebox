# Downloads / local-file out-of-memory repair

> Historical record. Current state: [`FINDINGS.md`](FINDINGS.md). The test counts quoted below
> (178/179) were true at the time of this change; the suite is larger now.

## Report

The user reported repeated crashes after the verify-and-continue release and uploaded
`moviebox_log2.txt` to BuildTools. Provenance and relevant line ranges are recorded in
[diagnostics/2026-10-20/README.md](diagnostics/2026-10-20/README.md). The source log is
preserved, without copying its device/account identifiers into a second Git repository.

The current failures are **heap exhaustion**, not failed internet access. The main
app reaches its **512 MiB** Java heap limit; tiny 24/40/48-byte allocations then fail
in native Downloads/local-media coroutines. The final process has 73 threads reporting
allocation waits/failures. The log also contains older play-info-recursion crashes;
that previously repaired guard and its regression coverage remain intact.

Without an Android heap dump, the log does not identify the owner of every retained
allocation. Investigation did identify two concrete, reproducible amplification paths
in the current code: repeated native list loads and excessive per-range DASH prefetch.
This fix bounds those paths rather than suppressing errors, deleting history, or
requesting a larger heap.

## 1. Native list reloads: one running job, one latest follow-up

Previously a history update posted two event types, explicitly refreshed the last
fragment, recursively walked the activity's fragments, and invoked multiple refresh
methods on each view-model. Native `DownloadedListFragment.l1()` already starts
`DownloadViewModel.M(false)`, while `DownloadViewModel.H()` starts **both** `M(false)`
and `P()`. Calling all of these schedules redundant coroutine snapshots of the same
Room tables. The native launchers discard their returned Job and do not deduplicate.

* Remove the manual activity/fragment traversal and direct `M` + `H` fan-out. Use the
  existing lifecycle-aware native events once per coalesced main-loop notification.
* Wrap the actual native `DownloadViewModel.M(boolean)`, `P()`, and
  `LocalFileViewModel.j(boolean)` entry points with `NativeListLoads`. This also covers
  native lifecycle/event callers, not only the patch's own refresh notifications.
* Each view-model/list kind has at most **one running coroutine and one pending
  refresh**. Requests coalesce; an explicit database refresh is retained. The first
  load starts immediately. Follow-ups run only after the real native Job completes,
  with a posted continuation rather than recursive callbacks.
* Cancelled/failed jobs do not relaunch pending work. A later explicit request can
  retry. Stale/double completion callbacks cannot release a newer job.
* Preserve the original coroutine construction, dispatcher and ViewModel lifecycle
  scope in synthetic native launch methods that return the Job instead of discarding
  it. **Do not replace the coroutine bodies, query semantics or native grouping.**
* Use weak ownership for scheduler state, adapter/fragment references and matcher
  listeners. Do not keep an Activity tree alive through global refresh pointers.
* Notify matcher status changes separately from native row changes. A failed resource
  lookup that changes only a message no longer rewrites/reloads every native row.
  Identical resource metadata is compared without creating serialized copies.
* Dismissing an unchanged matcher no longer forces another full native reload.

The symbolic DEX rewrite runs **after** the pre-existing fixed-offset patches. It
rejects unexpected launcher signatures/instruction layouts and duplicate installation.
All unrelated native instructions are compared before/after rewriting in regression
tests, including the previous download/probe repairs. The writer remains a host-only,
checksum-pinned dependency extracted from the provided JADX tooling; it is not shipped
inside the app and does not replace the resource-packaging tool.

## 2. DASH transfer memory: shared budget, bounded workers

The previous reader used 2 MiB chunks and tried to maintain 24 parallel reads **per
range**. Its `readAhead || minimumParallelReads` condition allowed approximately
**48 MiB per native range**, before the current chunk and HTTP buffering. Several
ranges of one movie, or several concurrent downloads, could exhaust a 512 MiB heap.
An unbounded cached read executor amplified the allocation burst.

* Read chunks are now **256 KiB**, with at most two queued chunks per stream.
* All files/ranges share **32 prefetch reservations**, at most **8 MiB** of prefetched
  payload globally, rather than a separate tens-of-megabytes allowance per range.
* A consumed chunk is owned by its foreground reader. A full prefetch budget causes a
  direct foreground read, **not EOF, an empty file, or a circular wait for permits**.
* Use eight prefetch workers, sixteen sizing workers and a sliding window of sizing
  tasks instead of submitting an entire long manifest at once.
* Release reservations on consumption, cancellation and failed submissions. Closing
  a stream cancels its currently awaited future as well as its queued reads; repeated
  close cannot over-release the budget.
* The socket response writer and the direct OkHttp interceptor share this same reader.
  Exact byte ranges, complete bodies, audio/video remuxing and track-ID fixes remain.

These are limits on prefetch allocation/concurrency, not a per-user download speed
cap. Five-file downloading, existing tasks, resume offsets and the chosen output
folder are unchanged. Smaller chunks can alter throughput characteristics; stability
now takes priority over aggressively filling RAM.

## Evidence

The memory-fix release passed **178 checks**; the follow-up single-quality catalog regression brings the current `bash build.sh test` suite to **179 checks**:

* 154 retained source, matcher-navigation, real transfer, native ABI/probe, SQLite and
  publication regressions.
* 18 new constrained-heap tests for coalesced refreshes/jobs, cancellation, retries,
  weak ownership, explicit database refresh preservation, resource comparisons and
  large DASH ranges. These run in a **64 MiB JVM**, not an unrestricted desktop heap.
* Six real-DEX rewrite tests checking all three wrappers, unchanged native launch
  instructions/lifecycle scopes, the Job completion ABI, every unrelated native
  instruction, rejection of unexpected layouts and rejection of double patching.

### Before/after pressure reproducers

| Reproducer | Previous behavior | Repaired behavior |
|---|---|---|
| 64 slowly consumed synthetic 64 MiB ranges, JVM `-Xmx64m` | Compiled **previous `DashFile` source** throws `OutOfMemoryError` | Same harness completes the reads |
| 1,000 overlapping 1 MiB list-snapshot requests, JVM `-Xmx64m` | Ungated launch model throws `OutOfMemoryError` | One initial snapshot and one coalesced follow-up |
| Completely exhausted prefetch reservations | Previously no shared budget | A full 1 MiB foreground body is delivered, not truncated |
| Cancel while the requested chunk is blocked | Awaited work was not tracked by stream close | Read exits with `IOException`; all reservations are restored |

The actual synthetic MP4 transfer outputs still decode successfully **with audio**
through FFmpeg: 1080P (246,080 bytes), 720P (136,790 bytes) and 480P (88,989 bytes).
Normal GET, open-ended GET, resume/suffix ranges and HEAD/probe tests all remain green.

The signed-APK verifier checks the real packaged native wrappers, original Job-returning
launchers, completion callback binding, global DASH reservation use, shared reader,
play-info recursion guard, history auto-next hook and byte-identical history asset.
No test classes, synthetic media or DEX tooling are included in the APK.

## Preserved behavior and phone check

Existing files/tasks, original diagnostics, the 485-entry history, confirmations,
episode/quality selections, order, output directory and signing identity are preserved.
The supplied database remains reference material only. Verification in Unverified
still advances immediately; it does not wait for a native reload or a download.

Install over the current app **without uninstalling or clearing data**. Reproduce the
reported Downloads/local-file workflow, verify several history items, close/reopen
the matcher, and try playback/re-download with concurrent ranges. The environment
has no Android device/emulator or live catalog access, so actual device memory use
and disappearance of the crash still need confirmation on the phone.
