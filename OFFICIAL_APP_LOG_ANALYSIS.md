# What the official app's logs show, download by download

Two dumps were read: `2026-12-09.log` (BuildTools repo) and `2026-12-10.log` (this branch).
Everything below is copied from those files, not inferred.

## Every download that succeeded

| title | kind | resolution written to disk | bytes | resourceId | subjectId |
| --- | --- | --- | --- | --- | --- |
| How to Rob a Bank | movie | 1080P | 1,161,797,655 | 1778093522734796496 | 1749212037701322576 |
| Guarding Stars | movie | 1080P (probe first tried 2160) | 1,270,296,656 | 8433811694882802384 | 4617010019622704664 |
| One Night Only | movie | 1080P | 1,056,082,745 | 3497447421850833072 | 4332297711312601408 |
| San Andreas | movie | 1080P | 1,000,156,881 | 3343204751356970288 | 8897005422016611368 |
| Fast & Furious | movie | 1080P | 812,575,885 | 7273821682350310848 | 7090622948473982760 |
| Love Language | movie | 1080P | 1,050,652,327 | 7177884693990729088 | 5868993342888987784 |
| Land Shark | movie | 1080P | 1,760,119,334 | 7631989860693691976 | 6917397835717953296 |
| Nobody Wants This S01E03 | series | **360P** (`Nobody_Wants_This_360P_S01_E03.mp4`) | 66,347,387 | 8023551764634945256 | 7496591575569810240 |
| Normal People S01E12 | series | **2160P** (`Normal_People_2160P_S01_E12.mp4`) | 921,789,015 | 747971017225781984 | 3263548104431338664 |
| The Secret Circle S01E22 | series | **1080P** (`The_Secret_Circle_1080P_S01_E22.mp4`) | 1,533,198,496 | 8462387436226757704 | 4605052806511349552 |

The file name is `<Title>_<QUALITY>P[_S01_E22].mp4`, so the resolution the app actually took is
visible in the path it logs, which is how the series qualities above were read.

## The request pattern

**Movies** - one call, always the same:

```
resource/v2?subjectId=<sid>&page=1&perPage=20&all=0&startPosition=1&endPosition=1&pagerMode=0
          &resolution=0&se=1&epFrom=1&epTo=1&isVip=true
```

**Series** - three shapes, in this order (`MB_DownloadRes: initGetPositions` marks each probe):

```
resource/v2?subjectId=<sid>&page=1&perPage=1&all=0&startPosition=1&endPosition=1&pagerMode=0
          &resolution=2160&se=1&epFrom=1&epTo=1&isVip=true        <- does this quality exist?
resource/v2?subjectId=<sid>&page=1&perPage=20&all=0&startPosition=1&endPosition=12&pagerMode=1
          &resolution=2160&se=1&epFrom=1&epTo=1&isVip=true        <- window up to episode 12
```

Then the task is created with the `resourceId` from that answer and the download runs as 6 threads
of 512 KB ranges (182 ranges for a 921 MB episode, 298 for a 1.5 GB one).

**The episode number is `endPosition`, never `epFrom`/`epTo`.** `epFrom`/`epTo` stay 1 in every
series call in both logs. This build used to send `epFrom=epTo=<episode>`, which is where the
mismatched series rows (`episode:101` for episode 12) came from.

## What else the app does that this build does not

1. **A per-quality existence probe** (`perPage=1&resolution=<h>`) before the window call. That is
   how it knows a 2160p episode exists without fetching 20 rows for every height.
2. **`se=1` for movies too.** Already fixed (fix15); every movie above proves it.
3. **Subtitles are a separate fetch**, not part of the video: `get-ext-captions?subjectId=…&
   resourceId=…&episode=…`, then `cacdn.hakunaymatata.com/subtitle/<hash>.srt` (signed, policy
   based). Sizes: 19,545 B and 41,329 B in the log. A missing subtitle never blocks the video.
4. **`vip/check-access` and `vip/entitlement-consume`** are called around the click. The app is a
   member (`memberType=2`, expiry 12/12/2026); the catalogue answers the same rows to us because
   the request carries `isVip=true`.
5. **The CDN folder is not fixed:** `/resource/h265/<hash>.mp4` for most, but Land Shark's 1080P row
   is `/Search-Youtube/<hash>.mp4`, with the same signature scheme.

## What was changed because of this

- `resourceQuery()` sends `epFrom=1&epTo=1` always, and takes `pagerMode`/`endPosition`; a movie is
  asked for with `se=1`. Tests pin the movie call and both series calls to the log strings.
- `fetchForHeight()` uses the app's `perPage=1` probe instead of `perPage=10`.
- `LearnedLinks` accepts any signed `.mp4`, so a `/Search-Youtube/` row is not discarded.
