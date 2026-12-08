# Entitlement and series: what was measured on 2026-12-08

Two investigations. Both negative on the headline question, both narrowing.

## Part 1 — a privileged account does not unlock the file API

`FINDINGS.md` §3.1 offered "the app was `svip`, my probes were `userType:0`" as the
most likely explanation of the empty play payload. Tested; it is not.

**336 host x header combinations** against `/wefeed-mobile-bff/subject-api/play-info`
over 14 hosts x 24 variants (`x-forwarded-for` single/chained/both-orders, `x-real-ip`,
`forwarded`, `x-envoy-external-address`, `x-original-forwarded-for`, five country
headers, `x-client-info` + `x-client-build`, referer, app/web/iOS user agents):

| outcome | n |
|---|---|
| `403 FORBIDDEN "Service not available in current region"` | 144 |
| `404 page not found` / empty 404 (host lacks the prefix) | 120 |
| no DNS record | 48 |
| **200** | **0** |

The gate fires before auth is evaluated. Confirms §2.4 and closes the header avenue.

**Identity presentation on the web player.** The player's request was read out of
`_nuxt/BqKWknNk.js` (real path: `/oneroomStatic/public/_nuxt/`):

```js
fetch(`${origin}/wefeed-h5-bff/web/subject/play?subjectId=${o}&se=${n}&ep=${s}`,
      {headers: {Accept:"application/json",
                 "X-Client-Info": JSON.stringify({timezone}),
                 "X-Source": isPWAInstalled ? "pwa" : ""}})
```

Identity travels only in the cookie; there is no client-side membership assertion to
present. Replicated verbatim plus a cookie carrying the `svip` account id from the
device log (`5806919278998214336`):

```
Big Little Lies se1 ep1   -> hasResource:false streams:[] dash:[] hls:[]
Big Little Lies se0 ep0   -> identical
Godfather (movie)         -> identical
subjectId=123456789012345678 (fabricated) -> identical   <-- the control
```

A response identical for a subject that does not exist is not consulting the catalog, so
membership cannot be the variable.

**69 subjects, 138 probes** across `web/subject/play` and `web/subject/download`
(the latter a route the repository never tested): `with_resource: 0`.

**13 catalog surfaces (~700 KB JSON)** scanned for `.mpd`, `.m3u8`, `/dash/`, `/low/`,
`/resource/`, `/tran-audio/`, `/extto/`, `.mp4`: every media URL is a promotional
trailer (`-sd.mp4` / `-ld.mp4`, `media/vone/`). No DASH manifest, no `/resource/` path.

Revised claim, replacing "nothing client-side can turn an empty payload into bytes":

> No endpoint reachable from this environment emits a file URL. The mobile API rejects
> the connection before auth; the web API ignores both identity and subject existence.

## Part 2 — Current-app.apk is our patch, newer

Branch `main` carries `Current-app.apk`: `com.community.oneroom`, **4.0.04.1127.03**,
versionCode **50020133** (ours: 4.0.20.0813.05 / 50020121). Its `classes.dex` is a
4-class stub; the real payload is `assets/IFVjuYd` (`indl01`, 8.35 MB, 7.99 bits/byte).
`classes2.dex` is 225 KB, **145 classes, all `hx.*`** — our own patch recompiled against
a newer base.

**Its code section is scrambled.** baksmali: `Invalid element width: 15`, all 145 classes
skipped. jadx: every method of `DirectFiles` fails to decode. String pool (2,896) and all
method signatures are intact, so the design is recoverable; the bodies are not.

### The series diagnosis it encodes

For a series, `subject-api/resource` and `play-info` return direct URLs under `/low/` and
trailing `/preview/` samples rather than signed DASH manifests. `/low/` rows carry no
certifiable size, so they render as 0 B. A movie escapes because its play-info still
returns a signed DASH resource.

Our `AppPatch.rewriteResourceList` only rewrites rows the server already sent; it never
creates an episode. When the server omits series episode rows there is nothing to
rewrite and the row stays zero.

### Subsystems the newer patch has and `box` does not

- `hx.source.DirectFiles` — `addEpisodeRows` (enumerates episodes via
  `pagerMode=2&startPosition=..&endPosition=..`), `previewSeconds`, `rowsLongerThan`,
  `lowStreamHeight`, `hasResolutionAbove`, `playInfoLongerThanPreview`,
  `playInfoTallerThanLowStream`, `resolveUrl`, `withSizes`, `SIZE_LOOKUP_TIMEOUT_MS=5000`
- `hx.source.MovieBoxSource` — `directFilePlayInfo*`, `fetchReplacementPlayInfo`,
  `NoSignedResourceException`, `PinnedCookies`, `isUnpacedPlayInfo`
- `hx.source.SignedResource` — `fromCloudFront` / `fromCookie` / `fromEdgeCache` /
  `fromPlayInfo` / `fromStream`, `key(Uri)`, `key(String, se, ep)`
- `hx.quality.TvPlayInfo` — rewrites play-info into signed DASH streams; log line
  "TV playback uses signed DASH streams"
- `hx.gateway` — `/wefeed-mobile-bff/subject-api/play-info/v2?…&isVip=true`,
  **`/wefeed-tv-bff/subject/play-info/v2`** (a different BFF, never called by `box`),
  `resource/v2`, `resource-position/v2`, `vip/member/detail`
- `hx.gateway.ClientAddressInterceptor` — the region gate: "withholding the client
  location from now on", "rows have no link with the client address withheld", retry
  with an address in another country (16-country list)
- `hx.premium.MemberInfoRewriter` — rewrites the `vip/member/detail` **response body**;
  `hx_unlock_premium` is a local flag, not a server credential

### Port order

1. Probe `/wefeed-tv-bff/subject/play-info/v2` and `/subject-api/resource/v2` for a
   signed manifest before touching the resolver.
2. `ClientAddressInterceptor` (withhold address, retry in-country).
3. `DirectFiles.addEpisodeRows`.
4. The three selection rules: reject `/preview/`, prefer taller resolution over `/low/`
   480p, else carry the direct file forward.
5. `SignedResource` extraction routes + `key(uri, se, ep)` cache.
6. `MemberInfoRewriter` last, and as a deliberate policy decision.

Every step must be proven by nonzero bytes on a series episode, per `AGENTS.md`.

### Not recovered

Method bodies are scrambled. Unknown: `previewSeconds()`'s parse rule,
`lowStreamHeight()`'s threshold, `directStreams()`'s ranking order, the
`ClientAddressInterceptor` retry schedule. All four are behavioural and are narrated by
the newer build's own log lines, which name each decision explicitly.
