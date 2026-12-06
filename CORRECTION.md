# CORRECTION — what actually changed, and therefore when "0.0B" could have started

Written after the user challenged the original claim ("series always worked, there was never a
timing problem"). **The challenge was right about the history, and I was wrong.** This file
replaces the "cause" section of `FINDINGS.md` §1 until it is re-verified against a new field log.

## The timeline, from real git history

`git fetch --deepen` from `dev` gives 49 commits. The relevant ones:

| date | commit | what it did |
|---|---|---|
| 2026-10-19 | *(installed APK)* | last log (`moviebox_log2.txt`): 38 resource lists routed, a series download ran 8 episodes, no zero sizes |
| 2026-11-06 | `f990d29` | **added `probeMissingResourceListSizes`** to `AppPatch.rewriteResourceList`, *with* `TimeUnit.SECONDS.toNanos(12)` in its first version |
| 2026-11-08/09 | *(device)* | last successful series downloads in `download_table` (Love & Death, 344–724 MB) |
| 2026-11-09 | `05f852a` | last pre-December commit |
| 2026-12-05 | `9a92de3` | noticed the anti-mod notice hash |

So the flat-12-second probe is **not** ancient code. It arrived with `f990d29` on 2026-11-06,
i.e. **72 hours before the last successful series download on 2026-11-09**. That single fact
kills the simple version of the story: if a 12 s budget over 8 episodes were reliably fatal, the
2026-11-09 series could not have succeeded.

## What that means

The deadline is still a real defect — a flat 12 s for a batch costs `ceil(n/4) × 12 s` wall clock,
and the device measures 1.3–3.5 s per episode, so the tail is always at risk and a slow network
tips it over. But it is **not sufficient on its own** to explain "all series, every time". Two
things have to be true for an episode to end at `0`:

1. the probe loses the race (deadline), **and**
2. nothing else fills the size in afterwards.

On 2026-11-09 condition 2 must have been satisfied some other way. So the leading hypothesis is
now a **since-December server-side change** — most plausibly the catalog returning the anti-mod
**notice** (824,720 B) for **series only**, while movies are unaffected. That would explain the
user's report exactly: series episodes blank to 0 through the notice path, movies are untouched,
and no amount of client-side speed changes it.

The `NoticeSignature` verdict landed 2026-12-05, i.e. *after* the user's failing logs, which is
why no captured log contains a notice line. **The next log from the new build is the first one
that can answer this directly.**

## The test that settles it

On a failing series download, look for:

```
catalog is serving one file for every item (notice), subject <sid>
zeroSizes a/b type=2 ... cause=notice linkPath=/other
```

- `cause=notice` → server-side policy, as in `LIVE_API_NOTES.md`. No client fix exists; say so.
- `cause=probe-timeout` / `partial-probe-timeout` → the deadline fix was the right lever.
- `cause=no-link` / `no-quality` / `no-coordinates` → the response shape changed again.

## Second correction: the account is not a variable

The user is right that they never logged in and the app logs them in automatically — but that is
the app's **anonymous visitor login**, which is exactly what the workstation client performs. It is
not a privileged account, so "my account vs yours" is not a difference.

The difference is **where the connection comes from**, and it is a hard gate:

```
same subject, same visitor-login, same signing key, one header changed
  X-Forwarded-For: 105.112.0.1   (NG) -> HTTP 200, 10 items
  real egress 136.86.202.79      (US) -> HTTP 403 "Service not available in current region"
```

Those 10 items are the **notice**: 1 distinct link, 1 distinct size (824,720 B), under `/other/`.
So from this sandbox the catalog is unreadable for every title, and no client-side experiment
here can represent what the app sees from Nigeria. Anyone continuing must either run from a
Nigerian egress or read the device log.

## What survives from `FINDINGS.md` §1

- The deadline arithmetic and the `ceil(items/pool) × timeout` budget fix (`63b04c9`), and the
  retry. Still correct, still worth keeping.
- `isResolvedWithoutSize()` / `allSized()` — the "unknown size is not a missing file" rule. Still
  correct and independent of the cause.
- `cause=` in the log line. Now the most valuable part of the change.
- The six theories in §2 that remain ruled out (router, string sizes, `/other/` over-matching,
  history strings, stale 2023 rows).

## What does not survive

- "A series popup returns one file per episode whose `size` the catalog withheld" as a *premise* —
  that is the notice signature, not a normal catalog response.
- "The flat 12 s deadline is *the* cause" — it is a contributing defect, not sufficient.
- Any claim that the 0.0B rows predate December. The device shows they do not.
