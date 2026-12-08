# Series downloads: what actually broke, and what I need from your phone

> Historical record (2026-12-05). Current state: [`FINDINGS.md`](FINDINGS.md). The test count
> quoted below (213) was true then. What this file established still holds: the series subjects
> declared complete seasons and qualities, so "nothing about the catalog changed" — the failure
> is in the response the client is *given*, not in the inventory.

## The important correction

Your logs from **05 Dec 20:20** show series downloads working: `5074096615720375064:1:1`
through `:1:8` were all routed and DashServer opened real DASH manifests for them
(`routed 8 items`, `routed 1 items`, then eight `DashServer opening` lines within 11 seconds).

So this is **not** the same defect as Big Little Lies. That one was a trailer-only twin with
`hasResource:false`. That one is fixed and proven. Something else changed after that.

## What I ruled out

I compared all 25 distinct subjects in your three log files against the live catalog:

| subjects | subjectType | routed | verdict |
|---|---|---|---|
| The Mentalist, The Nevers, The Blacklist, Eyewitness, Washington-Hillsdale… | 2 (series) | **10** | catalog has full seasons + qualities |
| The Internship, Frozen, Purple Hearts, Rogue, Hope, Animals, Runner, Legend… | 1 (movie) | **3** | working |
| Big Little Lies, The Internship Games | 2 | **0** | `hasResource:false` — genuinely empty |

Series subjects still declare complete season/quality data server-side
(`The Blacklist S1-S10`: 10 seasons, 19–23 episodes each, 360–2160p; `Percy Jackson S1-S3`:
3 seasons). Nothing about the catalog changed. My earlier fix is not the cause and is not
implicated.

## What the logs do show

Two things stand out, both near the end of the 05 Dec session:

1. **`E MovieBoxPatch: DashServer request failed`** at 20:19:12 — logged 15 s after an
   episode stream was opened, and the stream that was opened was the *movie* `4966777862557782312`
   at `0:0:1080`, not the series episode.
2. The batch of eight series episodes at 20:20:47–58 opened, but there is no later
   `resource list ... routed N` confirmation for the *download* path — only the popup probes.

`DashServer request failed` is a **throwable escaping the whole request handler** (not a
socket close, which is swallowed separately). That's a code-level failure, not a policy one.

## What I shipped in this build

Because "0 items routed" and "server renamed a field" produce an identical user-visible
failure, guessing is expensive. This build logs **one line per resource request** that makes
the difference visible:

```
MovieBoxPatch: resource shape query{subjectId=…,resolution=1080,se=1,ep=2,…} keys{…} routed=0 item0{resourceId:… resolution:1080 size:9 episodeNumber:1 …}
```

It prints **keys, types, array lengths and field names only** — never a title, a download URL,
a CDN path or a token. Four new tests enforce that: one feeds a real-looking series payload
and asserts the show title, the CDN host and the CDN path never appear in the line.

If the endpoint renamed, nested or dropped a field, `item0{...}` shows it immediately.
If the catalog is genuinely empty, you get `keys{…} routed=0` with no `item0` at all.

## Verification

- Full suite: **213 checks green** (106 matcher/resource incl. the 4 new shape tests,
  50 decompile, 14 play-info, 18 constrained-heap, 6 SQL, 6 publish, 4+3 DEX, 6+6 Python).
- Built and verified the signed debug APK (10 dex, minSdk 23).
  SHA-256 on GitHub: `5e553b59ce7846c7dab3a1d48a4e3912d7c42b362ad0692e2fd9bdd80ea04994`.

## What I need from you — one series, two lines

1. Install the new APK over the current one (same key; no uninstall, no data loss).
2. Reproduce with **one** series: open it, tap an episode, let it fail.
3. Send me the `MovieBoxPatch` lines only. On Windows:

   ```
   adb logcat -d | findstr MovieBoxPatch > mb.txt
   ```

   On Linux/macOS:

   ```
   adb logcat -d | grep MovieBoxPatch > mb.txt
   ```

That file will contain the `resource shape` line plus whatever `DashServer` logged. With it I
can tell you in one pass whether the endpoint changed shape or whether the DASH assembly is
failing — and fix the right one instead of shots in the dark.

## Storage note

The workspace was carrying 433 MB: three copies of the 58 MB APK (working tree, `app/build`,
and a git pack containing every historical revision) plus 105 MB of split evidence archives.
I collapsed it to 121 MB by re-cloning with a blob-filtered partial clone, so old revisions are
fetched from GitHub on demand rather than stored twice. Everything is still recoverable:

```bash
git checkout 4e1afe1:MovieBox_signed2.apk   # base APK for builds
git checkout -- moviebox_data3.tar.gz_part_aa   # evidence archive parts
```

`.git` is now 78 MB and the working tree 43 MB. Nothing was rewritten on GitHub.
