# Why a series episode showed 0.0B (and movies never did)

## The one-line answer

The size probe for a series was given a flat **12-second deadline for the whole batch**,
shared across 4 threads. Each episode costs 1.3–3.5 s to open on the phone, so episodes five
and later lost that race, kept `size = 0`, and were written as **completed** rows reading
`Resolving…` / `0.0B`. A movie list has exactly one item, so it always finished in time.

This is arithmetic, not the notice, not the router, and not the catalog.

## The evidence

**From the device database** (`download_table`), the only rows that have ever been stuck at
zero are the Big Little Lies episodes, and they are shaped like this:

```
name            Big Little Lies
resourceId      ported_res_2_1          <- ported row, not a catalog id
sizeFormat      Resolving…
status          5                       <- written as COMPLETED
url             .../stream.mp4?…&ep=1&res=720&size=0&…&histRank=2&histEp=1
```

Every other series row has a real size (Love & Death 344–724 MB, etc.), and the newest
series download (2026-11-09) is a normal `status=5` row with 699 MB.

**From the device log**, opening one episode costs:

| transition | measured |
|---|---|
| popup served → first episode opened | ~2.5 s |
| episode 1:4 → 1:3 → 1:1 → 1:2 | 1.3 s, 3.5 s, 0.3 s apart |
| worst case per episode | 8 s (both probe timeouts) |

**The code** (`AppPatch.probeMissingResourceListSizes`) used
`System.nanoTime() + 12 s` as a single deadline for the entire list, filled through a
4-thread pool. Waves needed = `ceil(items / 4)`, so with 8 items the last wave begins at
~10.5 s and has 1.5 s left. Anything slower is dropped on the floor.

Reproduced with the same pool/deadline arithmetic:

| episodes | s/episode | old 12 s deadline | new budget |
|---|---|---|---|
| 8 | 6.0 | 7/8 sized | 8/8 |
| 8 | 8.0 | 4/8 sized | 8/8 |
| 10 | 4.5 | 8/10 sized | 10/10 |
| 12 | 8.0 | 4/12 sized | 12/12 |
| 16 | 6.0 | 7/16 sized | 16/16 |

## What changed

1. **The deadline is computed from the work**: `ceil(items / pool) × 20 s + 5 s`, exposed as
   `AppPatch.resourceProbeDeadlineMs(items, pool)` so it is testable without a device.
2. **A lost race is retried once** in a fresh batch instead of waiting for the user to press
   Sync by hand.
3. **An unsized file is no longer discarded.** `HistoryResources.Resource` now distinguishes
   *size unknown* (`isResolvedWithoutSize()`) from *not a file at all* (`isUsable()`). An item
   the router stamped `size: 0` keeps the exact resource/post identity the catalog named, so
   the next Sync only has to finish the byte count. An item that **omits** `size` entirely is
   still treated as malformed — the two are different things.
4. **"Complete" means every episode has a real size** (`HistoryResourceResolver.allSized`).
   A kept-but-unsized file can never make a selection look finished.
5. **The log names the cause in one word**:
   `cause=notice | no-link | no-quality | no-coordinates | probe-timeout | partial-probe-timeout`.

## What this does *not* claim

- It does not touch the notice/placeholder handling (that stays as it was).
- It does not make a trailer-only catalog entry downloadable; that still reports
  "Catalog entry has a trailer but no files".
- The stale 2023 ported rows for `1827142679541564408` (a trailer-only twin) are untouched;
  they are a separate, already-fixed case.

## Tests

`app/src/test/java/hx/SeriesSizeProbeBudgetTest.java` (12 tests) pins the deadline arithmetic,
the partial-result rules, `allSized`, and the cause vocabulary.
`HistoryRecoveryTest` gained
`anExplicitZeroSizeKeepsTheNamedFileButAMissingSizeIsStillMalformed`, which is the distinction
that makes the whole thing safe.

Full suite: **219 checks** (51 + 14 + 130 Java, 18 + 6 Python).
