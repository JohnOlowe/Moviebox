# Why every series episode showed 0 B — and the fix

## Short answer

Your series wasn't failing to *download*. It was linked to the wrong catalog entry: a
**trailer-only twin** of the same show, which has a poster, a trailer, and zero episode files.

Proof, from your own upload:

| | the entry rank 2 was linked to | the entry your working downloads used |
|---|---|---|
| subjectId | `1827142679541564408` | `5209002732488643616` |
| title | `Big Little Lies` | `Big Little Lies S1-S2` |
| postTitle | **`Trailer-Big Little Lies`** | `Amazing show about women` |
| subjectType | 2 (series) | 2 (series) |
| **hasResource** | **`false`** | **`true`** |
| seasons / files | `[]` — none | 2 seasons, 360p–2160p |
| your DB rows | 3 episodes, `size=0`, `status=5` ("completed"), `"Resolving…"` | 6 episodes, 94 646 355 … 687 016 980 bytes |

I fetched both entries live to confirm the flag is still `false` / `true` today.

Title + year + poster + type are **identical** for both, so the auto-matcher scored the empty
one as an exact hit, verified it, and wrote per-episode rows at size 0 with status *completed*.
Every subsequent download then asked a subject that owns nothing for a file — hence `0 B`
followed by a failure, and the log line `resource list 1827142679541564408: routed 0 items`.

That's also why the previous anti-mod-notice fix didn't help: no notice URL is involved. The
catalog returns a **successful, empty** resource list.

## What I changed

- **`CatalogSubjectCapability`** (new) — reads `hasResource` as *has files / no files / unknown*.
  A region 403, an HTML notice page, a truncated body or a string `"false"` stays **unknown**;
  only a real JSON `false` blocks anything.
- **Matching prefers the entry that owns files.** A confirmed-empty exact twin is dropped when a
  same-title alternative exists; unknown alternatives stay eligible. Exact-scan auto-verify
  refuses a subject known to be empty.
- **Download paths are gated.** Re-download, the history re-download action, native sync and
  per-episode row creation all refuse a blocklisted subject. **Existing rows, files and watch
  positions are never deleted or rewritten to fake sizes** — your 3 bad rows stay until the
  match is repaired, then get re-keyed in place.
- **The row now explains itself**, e.g.
  `⚠ Catalog entry has a trailer but no files — 0 B is expected`, names the alternative, and adds
  a **Fix Match** button that re-searches, prefers the entry with files, preserves your selected
  episodes, and re-links the rank.
- **Self-healing:** a successful-but-empty `/subject-api/resource` answer — from history sync *or*
  ordinary browsing — records the fact, so the deck stops offering an impossible download.

Work that needs the network (naming the alternative) is queued off the UI and interceptor
threads, deduplicated per rank.

## Verification

- New `hx.TrailerOnlySubjectTest` (11 tests) reproduces the phone's exact response shapes: the
  trailer-only detail, the 403, an HTML notice page, a truncated body, the empty resource list,
  a volume-declaring page that must **not** be treated as empty, the resolver result, and the
  match-record round trip.
- Full suite: **203 checks green** — 50 decompile, 14 play-info, 102 matcher/resource
  (incl. the 11 new), 18 constrained-heap, 6 SQL, 6 publish, 4 probe-DEX, 3 matcher-DEX.
- Built and verified the signed debug APK (10 dex, minSdk 23, manifest components).
  SHA-256 `fed45d016912b2f6bd24e15c52288bc84607e1b92c41de5b0c6e9a13c6c844b9` (rebuild of `a42a78c`; APK entry contents identical to the `02e8b59` build - only the signature timestamp differs).
- Published the APK through `publish-apk.sh` against a throwaway local bare remote and cloned it
  back to confirm the tip carries only the APK + README on top of the source commit.

## To use it

1. Install `MovieBox-debug.apk` over the current build (same signing key — no uninstall, no data loss).
2. Open the failing series in **Downloads → that row**.
3. It should now read *"trailer-only catalog entry — 0 B is expected"*. Tap **Fix Match**.
   It re-links to the exact-title entry that has files and keeps your episode selection.
4. If no better entry is found, use **Search Exact** and pick the card that lists qualities —
   the trailer-only card is now labelled so it can't be chosen by mistake.

Then re-download; the per-episode sizes should populate from the real catalog.

## Still device-only

- The live search 403 in your region ("Service not available in current region") — unrelated to
  this defect but still unresolved.
- Clicking Fix Match on the real installation.

## Git state

Committed on top of `9a92de3` on `dev`:

```
02e8b59 Keep the exact-title alternative lookup off UI and interceptor threads
f92e4db Fix 0-byte series downloads: rank was linked to a trailer-only catalog subject
```

I could not push: this sandbox has no GitHub credentials (`could not read Username for
'https://github.com'`). Run `git push origin dev` from your machine; the publish flow was
verified end-to-end against a local bare repo.
