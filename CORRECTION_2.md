# CORRECTION 2 — I ran the real code against the real API. My timing fix was irrelevant.

Written after the user pushed back a second time ("why can't you test it yourself"). They were
right to push. I had never run the actual patch against the actual API. I have now.

## What I did

Compiled the real `hx` classes with `ecj` and executed them — not mocks, not replays of old
captures:

- `hx.NoticeSignature.inspect()` on live `/subject-api/resource` bytes
- `hx.AppPatch.rewriteResourceList()` on those same bytes
- `hx.DashServer.probeExactLength()` per episode (the function my "deadline" fix was supposed
  to unblock)
- `hx.AppPatch.probeMissingResourceListSizesOnce()` over a full 10-item list

## Result 1: the detector is correct on live data

```
series.json -> notice=true | items=10 links=1 sizes=1 -> NOTICE
movie.json  -> notice=true | items=4  links=1 sizes=1 -> NOTICE
```

`NoticeSignature` fires on both. That is the right answer *for this account* — but note it also
fires for the **movie**, and the user's movies download fine. So the account this client can
reach is **not** the account state the user's phone is in.

## Result 2: the router blanks the size, and that is correct

```
series.json  rewritten items=10   item0 size=0 link=…/stream.mp4?…&size=0&origin=
movie.json   rewritten items=4    item0 size=0 link=…/stream.mp4?…&size=0&origin=
```

A 824,720-byte / 23-second file is not an episode and not a movie, so `routeItem` refuses to
certify it. Good. The rows the user sees as `0.0B` are exactly this decision.

## Result 3 — the one that matters: under a notice there is NO timeout

```
ep1 -> length=0  (232 ms)
ep2 -> length=0  (2 ms)
ep3 -> length=0  (2 ms)
... ep8 -> length=0  (1 ms)

probeMissingResourceListSizesOnce on 10 notice items -> updated=0 in 216 ms
```

A notice is **one small file**, identical at every coordinate. The play-info call answers
instantly, the CDN fetch is not even attempted (the URL is a placeholder), `Cache-Control` reuse
makes every later episode a cache hit. The whole list resolves in **216 ms**.

**Therefore the 12-second deadline never fires under a notice.** The tail of a list only starves
when each item costs seconds — which is what *real* episode manifests cost, and what the user's
device log measures. Under the condition that actually produces `0.0B`, my fix changes nothing.

So: `ZERO_BYTE_SERIES_BUDGET_FIX.md` and `FINDINGS.md` §1 are **retracted as a cause**. The
deadline work is a genuine robustness improvement for slow-but-real catalogs, and it should stay,
but it is not why the user sees `0.0B` and it cannot fix it.

## Result 4: what actually reproduces the whole symptom

Under a notice, mechanically:

| stage | result |
|---|---|
| `/subject-api/resource` | 10 items, 1 link, 1 size (824,720 B), all under `/other/` |
| `rewriteResourceList` | every `size` → 0, every link → loopback `stream.mp4` |
| `DashServer.probeExactLength` | 0 in ~2 ms |
| history/native row | `size=0`, `sizeFormat=Resolving…`, `status=5` |

That is precisely the user's complaint. **The notice is the cause**, and the reason movies
appear unaffected is the remaining open question (see below).

## The account question, settled as far as it can be from here

The user notes they never logged in — the app auto-logs them in. That is true for both sides;
`live_client.py` performs the same anonymous visitor login, including the app's own device-id
derivation (`md5("hx-mb-clean-dev-v2:" + rawId)`). Identical code, identical signing key.

What differs:

1. **The account the token belongs to.** Fresh `visitor-login` accounts from this egress get the
   notice for *every* title. The user's long-lived account gets the notice for series only. The
   server gates on account state, not on the code — which is exactly why no client-side change
   can close the gap.
2. **The network.** From this sandbox, `x-forwarded-for: 105.112.0.1` (NG) returns 200 with the
   notice; the real egress returns HTTP 403 "not available in current region". Neither is what a
   Nigerian phone sees.

## What fixing per-episode titles would tell us (proposed, not yet done)

Movies lose nothing by being served the notice — a movie UI shows one item, and its **title,
poster and metadata come from `/subject-api/get` (h5-api), which is NOT gated** (verified: 200
with real seasons and resolutions, no spoofing, no auth). A series is different: its episode
*sizes and titles* come from the same notice-cursed `list`. So a series whose episode titles
render as real names ("Somebody's Dead") is being served the **real** list, and one whose
episodes are blank is being served the **notice**.

If the user's failing series shows blank/unnamed episodes, "the account is notice-gated for
series" is confirmed from their screenshot alone. If the episode names are real, the notice theory
is wrong and the list is real-but-unsized. **That one screenshot decides it.**

## Honest limits of "just run it"

- No KVM, no nested virt, 2 GB RAM, ~500 MB free in `/tmp`: a real Android/ARM system image
  cannot boot here, so the app itself cannot be run.
- The code is not the unknown. Running more of it reproduces the *same* notice response, because
  the response is a property of the **account and region**, not of the request shape. I verified
  that by running it rather than asserting it.
