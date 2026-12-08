# CORRECTION 3 — the "216 ms" measurement disproved nothing

Written after the user supplied notes from the sibling branch `arena/3f264a52-moviebox`. Those
notes name the design correctly, and reading them showed me that `CORRECTION_2.md` over-reached.

## What `CORRECTION_2` claimed

> "Under a notice the whole 10-item size probe completes in 216 ms, therefore the 12-second
> deadline never fires, therefore the timing fix was irrelevant."

The measurement is right. The **inference** was wrong, because of how I obtained the response.

## Why the inference fails

`/subject-api/resource` is the *slow* source of a size. It returns a progressive MP4 URL, and
under the anti-mod regime that URL is a **placeholder** — so the router blanks the size and the
probe returns 0 in milliseconds. Fast, yes. But that is **not the only source of the same
number**.

`/subject-api/play-info/v2` returns the **real stream**: signed DASH (`index.mpd`) plus a
`signCookie` (`CloudFront-Policy=` / `Edge-Cache-Cookie=URLPrefix=`). That is exactly what
`DashServer`/`CloudFrontPlayInfoClient` fetch, and it is what makes a real download possible at
all — it is why the placeholder work exists in the first place (sibling branch `6bb1d8d`,
2026-10-12, which created the whole `hx/` layer).

Fetching a real DASH manifest is **network work that takes seconds** — and the user's own device
log measures it: 1.3–3.5 s per episode, up to 8 s per probe. So:

| source of the size | cost | outcome under a deadline |
|---|---|---|
| resource → placeholder URL | ~2 ms | 0, fast, **deadline irrelevant** |
| play-info → real DASH manifest | 1.3–8 s | real size, **or 0 if it loses the race** |

So the deadline still governs the case where a real manifest is available and slow. My 216 ms
number was measured on the *placeholder* path and says nothing about the *DASH* path. I tested the
wrong branch of the code and generalised from it.

## What this means for the two candidate causes

They are not competing; they are **sequential**, and the deciding question is which path the
failing episode took:

```
episode with no size
  ├── resource item is a placeholder (one link, one size, /other/)
  │     -> router blanks it on purpose. Only play-info can ever supply a real size.
  │     -> if play-info ALSO returns the notice for this account: unfixable client-side.
  │     -> if play-info returns real DASH: the size must come from the DASH probe,
  │        and THAT is where a starved deadline can still cost you the size.
  └── resource item is real but unsized
        -> the DASH probe is the only source, and the deadline is directly implicated.
```

Both of my earlier answers were one branch of this tree held up as the whole story. The truth is
that **the notice explains the missing size only if play-info is also notice-gated**; otherwise
the missing size is a probe that did not finish, and the budget change matters again.

## What settles it, with data the build already emits

The trace line now prints the cause. On a failing episode:

- `cause=notice` → both paths are notice-gated. Server policy. No client fix exists.
- `cause=probe-timeout` / `partial-probe-timeout` → a real manifest existed and we ran out of
  time. The budget fix is the fix, and the retry covers the tail.
- `cause=no-link` / `no-quality` / `no-coordinates` → the response shape changed again.

To make that self-evident rather than a judgement call, the next change should log **per-episode
which source supplied the size** (`resource` vs `dash-probe` vs `none`). That turns this entire
ambiguity into one line per episode.

## Also worth recording from the sibling notes

- The `hx/` layer, `DashServer`, `DashFile`, `CloudFrontPlayInfoClient` all originate in
  `6bb1d8d` (2026-10-12) on branch `arena/3f264a52-moviebox`. Our `dev`/`box` line is a
  descendant-in-spirit: same placeholder list (`b164fbfb…`, `1c7de0bd…`, `9a0461bc…`,
  `/other/202`, `< 5 MB`), same DASH path. Ours additionally has
  `probeMissingResourceListSizes` (added `f990d29`, 2026-11-06), which that branch never had.
- The 2× speed-meter explanation (loopback double counting) and the fix (in-memory
  `DashFile.openRangeStream` via a downloader interceptor, so no `127.0.0.1` socket) is on that
  branch and is correct reasoning — the loopback leg really is counted twice.
- **Access note (2026-12-06, later in the session):** `visitor-login` itself started returning
  HTTP 403 "Service not available in current region" from this sandbox. The live client can no
  longer reproduce anything today; earlier captures remain valid. Do not read that as a code
  regression.
