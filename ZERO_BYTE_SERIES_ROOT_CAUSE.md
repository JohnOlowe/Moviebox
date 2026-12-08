# The trailer-only twin — why three rows said 0 B and "completed"

**Status: proven, fixed, not the current complaint.** Superseded for current state by
[`FINDINGS.md`](FINDINGS.md) §4.1. Kept because the defect is real and the fix is in the tree.

## What happened

Rank 2 of **Big Little Lies** was auto-matched to a **different catalog subject** from the one
the working downloads used. The twin has a poster, a trailer, and no episode files.

| | the entry rank 2 was linked to | the entry the working downloads used |
|---|---|---|
| subjectId | `1827142679541564408` | `5209002732488643616` |
| title | `Big Little Lies` | `Big Little Lies S1-S2` |
| postTitle | **`Trailer-Big Little Lies`** | `Amazing show about women` |
| subjectType | 2 (series) | 2 (series) |
| **hasResource** | **`false`** | **`true`** |
| seasons / files | `[]` | 2 seasons, 360p–2160p |
| rows in `download_table` | 3 episodes, `size=0`, `status=5`, `"Resolving…"` | 6 episodes, 94,646,355 … 687,016,980 B |

Title, year, poster and type are identical on both, so the matcher scored the empty one as an
exact hit, verified it, and wrote per-episode rows at size 0 with `status=5`. Every later download
asked a subject that owns nothing for a file — `resource list 1827142679541564408: routed 0 items`.

No notice URL is involved, which is why the anti-mod-notice-hash work did not touch it: the
catalog returns a **successful, empty** list, not a placeholder.

## The fix (in tree)

- **`CatalogSubjectCapability`** (new) reads `hasResource` as three-valued — has files / no files
  / unknown. A region 403, an HTML notice page, a truncated body or a string `"false"` stays
  *unknown*; only a real JSON `false` blocks anything.
- **Matching prefers the entry that owns files.** `preferResourceBearingExact()` drops a confirmed
  empty exact twin when a same-title alternative exists; `HistoryMatchPolicy.assess()` refuses to
  verify one it knows is empty.
- **Download gates.** `catalogBlocksDownloads(match)` refuses re-download, re-prepare, native sync
  and per-episode row creation for a blocklisted subject. Existing rows, files and watch positions
  are never deleted or rewritten to fake sizes.
- **The row explains itself** — `⚠ Catalog entry has a trailer but no files — 0 B is expected`,
  plus a **Fix Match** action that re-searches, prefers the resource-bearing twin, keeps the
  episode selection and re-links the rank.
- **Self-healing** — a successful-but-empty `resource` answer, from sync or from browsing, records
  `catalogCapability = NO_RESOURCES` on every rank bound to that subject.

## Verification

`hx.TrailerOnlySubjectTest` (11 tests) reproduces the phone's response shapes: the trailer-only
detail, the 403, an HTML notice page, a truncated body, the empty resource list, a
volume-declaring page that must *not* count as empty, the resolver result, and the match-record
round trip.

## Why it is not the current complaint

The current `download_table` rows for series all carry real sizes, and the "started and wrote
nothing" query returns zero rows (`FINDINGS.md` §4). Whatever produces a *new* `0.0B` now happens
before a row is written. This defect stays in the tree because the data still contains its three
rows.
