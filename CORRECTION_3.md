# CORRECTION 3 — the "216 ms" number measured one path, not both

Superseded by [`FINDINGS.md`](FINDINGS.md). Short file; one idea.

## The claim that was too wide

> "Under a notice the 10-item size probe completes in 216 ms, therefore the 12-second deadline
> never fires, therefore the timing fix is irrelevant."

The measurement is reproducible. The **inference** is only valid on the path it was taken on.

## Why

A size can come from two places:

| source | cost | outcome under a deadline |
|---|---|---|
| catalog `resource` item → placeholder URL | ~2 ms | 0, fast, deadline irrelevant |
| play-info → real DASH manifest | 1.3–8 s on the device | real size, **or 0 if the probe loses** |

216 ms is the first row. It says nothing about the second, and the second is where a real
download actually gets its byte count. So the two candidate causes are not alternatives; they are
sequential — the episode's *route* decides which one applies, and the client cannot choose it.

## What the build now reports instead of arguing

`AppPatch.describeProbePath(long[] ms)` is emitted as `path=` on every
`resource sizes <sid>: …` line:

- slowest probe **< 250 ms** ⇒ `path=placeholder` — the deadline cannot be the cause.
- slowest probe **≥ 250 ms** ⇒ `path=dash` — the deadline can bind, and only there does the
  budget fix matter.

Together with `cause=` this closes the ambiguity in the log itself rather than in a discussion.

## Also kept from this round

- The `hx/` layer (`DashServer`, `DashFile`, `CloudFrontPlayInfoClient`) originates in `6bb1d8d`
  (2026-10-12, branch `arena/3f264a52-moviebox`). Our line has the same placeholder list
  (`b164fbfb…`, `1c7de0bd…`, `9a0461bc…`, `/other/202`, `< 5 MB`) and the same DASH path, plus
  `probeMissingResourceListSizes` (`f990d29`), which that branch never had.
- The loopback double-counting explanation (the `127.0.0.1` leg is counted twice in the speed
  meter) and the fix — an in-memory `DashFile.openRangeStream` behind an OkHttp interceptor,
  256 KiB reads, `READ_AHEAD_BYTES = 24 MiB` — is correct and portable.
- As of 2026-12-08 `visitor-login` is not reachable at all from this sandbox; earlier captures
  remain valid records of the old gateway's behaviour.
