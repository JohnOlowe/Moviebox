# CORRECTION 2 — running the real code against the real API

Superseded by [`FINDINGS.md`](FINDINGS.md). This file records what the live run of the `hx`
classes showed, and the two inferences that were drawn from it — one right, one too wide.

## What was run

Compiled with `ecj` and executed against the live servers (no mocks, no replays):

- `hx.NoticeSignature.inspect()` on live `/subject-api/resource` bytes
- `hx.AppPatch.rewriteResourceList()` on the same bytes
- `hx.DashServer.probeExactLength()` per episode
- `hx.AppPatch.probeMissingResourceListSizesOnce()` over a full 10-item list

## Result 1 — the detector is correct on live data (still true)

```
series.json -> notice=true | items=10 links=1 sizes=1 -> NOTICE
movie.json  -> notice=true | items=4  links=1 sizes=1 -> NOTICE
```

`NoticeSignature` fires on both. It also fired for a movie, which was taken at the time as
evidence that the sandbox account was notice-gated for everything. The later finding
(`FINDINGS.md` §2.3) is sharper: the empty payload is returned for *any* id, including ids that
do not exist, so this is a property of the session/route, not of the subject.

## Result 2 — the router blanks the size, correctly (still true)

```
series.json  rewritten items=10   item0 size=0 link=…/stream.mp4?…&size=0&origin=
movie.json   rewritten items=4    item0 size=0 link=…/stream.mp4?…&size=0&origin=
```

An 824,720-byte / 23-second file is not an episode, and `routeItem` refuses to certify it.
That refusal is the `0.0B` row the user sees. The behaviour is right; the input is the problem.

## Result 3 — measured, then over-generalised

```
ep1 -> length=0  (232 ms)
ep2 -> length=0  (2 ms)
...
probeMissingResourceListSizesOnce on 10 notice items -> updated=0 in 216 ms
```

**The measurement stands.** Under a placeholder list the whole probe finishes in 216 ms because
there is one small file, cached after the first hit, and the CDN is never contacted.

**The inference did not stand.** "Therefore the deadline never matters" is true *only on this
path*. The deadline governs the other path — a real DASH manifest, which the device measures at
1.3–3.5 s per episode and up to 8 s worst case. That is the correction recorded in
`CORRECTION_3.md` and folded into `FINDINGS.md` §5.3/§9.

## Result 4 — the mechanism that reproduces the exact symptom (still true)

| stage | result |
|---|---|
| `resource` / play response | items with one link, one size, all under `/other/` |
| `rewriteResourceList` | every `size` → 0, links → loopback `stream.mp4` |
| `probeExactLength` | 0 in ~2 ms |
| history / native row | `size=0`, `sizeFormat=Resolving…`, `status=5` |

That chain is what produces the user's row **when the server returns that payload**. It does not
say why the server returns it; `FINDINGS.md` §3.1 is where that question currently rests.

## Result 5 — what is not reachable from here (still true)

- No KVM, no nested virtualisation: a real Android/ARM system image cannot boot, so the app
  itself cannot run in this workspace.
- The mobile API is closed to this egress entirely (`FINDINGS.md` §2.4); the web play route
  answers only with the empty husk (§2.3).

The code is not the unknown. Everything that can be measured about the client has been measured;
what remains is a property of the session and the route.
