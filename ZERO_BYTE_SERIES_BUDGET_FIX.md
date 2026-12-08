# The size-probe deadline: what it is, what it is not

**Status: the arithmetic was wrong and is fixed; it was never proven to be *the* cause of a given
`0.0B` row.** Superseded for current state by [`FINDINGS.md`](FINDINGS.md) §5.2 and §9.

## The defect (real)

`AppPatch.probeMissingResourceListSizes` gives a batch of remote size probes one deadline, filled
through a 4-thread pool. It was originally a flat `12 s` per list regardless of item count, so the
last wave of a long list has almost no time left: 8 items ⇒ the final wave starts around 10.5 s
with ~1.5 s remaining.

## Why it is not "the" cause

`f990d29` added that deadline on 2026-11-06. A full series download completed on 2026-11-09 — 72
hours later — and is in `download_table` with a real size. A budget that reliably starved an
8-episode list could not have produced that row, so the deadline is a **contributing** defect, not
a sufficient explanation.

It also only binds on one of the two paths a size can come from:

| path | cost | deadline relevance |
|---|---|---|
| catalog item → placeholder URL | ~2 ms | none; the list finishes in 216 ms |
| play-info → real DASH manifest | 1.3–8 s on the device | binds, and can cost the size |

`describeProbePath()` records which path ran (`path=placeholder` vs `path=dash`), and `cause=`
records the outcome, so a field log answers this without argument.

## What changed in the code

1. **Deadline by work:** `ceil(items / pool) × 20 s + 5 s`, exposed as
   `AppPatch.resourceProbeDeadlineMs(items, pool)` so it is testable without a device.
2. **One retry** of a lost race in a fresh batch, instead of waiting for a manual Sync.
3. **An unsized file is no longer discarded.** `HistoryResources.Resource` distinguishes *size
   unknown* (`isResolvedWithoutSize()`) from *not a file at all* (`isUsable()`); an item stamped
   `size: 0` keeps the identity the catalog named, while an item that **omits** `size` is still
   malformed.
4. **"Complete" means every episode has a real size** (`HistoryResourceResolver.allSized`).
5. **The log names the cause in one word:**
   `cause=notice | no-link | no-quality | no-coordinates | probe-timeout | partial-probe-timeout`.

## Tests

`app/src/test/java/hx/SeriesSizeProbeBudgetTest.java` pins the arithmetic, the partial-result
rules, `allSized`, the cause vocabulary and `describeProbePath`.
`HistoryRecoveryTest.anExplicitZeroSizeKeepsTheNamedFileButAMissingSizeIsStillMalformed` pins the
distinction that makes rule 3 safe.

## What it does not claim

- It does not change notice/placeholder handling.
- It does not make a trailer-only catalog entry downloadable.
- It cannot create bytes when the server returns an empty payload; no client change can.
