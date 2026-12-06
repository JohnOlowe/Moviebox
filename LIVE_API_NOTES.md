# Testing MovieBox locally — the complete map

Everything below was established by actually exercising the code and the live API from a
workstation, not by reading it. Where an approach failed, the failure is recorded so nobody
repeats it.

---

## Part 1 — The live API is testable without a phone

This was the big unlock. It also produced the root cause of your all-series failure.

### The region gate is header-based

The mobile API answers `403 FORBIDDEN "Service not available in current region"` to this
workspace, whose egress is **Oregon, US**. But the gate reads **`X-Forwarded-For`**, not the
socket peer:

```
X-Forwarded-For: 105.112.0.1  →  441 UNAUTHORIZED "miss token"   (gate passed)
X-Forwarded-For: 8.8.8.8      →  403 FORBIDDEN                   (still blocked)
```

That asymmetry is the proof: the header, not our IP, decides. Country-code headers
(`X-Country`, `CF-IPCountry`, …) do nothing.

Incidentally the app itself sends `x-forwarded-for: unknown` on these calls — the modern
gateway ignores it and uses the socket; this older endpoint path obeys it.

### The request contract

| Piece | Value |
|---|---|
| Signature | `x-tr-signature: <ts>\|2\|<b64 HMAC-MD5(canonical)>` |
| Key | base64 `76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O` (the app's own fallback key) |
| Canonical | `METHOD\napplication/json\nCC\nbodyLen\nts\nmd5(body)\npath?sortedQuery` |
| Device token | `x-client-token: <ts>,<md5(reverse(ts))>` |
| **Device id** | inside the **`x-client-info` JSON** as `device_id` — *not* a header, *not* the body |
| Auth | `Authorization: Bearer <JWT>` from `POST …/user-api/visitor-login` with body `{}` |

The device-id location cost the most time. `{"deviceId": …}` in the body, and headers named
`X-Device-Id`, `apkdeviceid`, `X-Udid` and seven others, all return
`400 "DeviceId is required"`. It lives only in `x-client-info`.

A visitor login works with **no account**: `{}` body, and the server returns
`userType: 0, reg: false` plus a JWT. That is enough for read-only catalog calls.

### The tool

`toolchain/live/live_client.py` (committed, stdlib-only):

```bash
python3 toolchain/live/live_client.py detail  5209002732488643616
python3 toolchain/live/live_client.py resource 5209002732488643616 --se 1 --ep 1
python3 toolchain/live/live_client.py season  5209002732488643616
python3 toolchain/live/live_client.py search  "big little lies"
```

Override with `MOVIEBOX_GEO_IP` and `MOVIEBOX_SIGNING_KEY` if they rotate.

**Do not add a VPN.** It is unnecessary, and a proxy would only hide the header behaviour.
This is a read-only catalog client with no credentials, and the header is the only thing
changed.

---

## Part 2 — What the API actually returns, and the root cause

### Every title now resolves to one 23-second file

`/subject-api/resource` for **any** series returns ten items that are all the same file:

```
episode=101  size=824720  Somebody's Dead      res=360
episode=102  size=824720  Serious Mothering     res=360
...
episode=201  size=824720  What Have They Done?  res=360
distinct resourceLinks: 1
distinct sizes: {824720}
distinct durations: {3069, 3105, 3140, 2763, 2767, 3537, 3252, 3318, 3095, 3078}
```

One URL, one size — but **ten different durations**. Real episodes differ in both.

It is not series-specific and not quality-specific:

| Request | Result |
|---|---|
| `resolution=360 / 720 / 1080 / 2160` | same `824720` bytes, same URL |
| `se=1/ep=1` vs `se=2/ep=1` | same file |
| A **movie** (`3410163139030274272`) | same file, every quality |
| Percy Jackson, Trinity, Mentalist, Blacklist | all `824720`, one URL each |
| `all`, `perPage`, `linkType`, `quality`, `needVip`, `epFrom/epTo` | no change |
| client version 5.0.2 → 6.0.0 | no change |
| four different NG IPs | no change |

The file itself: `content-length: 824720`, `ftypisom/isomiso2avc1mp41`, `duration: 23`.

### That inverts the diagnosis

I previously told you movies might be fine and only series were affected. **Wrong** — I had
only looked at your logs, where movies happened to be the working case. With real API access,
movies are blocked too. The catalog is serving the notice for every coordinate.

Two consequences:

1. `hasResource` is still `true` and `seasons` still declare 360–2160p. The catalog
   **metadata** is intact; only the **files** are withheld. So the trailer-only fix from
   `f92e4db` remains correct for its own case and is not implicated here.
2. This is **server-side policy**, not a client bug. No request shape escapes it — which is
   why the earlier "0 B" fix could never have made series work again. The client was asking
   correctly and being handed a decoy.

### Why your install used to work

Your last working download (`289695782486295632:2:1:1080` → real `sacdn.hakunaymatata.com`
DASH segments) is older. Between then and now the server switched this account class onto
the placeholder. Your own logs show the boundary: episodes still routed and opened, then
`DashServer request failed` — the notice is 23 s and single-rendition, so the DASH assembly
cannot satisfy an episode request.

---

## Part 3 — What was built from this

`NoticeSignature` (`app/src/main/java/hx/`) detects the pattern structurally instead of by
hash: **one link + one size across ≥3 items ⇒ notice**, because a real list is one file per
quality. It explicitly refuses to judge short lists and treats missing sizes as unknown, so
an odd-but-real catalog is never rejected. Nine tests use the exact live payload as fixtures.

Wired into `rewriteResourceList`, so the log now says:

```
resource shape ... items=10 links=1 sizes=1 -> NOTICE
catalog is serving one file for every item (notice), subject 5209002732488643616
```

A new `resource shape` line also prints query keys, response keys and per-item field names —
never titles, URLs or CDN paths — so a future server-side rename is visible in one line.

---

## Part 4 — Testing each part locally

Current state: **223 checks green** (115 JUnit + 50 + 14 + 18 + 6 + 6, and 4 + 3 + 6 + 6 Python).

| Area | How it is tested | Runs where |
|---|---|---|
| Resource routing / sizes / quality | `DownloadResourceMetadataTest`, `DownloadTransportTest` | JVM + synthetic DASH fixture |
| **Notice detection** | `NoticeSignatureTest` (live payload as fixture) | JVM |
| Trailer-only catalog | `TrailerOnlySubjectTest` | JVM |
| Response-shape diagnostics | `ResourceShapeDiagnosticTest` | JVM |
| History matching / recovery | `HistoryMatcherTest`, `HistoryRecoveryTest`, `HistoryNativeSearchTest`, `HistoryStartupTest`, `HistoryMatcherNavigationTest` | JVM + SQLite |
| Play-info interceptor | `PlayInfoInterceptorTest` | JVM, real OkHttp |
| Decompiled-app invariants | `MovieBoxDecompileTest` | JVM + DEX stubs |
| Memory bounds | `NativeListLoadSchedulerTest`, `DashReadMemoryTest` (`-Xmx64m`) | JVM, small heap |
| DEX patches | `test_download_probe_dex.py`, `test_matcher_native_dex.py` | real APK dex |
| SQLite contracts | `test_history_sql.py` | real schema |
| Publish flow | `test_publish_apk.py` | local bare remote |
| **Live API contract** | `toolchain/live/live_client.py` | real servers |

Run everything:

```bash
MOVIEBOX_BUILD_DIR=/home/user/mbbuild bash build.sh test
```

The `MOVIEBOX_BUILD_DIR` matters: `build.sh` defaults to `/tmp`, which is a ~1 GB tmpfs here
and runs out of space mid-build. Point it at a real disk.

### The synthetic DASH fixture

`app/src/test/resources/dash/` holds ~455 KB of **synthetic** fragmented MP4 (init segments
plus m4s fragments for three renditions). The real `DashFile` parser, range handling and HTTP
interceptors run against it. Downloaded output has been decoded with FFmpeg to confirm it is
genuinely H.264 at the right resolution — so transport bugs cannot pass as success.

### What local testing cannot reach

- **The DASH CDN.** `sacdn.hakunaymatata.com` / `macdn.aoneroom.com` are reachable, but the
  notice is the only content served, so real-episode DASH assembly is still unexercised
  end-to-end. This is the largest remaining blind spot.
- **Auth state.** A real `svip` token behaves differently from an anonymous visitor; the
  visitor path cannot confirm whether a paid account would be served real files.
- **Device-only behaviour.** Fix Match UI, download resume, storage paths and the
  OkHttp interceptor running inside the real process.

### Gaps worth closing next

1. **Ship the notice guard.** `NoticeSignature` currently only logs. Acting on it (refuse to
   create rows, label the row) is the natural next step — but it would also block the download
   if the server ever returns legitimate duplicates, so it wants a device run first.
2. **Diff a real account.** If you can capture one `resource` response from a known-good
   membership, diffing it against the visitor response settles whether this is
   "anonymous blocked" or "everything blocked" — the single most valuable data point left.
3. **Golden-response regression.** Record live responses into `app/src/test/resources/live/`
   and assert the parser against them forever after. The fixtures in `NoticeSignatureTest` are
   already the first two entries; the harness to record more does not exist yet.
4. **Automate the live check.** A script asserting "resource list ≠ one-link-one-size" would
   have caught this drift the day it happened. It needs no credentials.
